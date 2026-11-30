# 91. Idempotency

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một khóa đại diện cho một ý định trong phạm vi đã xác định. Khóa trùng cùng payload trả kết quả cũ, khác payload báo xung đột.

## Mục tiêu học

Chứng minh lặp cùng khóa và payload trả kết quả đầu, khác payload báo xung đột, và khóa của khách khác được xử lý riêng.

## Lý thuyết

Lũy đẳng của một lệnh nghĩa là gửi lại cùng ý định không tạo thêm tác dụng nghiệp vụ. Khóa có phạm vi theo danh tính hoặc loại thao tác giúp phân biệt các ý định. Cùng khóa nhưng khác payload nên được nhận diện là xung đột theo hợp đồng của bài.

Ví dụ map lưu phản hồi ban đầu dưới khóa khách hàng và khóa yêu cầu, đồng thời giữ số lượng để so khi gửi lại. Kết quả được tìm lại thay vì cấp mã đơn mới. Hai khách dùng cùng chuỗi khóa vẫn có hai phạm vi riêng.

Kho bền vững cần ràng buộc duy nhất, dấu vết payload và phản hồi để xử lý retry sau khi tiến trình dừng. Chọn thời hạn giữ khóa theo khoảng retry được hỗ trợ. Cần tính cả tình huống hai yêu cầu cùng đến trước khi bản ghi đầu tiên hoàn tất.

### Cơ chế và hợp đồng

Lỗi `check rồi mới thực hiện` xuất hiện khi hai request cùng đọc chưa có khóa, rồi cả hai tạo hiệu ứng. Một synchronized trong JVM hoặc một unique constraint bền vững chỉ giúp nếu việc giành quyền và ghi hiệu ứng cùng giữ hợp đồng đã chọn. Với kho thật, có thể dùng bản ghi đang xử lý hoặc cùng giao dịch với tạo đơn.

### Đối chiếu thiết kế

Khóa có phạm vi tenant, thao tác và thời hạn. Payload cần chuẩn hóa theo hợp đồng trước khi tạo dấu vết nếu thứ tự trường hoặc khoảng trắng không mang nghĩa. Xác định xử lý lại khi đang chạy, khi đã thành công và khi tác dụng bên ngoài chưa chắc hoàn thành. Phản hồi có thể được lưu để trả lần sau.

### Tự kiểm lý thuyết

**Câu hỏi.** Hai yêu cầu cùng khóa nhưng chạy trên hai tiến trình có được bảo vệ chỉ bởi synchronized trên từng service không?

**Đáp án.** Không. Chúng không chia sẻ ổ khóa. Dùng cơ chế phối hợp bền vững ở kho chung hoặc giao thức phù hợp.

Đọc thêm. [Ví dụ API idempotency của Stripe](https://docs.stripe.com/api/idempotent_requests)

## Tình huống thực tế

Ứng dụng đặt hàng gửi lại sau khi chờ phản hồi quá lâu. Cửa hàng cần trả lại mã đơn cũ nếu lần đầu thực ra đã được xử lý.

## Sơ đồ minh họa

Hình giả định khóa và số lượng đã hợp lệ. Cùng khóa trong phạm vi khách hàng chỉ tạo kết quả lần đầu. Khi gửi lại, `Checkout` trả biên nhận cũ nếu số lượng khớp hoặc báo xung đột nếu đã đổi.

```mermaid
flowchart TD
    I["Khách gửi khóa và số lượng"] --> Q{"Có biên nhận cho khách và khóa này?"}
    Q -->|Không| C["Tạo và lưu biên nhận"]
    Q -->|Có| P{"Số lượng trùng yêu cầu cũ?"}
    P -->|Có| R["Trả biên nhận đã lưu"]
    P -->|Không| E["Báo xung đột khóa"]
```

## Thực hành

Gửi cùng lệnh hai lần và chỉ tạo một đơn. Sau đó đổi số lượng với cùng khóa và kiểm tra bị từ chối. [Bài tham khảo 91](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/91-idempotency)

## Lời giải Java từng bước

1. Dùng phạm vi khách hàng cùng khóa để tra lần đặt trước.
2. Nếu payload giống, trả kết quả ban đầu; nếu khác, báo xung đột.
3. Kiểm tra hai lần gửi chỉ tạo một đơn và khóa của khách khác vẫn độc lập.

[Mã Java](vi-du-java/Lesson091.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson091.java` từ thư mục gốc.

## Lỗi thường gặp

Chỉ tìm theo khóa toàn cục có thể gộp hai khách, còn chỉ tìm theo khóa và bỏ qua payload có thể trả nhầm kết quả. Lưu phạm vi, dấu vết payload và phản hồi ban đầu.

---

[Bài trước · 90. Money và currency](../02-quy-tac-nghiep-vu/90-money-va-currency.md) · [Bài tiếp · 92. Optimistic concurrency](92-optimistic-concurrency.md)
