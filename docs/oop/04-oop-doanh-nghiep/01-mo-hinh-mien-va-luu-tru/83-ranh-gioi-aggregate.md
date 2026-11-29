# 83. Ranh giới aggregate

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Chọn cụm vừa đủ để bảo vệ các quy tắc cần cập nhật nhất quán. Tham chiếu bằng mã có thể tránh kéo theo aggregate khác.

## Mục tiêu học

Đặt bất biến hạn mức ở aggregate Order và kiểm hai yêu cầu cạnh tranh chỉ có một yêu cầu thành công.

## Tình huống thực tế

Phòng mua hàng cho hai nhân viên thêm dòng giá 60 vào cùng đơn có hạn mức 100. Các đơn riêng vẫn có thể nhận dòng độc lập.

## Thực hành

Đặt hạn mức tổng cho đơn. So sánh thêm vào hai đơn riêng và thêm đồng thời vào cùng một đơn. [Bài tham khảo 83](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/83-aggregate-boundary)

## Lời giải Java từng bước

1. Đặt bất biến hạn mức trên từng aggregate `Order`.
2. Dồn việc kiểm và tăng tổng trong cùng vùng khóa của mỗi đơn.
3. Gửi hai yêu cầu cùng lúc cho một đơn rồi thử cùng số tiền trên hai đơn độc lập.

[Mã Java](vi-du-java/Lesson083.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/01-mo-hinh-mien-va-luu-tru/vi-du-java/Lesson083.java` từ thư mục gốc.

## Lỗi thường gặp

Tách bước kiểm tổng và bước ghi thành hai thao tác không bảo vệ cho phép cả hai cùng vượt hạn mức. Dùng khóa trong ví dụ hoặc giao dịch và điều kiện phiên bản ở kho dùng chung.

---

[Bài trước · 82. Entity và value object theo ngữ cảnh](82-entity-va-value-object-theo-ngu-canh.md) · [Bài tiếp · 84. Domain event và outbox](84-domain-event-va-outbox.md)
