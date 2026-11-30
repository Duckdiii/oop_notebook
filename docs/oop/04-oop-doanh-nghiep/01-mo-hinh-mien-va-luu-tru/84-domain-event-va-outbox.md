# 84. Domain event và outbox

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Sự kiện mô tả điều đã xảy ra. Khi cần phát đáng tin cậy, lưu outbox cùng transaction với thay đổi trạng thái, rồi gửi qua worker.

## Mục tiêu học

Mô phỏng ghi trạng thái cùng mục outbox và kiểm rollback không để lại sự kiện, đồng thời kiểm phía nhận xử lý an toàn khi giao lặp.

## Lý thuyết

Domain event ghi nhận một điều đã xảy ra trong miền, thường dùng tên diễn tả hành động đã hoàn tất. Một sự kiện như `OrderConfirmed` có thể được chuyển thành thông điệp tích hợp sau khi trạng thái đã được commit.

Transactional outbox ghi thay đổi nghiệp vụ và một bản ghi chờ phát trong cùng giao dịch. Worker gửi sau commit. Nếu tiến trình dừng sau khi gửi nhưng trước khi đánh dấu đã gửi, worker có thể giao lại, nên phía nhận cần nhận diện mã sự kiện ổn định.

Ví dụ gộp trạng thái và outbox vào snapshot bộ nhớ để quan sát lỗi trước khi công bố. Với hệ thật, test rollback transaction và cơ chế giao lại bằng adapter bền vững. Khi xử lý thông điệp, lưu dấu đã nhận cùng hiệu ứng của consumer nếu cần tính nguyên tử.

### Cơ chế và hợp đồng

Command yêu cầu một hành động có thể bị từ chối, còn event xác nhận điều đã xảy ra. `ConfirmOrder` là yêu cầu và `OrderConfirmed` là sự kiện. Khi đưa sự kiện ra ngoài, thêm mã sự kiện và thông tin schema mà consumer cần để xử lý khi giao lại hoặc triển khai không cùng lúc.

### Đối chiếu thiết kế

Ba mốc quan trọng là trước commit, sau commit trước publish, và sau publish trước xác nhận đã gửi. Outbox tránh mất ý định phát ở mốc giữa bằng cách lưu cùng giao dịch. Mốc cuối vẫn có thể giao lặp. Consumer cần lưu dấu xử lý cùng hiệu ứng nếu yêu cầu nhất quán, hoặc áp dụng khóa lũy đẳng ở hệ thống nhận.

| Tiến trình dừng ở đâu? | Điều cần quan sát khi chạy lại |
| --- | --- |
| Trước commit | Đơn và bản ghi chờ phát đều chưa được công bố. |
| Sau commit, trước gửi | Worker còn bản ghi chờ phát để tiếp tục. |
| Sau gửi, trước đánh dấu | Có thể gửi lại. Consumer phải xử lý cùng mã mà không tạo tác dụng lần hai. |

### Tự kiểm lý thuyết

**Câu hỏi.** Worker đã gửi rồi dừng trước khi đánh dấu đã gửi. Lần khởi động lại có thể phát cùng event không?

**Đáp án.** Có. Đây là lý do dùng event ID ổn định và thiết kế phía nhận chịu được giao lặp.

Đọc thêm. [Transactional Outbox trên Microsoft Learn](https://learn.microsoft.com/en-us/azure/architecture/databases/guide/transactional-out-box-cosmos)

## Tình huống thực tế

Sau khi xác nhận đơn, dịch vụ gửi thông báo. Ghi đơn có thể thành công trong lúc broker tạm ngừng, nên yêu cầu gửi cần được lưu để thử lại.

## Sơ đồ minh họa

Đây là sơ đồ triển khai Transactional Outbox. Ví dụ Java mô phỏng bước ghi nguyên tử bằng một `Snapshot` và kiểm consumer với hai lần nhận cùng event. Worker, broker và kho lưu trong sơ đồ là các thành phần của phương án triển khai.

```mermaid
sequenceDiagram
    participant U as Lệnh xác nhận
    participant D as Kho đơn và outbox
    participant W as Worker
    participant B as Broker
    participant C as Consumer
    U->>D: Ghi đơn và outbox cùng giao dịch
    alt Ghi lỗi
        D-->>U: Rollback cả hai
    else Commit thành công
        D-->>U: Đơn và bản ghi chờ phát đã lưu
        W->>D: Đọc bản ghi chưa gửi
        D-->>W: Event với mã ổn định
        W->>B: Phát sự kiện
        B-->>W: Xác nhận đã nhận
        W->>D: Đánh dấu đã gửi
        B->>C: Giao sự kiện, có thể lặp
        C->>C: Kiểm mã sự kiện và xử lý một lần
    end
```

## Thực hành

Mô phỏng rollback và kiểm tra không có bản ghi để gửi. Mô phỏng gửi lặp để kiểm tra phía nhận. [Bài tham khảo 84](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/84-domain-event)

## Lời giải Java từng bước

1. Tạo `OrderConfirmed` với mã sự kiện ổn định.
2. Chuẩn bị đơn và outbox trong một snapshot, rồi công bố cả hai cùng lúc nếu commit thành công.
3. Mô phỏng rollback và giao trùng, kiểm tra phía nhận chỉ ghi nhận một lần.

[Mã Java](vi-du-java/Lesson084.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/01-mo-hinh-mien-va-luu-tru/vi-du-java/Lesson084.java` từ thư mục gốc.

## Lỗi thường gặp

Gửi thông báo trước commit có thể báo một đơn chưa tồn tại. Với kho thật, ghi outbox trong cùng giao dịch và dùng mã sự kiện ổn định để phía nhận deduplicate.

---

[Bài trước · 83. Ranh giới aggregate](83-ranh-gioi-aggregate.md) · [Bài tiếp · 85. Repository và Unit of Work](85-repository-va-unit-of-work.md)
