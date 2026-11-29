# 59. Command–Query Separation

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Query đọc dữ liệu, command thay đổi dữ liệu. Một command có thể trả kết quả của chính thao tác nếu hợp đồng cần.

**Thực hành.** Đọc giá trị hai lần và kiểm tra bộ đếm nghiệp vụ không đổi. Gọi command riêng rồi xác nhận thay đổi. [Bài tham khảo 59](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/59-command-query-separation)

**Lời giải Java từng bước.**

1. Dùng `recordSale` làm command và `total` làm query.
2. Query trả giá trị hiện có mà không ghi thêm giao dịch.
3. Đọc hai lần trước và sau một command để kiểm sự thay đổi đúng lúc.

[Mã Java](vi-du-java/Lesson059.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson059.java` từ thư mục gốc.

[Bài trước · 58. Cohesion](58-cohesion.md) · [Bài tiếp · 60. Law of Demeter](60-law-of-demeter.md)
