# 74. Vòng đời tài nguyên

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Đóng tài nguyên cả khi thao tác chính ném lỗi. try-with-resources gắn trách nhiệm đóng với phạm vi sử dụng.

## Mục tiêu học

Dùng try-with-resources và chứng minh close được gọi đúng một lần khi xử lý ném lỗi.

## Tình huống thực tế

Job nhập tệp gặp bản ghi lỗi ở giữa. Tệp cần được đóng để lần chạy sau và tiến trình khác vẫn mở được nó.

## Thực hành

Dùng AutoCloseable giả ném lỗi trong quá trình xử lý. Kiểm tra close được gọi đúng một lần. [Bài tham khảo 74](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/74-resource-lifecycle)

## Lời giải Java từng bước

1. Dùng `AutoCloseable` cho tài nguyên và `try`-with-resources trong thao tác.
2. Cho thao tác ném lỗi sau khi mở tài nguyên.
3. Kiểm tra lỗi vẫn được báo và `close()` được gọi đúng một lần.

[Mã Java](vi-du-java/Lesson074.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson074.java` từ thư mục gốc.

## Lỗi thường gặp

Chỉ gọi close ở cuối đường thành công làm rò tài nguyên khi có ngoại lệ. Gắn tài nguyên vào phạm vi try-with-resources và test nhánh lỗi.

---

[Bài trước · 73. Bất biến và with-method](73-bat-bien-va-with-method.md) · [Bài tiếp · 75. Khóa băm và giá trị thay đổi](75-khoa-bam-va-gia-tri-thay-doi.md)
