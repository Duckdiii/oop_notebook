# 100. Thiết kế hệ đặt hàng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Ghép các quyết định dựa trên yêu cầu vận hành. Outbox, khóa phiên bản và idempotency giải quyết ba tình huống lỗi khác nhau.

## Mục tiêu học

Ghép idempotency, phiên bản và outbox, rồi kiểm ba đường lỗi gồm yêu cầu lệch payload, ghi cũ và lỗi chuẩn bị outbox.

## Lý thuyết

Hệ thống đặt hàng có nhiều ranh giới cần thiết kế riêng. Idempotency bảo vệ việc gửi lại ý định, optimistic concurrency bảo vệ thay đổi từ snapshot cũ, còn outbox giữ trạng thái đã ghi nhất quán với việc dự kiến phát sự kiện.

Trong ví dụ, cùng khóa cùng payload trả snapshot ban đầu. Xác nhận kiểm trạng thái và phiên bản trước khi tạo trạng thái mới. Nếu mô phỏng lỗi trước khi ghi outbox, cả đơn và danh sách sự kiện vẫn ở bản trước.

Với production, đặt lịch sử khóa, thay đổi đơn và outbox vào các transaction phù hợp với từng lệnh. Kiểm riêng gửi lặp, ghi cạnh tranh, rollback và khởi động lại. CQRS, event sourcing hoặc saga nên được chọn khi yêu cầu đọc, truy vết hoặc phối hợp nhiều ranh giới cho thấy cần thiết.

### Cơ chế và hợp đồng

Dự án tổng hợp nên có ma trận sự cố. Request lặp bảo vệ bằng khóa và phản hồi gốc. Hai caller ghi dựa vào version cũ xử lý bằng ghi có điều kiện. Đơn thành công nhưng chưa phát event xử lý bằng outbox cùng commit. Ba điều kiện cần bằng chứng riêng, không suy một cái thay cái khác.

### Đối chiếu thiết kế

Bắt đầu lõi Java thuần với snapshot, quy tắc chuyển trạng thái và policy. Thêm adapter lưu theo hợp đồng, rồi kiểm dữ liệu qua restart và rollback thật. Đo nhu cầu đọc trước CQRS, nhu cầu dựng lịch sử trước event sourcing và chỉ dùng saga khi quy trình cắt qua các transaction độc lập.

| Ca kiểm thử | Dấu hiệu đạt |
| --- | --- |
| Cùng khóa, cùng nội dung | Cùng kết quả ban đầu, chỉ có một đơn. |
| Cùng khóa, khác nội dung | Báo xung đột và giữ đơn cũ. |
| Xác nhận với phiên bản đã cũ | Từ chối ghi và không thêm sự kiện. |
| Lỗi khi chuẩn bị outbox | Trạng thái và danh sách sự kiện giữ nguyên. |

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu đã có outbox thì hai request cùng khóa có được chống tạo hai đơn tự động không?

**Đáp án.** Không. Outbox giữ việc khai báo sự kiện cùng thay đổi đã commit. Cần khóa lũy đẳng ở ranh giới lệnh để chứng minh chỉ tạo một đơn.

## Tình huống thực tế

Lúc cao điểm, kết nối chập chờn làm khách gửi lại yêu cầu và hai tiến trình cùng xác nhận. Đơn cần được tạo một lần và sự kiện phải khớp với trạng thái đã lưu.

## Sơ đồ minh họa

Luồng tổng hợp cho thấy ba điểm kiểm khác nhau. `place()` xử lý lặp yêu cầu. `confirm()` kiểm phiên bản và trạng thái. Bản cập nhật chỉ được ghi khi cả đơn mới và mục outbox đã sẵn sàng trong ví dụ bộ nhớ.

```mermaid
flowchart TD
    P["place theo khóa yêu cầu"] --> K{"Đã có khóa?"}
    K -->|Có, nội dung giống| R["Trả đơn ban đầu"]
    K -->|Có, nội dung khác| E["Báo xung đột khóa"]
    K -->|Chưa có| D["Lưu đơn DRAFT"]
    D --> C["confirm với phiên bản dự kiến"]
    C --> V{"Phiên bản khớp và đơn đang DRAFT?"}
    V -->|Không| X["Từ chối ghi, giữ trạng thái cũ"]
    V -->|Có| T["Chuẩn bị CONFIRMED và OrderConfirmed"]
    T -->|Outbox lỗi| X
    T -->|Thành công| A["Ghi đơn mới và outbox cùng lúc"]
```

## Thực hành

Chạy [bài tổng hợp Java](../../05-du-an-dat-hang/README.md), sau đó thiết kế adapter SQL với transaction và viết tiêu chí cho replay, khởi động lại và xử lý lỗi. [Bài tham khảo 100](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/100-capstone-order-system)

## Lời giải Java từng bước

1. Chạy ví dụ tổng hợp với kho bộ nhớ, khóa yêu cầu và phiên bản đơn.
2. Ghi trạng thái xác nhận cùng bản ghi outbox, giữ cả hai nguyên vẹn nếu ghi thất bại.
3. Thử gửi lặp, ghi cạnh tranh và rollback, rồi đối chiếu tiêu chí SQL để mở rộng.

[Mã Java](vi-du-java/Lesson100.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/04-kien-truc-va-kiem-thu/vi-du-java/Lesson100.java` từ thư mục gốc.

## Lỗi thường gặp

Xem khóa yêu cầu, khóa lạc quan và outbox như cùng một cơ chế sẽ bỏ sót lỗi riêng của mỗi bước. Kiểm từng tình huống. Dùng kho bền vững và giao dịch để kiểm khả năng phục hồi sau khởi động lại.

---

[Bài trước · 99. Kiểm thử miền, adapter và luồng](99-kiem-thu-mien-adapter-va-luong.md)
