# 66. Dependency Inversion

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Quy tắc nghiệp vụ định nghĩa cổng theo nhu cầu của nó. Adapter bên ngoài triển khai cổng đó.

## Mục tiêu học

Cho nghiệp vụ phụ thuộc cổng thông báo do nó định nghĩa và kiểm phép tính bằng mã không gọi adapter.

## Tình huống thực tế

Hệ thống thêm nhà cung cấp gửi thông báo mới, trong khi cách tính phí và lúc xác nhận đơn vẫn thuộc ứng dụng.

## Thực hành

Tách cổng gửi thông báo khỏi SDK. Biên dịch phần tính giá khi chưa có thư viện SDK. [Bài tham khảo 66](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/66-dependency-inversion)

## Lời giải Java từng bước

1. Để lõi khai báo `NotificationPort` theo điều nó cần.
2. Cho adapter triển khai cổng và tiêm cổng lúc lắp ghép.
3. Kiểm tra tính phí riêng và xác nhận chỉ phụ thuộc hợp đồng gửi.

[Mã Java](vi-du-java/Lesson066.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson066.java` từ thư mục gốc.

## Lỗi thường gặp

Đặt interface cạnh SDK nhưng vẫn mang kiểu SDK vào cổng khiến lõi phụ thuộc hạ tầng. Định nghĩa tham số theo ngôn ngữ của use case.

---

[Bài trước · 65. Factory Method](../02-mau-thiet-ke-mo-rong/65-factory-method.md) · [Bài tiếp · 67. Clock injection](67-clock-injection.md)
