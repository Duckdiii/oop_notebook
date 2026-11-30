# 93. Bounded Context

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Mỗi ngữ cảnh có thuật ngữ và mô hình riêng. Đặt hàng và tồn kho có thể dùng chung SKU nhưng sở hữu các quy tắc khác nhau.

## Mục tiêu học

Vẽ ranh giới đặt hàng và tồn kho, rồi trao đổi yêu cầu giữ hàng bằng mã đơn, SKU và số lượng.

## Lý thuyết

Bounded Context xác định phạm vi trong đó một mô hình và ngôn ngữ có nghĩa nhất quán. Các ngữ cảnh trao đổi qua một hợp đồng rõ. Chúng có thể ở cùng tiến trình hoặc triển khai riêng tùy yêu cầu vận hành.

Trong ví dụ, đặt hàng biết giá bán và số lượng muốn giữ. Tồn kho biết tồn khả dụng và thực hiện giữ theo SKU. Thông điệp mang mã đơn, SKU và số lượng, là đủ cho hợp đồng giữ chỗ trong bài.

Dùng chung một mô hình lớn có thể khiến thay đổi giá kéo theo thay đổi bên kho. Khi thiết kế ranh giới, xác định ai sở hữu dữ liệu, ai công bố hợp đồng và cách phát hiện khi thuật ngữ hai bên đã đổi nghĩa.

### Cơ chế và hợp đồng

Vẽ context map theo mục đích và quyền sở hữu dữ liệu. Đặt hàng biết giá, tồn kho biết lượng khả dụng, giao vận biết mã theo dõi. SKU có thể dùng chung như định danh tích hợp nhưng mỗi bên giữ thuộc tính phục vụ luật của riêng mình.

### Đối chiếu thiết kế

Bounded context có thể là module trong cùng một ứng dụng. Việc chọn triển khai riêng đòi hỏi lý do như triển khai độc lập hoặc tải khác nhau. Giữa context, dùng contract rõ như `ReservationRequested` và xác định trạng thái khi tồn kho từ chối hoặc trả chậm.

### Tự kiểm lý thuyết

**Câu hỏi.** Một microservice có bắt buộc đúng một lớp Product chung với tất cả service khác không?

**Đáp án.** Không. Kiểu Product có thể mang nghĩa khác ở từng context. Chia sẻ hợp đồng tích hợp tối thiểu thay vì ép chung mọi thuộc tính.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Đặt hàng quản lý giá bán, còn tồn kho quản lý số lượng khả dụng. Hai bên phối hợp giữ hàng mà bên tồn kho không cần biết giá.

## Sơ đồ minh họa

Mỗi ngữ cảnh giữ mô hình phục vụ quy tắc của mình. Bên đặt hàng gửi `ReservationRequested` gồm mã đơn, SKU và số lượng. Kho kiểm tồn mà không cần biết đơn giá hoặc cấu trúc dòng hàng.

```mermaid
flowchart LR
    subgraph Sales["Đặt hàng"]
        L["Ordering.Line chứa SKU, số lượng, giá"] --> A["Ordering.reserve"]
    end
    subgraph Stock["Tồn kho"]
        B["Inventory.reserve"] --> W["Tồn khả dụng theo SKU"]
    end
    A --> M["ReservationRequested chứa mã đơn, SKU, số lượng"]
    M --> B
```

## Thực hành

Vẽ hai module, mô tả ý nghĩa SKU và ký kết dữ liệu tối thiểu qua biên. [Bài tham khảo 93](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/93-bounded-context)

## Lời giải Java từng bước

1. Đặt mô hình đặt hàng và tồn kho trong hai phạm vi riêng.
2. Đặt hàng giữ dòng và giá; thông điệp qua biên chỉ gửi mã đơn, SKU và số lượng cần giữ.
3. Tồn kho áp dụng quy tắc tồn khả dụng và thử hai lần giữ vượt và vừa đủ.

[Mã Java](vi-du-java/Lesson093.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson093.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng chung một class Product cho mọi ngữ cảnh dễ kéo quy tắc giá vào kho. Trao đổi hợp đồng hẹp và giữ mô hình riêng ở mỗi bên.

---

[Bài trước · 92. Optimistic concurrency](92-optimistic-concurrency.md) · [Bài tiếp · 94. Anti-corruption Layer](94-anti-corruption-layer.md)
