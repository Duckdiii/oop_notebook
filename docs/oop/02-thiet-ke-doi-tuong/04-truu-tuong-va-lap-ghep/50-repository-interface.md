# 50. Repository interface

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Màn hình tra đơn cần tìm đơn theo mã dù môi trường kiểm thử chưa nối database.

## Ví dụ từng bước

1. **Bắt đầu.** Lưu đơn A qua Repository dùng bộ nhớ.
2. **Xử lý.** Gọi find với A và với mã chưa tồn tại, qua cùng interface.
3. **Kết quả.** Mã A trả đơn vừa lưu. Mã lạ trả Optional.empty.

**Hiểu theo cách này.** Repository là cổng để tìm hoặc lưu đối tượng theo câu hỏi của ứng dụng. Cách lưu cụ thể nằm sau cổng.

## Sơ đồ minh họa

Kiểm thử hợp đồng gọi `Repository`. Adapter bộ nhớ triển khai tìm và lưu theo đúng hợp đồng đó. Khi thêm adapter lưu trữ khác, dùng cùng kịch bản kiểm tra để đối chiếu hành vi.

```mermaid
flowchart TD
    A["Gọi save và find qua Repository"]
    A --> B["MemoryRepository thực hiện hợp đồng"]
    B --> C["Lưu Order A"]
    C --> D["find A: trả Order<br/>Mã lạ: Optional.empty"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    D ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Khai báo find và save, dùng Optional cho trường hợp thiếu và chạy kiểm thử hợp đồng trên adapter bộ nhớ.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Màn hình hỏi “đơn A ở đâu?”. Nó không cần biết chương trình dùng map hay database. **Repository** là cổng tìm hoặc lưu bằng từ ngữ của bài toán, như `find(orderId)` và `save(order)`.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ cho MemoryRepository thực hiện Repository. Một test dùng cổng để lưu rồi tìm A. Mã không tồn tại trả `Optional.empty`, tức kết quả vắng có chủ đích. Thay cách lưu vẫn cần giữ nghĩa đó.

### Khi áp dụng

Khi thêm adapter SQL, thống nhất save tạo mới, cập nhật hay ghi theo version. Tách lỗi không tìm thấy khỏi lỗi như database mất kết nối. Trả empty cho lỗi kết nối khiến caller nghĩ đơn chưa tồn tại.

Một màn hình danh sách lớn có thể cần cổng đọc riêng hoặc truy vấn phân trang. Dùng cùng kiểm thử hợp đồng cho bộ nhớ và nơi lưu thật. Phép thử đó chưa thay kiểm tích hợp cho SQL, giao dịch và cạnh tranh.

### Tự kiểm lý thuyết

**Câu hỏi.** Find trả empty nghĩa là hệ thống lỗi phải không?

**Đáp án.** Không. Theo hợp đồng bài này, empty nghĩa là không có mã đó. Lỗi kỹ thuật cần cách báo khác.

## Tình huống thực tế

Ứng dụng đặt hàng cần xem đơn theo mã trong môi trường thử nghiệm dù hệ quản trị dữ liệu chưa được kết nối.

## Thực hành

Dùng một contract test cho fake. Kiểm tra tìm theo mã thiếu và lưu một đơn rồi đọc lại. [Bài tham khảo 50](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/50-repository-interface)

## Lời giải Java từng bước

1. Định nghĩa hợp đồng tìm và lưu theo nhu cầu ứng dụng.
2. Viết `MemoryRepository` bằng map và trả `Optional` cho trường hợp thiếu.
3. Chạy cùng hàm kiểm hợp đồng với adapter bộ nhớ.

[Mã Java](vi-du-java/Lesson050.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson050.java` từ thư mục gốc.

## Lỗi thường gặp

Để use case gọi API SQL trực tiếp sẽ trộn quy tắc miền với giao tiếp lưu trữ. Định nghĩa hợp đồng cần dùng và chạy cùng kịch bản với mỗi adapter.

---

[Bài trước · 49. Chọn interface hoặc abstract class](49-chon-interface-hoac-abstract-class.md) · [Bài tiếp · 51. Dependency injection](51-dependency-injection.md)
