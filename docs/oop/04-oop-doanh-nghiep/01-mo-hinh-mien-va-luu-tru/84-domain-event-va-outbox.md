# 84. Domain event và outbox

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Đơn đã xác nhận cần phát sự kiện, nhưng tiến trình có thể dừng giữa lúc lưu và lúc gửi.

## Ví dụ từng bước

1. **Bắt đầu.** Lệnh xác nhận chuẩn bị trạng thái mới và một sự kiện OrderConfirmed.
2. **Xử lý.** Ghi hai phần cùng nhau. Nếu ghi lỗi, giữ bản cũ. Nếu ghi được, worker có thể đọc bản ghi chờ gửi sau đó.
3. **Kết quả.** Ví dụ Java kiểm nhánh ghi lỗi và kiểm hai lượt giao cùng mã chỉ tạo một thông báo. Worker trong hình là phương án triển khai.

**Hiểu theo cách này.** Outbox là nơi giữ bản ghi cần gửi sau khi giao dịch lưu đơn đã hoàn tất.

## Sơ đồ minh họa

Đây là sơ đồ triển khai Transactional Outbox. Ví dụ Java mô phỏng bước ghi nguyên tử bằng một `Snapshot` và kiểm consumer với hai lần nhận cùng event. Worker, broker và kho lưu trong sơ đồ là các thành phần của phương án triển khai.

```mermaid
---
config:
  flowchart:
    nodeSpacing: 16
    rankSpacing: 32
    wrappingWidth: 90
    padding: 7
---
flowchart TD
    A["Xác nhận đơn, tạo OrderConfirmed"]
    A --> T{"Ghi chung được?"}
    T -->|Lỗi| X["Rollback cả hai"]
    T -->|Được| Q["Outbox giữ sự kiện chờ gửi"]
    Q --> W["Worker gửi qua broker, đánh dấu sau khi được xác nhận"]
    W -->|Broker chuyển sự kiện| C["Consumer tra mã sự kiện"]
    C --> D["Mã mới: xử lý<br/>Mã đã thấy: bỏ lượt trùng"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    X ~~~ MobileSpace
    D ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Mô phỏng ghi trạng thái cùng mục outbox và kiểm rollback không để lại sự kiện, đồng thời kiểm phía nhận xử lý an toàn khi giao lặp.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Transactional outbox là cách lưu thay đổi nghiệp vụ và một bản ghi sự kiện chờ gửi trong cùng giao dịch. Ví dụ xác nhận đơn đồng thời ghi `OrderConfirmed`. Sau khi giao dịch thành công, một tiến trình riêng mới lấy sự kiện đó để gửi.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Lần theo sơ đồ từ lệnh qua bước lưu đơn và outbox trong cùng giao dịch, rồi từ outbox qua worker đến broker và bên nhận. Java của bài dùng một ảnh chụp trạng thái để minh họa bước lưu chung. Worker và broker thuộc luồng triển khai trên sơ đồ.

### Khi áp dụng

Nếu tiến trình chết trước khi giao dịch hoàn tất, cả đơn lẫn sự kiện chưa được lưu. Nếu chết sau khi lưu mà trước khi gửi, worker có thể đọc sự kiện đang chờ và thử lại. Đây là lý do cần lưu dấu vết gửi cùng thay đổi nghiệp vụ.

Nếu gửi xong mà chết trước khi đánh dấu đã gửi, worker có thể gửi lại. Dùng ID sự kiện ổn định để bên nhận xử lý lặp an toàn. Trong triển khai thật, đơn và outbox phải dùng cùng giao dịch của kho.

| Tiến trình dừng ở đâu? | Điều cần quan sát khi chạy lại |
| --- | --- |
| Trước commit | Đơn và bản ghi chờ phát đều chưa được công bố. |
| Sau commit, trước gửi | Worker còn bản ghi chờ phát để tiếp tục. |
| Sau gửi, trước đánh dấu | Có thể gửi lại. Consumer phải xử lý cùng mã mà không tạo tác dụng lần hai. |

### Tự kiểm lý thuyết

**Câu hỏi.** Đơn đã xác nhận nhưng tiến trình dừng trước lúc gửi thì chuyện gì xảy ra?

**Đáp án.** Sự kiện vẫn nằm trong outbox đã lưu. Worker có thể đọc và gửi trong lần xử lý tiếp theo.

Đọc thêm. [Transactional Outbox trên Microsoft Learn](https://learn.microsoft.com/en-us/azure/architecture/databases/guide/transactional-out-box-cosmos)

## Tình huống thực tế

Sau khi xác nhận đơn, dịch vụ gửi thông báo. Ghi đơn có thể thành công trong lúc broker tạm ngừng, nên yêu cầu gửi cần được lưu để thử lại.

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
