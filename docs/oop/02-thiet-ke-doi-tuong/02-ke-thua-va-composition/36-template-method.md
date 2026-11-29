# 36. Template Method

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Lớp cha giữ thứ tự các bước cố định. Lớp con cung cấp phần phụ thuộc định dạng.

**Thực hành.** Viết quy trình đọc, kiểm tra, nhập với hai nguồn. Đầu vào lỗi phải dừng trước bước lưu. [Bài tham khảo 36](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/36-template-method)

**Lời giải Java từng bước.**

1. Đặt thứ tự đọc, xác thực, lưu trong `importRow()` cuối cùng.
2. Mỗi adapter con cung cấp bước đọc theo định dạng.
3. Cho hai dòng hợp lệ đi qua và kiểm tra dòng lỗi không được lưu.

[Mã Java](vi-du-java/Lesson036.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/02-ke-thua-va-composition/vi-du-java/Lesson036.java` từ thư mục gốc.

[Bài trước · 35. Override và overload](35-override-va-overload.md) · [Bài tiếp · 37. Hành vi chung của tài khoản](37-hanh-vi-chung-cua-tai-khoan.md)
