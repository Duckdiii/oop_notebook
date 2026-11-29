# 23. Hàm static

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Biến đổi thuần có thể là phương thức static. Đối tượng có ích nếu các lời gọi cần cấu hình dùng chung.

## Mục tiêu học

Viết hàm static thuần chuẩn hóa khoảng trắng và kiểm tra tính ổn định khi áp dụng hai lần.

## Tình huống thực tế

Công cụ làm sạch tên sản phẩm cần đồng nhất dấu cách, tab và xuống dòng trước khi tìm kiếm hoặc so bản ghi.

## Thực hành

Chuẩn hóa khoảng trắng. Kiểm tra chuỗi rỗng và việc áp dụng hai lần. [Bài tham khảo 23](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/23-text-utils)

## Lời giải Java từng bước

1. Định nghĩa thao tác thuần chuẩn hóa khoảng trắng bằng hàm `static`.
2. Thay mỗi dãy khoảng trắng thành một dấu cách rồi bỏ khoảng trắng hai đầu.
3. Kiểm tra chuỗi rỗng và tính ổn định khi chạy hai lần.

[Mã Java](vi-du-java/Lesson023.java) · Chạy `java --source 17 docs/oop/01-nen-tang/04-khoi-tao-doi-tuong/vi-du-java/Lesson023.java` từ thư mục gốc.

## Lỗi thường gặp

Giữ một bộ đệm static mutable khiến kết quả phụ thuộc lượt gọi. Trả giá trị từ đầu vào và kiểm tra chuỗi rỗng cùng chuỗi nhiều dòng.

---

[Bài trước · 22. Comparator và tiêu chí hòa](22-comparator-va-tieu-chi-hoa.md) · [Bài tiếp · 24. Builder](24-builder.md)
