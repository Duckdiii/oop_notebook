# 91. Idempotency

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Khách vừa đặt hàng nhưng mạng mất phản hồi. Ứng dụng gửi lại yêu cầu để lấy kết quả.

## Ví dụ từng bước

1. **Bắt đầu.** Lần đầu gửi khóa K và số lượng 2 cho cùng một khách.
2. **Xử lý.** Lần gửi lại dùng K và số lượng 2. Hệ thống tìm được kết quả đầu tiên thay vì tạo mới.
3. **Kết quả.** Cả hai lần nhận cùng biên nhận. Đổi số lượng thành 3 với cùng khóa gây xung đột.

**Hiểu theo cách này.** Idempotency bảo đảm gửi lại cùng ý định không tạo thêm tác dụng nghiệp vụ. Khóa giúp nhận ra lần gửi lại.

## Sơ đồ minh họa

Hình giả định khóa và số lượng đã hợp lệ. Cùng khóa trong phạm vi khách hàng chỉ tạo kết quả lần đầu. Khi gửi lại, `Checkout` trả biên nhận cũ nếu số lượng khớp hoặc báo xung đột nếu đã đổi.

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
    A["Khách gửi khóa K và số lượng"]
    A --> Q{"Đã có biên nhận cho khách và K?"}
    Q -->|Chưa| N["Tạo và lưu biên nhận"]
    Q -->|Có| P["Lượng giống: trả bản cũ<br/>Lượng khác: báo xung đột"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    N ~~~ MobileSpace
    P ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Chứng minh lặp cùng khóa và payload trả kết quả đầu, khác payload báo xung đột, và khóa của khách khác được xử lý riêng.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Idempotency trong API đặt đơn nghĩa là gửi lại một yêu cầu hợp lệ với cùng khóa sẽ nhận lại kết quả của lần đầu. Điều này hữu ích khi máy khách không biết lần đầu đã trả về hay chưa vì kết nối bị ngắt.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, tra bản ghi bằng cặp khách hàng và khóa. Chưa có bản ghi thì tạo đơn. Có bản ghi với cùng dữ liệu thì trả kết quả đã lưu. Nếu số lượng thay đổi với cùng khóa thì báo xung đột. Khách khác có phạm vi khóa riêng.

### Khi áp dụng

So sánh phần dữ liệu mang nghĩa nghiệp vụ sau khi chuẩn hóa. Hai yêu cầu cùng khách, cùng khóa và cùng số lượng được xem là cùng thao tác trong ví dụ. Nếu muốn đặt đơn mới, khách cần dùng khóa mới.

Hệ thống thật cần lưu bản ghi đủ bền và xử lý hai lần đầu đến đồng thời. Có thể dùng ràng buộc duy nhất và lưu kết quả cùng giao dịch tạo đơn để chỉ có một lần thực hiện thành công.

### Tự kiểm lý thuyết

**Câu hỏi.** Cùng khách và cùng khóa nhưng lần hai đổi số lượng thì sao?

**Đáp án.** Đó là yêu cầu khác dùng lại khóa đã cấp. Trả xung đột và giữ đơn ban đầu.

Đọc thêm. [Ví dụ API idempotency của Stripe](https://docs.stripe.com/api/idempotent_requests)

## Tình huống thực tế

Ứng dụng đặt hàng gửi lại sau khi chờ phản hồi quá lâu. Cửa hàng cần trả lại mã đơn cũ nếu lần đầu thực ra đã được xử lý.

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
