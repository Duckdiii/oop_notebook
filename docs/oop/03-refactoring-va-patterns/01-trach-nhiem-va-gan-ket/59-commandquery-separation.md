# 59. Command–Query Separation

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Mở báo cáo doanh thu hai lần không được vô tình ghi thêm hai giao dịch.

## Ví dụ từng bước

1. **Bắt đầu.** Ghi một khoản bán hàng 40.
2. **Xử lý.** Gọi total() hai lần. Cả hai lần chỉ đọc, trong khi recordSale() mới thay đổi số liệu.
3. **Kết quả.** Cả hai lượt đọc đều được 40; số giao dịch vẫn là 1.

**Hiểu theo cách này.** Command là lệnh làm đổi trạng thái. Query là câu hỏi chỉ đọc dữ liệu.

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
    W["recordSale(40) ghi một giao dịch"]
    W --> R["total lần 1: 40"]
    R --> S["total lần 2: 40"]
    S --> N["salesCount vẫn là 1"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    N ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tách ghi doanh thu khỏi đọc tổng và chứng minh truy vấn lặp lại không tăng số giao dịch.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

CQS, tách lệnh và truy vấn, là cách đặt ranh giới ở cấp phương thức. Lệnh `recordSale(40)` ghi một giao dịch. Truy vấn `total()` cho biết tổng hiện tại. Người đọc tên `total()` có thể gọi nó để hiển thị báo cáo mà không sợ phát sinh thêm giao dịch.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo mũi tên ghi, `recordSale(40)` đưa doanh số lên 40. Hai lần đi theo mũi tên đọc `total()` đều cho 40, còn `salesCount()` vẫn là 1. Mũi tên đọc quan sát trạng thái do lệnh tạo ra.

### Khi áp dụng

Khi khó đặt tên một hàm vừa ghi vừa đọc, xem bên gọi muốn tạo thay đổi hay chỉ xem dữ liệu. Một lệnh thực tế có thể trả kết quả thực hiện, chẳng hạn mã giao dịch vừa tạo. Tên lệnh nên nói rõ thay đổi đó.

CQS hướng dẫn thiết kế phương thức trong đối tượng. CQRS ở Bài 95 xem xét việc tách cả mô hình phục vụ ghi và đọc, nên có phạm vi thiết kế rộng hơn.

### Tự kiểm lý thuyết

**Câu hỏi.** Gọi `total()` hai lần sau một giao dịch có thể làm số giao dịch thành 2 không?

**Đáp án.** Theo hợp đồng của truy vấn, số giao dịch vẫn là 1.

Xem liên hệ. [bài 95](../../04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/95-cqrs-o-muc-don-gian.md).

## Tình huống thực tế

Bảng điều khiển doanh thu tự tải lại mỗi phút. Mỗi lần xem tổng không được tạo một bản ghi bán hàng mới.

## Thực hành

Đọc giá trị hai lần và kiểm tra bộ đếm nghiệp vụ không đổi. Gọi command riêng rồi xác nhận thay đổi. [Bài tham khảo 59](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/59-command-query-separation)

## Lời giải Java từng bước

1. Dùng `recordSale` làm command và `total` làm query.
2. Query trả giá trị hiện có mà không ghi thêm giao dịch.
3. Đọc hai lần trước và sau một command để kiểm sự thay đổi đúng lúc.

[Mã Java](vi-du-java/Lesson059.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson059.java` từ thư mục gốc.

## Lỗi thường gặp

Đưa cập nhật số liệu vào getter làm kết quả đổi theo số lượt đọc. Đặt thay đổi trong command và test hai lần query liên tiếp.

---

[Bài trước · 58. Cohesion](58-cohesion.md) · [Bài tiếp · 60. Law of Demeter](60-law-of-demeter.md)
