# 14. Tổng hợp đối tượng con

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Hóa đơn có hai loại hàng. Mỗi loại có số lượng và giá riêng.

## Ví dụ từng bước

1. **Bắt đầu.** Dòng A có 3 món giá 10, dòng B có 2 món giá 20.
2. **Xử lý.** Từng dòng tính thành tiền: 3 × 10 = 30 và 2 × 20 = 40.
3. **Kết quả.** Hóa đơn cộng 30 với 40 để ra 70.

**Hiểu theo cách này.** Dòng hàng giữ công thức tính tiền của chính nó. Hóa đơn chịu trách nhiệm tính tổng nhiều dòng.

## Sơ đồ minh họa

`Invoice` giữ snapshot của danh sách dòng. Mỗi `Line` tính thành tiền và hóa đơn cộng các kết quả. Quan hệ một hóa đơn đến nhiều dòng trong hình mô tả cấu trúc dữ liệu. Các giá trị `Line` bất biến có thể được dùng lại.

```mermaid
flowchart TD
    A["Invoice giữ các Line của hóa đơn"]
    A --> B["Mỗi Line tính số lượng × đơn giá"]
    B --> C["Dòng A: 3 × 10 = 30<br/>Dòng B: 2 × 20 = 40"]
    C --> D["Invoice.total(): 30 + 40 = 70"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    D ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Cho từng dòng tính thành tiền rồi tổng hợp thành tổng hóa đơn, đồng thời từ chối số lượng sai.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Hóa đơn có nhiều **dòng hàng**. Một dòng biết có bao nhiêu món và mỗi món giá bao nhiêu. Hóa đơn biết tổng các dòng. Nhìn như vậy giúp phân công mỗi phép tính cho nơi có dữ liệu của nó.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ cho thấy Invoice dùng từng Line để tính tổng. Hãy đặt hai dòng vào đó: dòng có 3 × 10 tự trả 30, dòng có 2 × 20 tự trả 40. Hóa đơn gọi `total()` của từng dòng rồi cộng ra 70.

### Khi áp dụng

Trong Java, số lượng cần dương và giá cần hợp lệ trước khi tạo dòng. Kiểm tràn ở cả phép nhân lẫn phép tổng. Nếu các dòng dùng nhiều tiền tệ, không cộng trước khi quy đổi theo quy tắc đã chọn.

Bài nguồn có thể mở nhiều cách thêm dòng. Ví dụ `addItem(sku, price)` đặt số lượng mặc định bằng 1 rồi gọi bản đầy đủ. Mọi đường thêm cần đi qua cùng phép kiểm. Bản notebook dùng danh sách đã chụp lại cho hóa đơn.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu 3 món giá 10 và 2 món giá 20, chỉ cộng 10 + 20 thiếu điều gì?

**Đáp án.** Thiếu số lượng của từng dòng. Phải nhân từng dòng trước, rồi mới cộng thành 70.

## Tình huống thực tế

Hóa đơn bán lẻ gồm nhiều SKU với đơn giá khác nhau. Tổng in trên hóa đơn phải khớp tổng các dòng chi tiết.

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
