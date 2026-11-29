# 30. Bảo vệ dữ liệu nhạy cảm

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Đóng gói cả cách hiển thị. toString và DTO phục vụ log cần chủ động bỏ giá trị nhạy cảm.

**Thực hành.** Tạo credential có dữ liệu giả và kiểm tra chuỗi debug chỉ chứa mã định danh. [Bài tham khảo 30](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/30-secret-field)

**Lời giải Java từng bước.**

1. Giữ giá trị nhạy cảm trong trường riêng của `Credential`.
2. Tự viết `toString()` chỉ nêu mã và tạo đối tượng log chỉ mang mã.
3. Dùng dữ liệu giả rồi kiểm tra cả hai chuỗi đều bỏ giá trị nhạy cảm.

[Mã Java](vi-du-java/Lesson030.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson030.java` từ thư mục gốc.

[Bài trước · 29. Thuộc tính tính toán](29-thuoc-tinh-tinh-toan.md) · [Bài tiếp · 31. Bất biến nhiều trường](31-bat-bien-nhieu-truong.md)
