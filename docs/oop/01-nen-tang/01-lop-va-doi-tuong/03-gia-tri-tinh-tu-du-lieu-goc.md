# 03. Giá trị tính từ dữ liệu gốc

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Tính diện tích theo bán kính giúp tránh lưu một trường có thể lệch khi bán kính thay đổi.

## Mục tiêu học

Tính diện tích từ bán kính và so kết quả số thực trong một ngưỡng sai số.

## Lý thuyết

Thuộc tính dẫn xuất là kết quả tính từ trạng thái khác. Với hình tròn, bán kính là dữ liệu gốc và diện tích bằng π nhân bình phương bán kính. Tính ngay trong `area()` làm mỗi lần đọc phản ánh cùng nguồn dữ liệu.

Một giá trị `double` có thể chứa NaN và vô cực ngoài số hữu hạn. `radius <= 0` không loại được NaN, vì phép so thứ tự với NaN trả false. Kết hợp `Double.isFinite(radius)` với kiểm tra dương xác định đúng miền đầu vào.

Số thực nhị phân có sai số biểu diễn. Khi kiểm diện tích của hình bán kính 2, so độ lệch giữa kết quả và `4 * Math.PI` với một ngưỡng phù hợp. Với giá trị rất lớn, bán kính hữu hạn vẫn có thể làm kết quả bình phương tràn.

### Cơ chế và hợp đồng

`static final` phù hợp cho hằng số π dùng chung, còn `radius` thuộc từng hình. Java đã có `Math.PI`. Với trường tham chiếu, `final` chỉ cố định giá trị tham chiếu. Với bán kính kiểu nguyên thủy trong record, giá trị bán kính không đổi. Công thức chu vi `2 * Math.PI * radius` cũng dùng chung nhưng là thuộc tính dẫn xuất khác.

### Đối chiếu thiết kế

Thử bán kính NaN, dương vô cực, −0.0 và bán kính cực lớn. Hai giá trị đầu không hữu hạn và −0.0 không thỏa điều kiện lớn hơn 0. Bán kính cực lớn có thể qua constructor rồi khiến diện tích vô cực. Nếu nghiệp vụ đòi kết quả hữu hạn, hợp đồng cần chặn miền bán kính hoặc kiểm kết quả tính.

### Tự kiểm lý thuyết

**Câu hỏi.** Tại sao `radius <= 0` không chặn NaN?

**Đáp án.** Mọi phép so thứ tự với NaN đều trả false. Kiểm `Double.isFinite` trước rồi kiểm dương.

## Tình huống thực tế

Công cụ ước tính vật liệu lấy bán kính ống làm đầu vào để tính tiết diện khi người dùng đổi kích cỡ.

## Thực hành

Dùng Math.PI để tính diện tích. So với kết quả chuẩn bằng sai số và từ chối bán kính vô hạn hoặc không dương. [Bài tham khảo 03](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/03-circle)

## Lời giải Java từng bước

1. Lưu bán kính hữu hạn và dương trong `Circle`.
2. Tính diện tích trực tiếp từ bán kính bằng `Math.PI`.
3. Dùng sai số khi so kết quả và thử giá trị không hợp lệ.

[Mã Java](vi-du-java/Lesson003.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson003.java` từ thư mục gốc.

## Lỗi thường gặp

Lưu thêm diện tích dễ tạo hai giá trị lệch nhau. Tính khi đọc, chặn bán kính không hữu hạn và dùng sai số khi so số thực.

---

[Bài trước · 02. Constructor và bất biến](02-constructor-va-bat-bien.md) · [Bài tiếp · 04. Đóng gói trạng thái](04-dong-goi-trang-thai.md)
