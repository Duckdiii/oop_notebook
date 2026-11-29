# 49. Chọn interface hoặc abstract class

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Interface diễn tả vai trò có thể xuất hiện ở nhiều phân cấp. Abstract class phù hợp với cài đặt chung đã biết.

**Thực hành.** Cho tài liệu và ảnh cùng hỗ trợ Exportable, rồi tách phần xuất HTML dùng chung theo cách phù hợp. [Bài tham khảo 49](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/49-interface-vs-abstract)

**Lời giải Java từng bước.**

1. Định nghĩa vai trò `Exportable` cho tài liệu và ảnh.
2. Đặt việc bọc kết quả HTML trong lớp cơ sở có cài đặt chung.
3. Gọi qua interface và kiểm tra đúng payload của hai loại.

[Mã Java](vi-du-java/Lesson049.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson049.java` từ thư mục gốc.

[Bài trước · 48. Lớp trừu tượng](48-lop-truu-tuong.md) · [Bài tiếp · 50. Repository interface](50-repository-interface.md)
