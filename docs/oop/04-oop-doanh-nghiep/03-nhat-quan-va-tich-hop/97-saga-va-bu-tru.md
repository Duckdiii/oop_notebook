# 97. Saga và bù trừ

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Saga điều phối nhiều bước, mỗi bước commit cục bộ. Bù trừ là hành động nghiệp vụ mới, nên cần theo dõi và thử lại được.

**Thực hành.** Sau khi giữ hàng, mô phỏng thanh toán thất bại. Kiểm tra tồn kho được trả đúng một lần kể cả khi nhận lại sự kiện. [Bài tham khảo 97](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/97-saga)

**Lời giải Java từng bước.**

1. Giữ lượng tồn được đặt trước theo mã đơn.
2. Khi thanh toán thất bại, bù trừ bằng cách trả lại phần đặt trước và bỏ giữ chỗ.
3. Giao hai lần cùng thông báo thất bại để kiểm tồn chỉ tăng lại một lần.

[Mã Java](vi-du-java/Lesson097.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson097.java` từ thư mục gốc.

[Bài trước · 96. Event sourcing](96-event-sourcing.md) · [Bài tiếp · 98. Hexagonal Architecture](../04-kien-truc-va-kiem-thu/98-hexagonal-architecture.md)
