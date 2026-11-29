# 03. Giá trị tính từ dữ liệu gốc

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Tính diện tích theo bán kính giúp tránh lưu một trường có thể lệch khi bán kính thay đổi.

## Mục tiêu học

Tính diện tích từ bán kính và so kết quả số thực trong một ngưỡng sai số.

## Tình huống thực tế

Công cụ ước tính vật liệu lấy bán kính ống làm đầu vào để tính tiết diện khi người dùng đổi kích cỡ.

## Thực hành

Dùng Math.PI để tính diện tích. So với kết quả chuẩn bằng sai số và từ chối bán kính vô hạn hoặc không dương. [Bài tham khảo 03](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/03-circle)

## Lời giải Java từng bước

1. Lưu bán kính hữu hạn và dương trong `Circle`.
2. Tính diện tích trực tiếp từ bán kính bằng `Math.PI`.
3. Dùng sai số khi so kết quả và thử giá trị không hợp lệ.

[Mã Java](vi-du-java/Lesson003.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson003.java` từ thư mục gốc.

## Lỗi thường gặp

Lưu thêm diện tích dễ tạo hai giá trị lệch nhau. Tính khi đọc, chặn bán kính không hữu hạn và dùng sai số khi so số thực.

---

[Bài trước · 02. Constructor và bất biến](02-constructor-va-bat-bien.md) · [Bài tiếp · 04. Đóng gói trạng thái](04-dong-goi-trang-thai.md)
