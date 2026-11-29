# 05. Phương thức và dữ liệu của instance

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một phương thức có thể trả về lời chào cấu thành từ tên. Phần gọi quyết định hiển thị ở đâu.

## Mục tiêu học

Viết phương thức tạo chuỗi từ tên của instance và kiểm tra kết quả qua giá trị trả về.

## Tình huống thực tế

Trang web và email đều cần lời chào cho cùng khách hàng, nhưng một bên hiển thị HTML và bên kia tạo nội dung thư.

## Thực hành

Tạo hai người và kiểm tra hai lời chào mà không cần đọc console. [Bài tham khảo 05](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/05-person-greeting)

## Lời giải Java từng bước

1. Lưu tên trên từng instance `Person`.
2. Trả lời chào dưới dạng chuỗi để người gọi tùy chọn cách hiển thị.
3. So hai chuỗi trả về từ hai instance.

[Mã Java](vi-du-java/Lesson005.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson005.java` từ thư mục gốc.

## Lỗi thường gặp

In thẳng trong greeting() buộc người gọi phụ thuộc console. Trả chuỗi để gọi từ giao diện, email hoặc test.

---

[Bài trước · 04. Đóng gói trạng thái](04-dong-goi-trang-thai.md) · [Bài tiếp · 06. Hành động bảo vệ số dư](../02-bat-bien-va-gia-tri/06-hanh-dong-bao-ve-so-du.md)
