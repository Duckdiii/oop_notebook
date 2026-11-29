# 45. equals và hashCode

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Hai đối tượng bằng nhau phải có cùng hash code. Tập hợp băm dùng cả hai để tìm giá trị.

**Thực hành.** Chèn một giá trị vào HashMap và lấy ra bằng một instance tương đương. [Bài tham khảo 45](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/45-equals-hashcode)

**Lời giải Java từng bước.**

1. Chọn mã làm khóa logic cho `ProductKey`.
2. Triển khai `hashCode()` từ cùng trường mà `equals()` so sánh.
3. Ghi vào map bằng một instance và đọc bằng instance khác cùng mã.

[Mã Java](vi-du-java/Lesson045.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson045.java` từ thư mục gốc.

[Bài trước · 44. Liskov Substitution](44-liskov-substitution.md) · [Bài tiếp · 46. Comparable và Comparator](46-comparable-va-comparator.md)
