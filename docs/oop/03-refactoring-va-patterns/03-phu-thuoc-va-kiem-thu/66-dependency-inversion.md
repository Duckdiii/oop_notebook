# 66. Dependency Inversion

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bạn muốn thay nhà cung cấp thông báo mà không kéo thư viện của họ vào lớp đặt đơn.

## Ví dụ từng bước

1. **Bắt đầu.** Ứng dụng định nghĩa NotificationPort để báo đơn đã xác nhận.
2. **Xử lý.** OrderService gọi cổng đó. MemoryAdapter triển khai cổng để ghi mã đơn vào bộ nhớ.
3. **Kết quả.** Xác nhận A tạo một mục A. Tính phí riêng vẫn chạy mà không gửi thông báo.

**Hiểu theo cách này.** Đảo ngược phụ thuộc là đặt hợp đồng ở phía nghiệp vụ cần dùng. Adapter bên ngoài tuân theo hợp đồng ấy.

## Sơ đồ minh họa

`OrderService` khai báo điều cần gọi qua `NotificationPort`. `MemoryAdapter` thực hiện cổng. Vì vậy lớp nghiệp vụ phụ thuộc hợp đồng của chính ứng dụng, còn adapter mang chi tiết gửi vào triển khai.

```mermaid
classDiagram
    class OrderService {
        +fee(amount) int
        +confirm(id)
    }
    class NotificationPort {
        <<interface>>
        +orderConfirmed(id)
    }
    class MemoryAdapter {
        +orderConfirmed(id)
    }
    OrderService --> "1" NotificationPort : gọi qua cổng
    NotificationPort <|.. MemoryAdapter
```

## Mục tiêu học

Cho nghiệp vụ phụ thuộc cổng thông báo do nó định nghĩa và kiểm phép tính bằng mã không gọi adapter.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

DIP, nguyên tắc đảo chiều phụ thuộc, giữ logic quan trọng dựa vào một hợp đồng mà nó cần. `OrderService` cần gửi xác nhận nhưng có thể nói qua `NotificationPort`. Lớp gửi cụ thể, chẳng hạn bộ ghi vào bộ nhớ, nhận nhiệm vụ triển khai hợp đồng đó.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, `OrderService` gọi cổng. `MemoryAdapter` triển khai cổng và có thể được truyền vào dịch vụ. Tính phí cho 200 cho kết quả 20 mà chưa gửi thông báo. Khi xác nhận `A`, bộ nhớ mới ghi `A`.

### Khi áp dụng

Dependency injection, tức truyền phụ thuộc từ bên ngoài, là một cách lắp đối tượng triển khai vào dịch vụ. DIP là quyết định xem mã nghiệp vụ biết đến kiểu nào. Vẫn có thể dùng constructor để truyền một lớp cụ thể và giữ phụ thuộc vào lớp đó.

Đặt ở cổng những gì nghiệp vụ cần, ví dụ gửi xác nhận đơn. Mã chọn gửi qua email hay lưu bộ nhớ nằm ở nơi cấu hình chương trình.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu đổi bộ gửi từ bộ nhớ sang email, đoạn tính phí phải sửa ở đâu?

**Đáp án.** Công thức giữ nguyên. Thay đối tượng triển khai `NotificationPort` ở chỗ lắp ghép.

## Tình huống thực tế

Hệ thống thêm nhà cung cấp gửi thông báo mới, trong khi cách tính phí và lúc xác nhận đơn vẫn thuộc ứng dụng.

## Thực hành

Tách cổng gửi thông báo khỏi SDK. Biên dịch phần tính giá khi chưa có thư viện SDK. [Bài tham khảo 66](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/66-dependency-inversion)

## Lời giải Java từng bước

1. Để lõi khai báo `NotificationPort` theo điều nó cần.
2. Cho adapter triển khai cổng và tiêm cổng lúc lắp ghép.
3. Kiểm tra tính phí riêng và xác nhận chỉ phụ thuộc hợp đồng gửi.

[Mã Java](vi-du-java/Lesson066.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson066.java` từ thư mục gốc.

## Lỗi thường gặp

Đặt interface cạnh SDK nhưng vẫn mang kiểu SDK vào cổng khiến lõi phụ thuộc hạ tầng. Định nghĩa tham số theo ngôn ngữ của use case.

---

[Bài trước · 65. Factory Method](../02-mau-thiet-ke-mo-rong/65-factory-method.md) · [Bài tiếp · 67. Clock injection](67-clock-injection.md)
