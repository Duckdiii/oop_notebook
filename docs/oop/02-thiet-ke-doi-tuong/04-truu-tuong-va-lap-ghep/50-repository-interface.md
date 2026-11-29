# 50. Repository interface

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Ứng dụng định nghĩa thao tác lưu và tìm theo nhu cầu. Adapter chọn bộ nhớ, file hoặc database.

## Mục tiêu học

Khai báo find và save, dùng Optional cho trường hợp thiếu và chạy kiểm thử hợp đồng trên adapter bộ nhớ.

## Tình huống thực tế

Ứng dụng đặt hàng cần xem đơn theo mã trong môi trường thử nghiệm dù hệ quản trị dữ liệu chưa được kết nối.

## Thực hành

Dùng một contract test cho fake. Kiểm tra tìm theo mã thiếu và lưu một đơn rồi đọc lại. [Bài tham khảo 50](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/50-repository-interface)

## Lời giải Java từng bước

1. Định nghĩa hợp đồng tìm và lưu theo nhu cầu ứng dụng.
2. Viết `MemoryRepository` bằng map và trả `Optional` cho trường hợp thiếu.
3. Chạy cùng hàm kiểm hợp đồng với adapter bộ nhớ.

[Mã Java](vi-du-java/Lesson050.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson050.java` từ thư mục gốc.

## Lỗi thường gặp

Để use case gọi API SQL trực tiếp sẽ trộn quy tắc miền với giao tiếp lưu trữ. Định nghĩa hợp đồng cần dùng và chạy cùng kịch bản với mỗi adapter.

---

[Bài trước · 49. Chọn interface hoặc abstract class](49-chon-interface-hoac-abstract-class.md) · [Bài tiếp · 51. Dependency injection](51-dependency-injection.md)
