# 43. Hợp đồng lỗi và dự phòng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Kết quả cần giúp caller phân biệt lỗi tạm thời với dữ liệu sai. Gửi dự phòng chỉ khi chính sách cho phép.

**Thực hành.** Mô phỏng timeout và địa chỉ không hợp lệ. Chỉ timeout kích hoạt kênh dự phòng. [Bài tham khảo 43](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/43-notification-channel)

**Lời giải Java từng bước.**

1. Biểu diễn gửi thành công, timeout và địa chỉ sai bằng enum.
2. Chỉ gọi kênh dự phòng khi kênh chính trả timeout.
3. Dùng bộ đếm để xác nhận địa chỉ sai không gọi kênh dự phòng.

[Mã Java](vi-du-java/Lesson043.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson043.java` từ thư mục gốc.

[Bài trước · 42. Adapter cho xuất báo cáo](42-adapter-cho-xuat-bao-cao.md) · [Bài tiếp · 44. Liskov Substitution](44-liskov-substitution.md)
