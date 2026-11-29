# 76. Fail fast và đầu vào tương thích

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Từ chối sớm khi thiếu dữ liệu bắt buộc. Với hợp đồng phiên bản có mở rộng, client có thể bỏ qua trường tùy chọn chưa biết.

**Thực hành.** Đọc DTO có trường mới thành công. Vẫn từ chối bản ghi thiếu mã hoặc sai kiểu. [Bài tham khảo 76](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/76-fail-fast)

**Lời giải Java từng bước.**

1. Đọc đúng trường bắt buộc và kiểm cả kiểu lẫn giá trị.
2. Bỏ qua trường mới khi màn hình chưa sử dụng nó.
3. Thử DTO có trường mở rộng, thiếu ID và ID sai kiểu.

[Mã Java](vi-du-java/Lesson076.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/vi-du-java/Lesson076.java` từ thư mục gốc.

[Bài trước · 75. Khóa băm và giá trị thay đổi](../04-vong-doi-va-ranh-gioi/75-khoa-bam-va-gia-tri-thay-doi.md) · [Bài tiếp · 77. Result và exception](77-result-va-exception.md)
