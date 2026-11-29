# 36. Template Method

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Lớp cha giữ thứ tự các bước cố định. Lớp con cung cấp phần phụ thuộc định dạng.

## Mục tiêu học

Dùng Template Method để hai importer chung thứ tự đọc, kiểm tra và lưu, rồi thử dòng không hợp lệ.

## Lý thuyết

Template Method để lớp cha giữ trình tự thuật toán, còn lớp con điền bước biến thiên. Ở bài này `importRow` luôn đọc, kiểm tra rồi lưu. Hook `read` xử lý sự khác nhau giữa hai định dạng.

Đánh dấu phương thức điều phối `final` ngăn lớp con đổi thứ tự hoặc bỏ qua xác thực. Chỉ các hook cần linh hoạt mới là điểm mở rộng. Trạng thái lưu có thể nằm riêng trong lớp cha để các bản cài giữ cùng luật.

Nếu importer cần dùng nhiều bộ đọc thay đổi lúc chạy, composition với một reader được tiêm có thể phù hợp hơn một phân cấp lớp. Template Method phù hợp khi quy trình chung ổn định và các biến thể là phần nhỏ của quy trình.

## Tình huống thực tế

Hệ thống nhận danh mục từ dòng văn bản và dạng khóa=giá trị. Cả hai phải bỏ qua bước lưu nếu không lấy được giá trị hợp lệ.

## Thực hành

Viết quy trình đọc, kiểm tra, nhập với hai nguồn. Đầu vào lỗi phải dừng trước bước lưu. [Bài tham khảo 36](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/36-template-method)

## Lời giải Java từng bước

1. Đặt thứ tự đọc, xác thực, lưu trong `importRow()` cuối cùng.
2. Mỗi adapter con cung cấp bước đọc theo định dạng.
3. Cho hai dòng hợp lệ đi qua và kiểm tra dòng lỗi không được lưu.

[Mã Java](vi-du-java/Lesson036.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/02-ke-thua-va-composition/vi-du-java/Lesson036.java` từ thư mục gốc.

## Lỗi thường gặp

Cho lớp con override toàn bộ quy trình có thể bỏ qua bước validate. Để lớp cha giữ phương thức điều phối final và chỉ mở hook đọc định dạng.

---

[Bài trước · 35. Override và overload](35-override-va-overload.md) · [Bài tiếp · 37. Hành vi chung của tài khoản](37-hanh-vi-chung-cua-tai-khoan.md)
