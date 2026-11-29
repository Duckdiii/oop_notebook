# 52. Interface Segregation

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Chia giao diện theo nhu cầu của người gọi. Màn hình chỉ đọc có thể phụ thuộc vào thao tác tìm.

## Mục tiêu học

Cho màn hình chỉ phụ thuộc OrderReader và kiểm tra cả kết quả tìm thấy lẫn không tìm thấy.

## Tình huống thực tế

Màn hình tra cứu đơn cho tổng đài chỉ cần đọc thông tin đơn. Adapter dùng cho màn hình có thể trỏ đến bản sao chỉ đọc.

## Thực hành

Tạo màn hình chỉ nhận OrderReader. Kiểm tra nó có thể dùng một adapter không có khả năng ghi. [Bài tham khảo 52](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/52-interface-segregation)

## Lời giải Java từng bước

1. Tách `OrderReader` và `OrderWriter` theo nhu cầu của caller.
2. Cho màn hình nhận `OrderReader` và định nghĩa cách hiển thị khi thiếu.
3. Lắp lambda chỉ đọc và chạy hai trường hợp tìm thấy và không thấy.

[Mã Java](vi-du-java/Lesson052.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson052.java` từ thư mục gốc.

## Lỗi thường gặp

Bắt adapter đọc cài cả save rồi ném lỗi khi bị gọi tạo hợp đồng dễ dùng nhầm. Tách quyền đọc và ghi theo nhu cầu thực tế của caller.

---

[Bài trước · 51. Dependency injection](51-dependency-injection.md) · [Bài tiếp · 53. Entity và value object](53-entity-va-value-object.md)
