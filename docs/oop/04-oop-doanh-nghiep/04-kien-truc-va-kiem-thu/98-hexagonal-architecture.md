# 98. Hexagonal Architecture

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Lõi định nghĩa use case và cổng cần dùng. Adapter chuyển dữ liệu từ HTTP, DB hoặc bộ nhớ mà không kéo framework vào miền.

## Mục tiêu học

Định nghĩa cổng vào và cổng lưu cho use case, rồi chạy cùng quy tắc số lượng qua lời gọi trực tiếp và adapter nhận request.

## Lý thuyết

Kiến trúc lục giác đặt ứng dụng và miền ở phía trong. Port định nghĩa hợp đồng đi qua ranh giới theo mục đích. Adapter vào chuyển HTTP hoặc dữ liệu nhập thành lệnh. Adapter ra triển khai cách lưu hoặc gọi dịch vụ ngoài.

Ví dụ cả lời gọi trực tiếp và `RequestAdapter` đều đi qua `PlaceOrder`. Use case kiểm số lượng rồi gọi cổng `Orders`. Đổi triển khai lưu trữ không cần kéo HTTP, SQL hay framework vào quy tắc số lượng.

Điểm quan trọng là hướng phụ thuộc giữa hợp đồng và cài đặt. Cấu trúc thư mục chỉ hỗ trợ đọc, còn biên được chứng minh khi core chạy test mà không cần hạ tầng và các adapter tuân đúng hợp đồng.

### Cơ chế và hợp đồng

Cổng vào nêu use case cho actor như đặt đơn. Cổng ra nêu khả năng ứng dụng cần từ bên ngoài như lưu đơn. Adapter HTTP và CLI chuyển dữ liệu vào cùng một cổng vào. Adapter SQL và bộ nhớ triển khai cổng ra. Hướng mã nguồn của adapter quay về hợp đồng ứng dụng.

### Đối chiếu thiết kế

Việc đặt tên thư mục domain hay adapter chưa đủ chứng minh kiến trúc. Thử biên dịch hoặc chạy core với adapter bộ nhớ, kiểm core không import framework. Test adapter xác nhận việc parse, ánh xạ lỗi và lưu dữ liệu theo hợp đồng. Cấu hình lắp cụ thể nằm ngoài core.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu chuyển HTTP từ framework A sang B, phần nào cần đổi trước tiên?

**Đáp án.** Adapter vào và cấu hình lắp ghép. Nếu ngữ nghĩa use case giữ nguyên, hợp đồng đặt đơn và luật số lượng có thể tiếp tục dùng.

Đọc thêm. [Hexagonal Architecture của Alistair Cockburn](https://alistair.cockburn.us/hexagonal-architecture)

## Tình huống thực tế

Hệ thống nhận đơn từ HTTP và từ một tác vụ nhập liệu. Hai lối vào cần áp dụng cùng quy tắc số lượng trước khi lưu.

## Sơ đồ minh họa

Mũi tên đi từ nơi dùng đến hợp đồng. `RequestAdapter` gọi cổng vào `PlaceOrder`. Use case triển khai cổng này và dùng cổng ra `Orders`. Cài đặt ra trong ví dụ là tham chiếu phương thức `storage::put`.

```mermaid
classDiagram
    class RequestAdapter {
        post(id, quantity)
    }
    class PlaceOrder {
        <<interface>>
        +place(id, quantity)
    }
    class PlaceOrderUseCase {
        +place(id, quantity)
    }
    class Orders {
        <<interface>>
        +save(id, quantity)
    }
    class MemoryAdapter
    RequestAdapter --> PlaceOrder : cổng vào
    PlaceOrder <|.. PlaceOrderUseCase
    PlaceOrderUseCase --> Orders : cổng ra
    Orders <|.. MemoryAdapter
    note for MemoryAdapter "Trong Java: storage::put"
```

## Thực hành

Chạy use case qua adapter bộ nhớ, rồi lập thiết kế adapter HTTP sử dụng cùng hợp đồng. [Bài tham khảo 98](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/98-hexagonal)

## Lời giải Java từng bước

1. Định nghĩa cổng vào `PlaceOrder`, use case và cổng ra `Orders`.
2. Gắn adapter bộ nhớ với cổng ra và adapter request mỏng với cổng vào.
3. Gọi use case qua hai đường và xác nhận cả hai áp dụng cùng luật số lượng.

[Mã Java](vi-du-java/Lesson098.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/04-kien-truc-va-kiem-thu/vi-du-java/Lesson098.java` từ thư mục gốc.

## Lỗi thường gặp

Cho adapter quyết định quy tắc số lượng sẽ tạo lối gọi bỏ qua kiểm tra. Để adapter chuyển dữ liệu và giữ luật trong use case hoặc miền.

---

[Bài trước · 97. Saga và bù trừ](../03-nhat-quan-va-tich-hop/97-saga-va-bu-tru.md) · [Bài tiếp · 99. Kiểm thử miền, adapter và luồng](99-kiem-thu-mien-adapter-va-luong.md)
