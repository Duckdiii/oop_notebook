# 64. Null Object

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một triển khai trung tính hữu ích khi hành vi trống là hợp lệ. Dữ liệu bắt buộc bị thiếu cần được báo rõ.

**Thực hành.** Dùng logger trống trong test. Vẫn báo lỗi nếu thiếu phương thức giao hàng bắt buộc. [Bài tham khảo 64](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/64-null-object)

**Lời giải Java từng bước.**

1. Cho logger có triển khai trung tính để caller vẫn gọi được một cách thống nhất.
2. Giữ phương thức giao hàng là dữ liệu bắt buộc trong constructor.
3. Thử logger trống và kiểm tra constructor vẫn báo khi thiếu phương thức giao.

[Mã Java](vi-du-java/Lesson064.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/02-mau-thiet-ke-mo-rong/vi-du-java/Lesson064.java` từ thư mục gốc.

[Bài trước · 63. Decorator](63-decorator.md) · [Bài tiếp · 65. Factory Method](65-factory-method.md)
