# 64. Null Object

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một lượt checkout thử nghiệm cần giao hàng, nhưng không cần ghi log.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo Checkout có phương thức pickup với Logger.NONE.
2. **Xử lý.** finish() vẫn gọi info() như bình thường. Logger.NONE nhận lời gọi rồi bỏ qua việc ghi.
3. **Kết quả.** Kết quả vẫn là pickup. Nếu thiếu phương thức giao, constructor vẫn báo lỗi.

**Hiểu theo cách này.** Null Object là một đối tượng có sẵn hành vi trung tính. Chỉ dùng khi không làm gì là lựa chọn hợp lệ.

## Sơ đồ minh họa

`Logger.NONE` dùng cùng interface với logger thực và bỏ qua thao tác ghi. Kiểm tra phương thức giao hàng nằm ở constructor của `Checkout` và vẫn áp dụng với logger trung tính.

```mermaid
---
config:
  flowchart:
    nodeSpacing: 16
    rankSpacing: 32
    wrappingWidth: 90
    padding: 7
---
flowchart TD
    A["Tạo Checkout"]
    A --> E["Kiểm phương thức giao: thiếu thì báo lỗi"]
    E -->|Có phương thức giao| F["finish gọi logger.info"]
    F --> N["Logger.NONE bỏ qua ghi log<br/>Logger thật ghi thông tin"]
    N --> R["Trả phương thức giao"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    R ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Dùng logger trung tính khi ghi log là tùy chọn và vẫn kiểm được dữ liệu bắt buộc khi tạo checkout.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Null Object là đối tượng làm hành vi trung tính khi một vai trò có thể vắng mặt. `Logger.NONE` nhận lời gọi ghi log nhưng không ghi gì. Nhờ vậy đường nghiệp vụ gọi logger bình thường, dù cấu hình có bật log hay không.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Đọc hai trường hợp trên sơ đồ theo ý nghĩa của dữ liệu. Nhánh logger có thể thay bằng đối tượng rỗng. Nhánh phương thức giao hàng cần một lựa chọn hợp lệ. Tự nhận hàng là một phương thức rõ ràng, còn thiếu phương thức làm yêu cầu bị từ chối.

### Khi áp dụng

Null Object hữu ích khi hợp đồng cho phép việc bỏ qua có nghĩa rõ ràng và không đổi kết quả nghiệp vụ. Hãy đặt tên kiểu như `NONE` để thấy lựa chọn đó ngay tại chỗ cấu hình.

Một ô bắt buộc chưa được điền cần lỗi hoặc phản hồi yêu cầu bổ sung. Nếu tự nhận hàng là lựa chọn mong muốn, biểu diễn nó như một chính sách thật để giữ ngữ nghĩa của đơn hàng.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao `Logger.NONE` phù hợp còn một đơn hàng thiếu phương thức giao bị từ chối?

**Đáp án.** Ghi log là tùy chọn trong ví dụ. Đơn phải có lựa chọn giao hoặc nhận thì mới xác định được cách xử lý.

## Tình huống thực tế

Một bài kiểm thử checkout chỉ quan tâm kết quả, nên có thể dùng logger không ghi gì. Phương thức giao vẫn cần có để xử lý đơn.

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
