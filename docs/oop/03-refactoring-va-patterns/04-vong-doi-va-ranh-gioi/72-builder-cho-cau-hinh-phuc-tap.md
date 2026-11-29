# 72. Builder cho cấu hình phức tạp

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Builder phù hợp khi nhiều tùy chọn làm lời gọi constructor khó đọc. Phải kiểm tra các tổ hợp ở điểm tạo cuối.

**Thực hành.** Viết builder gói có lịch nhắc tùy chọn. Từ chối lịch nhắc sau ngày kết thúc. [Bài tham khảo 72](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/72-builder)

**Lời giải Java từng bước.**

1. Để builder giữ ngày kết thúc và lịch nhắc tùy chọn.
2. Buộc xác thực tổ hợp ngày ở constructor của giá trị cuối.
3. Tạo gói hợp lệ và thử lịch nhắc sau ngày kết thúc.

[Mã Java](vi-du-java/Lesson072.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson072.java` từ thư mục gốc.

[Bài trước · 71. Aggregate Root](71-aggregate-root.md) · [Bài tiếp · 73. Bất biến và with-method](73-bat-bien-va-with-method.md)
