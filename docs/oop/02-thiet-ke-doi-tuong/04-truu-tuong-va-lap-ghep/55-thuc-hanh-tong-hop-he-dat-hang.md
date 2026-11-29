# 55. Thực hành tổng hợp hệ đặt hàng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Kết hợp bất biến, đa hình, cổng lưu trữ và Clock trong một luồng có thể chạy bằng bộ nhớ.

## Mục tiêu học

Ghép đơn nháp, policy giá, repository và Clock thành luồng xác nhận rồi kiểm tra đơn rỗng và sửa sau xác nhận.

## Tình huống thực tế

Một cửa hàng áp dụng giảm giá khi chốt đơn, sau đó giữ bản đã xác nhận để đối soát số tiền và thời điểm.

## Thực hành

Chạy rồi mở rộng [dự án Java](../../05-du-an-dat-hang/README.md). Thêm một chính sách giảm giá và kiểm tra cả đơn rỗng lẫn thao tác sau xác nhận. [Bài tham khảo 55](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/55-capstone-order-system)

## Lời giải Java từng bước

1. Tạo đơn nháp và thêm từng dòng qua hành động có kiểm tra số tiền.
2. Tiêm policy tính giá, repository và đồng hồ vào dịch vụ, rồi xác nhận và lưu snapshot.
3. Kiểm tra giảm giá, ngày đặt, đơn rỗng và việc khóa chỉnh sửa sau xác nhận.

[Mã Java](vi-du-java/Lesson055.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson055.java` từ thư mục gốc.

## Lỗi thường gặp

Lưu đơn trước khi kiểm đơn rỗng hoặc kiểm mức giảm có thể để lại trạng thái dở dang. Chỉ ghi snapshot sau khi quy tắc đã qua kiểm tra và dùng Clock cố định trong test.

---

[Bài trước · 54. Lỗi miền mang ngữ cảnh](54-loi-mien-mang-ngu-canh.md) · [Bài tiếp · 56. Single Responsibility](../../03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/56-single-responsibility.md)
