# 93. Bounded Context

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bên đặt hàng biết giá bán. Kho chỉ cần biết sản phẩm nào và cần giữ bao nhiêu.

## Ví dụ từng bước

1. **Bắt đầu.** Ordering tạo yêu cầu với mã đơn, SKU A và số lượng.
2. **Xử lý.** Inventory đọc yêu cầu giữ hàng, rồi tự kiểm tồn. Giá bán vẫn ở phía đặt hàng.
3. **Kết quả.** Kho có 4 món nên yêu cầu 5 bị chặn, còn yêu cầu 4 có thể được nhận.

**Hiểu theo cách này.** Bounded Context là phạm vi mà một mô hình có cùng nghĩa. Hai phạm vi trao đổi ít dữ liệu đủ để làm việc chung.

## Sơ đồ minh họa

Mỗi ngữ cảnh giữ mô hình phục vụ quy tắc của mình. Bên đặt hàng gửi `ReservationRequested` gồm mã đơn, SKU và số lượng. Kho kiểm tồn mà không cần biết đơn giá hoặc cấu trúc dòng hàng.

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
    subgraph Sales["Đặt hàng"]
        L["Dòng hàng: SKU A, số lượng, giá"] --> A["Ordering.reserve"]
    end
    A --> M["ReservationRequested: mã đơn, SKU A, số lượng"]
    subgraph Stock["Tồn kho"]
        B["Inventory.reserve: còn 4 món"]
        B -->|Yêu cầu 5| X["Từ chối, còn 4"]
        B -->|Yêu cầu 4| Y["Chấp nhận, còn 0"]
    end
    M --> B

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    X ~~~ MobileSpace
    Y ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Vẽ ranh giới đặt hàng và tồn kho, rồi trao đổi yêu cầu giữ hàng bằng mã đơn, SKU và số lượng.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Bounded context là phạm vi mà một nhóm dùng mô hình với ý nghĩa nhất quán. Ordering cần biết giá ở dòng hàng. Inventory cần mã hàng và số lượng để giữ tồn. Hai nhóm có thể nói về cùng đơn bằng dữ liệu khác nhau.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, Ordering phát `ReservationRequested` với mã đơn, mã hàng và số lượng. Inventory nhận thông điệp rồi áp dụng quy tắc của mình. Với tồn kho 4, yêu cầu 5 bị từ chối và yêu cầu 4 có thể được nhận khi kho còn nguyên.

### Khi áp dụng

Thỏa thuận dữ liệu trao đổi ở điểm qua ranh giới. Trong ví dụ, giá vẫn là thông tin của Ordering và Inventory không cần biết. Chọn tên sự kiện theo việc xảy ra hoặc được yêu cầu để bên nhận hiểu đúng trách nhiệm.

Ranh giới này có thể là hai mô-đun trong cùng ứng dụng hoặc hai dịch vụ. Tách cách hiểu và quyền sở hữu dữ liệu trước khi chọn cách triển khai.

### Tự kiểm lý thuyết

**Câu hỏi.** Inventory có cần giá trong `Ordering.Line` để giữ 4 sản phẩm không?

**Đáp án.** Inventory chỉ cần mã đơn, mã hàng và số lượng theo hợp đồng minh họa.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Đặt hàng quản lý giá bán, còn tồn kho quản lý số lượng khả dụng. Hai bên phối hợp giữ hàng mà bên tồn kho không cần biết giá.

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
