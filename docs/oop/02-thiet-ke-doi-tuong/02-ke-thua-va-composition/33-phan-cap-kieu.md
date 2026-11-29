# 33. Phân cấp kiểu

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Lớp trừu tượng có thể định nghĩa hợp đồng diện tích. Phần gọi duyệt một danh sách hình mà không đọc kiểu cụ thể.

**Thực hành.** Viết hình tròn và chữ nhật. Tính tổng diện tích qua List<Shape>. [Bài tham khảo 33](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/33-shape-hierarchy)

**Lời giải Java từng bước.**

1. Khai báo `Shape.area()` làm hợp đồng chung.
2. Cho `Circle` và `Rectangle` triển khai công thức riêng.
3. Duyệt `List<Shape>` và so tổng với giá trị tính tay.

[Mã Java](vi-du-java/Lesson033.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/02-ke-thua-va-composition/vi-du-java/Lesson033.java` từ thư mục gốc.

[Bài trước · 32. Máy trạng thái của đơn](../01-dong-goi/32-may-trang-thai-cua-don.md) · [Bài tiếp · 34. Constructor lớp cha](34-constructor-lop-cha.md)
