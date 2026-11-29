# 41. Strategy cho vận chuyển

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Chiến lược biểu diễn thuật toán có thể thay tại lúc cấu hình hoặc chạy.

## Mục tiêu học

Lắp hai ShippingPolicy vào cùng phép báo giá và kiểm được hai mức phí từ cùng khối lượng.

## Tình huống thực tế

Đơn vị vận chuyển có gói giao thường và giao nhanh. Người dùng đổi gói trước khi xác nhận mà không cần tạo lớp đơn hàng mới.

## Thực hành

Chọn giao nhanh và giao thường cho cùng khối lượng. Chỉ thay đối tượng chính sách. [Bài tham khảo 41](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/41-shipping-cost)

## Lời giải Java từng bước

1. Định nghĩa hợp đồng `ShippingPolicy` theo gam.
2. Lắp chính sách thường hoặc nhanh vào `quote`.
3. Dùng cùng khối lượng và xác nhận hai kết quả đúng.

[Mã Java](vi-du-java/Lesson041.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson041.java` từ thư mục gốc.

## Lỗi thường gặp

Đưa công thức vào lớp con của đơn hoặc trộn bảng phí vào lệnh đặt đơn làm việc đổi gói khó kiểm thử. Nhận policy riêng qua hợp đồng theo gam.

---

[Bài trước · 40. Interface cho thanh toán](40-interface-cho-thanh-toan.md) · [Bài tiếp · 42. Adapter cho xuất báo cáo](42-adapter-cho-xuat-bao-cao.md)
