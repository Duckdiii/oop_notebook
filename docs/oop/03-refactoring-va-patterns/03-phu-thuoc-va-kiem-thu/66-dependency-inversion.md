# 66. Dependency Inversion

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Quy tắc nghiệp vụ định nghĩa cổng theo nhu cầu của nó. Adapter bên ngoài triển khai cổng đó.

**Thực hành.** Tách cổng gửi thông báo khỏi SDK. Biên dịch phần tính giá khi chưa có thư viện SDK. [Bài tham khảo 66](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/66-dependency-inversion)

**Lời giải Java từng bước.**

1. Để lõi khai báo `NotificationPort` theo điều nó cần.
2. Cho adapter triển khai cổng và tiêm cổng lúc lắp ghép.
3. Kiểm tra tính phí riêng và xác nhận chỉ phụ thuộc hợp đồng gửi.

[Mã Java](vi-du-java/Lesson066.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson066.java` từ thư mục gốc.

[Bài trước · 65. Factory Method](../02-mau-thiet-ke-mo-rong/65-factory-method.md) · [Bài tiếp · 67. Clock injection](67-clock-injection.md)
