# 41. Strategy cho vận chuyển

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Cùng một gói hàng 1.000 gam nhưng khách có thể chọn giao thường hoặc giao nhanh.

## Ví dụ từng bước

1. **Bắt đầu.** Gọi quote với trọng lượng 1.000 và cách giao thường.
2. **Xử lý.** Thay cách tính bằng express, giữ nguyên trọng lượng.
3. **Kết quả.** Giao thường ra 12.000, giao nhanh ra 25.000.

**Hiểu theo cách này.** Strategy là một cách làm có thể tháo ra và thay bằng cách khác. Ở đây phần thay đổi là công thức tính phí.

## Sơ đồ minh họa

Cả hai lựa chọn đều đi qua `quote`. Khi khối lượng hợp lệ, hàm chuyển dữ liệu sang `ShippingPolicy` đã chọn. Công thức thường và nhanh nằm ở hai strategy khác nhau.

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
    W["quote nhận 1.000 g và policy"]
    W --> V["Nếu khối lượng không dương: báo lỗi"]
    V -->|Khối lượng hợp lệ| P["Gọi policy.fee"]
    P --> A["Thường: 12.000<br/>Nhanh: 25.000"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    A ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Lắp hai ShippingPolicy vào cùng phép báo giá và kiểm được hai mức phí từ cùng khối lượng.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Cùng kiện 1.000 gam, giao thường và giao nhanh tính phí khác. **Strategy** là cách tính có thể truyền vào một thao tác chung. Đổi strategy là đổi thuật toán, không phải đổi trọng lượng hay kiểu đơn.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ kiểm trọng lượng trước, rồi gọi policy đã nhận. Nhánh thường dùng công thức riêng và cho 12.000, nhánh nhanh cho 25.000. Trọng lượng 0 bị chặn trước cả hai công thức.

### Khi áp dụng

Hợp đồng cần nói khối lượng tính theo gam và kết quả dùng đơn vị tiền nào. Một policy mong kg còn caller truyền gam vẫn có thể biên dịch nhưng báo giá sai. Nếu dễ nhầm, dùng kiểu khối lượng có đơn vị rõ.

Có thể truyền policy trực tiếp khi nơi gọi đã biết lựa chọn. Nếu chỉ nhận mã SHIP_FAST, registry có thể tra strategy theo mã. Dùng lambda khi công thức ngắn và không cần nhiều trạng thái phụ.

### Tự kiểm lý thuyết

**Câu hỏi.** Đổi sang giao nhanh có cần tạo một kiểu Order mới không?

**Đáp án.** Không. Giữ cùng dữ liệu đơn và truyền công thức phí nhanh vào thao tác báo giá.

## Tình huống thực tế

Đơn vị vận chuyển có gói giao thường và giao nhanh. Người dùng đổi gói trước khi xác nhận mà không cần tạo lớp đơn hàng mới.

## Thực hành

Chọn giao nhanh và giao thường cho cùng khối lượng. Chỉ thay đối tượng chính sách. [Bài tham khảo 41](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/41-shipping-cost)

## Lời giải Java từng bước

1. Định nghĩa hợp đồng `ShippingPolicy` theo gam.
2. Lắp chính sách thường hoặc nhanh vào `quote`.
3. Dùng cùng khối lượng và xác nhận hai kết quả đúng.

[Mã Java](vi-du-java/Lesson041.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson041.java` từ thư mục gốc.

## Lỗi thường gặp

Đưa công thức vào lớp con của đơn hoặc trộn bảng phí vào lệnh đặt đơn làm việc đổi gói khó kiểm thử. Nhận policy riêng qua hợp đồng theo gam.

---

[Bài trước · 40. Interface cho thanh toán](40-interface-cho-thanh-toan.md) · [Bài tiếp · 42. Adapter cho xuất báo cáo](42-adapter-cho-xuat-bao-cao.md)
