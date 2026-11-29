# 26. Hành động nghiệp vụ thay setter

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Kho bảo vệ số lượng qua các hành động nhập và xuất. Một setter số lượng bỏ qua lý do nghiệp vụ của thay đổi.

## Mục tiêu học

Kiểm thử thao tác nhập và xuất kho, bao gồm việc xuất quá tồn giữ nguyên số lượng.

## Tình huống thực tế

Nhân viên kho quét nhập tám sản phẩm và lấy ba sản phẩm để soạn đơn. Một yêu cầu lấy sáu chiếc phải bị từ chối khi chỉ còn năm.

## Thực hành

Nhập 8, xuất 3 rồi yêu cầu xuất 6. Kiểm tra còn 5 và ghi rõ lỗi. [Bài tham khảo 26](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/26-inventory-item)

## Lời giải Java từng bước

1. Giữ tồn kho trong một trường riêng.
2. Chỉ cập nhật qua `receive` và `dispatch`, kiểm tra thiếu hàng trước khi trừ.
3. Sau nhập 8, xuất 3 và thử xuất 6, tồn kho vẫn là 5.

[Mã Java](vi-du-java/Lesson026.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson026.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng setStock để sửa số lượng bỏ qua ý nghĩa nhập hoặc xuất. Đặt kiểm tra số lượng dương và tồn khả dụng ngay trong các hành động.

---

[Bài trước · 25. Registry](../../01-nen-tang/04-khoi-tao-doi-tuong/25-registry.md) · [Bài tiếp · 27. Value object và kiểm tra đầu vào](27-value-object-va-kiem-tra-dau-vao.md)
