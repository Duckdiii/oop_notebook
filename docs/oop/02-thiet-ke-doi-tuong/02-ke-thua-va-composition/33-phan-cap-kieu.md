# 33. Phân cấp kiểu

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Lớp trừu tượng có thể định nghĩa hợp đồng diện tích. Phần gọi duyệt một danh sách hình mà không đọc kiểu cụ thể.

## Mục tiêu học

Tính tổng diện tích sao cho caller chỉ dùng kiểu Shape và từng hình tự cài công thức.

## Lý thuyết

Phân cấp kiểu đưa các đối tượng có chung vai trò về một hợp đồng. `Shape` yêu cầu khả năng tính diện tích, nên `Circle` và `Rectangle` có thể đi chung trong `List<Shape>` dù dữ liệu và công thức khác nhau.

Lúc biên dịch, caller chỉ cần biết `area()` trả số. Lúc chạy, Java chọn triển khai của đối tượng cụ thể. Phép tổng gọi cùng một phương thức cho từng phần tử mà không cần biết từng công thức.

Hợp đồng nên nói rõ đơn vị đầu vào và ý nghĩa kết quả. Thêm hình tam giác có thể chỉ cần thêm lớp mới. Nếu caller cần cả chu vi, cân nhắc một vai trò bổ sung thay vì buộc mọi kiểu hiện có triển khai hành vi chưa cần.

### Cơ chế và hợp đồng

Tách việc dùng lại mã và quan hệ kiểu. Một lớp trừu tượng có thể cài phương thức chung `quote(rate)` rồi gọi `area()`. Khi chạy trên Circle, lời gọi diện tích vào Circle bằng điều phối động. Bản notebook dùng interface và đặt phép tổng ở caller để phô bày cùng cơ chế ở entry point khác.

### Đối chiếu thiết kế

Hợp đồng nên giữ đơn vị và tính hợp lệ giống nhau cho các subtype. Nếu diện tích có thể âm hoặc trả NaN ở một loại mà caller mong tổng hữu hạn, việc cùng cài interface chưa đủ. Xác định tiền điều kiện và kết quả dùng được trước khi tổ chức cây kiểu.

### Tự kiểm lý thuyết

**Câu hỏi.** Khi mã cha gọi `area()` trên một Circle, việc chọn công thức dựa vào lớp chứa lời gọi hay instance?

**Đáp án.** Với phương thức instance có thể override, triển khai được chọn theo instance thực tế, dù lời gọi viết ở lớp cha.

## Tình huống thực tế

Công cụ dự toán sơn tổng hợp các vùng hình tròn và chữ nhật từ một bản vẽ để tính lượng vật liệu.

## Sơ đồ minh họa

Bên gọi giữ danh sách `Shape` và gọi `area()`. Mũi tên tam giác nét đứt chỉ việc hình tròn và hình chữ nhật triển khai cùng hợp đồng.

```mermaid
classDiagram
    class Shape {
        <<interface>>
        +area() double
    }
    class Circle {
        +radius() double
        +area() double
    }
    class Rectangle {
        +width() double
        +height() double
        +area() double
    }
    Shape <|.. Circle
    Shape <|.. Rectangle
```

## Thực hành

Viết hình tròn và chữ nhật. Tính tổng diện tích qua List<Shape>. [Bài tham khảo 33](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/33-shape-hierarchy)

## Lời giải Java từng bước

1. Khai báo `Shape.area()` làm hợp đồng chung.
2. Cho `Circle` và `Rectangle` triển khai công thức riêng.
3. Duyệt `List<Shape>` và so tổng với giá trị tính tay.

[Mã Java](vi-du-java/Lesson033.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/02-ke-thua-va-composition/vi-du-java/Lesson033.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng instanceof ở chỗ cộng để chọn công thức sẽ buộc cập nhật phép tổng khi thêm hình. Đưa phép tính vào hợp đồng Shape và gọi qua đa hình.

---

[Bài trước · 32. Máy trạng thái của đơn](../01-dong-goi/32-may-trang-thai-cua-don.md) · [Bài tiếp · 34. Constructor lớp cha](34-constructor-lop-cha.md)
