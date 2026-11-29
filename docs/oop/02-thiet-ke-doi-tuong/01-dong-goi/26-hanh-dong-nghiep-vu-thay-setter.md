# 26. Hành động nghiệp vụ thay setter

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Kho bảo vệ số lượng qua các hành động nhập và xuất. Một setter số lượng bỏ qua lý do nghiệp vụ của thay đổi.

## Mục tiêu học

Kiểm thử thao tác nhập và xuất kho, bao gồm việc xuất quá tồn giữ nguyên số lượng.

## Lý thuyết

Một setter gán trạng thái mới trực tiếp. Một hành động nghiệp vụ mô tả lý do thay đổi cùng tiền điều kiện, ví dụ xuất kho yêu cầu số lượng dương và tồn đủ. Hai đường thay đổi có thể chia sẻ bất biến mà vẫn có quy tắc riêng.

`receive` cộng lượng nhập sau khi xác thực. `dispatch` kiểm đủ hàng trước khi trừ. Đưa logic vào đối tượng sở hữu tồn kho giúp mọi caller gặp cùng quy tắc, kể cả caller không đi qua giao diện nhập liệu.

Giá trị tồn 5 và lệnh xuất 6 cho thấy trường hợp lỗi giữ nguyên trạng thái. Trong kho thật nhiều luồng, đối tượng trong Java chỉ bảo vệ được phạm vi nó kiểm soát. Cần thêm cơ chế ghi có điều kiện hoặc khóa tại kho dùng chung.

### Cơ chế và hợp đồng

Mô tả nhập và xuất như lệnh miền giúp phân biệt cùng một số lượng với hai ý định trái chiều. Nhập đặt hậu điều kiện `tồn mới = tồn cũ + lượng nhập`. Xuất yêu cầu lượng dương và không vượt tồn, rồi mới thay số. Setter có thể chặn số âm nhưng không diễn tả lý do, người thực hiện hay hiệu ứng cần ghi.

### Đối chiếu thiết kế

Nếu cần điều chỉnh do kiểm kê, thêm hành động riêng thay vì lách qua setter. Một bảng lịch sử nhập–xuất có thể ghi mã thao tác và mức thay đổi cùng lần cập nhật tồn. Với nhiều người cùng xuất, khóa tại cơ sở dữ liệu hoặc phép cập nhật có điều kiện mới bảo vệ được số dư dùng chung.

### Tự kiểm lý thuyết

**Câu hỏi.** Một setter kiểm `stock >= 0` thay hoàn toàn lệnh xuất được không?

**Đáp án.** Nó giữ một điều kiện của giá trị cuối nhưng bỏ nghĩa của lệnh và đường tính từ tồn cũ. Caller còn có thể quyết định sai khi dựa trên số tồn đã cũ.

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
