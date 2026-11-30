# 33. Phân cấp kiểu

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một bản vẽ có cả hình tròn và hình chữ nhật cần tính tổng diện tích.

## Ví dụ từng bước

1. **Bắt đầu.** Đặt hai hình khác nhau vào danh sách Shape.
2. **Xử lý.** Vòng lặp gọi area() cho từng hình. Hình tròn dùng công thức πr², hình chữ nhật nhân hai cạnh.
3. **Kết quả.** Bên cộng nhận hai số diện tích qua cùng một lời gọi, dù công thức khác nhau.

**Hiểu theo cách này.** Đa hình cho phép gọi cùng thao tác qua kiểu chung, còn đối tượng cụ thể tự chọn cách thực hiện.

## Sơ đồ minh họa

Bên gọi giữ danh sách `Shape` và gọi `area()`. Mũi tên tam giác nét đứt chỉ việc hình tròn và hình chữ nhật triển khai cùng hợp đồng.

```mermaid
flowchart TD
    S["Shape đặt hợp đồng area()"]
    S -->|Circle triển khai| C["Circle tính πr²"]
    S -->|Rectangle triển khai| R["Rectangle nhân hai cạnh"]
    C ~~~ R

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    R ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tính tổng diện tích sao cho caller chỉ dùng kiểu Shape và từng hình tự cài công thức.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Bảng dự toán chứa hình tròn và hình chữ nhật. Cả hai đều có diện tích. **Interface** ghi điều bên gọi cần biết. **Đa hình** là gọi một thao tác chung rồi để từng hình thực hiện theo cách của nó.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ bắt đầu từ hợp đồng Shape rồi chỉ ra hai cách Circle và Rectangle thực hiện `area()`. Vòng cộng chỉ thấy từng phần tử kiểu Shape, lúc chạy chọn công thức của đúng hình.

### Khi áp dụng

Ví dụ hình tròn bán kính 2 trả 4π. Hình chữ nhật 2 × 3 trả 6. Tầng tổng chỉ cộng kết quả, không cần `instanceof` để đoán kiểu. Thêm tam giác thì viết công thức cho nó và đưa vào danh sách.

Hợp đồng nên nêu diện tích dùng cùng đơn vị và giá trị trả về hợp lệ. Nếu chỉ vài nơi cần chu vi, cân nhắc một interface riêng thay vì bắt mọi kiểu cài thêm một phương thức không dùng.

### Tự kiểm lý thuyết

**Câu hỏi.** Caller chỉ biết biến có kiểu Shape. Vì sao vẫn chạy được công thức của Circle?

**Đáp án.** Vì Java gọi bản cài đặt trên đối tượng thực tế, miễn chữ ký `area()` thuộc kiểu mà caller thấy.

## Tình huống thực tế

Công cụ dự toán sơn tổng hợp các vùng hình tròn và chữ nhật từ một bản vẽ để tính lượng vật liệu.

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
