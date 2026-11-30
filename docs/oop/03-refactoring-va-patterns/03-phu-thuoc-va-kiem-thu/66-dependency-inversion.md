# 66. Dependency Inversion

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Quy tắc nghiệp vụ định nghĩa cổng theo nhu cầu của nó. Adapter bên ngoài triển khai cổng đó.

## Mục tiêu học

Cho nghiệp vụ phụ thuộc cổng thông báo do nó định nghĩa và kiểm phép tính bằng mã không gọi adapter.

## Lý thuyết

Dependency Inversion nói về hướng phụ thuộc giữa chính sách và chi tiết. Logic nghiệp vụ khai báo cổng theo điều nó cần, rồi chi tiết hạ tầng triển khai cổng. Khi đó core không cần nhập kiểu của SDK hoặc database.

`OrderService` gọi `NotificationPort.orderConfirmed(id)`. Adapter bộ nhớ chuyển hành vi thành danh sách đã gửi, adapter thật có thể dịch lời gọi thành request khác. Lắp ghép dependency nằm ngoài core.

Dependency injection là cách đưa triển khai vào, còn Dependency Inversion quyết định hợp đồng thuộc về đâu và mang ngôn ngữ nào. Chỉ thêm interface mang nguyên kiểu dữ liệu của SDK vẫn giữ phụ thuộc từ core vào chi tiết.

### Cơ chế và hợp đồng

DIP là hướng mũi tên phụ thuộc trong mã nguồn. Tầng quy tắc định nghĩa `NotificationPort` bằng kiểu dữ liệu nghiệp vụ. Adapter import cổng và chuyển sang SDK. Trong thời gian chạy core gọi adapter qua interface, dù trong mã adapter mới phụ thuộc kiểu của core.

### Đối chiếu thiết kế

Đặt interface lớn chứa `query(sql)` vẫn khiến core biết SQL. Cổng nên đặt theo câu hỏi ứng dụng như tìm đơn hoặc báo đã xác nhận. Tiêm triển khai là kỹ thuật lắp ghép. Đảo hướng phụ thuộc là quyết định về ai sở hữu hợp đồng và loại dữ liệu nào đi qua.

### Tự kiểm lý thuyết

**Câu hỏi.** Một lớp core nhận interface qua constructor, nhưng tham số interface là đối tượng từ SDK. Đã đạt DIP đầy đủ chưa?

**Đáp án.** Chưa. Core vẫn cần kiểu SDK. Ánh xạ sang dữ liệu của core ở adapter.

## Tình huống thực tế

Hệ thống thêm nhà cung cấp gửi thông báo mới, trong khi cách tính phí và lúc xác nhận đơn vẫn thuộc ứng dụng.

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
