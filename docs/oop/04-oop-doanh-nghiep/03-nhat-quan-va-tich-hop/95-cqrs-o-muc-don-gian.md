# 95. CQRS ở mức đơn giản

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Tách mô hình cập nhật khỏi mô hình đọc khi truy vấn cần dữ liệu và hình dạng khác. Cùng một database vẫn có thể phục vụ cả hai.

## Mục tiêu học

Tách lệnh đặt khỏi truy vấn trang, kiểm projection có độ trễ và mỗi lần tải trang chỉ gọi một lượt đọc.

## Lý thuyết

CQRS tách mô hình dùng để thay đổi dữ liệu khỏi mô hình phục vụ truy vấn. Mô hình ghi bảo vệ bất biến. Mô hình đọc có thể được tổ chức theo màn hình, chẳng hạn hàng chứa mã đơn và tổng, để đọc một trang với một thao tác.

Hai mô hình có thể dùng cùng database. Nếu projection được cập nhật bất đồng bộ, có khoảng trễ sau khi ghi. Ví dụ cho thấy trang còn rỗng trước khi làm mới projection và sau đó đọc dữ liệu theo hợp đồng trang.

Đếm lượt gọi trong bộ nhớ kiểm đường gọi của ứng dụng, còn số truy vấn SQL cần kiểm trên adapter thật. Nếu giao diện phải thấy ngay kết quả vừa tạo, cân nhắc trả dữ liệu từ lệnh, đọc từ nguồn có nhất quán phù hợp hoặc hiển thị trạng thái đang đồng bộ.

### Cơ chế và hợp đồng

CQRS có thể bắt đầu với hai API trên cùng database. Lệnh tải aggregate để giữ bất biến. Truy vấn danh sách dùng SQL projection hoặc read table theo màn hình. Khi đọc một trang, hướng N+1 xuất hiện nếu mỗi dòng phát thêm truy vấn, và có thể sửa bằng join, group hoặc truy vấn theo lô trước khi nghĩ đến tách kho.

### Đối chiếu thiết kế

Nếu dùng projection bất đồng bộ, trả mã lệnh và thông báo chờ đồng bộ hoặc đọc theo yêu cầu nhất quán. Theo dõi độ trễ projection và định nghĩa sort, phân trang ổn định. Bộ đếm đọc trong ví dụ đo lời gọi cổng, không xác nhận số câu SQL mà ORM thực thi.

### Tự kiểm lý thuyết

**Câu hỏi.** CQRS có bắt buộc Event Sourcing và hai database không?

**Đáp án.** Không. Có thể tách mô hình và truy vấn trên cùng kho, đọc đồng bộ. Thêm projection sự kiện khi có lý do cụ thể.

Đọc thêm. [CQRS trên Azure Architecture Center](https://learn.microsoft.com/azure/architecture/patterns/cqrs)

## Tình huống thực tế

Trang quản trị cần danh sách mã đơn và tổng tiền. Việc tải toàn bộ dòng hàng từng đơn có thể làm một bảng nhỏ gọi kho nhiều lần.

## Sơ đồ minh họa

Luồng ghi lưu `Order` và luồng đọc trả `OrderRow`. Trong ví dụ, `refreshProjection()` được gọi rõ ràng, nên trang có thể tạm rỗng sau `place()`. Đường đọc gọi projection bằng một lần `page()`.

```mermaid
flowchart LR
    C["Lệnh place"] --> W["Danh sách Order"]
    W --> R["refreshProjection"]
    R --> P["Projection OrderRow"]
    Q["Truy vấn page"] --> P
    P --> A["Trang danh sách"]
```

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
