# 21. Địa chỉ như một giá trị

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Địa chỉ giao của đơn thường là snapshot. Khi hồ sơ thay đổi, đơn cũ cần giữ dữ liệu tại lúc đặt.

## Mục tiêu học

Giữ địa chỉ giao trên đơn dưới dạng giá trị độc lập với thay đổi của hồ sơ.

## Tình huống thực tế

Khách dọn nhà sau khi đã đặt một món cần giao về địa chỉ cũ. Lịch sử đơn vẫn phải phản ánh địa chỉ đã chọn lúc đặt.

## Thực hành

Đặt đơn, đổi địa chỉ hồ sơ và kiểm tra đơn vẫn giữ địa chỉ trước đó. [Bài tham khảo 21](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/21-customer-address)

## Lời giải Java từng bước

1. Biểu diễn địa chỉ bằng một giá trị bất biến.
2. Khi tạo đơn, lưu địa chỉ hiện tại của hồ sơ.
3. Đổi địa chỉ trên hồ sơ và kiểm tra địa chỉ trên đơn cũ.

[Mã Java](vi-du-java/Lesson021.java) · Chạy `java --source 17 docs/oop/01-nen-tang/04-khoi-tao-doi-tuong/vi-du-java/Lesson021.java` từ thư mục gốc.

## Lỗi thường gặp

Đọc địa chỉ mới nhất từ hồ sơ mỗi khi xem đơn sẽ đổi dữ liệu lịch sử. Gắn snapshot địa chỉ bất biến ngay khi đặt.

---

[Bài trước · 20. Giỏ hàng và khóa gộp](../03-quan-he-va-tap-hop/20-gio-hang-va-khoa-gop.md) · [Bài tiếp · 22. Comparator và tiêu chí hòa](22-comparator-va-tieu-chi-hoa.md)
