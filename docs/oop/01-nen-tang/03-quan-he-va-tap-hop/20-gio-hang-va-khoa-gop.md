# 20. Giỏ hàng và khóa gộp

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

SKU có thể làm khóa gộp dòng. Cùng SKU khác giá cần quy tắc rõ để tổng tiền xác định.

## Mục tiêu học

Gộp số lượng cho SKU cùng giá và kiểm tra trường hợp cùng SKU nhưng giá khác bị từ chối.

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
