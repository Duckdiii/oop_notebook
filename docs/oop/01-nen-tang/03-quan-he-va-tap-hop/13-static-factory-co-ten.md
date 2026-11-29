# 13. Static factory có tên

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

fromCelsius và fromFahrenheit làm đơn vị rõ ở chỗ gọi. Cả hai có thể dùng cùng biểu diễn nội bộ.

## Mục tiêu học

Tạo hai factory có tên theo đơn vị và chứng minh 0 °C tương đương 32 °F.

## Tình huống thực tế

Trạm thời tiết nhận dữ liệu Fahrenheit từ một cảm biến và Celsius từ cảm biến khác, rồi đưa vào cùng báo cáo.

## Thực hành

Kiểm tra 0 °C tương ứng 32 °F và −40 bằng nhau ở hai thang. [Bài tham khảo 13](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/13-temperature)

## Lời giải Java từng bước

1. Chọn Celsius làm biểu diễn nội bộ.
2. Tạo hai factory có tên nêu đơn vị đầu vào, với công thức `(F - 32) * 5 / 9`.
3. So hai cặp mốc 0/32 và −40/−40.

[Mã Java](vi-du-java/Lesson013.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson013.java` từ thư mục gốc.

## Lỗi thường gặp

Đưa hai con số qua cùng constructor không ghi đơn vị làm người gọi dễ gửi nhầm. Chuẩn hóa về Celsius tại factory và dùng phép tính số thực.

---

[Bài trước · 12. Đối tượng sở hữu tập hợp](12-doi-tuong-so-huu-tap-hop.md) · [Bài tiếp · 14. Tổng hợp đối tượng con](14-tong-hop-doi-tuong-con.md)
