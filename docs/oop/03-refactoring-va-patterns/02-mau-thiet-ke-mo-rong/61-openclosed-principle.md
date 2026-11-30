# 61. Open–Closed Principle

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Cửa hàng thêm nhận tại quầy miễn phí sau khi đã hỗ trợ giao thường và nhanh.

## Ví dụ từng bước

1. **Bắt đầu.** Dùng cùng đầu vào 3 để báo phí theo ba cách.
2. **Xử lý.** Truyền thêm policy nhận tại quầy. Hàm quote vẫn kiểm dữ liệu rồi gọi policy đã nhận.
3. **Kết quả.** Nhận tại quầy trả 0. Giao thường vẫn 13 và giao nhanh vẫn 26.

**Hiểu theo cách này.** Nguyên lý mở–đóng giúp thêm một cách làm mới ở điểm đã chuẩn bị mà không sửa quy tắc chung.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Phí thường và nhanh"] --> B["Thêm policy nhận tại quầy"]
    B --> C["Phí mới 0, phí cũ giữ nguyên"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Thêm policy phí thứ ba mà không sửa hàm quote và kiểm lại hai kết quả cũ.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

OCP, nguyên tắc mở cho mở rộng, hướng dẫn chọn phần được dự đoán sẽ thay đổi. Với phí vận chuyển, hệ thống dễ có thêm phương án giao. Đặt cách tính mỗi phương án sau một hợp đồng chung giúp thêm một lựa chọn mà giữ luồng báo giá đang dùng.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Trên sơ đồ, nơi gọi `quote(3)` đi qua hợp đồng chính sách. Chính sách thường trả 13, giao nhanh trả 26, tự nhận trả 0. Các nhánh khác nhau ở công thức, còn phía gọi chỉ cần cách yêu cầu một báo giá.

### Khi áp dụng

Khi thêm chính sách, vẫn có thể cần đăng ký nó hoặc sửa cấu hình nơi lắp ghép. Điểm chính là tránh chèn thêm điều kiện vào mọi lần tính phí có sẵn.

Nếu yêu cầu đổi công thức của mọi phương án, đó là thay đổi quy tắc chung và có thể cần sửa mã chung. Chọn chỗ mở rộng dựa vào loại thay đổi lặp lại trong dự án.

### Tự kiểm lý thuyết

**Câu hỏi.** Thêm giao hẹn giờ nên đặt quy tắc phí ở đâu?

**Đáp án.** Trong một chính sách mới theo cùng hợp đồng, rồi lắp chính sách vào chỗ chọn phương án.

## Tình huống thực tế

Cửa hàng thêm hình thức nhận tại quầy miễn phí bên cạnh giao thường và giao nhanh, trong khi các công thức cũ vẫn áp dụng.

## Thực hành

Thêm loại phí thứ ba và đếm tệp cần sửa. Kiểm tra hai loại cũ giữ kết quả. [Bài tham khảo 61](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/61-open-closed)

## Lời giải Java từng bước

1. Đặt công thức phí sau `FeePolicy`.
2. Để `quote` kiểm tra đầu vào và chuyển việc tính sang policy.
3. Thêm loại miễn phí chỉ bằng policy mới và thử lại hai loại cũ.

[Mã Java](vi-du-java/Lesson061.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/02-mau-thiet-ke-mo-rong/vi-du-java/Lesson061.java` từ thư mục gốc.

## Lỗi thường gặp

Đoán trước mọi biến thể rồi tạo nhiều extension point làm khó đọc. Tách hợp đồng ở điểm đã có biến thể cụ thể và giữ kiểm thử cũ.

---

[Bài trước · 60. Law of Demeter](../01-trach-nhiem-va-gan-ket/60-law-of-demeter.md) · [Bài tiếp · 62. Handler registry](62-handler-registry.md)
