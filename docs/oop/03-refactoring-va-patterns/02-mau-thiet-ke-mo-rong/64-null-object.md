# 64. Null Object

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một triển khai trung tính hữu ích khi hành vi trống là hợp lệ. Dữ liệu bắt buộc bị thiếu cần được báo rõ.

## Mục tiêu học

Dùng logger trung tính khi ghi log là tùy chọn và vẫn kiểm được dữ liệu bắt buộc khi tạo checkout.

## Lý thuyết

Null Object là một triển khai hợp đồng với hành vi trung tính khi chức năng vắng mặt được chấp nhận. Logger bỏ qua tin nhắn cho phép caller gọi `info` bình thường và tránh lặp kiểm null. Công dụng trung tính phải có ý nghĩa trong miền.

Trong checkout, việc không ghi log có thể hợp lệ, nhưng thiếu phương thức giao là dữ liệu cấu hình lỗi. Chọn triển khai trung tính cho dependency tùy chọn và bảo vệ dữ liệu bắt buộc tại constructor.

Với chức năng quan trọng như ghi kiểm toán bắt buộc, triển khai im lặng có thể che lỗi vận hành. Xác định rõ khi nào hành vi trống được phép và kiểm cấu hình để tránh vô tình lắp Null Object ở môi trường thật.

### Cơ chế và hợp đồng

Null Object tạo một giá trị hợp lệ khi thao tác trung tính có ý nghĩa. `Logger.NONE` do nothing và caller vẫn dùng hợp đồng gửi log. Giá trị này khác với lỗi cấu hình hoặc trường hợp chưa biết cần quyết định trước khi hành động.

### Đối chiếu thiết kế

So `Optional<Customer>` khi kết quả có thể thiếu với `Logger.NONE` khi chế độ tắt log là hợp lệ. Optional đẩy lựa chọn xử lý vắng mặt tới nơi hiểu nó. Null Object gom hành vi trung tính tại chính object. Khi việc bỏ thao tác có hậu quả, ưu tiên báo trạng thái thiếu rõ ràng.

### Tự kiểm lý thuyết

**Câu hỏi.** Có nên thay cổng thanh toán chưa cấu hình bằng gateway im lặng trả thành công không?

**Đáp án.** Không. Thành công là tác dụng nghiệp vụ thật. Thiếu cổng phải được phát hiện trước khi khẳng định đã thu tiền.

## Tình huống thực tế

Một bài kiểm thử checkout chỉ quan tâm kết quả, nên có thể dùng logger không ghi gì. Phương thức giao vẫn cần có để xử lý đơn.

## Sơ đồ minh họa

`Logger.NONE` dùng cùng interface với logger thực và bỏ qua thao tác ghi. Kiểm tra phương thức giao hàng nằm ở constructor của `Checkout` và vẫn áp dụng với logger trung tính.

```mermaid
flowchart LR
    C["Tạo Checkout"] --> V{"Có phương thức giao?"}
    V -->|Không| E["Từ chối cấu hình"]
    V -->|Có| F["finish gọi logger.info"]
    F -->|Logger.NONE| N["Bỏ qua ghi log"]
    F -->|Logger có cài đặt ghi| L["Ghi thông tin"]
    N --> R["Trả phương thức giao"]
    L --> R
```

## Thực hành

Dùng logger trống trong test. Vẫn báo lỗi nếu thiếu phương thức giao hàng bắt buộc. [Bài tham khảo 64](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/64-null-object)

## Lời giải Java từng bước

1. Cho logger có triển khai trung tính để caller vẫn gọi được một cách thống nhất.
2. Giữ phương thức giao hàng là dữ liệu bắt buộc trong constructor.
3. Thử logger trống và kiểm tra constructor vẫn báo khi thiếu phương thức giao.

[Mã Java](vi-du-java/Lesson064.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/02-mau-thiet-ke-mo-rong/vi-du-java/Lesson064.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng Null Object cho dữ liệu bắt buộc che mất cấu hình sai. Chỉ dùng triển khai trung tính khi không làm gì là một hành vi hợp lệ.

---

[Bài trước · 63. Decorator](63-decorator.md) · [Bài tiếp · 65. Factory Method](65-factory-method.md)
