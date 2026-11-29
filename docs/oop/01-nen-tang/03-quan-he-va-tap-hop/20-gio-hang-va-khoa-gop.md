# 20. Giỏ hàng và khóa gộp

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

SKU có thể làm khóa gộp dòng. Cùng SKU khác giá cần quy tắc rõ để tổng tiền xác định.

## Mục tiêu học

Gộp số lượng cho SKU cùng giá và kiểm tra trường hợp cùng SKU nhưng giá khác bị từ chối.

## Lý thuyết

Khóa gộp quyết định hai lần thêm có đại diện cùng một dòng giỏ hay không. SKU nhận diện sản phẩm, còn đơn giá có thể thay đổi giữa các lần thêm. Mô hình cần quy định hai giá khác nhau có cùng dòng được không.

Ví dụ giữ một dòng mỗi SKU và chỉ gộp nếu giá giống. Hàm hợp nhất tính số lượng mới bằng `Math.addExact` và tạo `Line` mới. Nếu quy tắc giá thất bại, map giữ mapping cũ.

Thêm 2 rồi 3 món cùng giá tạo số lượng 5. Thêm một món với cùng SKU nhưng giá mới bị từ chối. Một hệ thống khác có thể dùng khóa gồm cả SKU và giá để giữ hai dòng tách biệt.

### Cơ chế và hợp đồng

Giỏ hàng tổng hợp của tầng nền tảng cần rõ ít nhất SKU, số lượng, đơn giá và quy tắc gộp. Quyết định khóa là SKU hay cặp (SKU, đơn giá) xuất phát từ chính sách giá. Quyết định đó ảnh hưởng cả thêm hàng, xóa hàng và cách hiển thị.

### Đối chiếu thiết kế

Map giúp tìm dòng theo khóa thay vì duyệt danh sách. Khi báo tiền, mỗi dòng lấy số lượng × giá đã lưu rồi mới tổng hợp. Nếu nghiệp vụ cho cập nhật theo giá mới, cần báo chênh lệch và kiểm không giữ nhầm giá ở bước chốt. Một màn hình có thể hiển thị hai đợt giá như hai dòng riêng.

### Tự kiểm lý thuyết

**Câu hỏi.** Thêm một SKU giá cũ rồi cùng SKU giá mới trong bản Java này thì có mất dòng cũ không?

**Đáp án.** Không. Quy tắc từ chối giá xung đột được kiểm trong bước gộp, trước khi thay mapping.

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
