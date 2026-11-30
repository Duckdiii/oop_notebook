# 18. Tùy chọn và chi phí

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Khách bấm chọn cỡ trung và thêm bắp với phô mai vào pizza.

## Ví dụ từng bước

1. **Bắt đầu.** Cỡ trung giá 100, bắp giá 20, phô mai giá 30.
2. **Xử lý.** Kiểm mỗi topping xuất hiện một lần, rồi cộng giá cỡ và các topping.
3. **Kết quả.** Tổng là 150. Chọn bắp hai lần bị từ chối theo quy tắc của bài.

**Hiểu theo cách này.** Giá cơ sở và giá tùy chọn là hai phần. Kiểm lựa chọn hợp lệ trước khi tính tổng.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Cỡ trung và hai topping"] --> B["Kiểm trùng rồi cộng phí"]
    B --> C["Tổng 150"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tính giá từ cỡ và danh sách topping, rồi phát hiện topping bị lặp trước khi tính.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Một pizza cỡ trung giá 100, bắp 20 và phô mai 30. **Giá cơ sở** là giá của cỡ bánh. **Giá tùy chọn** là phần cộng thêm theo lựa chọn. Bài chỉ cho chọn mỗi topping một lần.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ yêu cầu kiểm topping trùng trước khi cộng. Hai topping khác nhau cho 100 + 20 + 30 = 150. Nếu có bắp hai lần, constructor chặn cấu hình thay vì lẳng lặng tính một giá rồi giữ dữ liệu bị trùng.

### Khi áp dụng

Ví dụ dùng enum để mỗi cỡ và mỗi topping có giá rõ, rồi chụp danh sách lựa chọn khi tạo. Nếu cửa hàng cho thêm gấp đôi bắp, nên giữ số lượng topping làm dữ liệu và tính giá theo con số đó.

Bài nguồn có kiểu gọi nối `addTopping(...).addTopping(...)`. Đó là **fluent interface**, một cách gọi liên tiếp. Nếu hàm trả `this` thì vẫn là đơn đang sửa. Builder thì thường giữ dữ liệu tạm và chỉ tạo pizza khi gọi build.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu hàm thêm topping trả `this`, nó có làm ra một pizza thứ hai không?

**Đáp án.** Không. Nó trả lại object đang được cập nhật để caller gọi tiếp.

## Tình huống thực tế

Kiosk đặt pizza cần ngăn một lần bấm lặp phô mai bị tính phí hai lần khi chính sách chỉ cho chọn mỗi topping một lần.

## Thực hành

Tạo pizza cỡ trung với hai topping. Tính tổng rồi thử lặp một topping khi mỗi loại chỉ được thêm một lần. [Bài tham khảo 18](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/18-pizza-order)

## Lời giải Java từng bước

1. Gán giá cho từng cỡ và topping bằng enum.
2. Từ chối topping lặp khi tạo, sau đó cộng giá cơ sở và giá từng lựa chọn.
3. Kiểm tra pizza trung giá 100 với topping 20 và 30 có tổng 150.

[Mã Java](vi-du-java/Lesson018.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson018.java` từ thư mục gốc.

## Lỗi thường gặp

Chỉ bỏ topping trùng lúc cộng tiền, nhưng vẫn giữ cấu hình trùng trong đơn. Kiểm tra tính duy nhất khi tạo và thống nhất danh sách dùng để tính.

---

[Bài trước · 17. Snapshot danh sách](17-snapshot-danh-sach.md) · [Bài tiếp · 19. Association và sở hữu](19-association-va-so-huu.md)
