# 95. CQRS ở mức đơn giản

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Màn hình cần một dòng tóm tắt mỗi đơn. Luồng ghi cần biết nhiều hơn để kiểm đơn hợp lệ.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo đơn A có các dòng tổng 100.
2. **Xử lý.** Ghi Order rồi làm mới bảng đọc OrderRow. page() đọc bảng tóm tắt.
3. **Kết quả.** Trước khi làm mới, trang có thể trống. Sau đó trang trả mã A cùng tổng 100.

**Hiểu theo cách này.** CQRS tách cách biểu diễn để ghi khỏi cách biểu diễn để đọc. Hai phần có thể vẫn dùng cùng kho.

## Sơ đồ minh họa

Luồng ghi lưu `Order` và luồng đọc trả `OrderRow`. Trong ví dụ, `refreshProjection()` được gọi rõ ràng, nên trang có thể tạm rỗng sau `place()`. Đường đọc gọi projection bằng một lần `page()`.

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
    C["place ghi Order A, tổng 100"] --> W["Mô hình ghi: danh sách Order"]
    W --> R["refreshProjection"]
    R --> P["Mô hình đọc: OrderRow"]
    Q["page đọc OrderRow"] --> P
    P -->|Trước khi làm mới| E["Trang trống"]
    P -->|Sau khi làm mới| A["Trang có A, tổng 100"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    E ~~~ MobileSpace
    A ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tách lệnh đặt khỏi truy vấn trang, kiểm projection có độ trễ và mỗi lần tải trang chỉ gọi một lượt đọc.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

CQRS tách mô hình xử lý lệnh khỏi mô hình phục vụ truy vấn. Lệnh làm việc với `Order` để giữ quy tắc ghi. Màn hình danh sách chỉ cần `OrderRow` với các cột đã chuẩn bị sẵn. Projection, hay phép chiếu, tạo dữ liệu đọc từ thông tin ở phía ghi.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Lần theo mũi tên ghi rồi mũi tên làm mới phần đọc. Trước `refreshProjection()`, trang trong bài còn trống. Sau khi làm mới, trang có dòng `A` giá trị 100 và đường đọc thực hiện một lần gọi cổng ở ví dụ.

### Khi áp dụng

Hai mô hình có thể dùng cùng cơ sở dữ liệu. Nếu làm mới bất đồng bộ, đọc ngay sau khi ghi có thể còn thấy dữ liệu cũ. Giao diện và hợp đồng API phải biết chỗ nào chấp nhận độ trễ đó.

Một lần gọi cổng giúp đọc được cấu trúc ví dụ. Muốn kết luận khắc phục N+1, tức một truy vấn đầu cộng thêm một truy vấn cho từng dòng, cần đo số truy vấn trên adapter thật.

### Tự kiểm lý thuyết

**Câu hỏi.** Tại sao đơn đã ghi mà danh sách lúc đầu vẫn trống?

**Đáp án.** Mô hình đọc chỉ nhận bản ghi sau lần cập nhật projection trong ví dụ.

Đọc thêm. [CQRS trên Azure Architecture Center](https://learn.microsoft.com/azure/architecture/patterns/cqrs)

## Tình huống thực tế

Trang quản trị cần danh sách mã đơn và tổng tiền. Việc tải toàn bộ dòng hàng từng đơn có thể làm một bảng nhỏ gọi kho nhiều lần.

## Thực hành

Đọc một trang đơn với một lượt truy vấn. Nếu dùng projection bất đồng bộ, kiểm tra hành vi khi dữ liệu còn trễ. [Bài tham khảo 95](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/95-cqrs-lite)

## Lời giải Java từng bước

1. Tách lệnh tạo đơn khỏi truy vấn trả một trang dòng hiển thị.
2. Mô phỏng projection được cập nhật riêng sau lệnh.
3. Kiểm tra độ trễ trước khi đồng bộ và mỗi trang chỉ đọc một lần từ cổng truy vấn.

[Mã Java](vi-du-java/Lesson095.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson095.java` từ thư mục gốc.

## Lỗi thường gặp

Dựng danh sách bằng cách gọi repository từng đơn tạo truy vấn N+1. Dùng projection hoặc truy vấn riêng và đo lượt đọc ở adapter thật nếu dùng database.

---

[Bài trước · 94. Anti-corruption Layer](94-anti-corruption-layer.md) · [Bài tiếp · 96. Event sourcing](96-event-sourcing.md)
