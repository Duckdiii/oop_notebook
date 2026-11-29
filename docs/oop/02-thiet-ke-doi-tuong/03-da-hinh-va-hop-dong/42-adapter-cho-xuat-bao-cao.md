# 42. Adapter cho xuất báo cáo

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bên gọi làm việc với một giao diện xuất. Mỗi định dạng tự chịu trách nhiệm về quy tắc escape.

**Thực hành.** Dùng dữ liệu có dấu phẩy, ngoặc kép và xuống dòng. Round-trip ít nhất một định dạng. [Bài tham khảo 42](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/42-report-exporter)

**Lời giải Java từng bước.**

1. Dùng chung `Exporter` cho các adapter xuất một ô văn bản.
2. CSV bọc ô và nhân đôi dấu ngoặc kép; định dạng Base64 chuyển từng byte UTF-8 sang ASCII.
3. Dùng dữ liệu có dấu phẩy, ngoặc kép, xuống dòng và kiểm tra giải mã một định dạng.

[Mã Java](vi-du-java/Lesson042.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson042.java` từ thư mục gốc.

[Bài trước · 41. Strategy cho vận chuyển](41-strategy-cho-van-chuyen.md) · [Bài tiếp · 43. Hợp đồng lỗi và dự phòng](43-hop-dong-loi-va-du-phong.md)
