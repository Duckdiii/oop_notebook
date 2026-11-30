# 97. Saga và bù trừ

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Kho đã giữ 3 món cho đơn A nhưng thanh toán thất bại. Kho cần mở bán lại số hàng ấy.

## Ví dụ từng bước

1. **Bắt đầu.** Tồn lúc đầu 5, giữ 3 thì còn 2.
2. **Xử lý.** Saga nhận báo thất bại và gọi release. Kho bỏ bản giữ chỗ và cộng trả 3 món.
3. **Kết quả.** Tồn về 5. Nhận lại cùng báo lỗi không cộng thêm nữa.

**Hiểu theo cách này.** Bù trừ là một hành động mới để xử lý hậu quả của bước đã xong. Ở đây giữ hàng được bù bằng trả hàng.

## Sơ đồ minh họa

Ví dụ nhận thông báo thanh toán thất bại hai lần. Lần đầu `release()` tìm thấy bản giữ chỗ và trả hàng. Khi thông báo lặp, bản giữ chỗ đã bị xóa, nên số tồn giữ nguyên.

```mermaid
---
config:
  sequence:
    width: 68
    actorMargin: 16
    diagramMarginX: 8
    diagramMarginY: 12
    noteMargin: 4
    boxMargin: 4
    boxTextMargin: 3
    mirrorActors: false
    bottomMarginAdj: 100
    wrap: true
---
sequenceDiagram
    participant P as Thanh toán
    participant S as Saga
    participant I as Kho
    Note over I: Giữ 3, còn 2
    P->>S: Báo lỗi A
    S->>I: release(A)
    Note over I: Trả 3, còn 5
    P->>S: Báo lỗi A lần nữa
    S->>I: release(A)
    Note over I: Tồn vẫn 5
```

## Mục tiêu học

Mô hình hóa giữ hàng và trả hàng như hai bước nghiệp vụ, rồi kiểm xử lý hai thông báo thất bại chỉ trả tồn một lần.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Saga chia một việc đi qua nhiều dịch vụ thành các giao dịch cục bộ. Compensation, hay thao tác bù, sửa tác động nghiệp vụ của một bước đã hoàn tất khi bước sau thất bại. Giữ ba sản phẩm rồi thanh toán lỗi thì cần trả ba sản phẩm lại kho.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ tuần tự, kho đã giữ ba sản phẩm nên còn 2. Khi thanh toán thất bại, saga yêu cầu giải phóng lượt giữ và tồn khả dụng lên 5. Nếu lệnh giải phóng đến lại, ID của lượt giữ giúp tránh cộng thêm ba lần nữa.

### Khi áp dụng

Trả hàng giữ là một việc mới được ghi nhận và có thể thất bại, nên cần lưu trạng thái và thử lại phù hợp. Các bước đã xảy ra vẫn có thể được quan sát trong lịch sử.

Orchestration dùng một thành phần theo dõi và ra lệnh các bước. Choreography để dịch vụ tự phản ứng với sự kiện. Cả hai cần quy định bước bù, thứ tự và cách xử lý trùng.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao gửi giải phóng hai lần vẫn cho tồn 5?

**Đáp án.** Cả hai nhắm cùng lượt giữ. Sau khi giải phóng thành công, lượt giữ đã hoàn tất và lần lặp không cộng thêm.

Đọc thêm. [Saga trên Azure Architecture Center](https://learn.microsoft.com/azure/architecture/patterns/saga)

## Tình huống thực tế

Checkout giữ hàng trước khi yêu cầu thanh toán. Nếu thanh toán bị từ chối, hệ thống kho phải giải phóng phần giữ để khách khác mua.

## Thực hành

Sau khi giữ hàng, mô phỏng thanh toán thất bại. Kiểm tra tồn kho được trả đúng một lần kể cả khi nhận lại sự kiện. [Bài tham khảo 97](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/97-saga)

## Lời giải Java từng bước

1. Giữ lượng tồn được đặt trước theo mã đơn.
2. Khi thanh toán thất bại, bù trừ bằng cách trả lại phần đặt trước và bỏ giữ chỗ.
3. Giao hai lần cùng thông báo thất bại để kiểm tồn chỉ tăng lại một lần.

[Mã Java](vi-du-java/Lesson097.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson097.java` từ thư mục gốc.

## Lỗi thường gặp

Gọi bù trừ hai lần và cộng tồn hai lần làm bán vượt hàng. Chỉ hoàn số lượng theo bản ghi giữ chỗ còn tồn tại và xử lý việc thử lại nhất quán.

---

[Bài trước · 96. Event sourcing](96-event-sourcing.md) · [Bài tiếp · 98. Hexagonal Architecture](../04-kien-truc-va-kiem-thu/98-hexagonal-architecture.md)
