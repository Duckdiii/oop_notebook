# 65. Factory Method

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Trong mẫu GoF, lớp cha giao việc chọn kiểu sản phẩm cho hook mà subtype có thể cài đặt. Static factory có tên là một kỹ thuật khởi tạo riêng.

## Mục tiêu học

Đặt bước dùng reader trong lớp cơ sở và dùng factory method override để thay reader theo loại importer.

## Tình huống thực tế

Hệ thống nhập danh mục cần giữ cùng bước xử lý phần dữ liệu đầu tiên cho tệp văn bản và CSV đơn giản.

## Thực hành

Viết một quy trình dùng cùng hợp đồng Document. Lớp con chọn trình đọc JSON hoặc CSV. [Bài tham khảo 65](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/65-factory-method)

## Lời giải Java từng bước

1. Để `Importer` giữ luồng gọi `createReader()` rồi đọc dữ liệu.
2. Mỗi subclass override factory method để chọn loại reader.
3. Chạy cùng thao tác import trên dạng CSV đơn giản và dòng văn bản.

[Mã Java](vi-du-java/Lesson065.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/02-mau-thiet-ke-mo-rong/vi-du-java/Lesson065.java` từ thư mục gốc.

## Lỗi thường gặp

Gọi trực tiếp new CsvReader trong quy trình chung khiến lớp con không chọn được sản phẩm. Giao việc tạo cho factory method và giữ quy trình chung.

---

[Bài trước · 64. Null Object](64-null-object.md) · [Bài tiếp · 66. Dependency Inversion](../03-phu-thuoc-va-kiem-thu/66-dependency-inversion.md)
