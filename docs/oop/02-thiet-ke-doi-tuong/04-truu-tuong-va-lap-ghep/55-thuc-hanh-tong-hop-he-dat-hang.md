# 55. Thực hành tổng hợp hệ đặt hàng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Kết hợp bất biến, đa hình, cổng lưu trữ và Clock trong một luồng có thể chạy bằng bộ nhớ.

## Mục tiêu học

Ghép đơn nháp, policy giá, repository và Clock thành luồng xác nhận rồi kiểm tra đơn rỗng và sửa sau xác nhận.

## Lý thuyết

Một ứng dụng đặt hàng nhỏ có thể ghép giá trị bất biến, hành động miền, một policy và cổng lưu. Đơn nháp giữ dữ liệu đủ để kiểm số tiền. Khi xác nhận, đơn tính tổng và kiểm giá sau giảm trước khi tạo snapshot đã chốt.

Ứng dụng phối hợp việc tạo nháp, thêm dòng, xác nhận và lưu. `Clock` cung cấp thời điểm và policy cho phép đổi cách tính mà không đưa I/O vào phép định giá. Kho bộ nhớ quan sát snapshot đã được xác nhận.

Thử đơn rỗng, dòng không hợp lệ và thêm sau xác nhận để kiểm các bất biến độc lập. Commit ra database, idempotency và xử lý cạnh tranh là các bước mở rộng. Dự án tổng hợp đặt các yêu cầu đó ở một ranh giới khác với logic tại lớp.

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
