# 60. Law of Demeter

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Đơn nhận tại quầy và đơn giao tận nhà lưu vùng giao theo hai cách khác nhau.

## Ví dụ từng bước

1. **Bắt đầu.** Một đơn có Address vùng LOCAL. Đơn khác giữ trực tiếp LOCAL.
2. **Xử lý.** Hàm tính phí chỉ hỏi deliveryZone(), nên không cần đi qua cấu trúc bên trong của hai kiểu đơn.
3. **Kết quả.** Cả hai đơn LOCAL được báo 10. Đơn REMOTE được báo 25.

**Hiểu theo cách này.** Law of Demeter nhắc ta hỏi điều cần biết qua hợp đồng gần nhất thay vì lần qua nhiều đối tượng bên trong.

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
    A["Cách dễ phụ thuộc: lần qua cấu trúc Address"]
    A -->|Thay bằng hợp đồng chung| Z["Bộ tính phí hỏi deliveryZone()"]
    Z --> R["LOCAL từ địa chỉ hoặc vùng có sẵn: phí 10<br/>REMOTE: phí 25"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    R ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Đặt câu hỏi về vùng giao qua một hợp đồng cấp nghiệp vụ và chứng minh hai cách lưu vùng cho cùng mức phí.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Luật Demeter khuyên đối tượng làm việc với các cộng tác viên trực tiếp của nó. Bộ tính phí cần biết vùng giao hàng. Nếu nó phải lần từ đơn qua địa chỉ rồi qua dữ liệu bên trong địa chỉ, thay đổi cách lưu địa chỉ có thể buộc bộ tính phí sửa theo.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

So hai đường trên sơ đồ. Đường vòng mở cấu trúc `DeliveryOrder` rồi chạm vào `Address`. Đường còn lại hỏi `DeliveryOrder.deliveryZone()`. Cả hai cần nhận vùng `LOCAL` hoặc `REMOTE`, tương ứng phí 10 hoặc 25.

### Khi áp dụng

Giao cho đơn hàng việc suy ra vùng tạo ra một phương thức mang nghĩa nghiệp vụ. Bộ tính phí dùng kết quả đó, vì vậy có thể thay cách đơn hàng xác định vùng mà giữ hợp đồng của bộ tính phí.

Đếm số dấu chấm chỉ là dấu hiệu ban đầu. Chuỗi thao tác trên một builder có thể hữu ích. Hãy tìm các bước buộc phía gọi biết ai đang giữ dữ liệu và dữ liệu được tổ chức thế nào.

### Tự kiểm lý thuyết

**Câu hỏi.** Ai nên biết cách lấy vùng từ địa chỉ?

**Đáp án.** Đơn hàng hoặc đối tượng mà nó giao trách nhiệm xác định vùng. Bộ tính phí chỉ cần vùng đã xác định.

## Tình huống thực tế

Đơn giao tận nhà lưu địa chỉ đầy đủ, còn đơn nhận tại điểm hẹn lưu vùng trực tiếp. Công cụ báo phí xử lý cả hai mà không cần biết cấu trúc lưu.

## Thực hành

Thay chuỗi truy xuất địa chỉ bằng thao tác tính phí theo vùng. Kiểm tra thay đổi cách lưu địa chỉ không phải sửa caller. [Bài tham khảo 60](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/60-law-of-demeter)

## Lời giải Java từng bước

1. Đưa câu hỏi về vùng giao vào đối tượng đơn hàng.
2. Để bộ tính phí chỉ gọi `deliveryZone()` thay vì duyệt hồ sơ và địa chỉ.
3. Kiểm tra adapter giữ vùng dưới hai biểu diễn cho cùng phí.

[Mã Java](vi-du-java/Lesson060.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson060.java` từ thư mục gốc.

## Lỗi thường gặp

Truy cập chuỗi thuộc tính sâu khiến caller phải đổi khi cấu trúc địa chỉ đổi. Yêu cầu đối tượng cung cấp thông tin vùng ở mức nghiệp vụ.

---

[Bài trước · 59. Command–Query Separation](59-commandquery-separation.md) · [Bài tiếp · 61. Open–Closed Principle](../02-mau-thiet-ke-mo-rong/61-openclosed-principle.md)
