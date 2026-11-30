# 75. Khóa băm và giá trị thay đổi

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bạn lưu một mục trong map bằng mã 1, rồi sửa mã của chính đối tượng khóa thành 2.

## Ví dụ từng bước

1. **Bắt đầu.** Chèn mục với MutableKey khi id còn 1.
2. **Xử lý.** Sau khi sửa id, hashCode thay đổi. Map tra theo vị trí phù hợp với mã mới.
3. **Kết quả.** get không tìm được nhưng size vẫn bằng 1. Dùng khóa bất biến thì tra và xóa được.

**Hiểu theo cách này.** Khóa băm phải giữ ổn định các trường dùng trong equals và hashCode khi đã nằm trong map.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Map có một mục, khóa id 1"]
    A --> B["Sửa khóa thành id 2: mã băm đổi<br/>Tra không thấy, size vẫn 1"]
    A --> C["Khóa bất biến: tra và xóa được"]
    B ~~~ C

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tái hiện lookup thất bại sau khi khóa băm đổi, rồi chứng minh đọc và xóa bằng khóa bất biến hoạt động.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

`HashMap` dùng `hashCode()` để định vị nơi tìm khóa, rồi dùng `equals()` để nhận ra khóa bằng nhau. Nếu mã định danh của khóa đổi sau khi thêm, cách tra có thể dẫn sang vị trí khác với nơi mục đã được lưu.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Ở nhánh khóa có thể đổi, thêm mục khi mã là 1 rồi sửa thành 2. Tra lại không thấy dù kích thước của map vẫn là 1. Nhánh khóa ổn định cho thấy vẫn có thể đọc hoặc xóa mục theo cùng giá trị khóa.

### Khi áp dụng

Chọn dữ liệu bất biến cho các trường tham gia `equals()` và `hashCode()`, chẳng hạn một ID. Các đối tượng bằng nhau phải có cùng mã băm. Mã băm giống nhau vẫn có thể thuộc hai đối tượng khác nhau.

Khi cần đổi khóa về mặt nghiệp vụ, xóa mục theo khóa cũ trước rồi thêm lại với khóa mới. Nếu chỉ đổi thông tin hiển thị, cân nhắc để phần đó trong giá trị của map.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao map còn 1 mục mà tra khóa vừa sửa lại không thấy?

**Đáp án.** Mục được lưu theo mã băm cũ. Lần tra sau dùng mã băm tính từ khóa đã đổi.

## Tình huống thực tế

Cache gắn nhãn khách theo mã. Nếu sửa mã trên object đã làm khóa, bản ghi cũ vẫn nằm trong cache nhưng khó tìm lại.

## Thực hành

Tái hiện với khóa mutable rồi chuyển sang khóa bất biến. Kiểm tra lookup và remove hoạt động. [Bài tham khảo 75](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/75-hash-key-mutation)

## Lời giải Java từng bước

1. Tạo khóa mutable có hash thay đổi và dùng nó trong `HashMap`.
2. Sửa khóa sau khi chèn để quan sát việc tìm kiếm thất bại.
3. Thay bằng `record` bất biến và kiểm tra đọc, xóa bằng khóa tương đương.

[Mã Java](vi-du-java/Lesson075.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson075.java` từ thư mục gốc.

## Lỗi thường gặp

Cho trường mutable tham gia hashCode sẽ đổi vị trí logic của khóa. Dùng một khóa bất biến hoặc xóa theo khóa cũ trước khi đổi.

---

[Bài trước · 74. Vòng đời tài nguyên](74-vong-doi-tai-nguyen.md) · [Bài tiếp · 76. Fail fast và đầu vào tương thích](../05-xu-ly-loi-va-refactoring/76-fail-fast-va-dau-vao-tuong-thich.md)
