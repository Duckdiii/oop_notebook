# 98. Hexagonal Architecture

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một đơn có thể đi vào từ lời gọi Java trực tiếp hoặc từ biên nhận yêu cầu.

## Ví dụ từng bước

1. **Bắt đầu.** Truyền số lượng 2 trực tiếp, hoặc gửi chuỗi 3 qua RequestAdapter.
2. **Xử lý.** Adapter chuyển chuỗi sang số rồi gọi cùng cổng đặt đơn. Use case kiểm số lượng và gọi cổng lưu.
3. **Kết quả.** Cả hai lối vào đều lưu được dữ liệu hợp lệ và chặn số lượng 0.

**Hiểu theo cách này.** Port là hợp đồng để đi vào hoặc đi ra ứng dụng. Adapter đổi cách giao tiếp bên ngoài cho khớp hợp đồng đó.

## Sơ đồ minh họa

Mũi tên đi từ nơi dùng đến hợp đồng. `RequestAdapter` gọi cổng vào `PlaceOrder`. Use case triển khai cổng này và dùng cổng ra `Orders`. Cài đặt ra trong ví dụ là tham chiếu phương thức `storage::put`.

```mermaid
---
config:
  class:
    padding: 6
    dividerMargin: 5
    hideEmptyMembersBox: true
    nodeSpacing: 16
    rankSpacing: 38
---
classDiagram
    class RequestAdapter {
        post(id, quantity)
    }
    class PlaceOrder {
        <<interface>>
        +place(id, quantity)
    }
    class PlaceOrderUseCase
    class Orders {
        <<interface>>
        +save(id, quantity)
    }
    class MemoryAdapter
    RequestAdapter --> PlaceOrder : cổng vào
    PlaceOrder <|.. PlaceOrderUseCase
    PlaceOrderUseCase --> Orders : cổng ra
    Orders <|.. MemoryAdapter
```

## Mục tiêu học

Định nghĩa cổng vào và cổng lưu cho use case, rồi chạy cùng quy tắc số lượng qua lời gọi trực tiếp và adapter nhận request.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Trong kiến trúc hexagonal, port là hợp đồng mà lõi ứng dụng công bố hoặc cần dùng. Adapter là phần nối hợp đồng đó với bên ngoài. `PlaceOrder` là cổng vào của ca đặt đơn. `Orders` là cổng ra mà lõi dùng để lưu.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Lần từ `RequestAdapter` vào `PlaceOrderUseCase`: adapter chuyển chuỗi số lượng `3` thành số. Gọi trực tiếp với 2 và gọi qua adapter với 3 cùng dùng quy tắc đặt đơn, nên cả hai đường đều từ chối số 0. Khi hợp lệ, cổng ra dẫn tới bộ lưu.

### Khi áp dụng

Tách chuyển đổi dữ liệu giao tiếp khỏi kiểm tra nghiệp vụ. Adapter có thể báo chuỗi không chuyển được thành số. Lõi kiểm tra số lượng dương để giữ quy tắc cho cả giao diện web lẫn lời gọi trực tiếp.

Cổng lưu diễn đạt điều ca sử dụng cần. Bộ lưu triển khai hợp đồng và được truyền vào, ví dụ `storage::put`. Nhờ vậy lớp lõi có thể biên dịch và kiểm thử mà không nhập kiểu của SDK lưu trữ.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu thêm một adapter nhận lệnh từ CLI, đặt quy tắc cấm số 0 ở đâu?

**Đáp án.** Giữ nó ở lõi. Adapter CLI chỉ đọc tham số và chuyển sang kiểu mà cổng vào nhận.

Đọc thêm. [Hexagonal Architecture của Alistair Cockburn](https://alistair.cockburn.us/hexagonal-architecture)

## Tình huống thực tế

Hệ thống nhận đơn từ HTTP và từ một tác vụ nhập liệu. Hai lối vào cần áp dụng cùng quy tắc số lượng trước khi lưu.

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
