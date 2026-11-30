# 97. Saga và bù trừ

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Saga điều phối nhiều bước, mỗi bước commit cục bộ. Bù trừ là hành động nghiệp vụ mới, nên cần theo dõi và thử lại được.

## Mục tiêu học

Mô hình hóa giữ hàng và trả hàng như hai bước nghiệp vụ, rồi kiểm xử lý hai thông báo thất bại chỉ trả tồn một lần.

## Lý thuyết

Saga điều phối các giao dịch cục bộ cho một quy trình qua nhiều ranh giới. Mỗi bước đã commit có thể quan sát được. Khi bước sau thất bại, một hành động bù trừ đưa hệ thống về trạng thái nghiệp vụ chấp nhận được.

Ví dụ giữ hàng trước và giải phóng khi thanh toán thất bại. Việc bỏ bản ghi giữ chỗ cùng lúc hoàn tồn giúp lần bù trừ tiếp theo không cộng lại. Bù trừ tạo thêm hành động có dấu vết để theo dõi.

Một số việc đã xảy ra khó đảo ngược hoàn toàn, chẳng hạn thông báo đã gửi. Thiết kế saga cần ghi trạng thái, retry có thể phục hồi và quyết định bước nào đảo được. Chọn orchestration hoặc phản ứng theo sự kiện dựa trên khả năng quan sát luồng.

### Cơ chế và hợp đồng

Saga lưu trạng thái của tiến trình qua nhiều local transaction. Bắt đầu bằng cách liệt kê bước đã commit, bước bù tương ứng và tác dụng khó đảo ngược. Trả hàng ở kho là nghiệp vụ mới, nên có thể lỗi, được thử lại hoặc cần can thiệp qua hàng chờ riêng.

### Đối chiếu thiết kế

Trong orchestration một bộ điều phối nêu bước tiếp theo. Trong choreography các bước phản ứng với sự kiện. Cả hai cần mã tương quan cho từng lần chạy, quy tắc giao lặp và trạng thái nhìn thấy giữa các bước. Nếu giữ hàng hết hạn trước lúc thanh toán được xác nhận, cần định nghĩa cách xử lý sự kiện đến muộn.

### Tự kiểm lý thuyết

**Câu hỏi.** Một bước bù bị gọi lặp hai lần thì có nên xem như rollback tự động của database không?

**Đáp án.** Không. Bù là hành động mới đã được lập trình. Cần hợp đồng lũy đẳng và theo dõi kết quả của chính bước bù.

Đọc thêm. [Saga trên Azure Architecture Center](https://learn.microsoft.com/azure/architecture/patterns/saga)

## Tình huống thực tế

Checkout giữ hàng trước khi yêu cầu thanh toán. Nếu thanh toán bị từ chối, hệ thống kho phải giải phóng phần giữ để khách khác mua.

## Sơ đồ minh họa

Ví dụ nhận thông báo thanh toán thất bại hai lần. Lần đầu `release()` tìm thấy bản giữ chỗ và trả hàng. Khi thông báo lặp, bản giữ chỗ đã bị xóa, nên số tồn giữ nguyên.

```mermaid
sequenceDiagram
    participant P as Nguồn báo lỗi thanh toán
    participant S as ReservationSaga
    participant I as Inventory
    Note over I: Đã giữ 3 món cho đơn A
    P->>S: paymentFailed(A)
    S->>I: release(A)
    Note over I: Xóa giữ chỗ và hoàn 3 món
    P->>S: paymentFailed(A) lặp
    S->>I: release(A)
    Note over I: Không còn giữ chỗ, tồn giữ nguyên
```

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
