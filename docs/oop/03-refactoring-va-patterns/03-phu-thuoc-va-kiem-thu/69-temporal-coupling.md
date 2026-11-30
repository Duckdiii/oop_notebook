# 69. Temporal coupling

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bộ tạo mã hóa đơn cần tiền tố. Nếu bắt người gọi nhớ gọi init, rất dễ quên.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo Formatter với tiền tố INV-.
2. **Xử lý.** Constructor kiểm tiền tố ngay khi tạo. Sau đó có thể gọi format mà không cần bước chuẩn bị khác.
3. **Kết quả.** format với 123 cho INV-123. Tiền tố chỉ có dấu cách bị từ chối khi tạo.

**Hiểu theo cách này.** Temporal coupling là tình huống một thao tác chỉ chạy khi người dùng nhớ gọi thao tác khác trước đó.

## Sơ đồ minh họa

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
    A["Cần tạo chuỗi INV-123"]
    A -->|Khởi tạo riêng| I["Phải nhớ gọi init với INV-"]
    I --> F["Sau đó mới gọi format với 123"]
    A -->|Truyền vào constructor| C["Kiểm tiền tố INV- khi tạo"]
    C --> G["Gọi format với 123 ngay"]
    F --> R["INV-123"]
    G --> R

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    R ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tạo Formatter đủ cấu hình ngay trong constructor và xác nhận dùng được mà không gọi init trước.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Temporal coupling là phụ thuộc vào thứ tự gọi. Một formatter có thể yêu cầu gọi `init(...)` rồi mới dùng `format(...)`. Người gọi bỏ qua bước đầu vẫn biên dịch được, nhưng chỉ phát hiện lỗi khi chạy.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo hai luồng trên sơ đồ. Luồng có khởi tạo riêng cần nhớ bước cài tiền tố. Luồng mới đưa `INV-` vào khi tạo formatter. Lần gọi `format(123)` sau đó trả `INV-123` mà không cần thêm bước thiết lập.

### Khi áp dụng

Đưa dữ liệu bắt buộc vào constructor và từ chối tiền tố rỗng ngay lúc tạo. Một đối tượng đã tạo thành công có thể thực hiện ngay phương thức mà tên kiểu hứa hẹn.

Có quy trình thực sự cần thứ tự, như xác nhận đơn rồi mới giao. Khi đó thể hiện thứ tự qua trạng thái và báo rõ thao tác nào hợp lệ, thay vì để người gọi đoán dựa vào lỗi bên trong.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao kiểm tra tiền tố trong constructor dễ dùng hơn chờ đến `format()`?

**Đáp án.** Lỗi xuất hiện ngay tại đầu vào cấu hình. Khi đã có formatter hợp lệ, người gọi có thể dùng nó ngay.

## Tình huống thực tế

Một dịch vụ định dạng mã hóa đơn được tạo khi khởi động. Caller phải dùng ngay được dù các bước dựng phụ thuộc thay đổi thứ tự.

## Thực hành

Thay chuỗi khởi tạo bằng constructor có đối số bắt buộc. Test yêu cầu thiếu cấu hình ngay lúc tạo. [Bài tham khảo 69](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/69-temporal-coupling)

## Lời giải Java từng bước

1. Chuyển dữ liệu bắt buộc sang constructor để đối tượng có thể sử dụng ngay.
2. Kiểm tra cấu hình trước khi cho phép tạo instance.
3. Gọi formatter ngay sau khi tạo và thử tiền tố thiếu.

[Mã Java](vi-du-java/Lesson069.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson069.java` từ thư mục gốc.

## Lỗi thường gặp

Để object ở trạng thái chưa cấu hình sau new làm nơi gọi dễ quên init. Dùng constructor hoặc factory buộc truyền đủ thông tin.

---

[Bài trước · 68. In-memory fake](68-in-memory-fake.md) · [Bài tiếp · 70. Test seam](70-test-seam.md)
