# 20. Giỏ hàng và khóa gộp

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Khách thêm cùng món nhiều lần. Giữa hai lượt, cửa hàng có thể đổi giá.

## Ví dụ từng bước

1. **Bắt đầu.** Thêm SKU K hai lần với số lượng 2 và 3, cùng giá 40.
2. **Xử lý.** Giỏ tìm dòng K qua mã rồi cộng số lượng. Một lần thêm tiếp giá 45 bị chặn vì khác giá.
3. **Kết quả.** Dòng K vẫn gồm 5 món giá 40.

**Hiểu theo cách này.** SKU là mã sản phẩm. Khóa gộp cho chương trình biết hai lượt thêm thuộc cùng dòng hay khác dòng.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["K giá 40, lượng 2 và 3"] --> B["Gộp khi mã và giá khớp"]
    B --> C["Một dòng lượng 5"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Gộp số lượng cho SKU cùng giá và kiểm tra trường hợp cùng SKU nhưng giá khác bị từ chối.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Khách thêm cùng một sản phẩm hai lần. **SKU** là mã sản phẩm. **Khóa gộp** giúp giỏ quyết định hai lần thêm có thuộc cùng một dòng hay không. Bài dùng SKU để tìm dòng và chỉ gộp khi giá giống nhau.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Trên sơ đồ, SKU K có giá 40 với hai lượt lượng 2 và 3. Ô giữa kiểm mã và giá rồi cộng lượng, nên còn một dòng lượng 5. Nếu lượt sau vẫn K nhưng giá 45, phép gộp bị chặn và dòng cũ giữ nguyên.

### Khi áp dụng

Mỗi dòng giữ số lượng và giá đã chọn. Tổng giỏ tính số lượng × giá cho từng dòng. Khi cộng số lượng, dùng phép cộng có kiểm tràn nếu kiểu số có giới hạn. Map giúp tìm dòng theo mã thay vì duyệt toàn bộ.

Cửa hàng khác có thể muốn giữ hai giá trên hai dòng. Khi đó, chọn khóa gồm cả SKU và giá hoặc mã dòng riêng. Quy tắc gộp cũng ảnh hưởng thao tác xóa, hiển thị và có hay không báo lại giá khi chốt đơn.

### Tự kiểm lý thuyết

**Câu hỏi.** Cùng SKU có nghĩa là phải luôn gộp vào một dòng không?

**Đáp án.** Không. Còn tùy đơn giá và chính sách giỏ của cửa hàng.

## Tình huống thực tế

Khách thêm sản phẩm vào giỏ trước và sau khi giá thay đổi. Cửa hàng cần chọn rõ cách xử lý thay vì tự gộp hai giá.

## Thực hành

Thêm hai lần cùng SKU, kiểm tra số lượng. Thử cùng SKU khác giá và kiểm tra cách xử lý đã chọn. [Bài tham khảo 20](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/20-shopping-cart)

## Lời giải Java từng bước

1. Lưu một `Line` cho mỗi SKU trong map.
2. Khi mã lặp, chỉ cộng số lượng nếu giá đơn vị giống nhau.
3. Thử giá khác và kiểm tra dòng cũ giữ nguyên.

[Mã Java](vi-du-java/Lesson020.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson020.java` từ thư mục gốc.

## Lỗi thường gặp

Map dùng SKU làm khóa có thể che mất đơn giá cũ nếu chỉ ghi đè. Kiểm tra giá trước khi gộp và thử lần thêm lỗi để thấy dòng cũ còn nguyên.

---

[Bài trước · 19. Association và sở hữu](19-association-va-so-huu.md) · [Bài tiếp · 21. Địa chỉ như một giá trị](../04-khoi-tao-doi-tuong/21-dia-chi-nhu-mot-gia-tri.md)
