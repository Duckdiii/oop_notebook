# 26. Hành động nghiệp vụ thay setter

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Kho còn 5 món, nhưng nhân viên vừa nhận một yêu cầu xuất 6 món.

## Ví dụ từng bước

1. **Bắt đầu.** Nhập 8 món rồi xuất 3, tồn còn 5.
2. **Xử lý.** dispatch(6) kiểm số lượng và tồn hiện có trước khi trừ.
3. **Kết quả.** Lệnh bị từ chối, tồn vẫn là 5.

**Hiểu theo cách này.** Đóng gói tốt là cho gọi “nhập” và “xuất” để đối tượng giữ luật, thay vì cho gán thẳng số tồn.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Tồn 5, yêu cầu xuất 6"] --> B["So lượng xuất với tồn"]
    B --> C["Từ chối, tồn vẫn 5"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Kiểm thử thao tác nhập và xuất kho, bao gồm việc xuất quá tồn giữ nguyên số lượng.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Kho còn 5 món và bạn muốn xuất 6. **Đóng gói** ở đây là cho gọi `receive` để nhập và `dispatch` để xuất. Đối tượng kho tự kiểm mỗi yêu cầu. Caller không cần tính số tồn mới rồi gán trực tiếp.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Trong sơ đồ, 6 đi qua phép so với 5 trước khi trừ. Vì không đủ, lệnh báo lỗi và tồn giữ 5. Nhập và xuất đều đòi số lượng dương, nhưng chỉ xuất phải kiểm tồn đủ.

### Khi áp dụng

Một setter chỉ kiểm số cuối không âm có thể ngăn vài giá trị sai, nhưng vẫn không biết đây là nhập, xuất hay chỉnh do kiểm kê. Nếu cần kiểm kê, đặt tên riêng cho thao tác và nêu ai được dùng.

Với kho dùng chung, phải kiểm và ghi trong cùng ranh giới. Nếu hai đơn cùng nhìn thấy 5 rồi cùng lấy 4, kiểm trên hai bản đọc riêng sẽ không tránh được bán quá tồn.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao sau xuất thất bại cần đọc lại tồn?

**Đáp án.** Để kiểm cả hợp đồng lỗi: thao tác thông báo bị từ chối và dữ liệu cũ vẫn nguyên.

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
