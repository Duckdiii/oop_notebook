# 95. CQRS ở mức đơn giản

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Tách mô hình cập nhật khỏi mô hình đọc khi truy vấn cần dữ liệu và hình dạng khác. Cùng một database vẫn có thể phục vụ cả hai.

## Mục tiêu học

Tách lệnh đặt khỏi truy vấn trang, kiểm projection có độ trễ và mỗi lần tải trang chỉ gọi một lượt đọc.

## Tình huống thực tế

Trang quản trị cần danh sách mã đơn và tổng tiền. Việc tải toàn bộ dòng hàng từng đơn có thể làm một bảng nhỏ gọi kho nhiều lần.

## Thực hành

Đọc một trang đơn với một lượt truy vấn. Nếu dùng projection bất đồng bộ, kiểm tra hành vi khi dữ liệu còn trễ. [Bài tham khảo 95](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/95-cqrs-lite)

## Lời giải Java từng bước

1. Tách lệnh tạo đơn khỏi truy vấn trả một trang dòng hiển thị.
2. Mô phỏng projection được cập nhật riêng sau lệnh.
3. Kiểm tra độ trễ trước khi đồng bộ và mỗi trang chỉ đọc một lần từ cổng truy vấn.

[Mã Java](vi-du-java/Lesson095.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson095.java` từ thư mục gốc.

## Lỗi thường gặp

Dựng danh sách bằng cách gọi repository từng đơn tạo truy vấn N+1. Dùng projection hoặc truy vấn riêng và đo lượt đọc ở adapter thật nếu dùng database.

---

[Bài trước · 94. Anti-corruption Layer](94-anti-corruption-layer.md) · [Bài tiếp · 96. Event sourcing](96-event-sourcing.md)
