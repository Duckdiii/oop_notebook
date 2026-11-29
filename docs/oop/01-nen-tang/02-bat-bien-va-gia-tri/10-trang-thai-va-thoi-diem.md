# 10. Trạng thái và thời điểm

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Truyền thời điểm vào thao tác giúp kiểm tra quy tắc hết hạn ngay tại ranh giới.

**Thực hành.** Chọn quy tắc hết hạn tại đúng mốc. Kiểm tra ngay trước, ngay tại và ngay sau mốc. [Bài tham khảo 10](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/10-ticket)

**Lời giải Java từng bước.**

1. Giữ thời điểm hết hạn bằng `Instant`.
2. Dùng `now.isBefore(expiresAt)` làm điều kiện còn hiệu lực.
3. Kiểm tra ngay trước, đúng mốc và ngay sau mốc.

[Mã Java](vi-du-java/Lesson010.java) · Chạy `java --source 17 docs/oop/01-nen-tang/02-bat-bien-va-gia-tri/vi-du-java/Lesson010.java` từ thư mục gốc.

[Bài trước · 09. Giá trị và tham chiếu](09-gia-tri-va-tham-chieu.md) · [Bài tiếp · 11. Composition và ủy quyền](../03-quan-he-va-tap-hop/11-composition-va-uy-quyen.md)
