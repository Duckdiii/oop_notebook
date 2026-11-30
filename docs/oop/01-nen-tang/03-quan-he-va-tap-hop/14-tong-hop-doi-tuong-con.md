# 14. Tổng hợp đối tượng con

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Hóa đơn tính trên dòng hàng. Kiểm tra số lượng và đơn vị tiền trước khi tổng hợp.

## Mục tiêu học

Cho từng dòng tính thành tiền rồi tổng hợp thành tổng hóa đơn, đồng thời từ chối số lượng sai.

## Lý thuyết

Một hóa đơn chứa các dòng hàng. Mỗi dòng biết số lượng và đơn giá nên tự tính thành tiền. Hóa đơn lấy tổng của dòng thay vì lặp lại công thức chi tiết ở tầng tổng hợp.

Bản sao danh sách tạo ranh giới cho các dòng của hóa đơn. Tổng rỗng có giá trị trung hòa 0 trong phép cộng. Hai phép `Math.multiplyExact` và `Math.addExact` bắt tràn tại cả mức dòng lẫn tổng.

Dòng 3 × 10 và dòng 2 × 20 cho tổng 70. Trong ví dụ các khoản dùng cùng một đơn vị ngầm định. Khi chấp nhận nhiều loại tiền, cần biểu diễn rõ đơn vị ở từng khoản và kiểm tương thích trước khi cộng.

### Cơ chế và hợp đồng

Bài nguồn thêm một đường nhập đơn giản cho cùng dòng hóa đơn. Có thể định nghĩa `addItem(sku, price)` chuyển đến `addItem(sku, 1, price)` để cung cấp số lượng mặc định. Trình biên dịch chọn overload theo số và kiểu tham số. Cùng chỗ xử lý đầy đủ sẽ bảo vệ bất biến ở cả hai đường.

### Đối chiếu thiết kế

Notebook dùng hóa đơn bất biến có danh sách dòng. Hóa đơn mutable hữu ích nếu người dùng đang nhập và sửa nhiều dòng, còn snapshot phù hợp khi chốt. Sau chốt, lưu cả số lượng và đơn giá đã dùng nếu cần tái hiện số tiền khi giá sản phẩm đổi.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu chỉ overload ít tham số kiểm giá dương, gọi overload đầy đủ sẽ ra sao?

**Đáp án.** Có thể bỏ qua luật. Đưa xác thực vào đường tạo chung mà mọi overload đều phải gọi.

## Tình huống thực tế

Hóa đơn bán lẻ gồm nhiều SKU với đơn giá khác nhau. Tổng in trên hóa đơn phải khớp tổng các dòng chi tiết.

## Sơ đồ minh họa

`Invoice` giữ snapshot của danh sách dòng. Mỗi `Line` tính thành tiền và hóa đơn cộng các kết quả. Quan hệ một hóa đơn đến nhiều dòng trong hình mô tả cấu trúc dữ liệu. Các giá trị `Line` bất biến có thể được dùng lại.

```mermaid
classDiagram
    class Invoice {
        +total() long
    }
    class Line {
        +quantity() int
        +unitPrice() long
        +total() long
    }
    Invoice --> "0..*" Line : snapshot dòng hàng
```

## Thực hành

Tạo hai dòng có thành tiền 30 và 40. Tổng là 70. Dòng có số lượng âm bị từ chối. [Bài tham khảo 14](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/14-invoice)

## Lời giải Java từng bước

1. Tạo `Line` tự xác thực số lượng và tính thành tiền.
2. Chụp danh sách tại biên `Invoice` rồi cộng tiền từng dòng.
3. Kiểm tra tổng của hai dòng và từ chối số lượng âm.

[Mã Java](vi-du-java/Lesson014.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson014.java` từ thư mục gốc.

## Lỗi thường gặp

Cộng đơn giá thay vì nhân từng dòng với số lượng, hoặc lưu riêng tổng có thể bị lệch. Tính thành tiền trên từng dòng và cộng từ snapshot.

---

[Bài trước · 13. Static factory có tên](13-static-factory-co-ten.md) · [Bài tiếp · 15. Enum và chuyển trạng thái](15-enum-va-chuyen-trang-thai.md)
