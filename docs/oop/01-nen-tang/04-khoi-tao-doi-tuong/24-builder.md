# 24. Builder

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Builder làm rõ các tùy chọn khi gọi. Bản kết quả chỉ được tạo sau khi đủ đầu vào bắt buộc.

## Mục tiêu học

Dùng Builder để đặt tùy chọn có tên, xác thực trường bắt buộc lúc build và giữ cấu hình cũ khi sửa builder.

## Tình huống thực tế

Màn hình lắp máy có nhiều thành phần tùy chọn. Người dùng có thể lưu hai phương án khác ổ đĩa từ cùng lựa chọn ban đầu.

## Thực hành

Xây cấu hình có CPU và RAM bắt buộc. Thiếu CPU bị từ chối, sửa builder sau đó không đổi cấu hình đã tạo. [Bài tham khảo 24](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/24-computer-builder)

## Lời giải Java từng bước

1. Đưa các tùy chọn vào `Builder` qua phương thức có tên rõ nghĩa.
2. Dồn kiểm tra CPU và RAM vào constructor của `Computer` và gọi khi `build()`.
3. Đổi builder sau khi build và kiểm tra cấu hình cũ giữ nguyên.

[Mã Java](vi-du-java/Lesson024.java) · Chạy `java --source 17 docs/oop/01-nen-tang/04-khoi-tao-doi-tuong/vi-du-java/Lesson024.java` từ thư mục gốc.

## Lỗi thường gặp

Chỉ kiểm tra trong từng setter khiến việc bỏ qua CPU vẫn có thể tạo máy. Xác thực tại điểm tạo đối tượng cuối và trả giá trị độc lập.

---

[Bài trước · 23. Hàm static](23-ham-static.md) · [Bài tiếp · 25. Registry](25-registry.md)
