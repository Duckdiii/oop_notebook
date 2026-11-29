# 70. Test seam

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Chỗ nối kiểm thử cho phép thay thế I/O với thay đổi nhỏ. Characterization test lưu lại hành vi đang có trước khi refactor.

**Thực hành.** Bọc lời gọi xuất báo cáo bằng một interface và kiểm tra định dạng đầu ra trước, sau khi tách. [Bài tham khảo 70](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/70-test-seam)

**Lời giải Java từng bước.**

1. Chốt chuỗi đầu ra bằng test hành vi của bản cũ.
2. Tạo seam `Output` để viết vào đích thay thế rồi tách phần xuất.
3. Thu đầu ra sau khi tách và dùng lại cùng kỳ vọng.

[Mã Java](vi-du-java/Lesson070.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson070.java` từ thư mục gốc.

[Bài trước · 69. Temporal coupling](69-temporal-coupling.md) · [Bài tiếp · 71. Aggregate Root](../04-vong-doi-va-ranh-gioi/71-aggregate-root.md)
