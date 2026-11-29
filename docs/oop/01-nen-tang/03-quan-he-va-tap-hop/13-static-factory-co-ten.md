# 13. Static factory có tên

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

fromCelsius và fromFahrenheit làm đơn vị rõ ở chỗ gọi. Cả hai có thể dùng cùng biểu diễn nội bộ.

## Mục tiêu học

Tạo hai factory có tên theo đơn vị và chứng minh 0 °C tương đương 32 °F.

## Lý thuyết

Static factory là phương thức có tên trả về đối tượng. Các tên như `fromCelsius` và `fromFahrenheit` thể hiện đơn vị ở chỗ gọi dù cả hai đều nhận `double`. Phương thức có thể chuẩn hóa đầu vào trước khi tạo giá trị.

Bài chọn Celsius làm đơn vị nội bộ. Fahrenheit được chuyển bằng `(F - 32) * 5 / 9`. Khi hai lối vào cùng trả một biểu diễn, các thao tác đọc và so sánh dùng chung cách diễn giải.

32 °F tương ứng 0 °C và −40 có cùng giá trị ở hai thang. Với giá trị thập phân bất kỳ, lỗi làm tròn có thể làm hai biểu diễn gần nhau nhưng `equals` khác. Dùng độ chính xác nghiệp vụ hoặc ngưỡng riêng khi cần.

### Cơ chế và hợp đồng

Hai constructor `Temperature(double celsius)` và `Temperature(double fahrenheit)` có cùng chữ ký trong Java. Đổi tên biến không tạo overload. Hai factory có tên giải quyết nhầm đơn vị tại chỗ gọi và vẫn trả cùng kiểu giá trị.

### Đối chiếu thiết kế

Factory có thể chuẩn hóa và xác thực trước khi chuyển về cách lưu nội bộ. Nếu API chỉ chấp nhận lối vào qua factory, dùng class có constructor private hoặc một thiết kế kiểm toán được mọi đường tạo. Record bài mẫu vẫn hỗ trợ đường tạo trực tiếp theo tham số thành phần đã công bố.

### Tự kiểm lý thuyết

**Câu hỏi.** Chỉ đổi tên đối số của constructor có làm Java chọn bản khác không?

**Đáp án.** Không. Chữ ký phụ thuộc danh sách kiểu tham số. Hai tên factory mô tả đơn vị rõ ràng cho caller.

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
