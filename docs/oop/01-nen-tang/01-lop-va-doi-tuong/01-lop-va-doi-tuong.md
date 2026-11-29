# 01. Lớp và đối tượng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Lớp định nghĩa dữ liệu và hành vi. Hai đối tượng hình chữ nhật giữ kích thước riêng và dùng chung cách tính diện tích.

## Mục tiêu học

Tạo hai instance từ cùng một lớp, gọi area() và giải thích vì sao mỗi instance cho kết quả riêng.

## Tình huống thực tế

Công cụ báo giá cắt kính tạo một hình chữ nhật cho từng tấm để tính diện tích theo số đo của tấm đó.

## Thực hành

Tạo hình 2 × 3 và 3 × 4. Kiểm tra diện tích 6 và 12. Thử tạo một hình có cạnh bằng 0. [Bài tham khảo 01](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/01-rectangle)

## Lời giải Java từng bước

1. Đặt hai cạnh trong mỗi `Rectangle` và kiểm tra chúng ngay khi tạo.
2. Tính diện tích bằng tích hai cạnh trong `area()`.
3. Tạo hai hình riêng và thử cạnh 0 để kiểm tra bất biến.

[Mã Java](vi-du-java/Lesson001.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson001.java` từ thư mục gốc.

## Lỗi thường gặp

Khai báo chiều rộng là static khiến các tấm dùng chung số đo. Đặt kích thước trong từng instance và kiểm tra hai tấm có cạnh khác nhau.

---

[Bài tiếp · 02. Constructor và bất biến](02-constructor-va-bat-bien.md)
