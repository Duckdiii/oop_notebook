# 03. Giá trị tính từ dữ liệu gốc

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một hình tròn bán kính 2 cần diện tích. Ta đã biết bán kính nên không cần lưu thêm một con số diện tích riêng.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo Circle có bán kính 2.
2. **Xử lý.** Khi gọi area(), chương trình lấy số 2 đang lưu, bình phương rồi nhân π.
3. **Kết quả.** Kết quả xấp xỉ 12,57. Giá trị này được tính lại khi cần đọc.

**Hiểu theo cách này.** Giá trị dẫn xuất là kết quả tính từ dữ liệu đã có. Ở đây bán kính là dữ liệu gốc.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Bán kính 2"] --> B["Lấy π nhân 2 bình phương"]
    B --> C["Diện tích khoảng 12,57"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tính diện tích từ bán kính và so kết quả số thực trong một ngưỡng sai số.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Cho một hình tròn bán kính 2. Chỉ từ con số đó, bạn tính được diện tích. Bán kính là **dữ liệu gốc**, còn diện tích là **giá trị dẫn xuất**, tức kết quả được tính từ dữ liệu gốc khi cần.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Ba ô đi từ bán kính 2, qua phép nhân π × 2², đến diện tích khoảng 12,57. Đây là phép tính của `area()`. Nếu tạo hình khác bán kính 3, phương thức vẫn dùng cùng công thức nhưng thay số 2 bằng số 3.

### Khi áp dụng

Pi là hằng số dùng chung, đã có dưới tên `Math.PI`. Bán kính thuộc từng hình. Nếu lưu thêm diện tích, một thiết kế cho phép sửa bán kính phải nhớ cập nhật cả hai. Tính diện tích khi gọi tránh được việc giữ hai giá trị dễ lệch nhau.

`double` có thể mang NaN hoặc vô cực. Kiểm `Double.isFinite` và bán kính dương. Khi so kết quả số thực, dùng một sai số phù hợp. Bán kính rất lớn vẫn có thể cho diện tích vô cực dù đầu vào hữu hạn.

### Tự kiểm lý thuyết

**Câu hỏi.** Tại sao kiểm `radius <= 0` chưa đủ?

**Đáp án.** NaN làm phép so này trả false. Cần kiểm đầu vào hữu hạn trước khi tính.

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
