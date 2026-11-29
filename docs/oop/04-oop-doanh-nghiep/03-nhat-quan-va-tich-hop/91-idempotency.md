# 91. Idempotency

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một khóa đại diện cho một ý định trong phạm vi đã xác định. Khóa trùng cùng payload trả kết quả cũ, khác payload báo xung đột.

**Thực hành.** Gửi cùng lệnh hai lần và chỉ tạo một đơn. Sau đó đổi số lượng với cùng khóa và kiểm tra bị từ chối. [Bài tham khảo 91](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/91-idempotency)

**Lời giải Java từng bước.**

1. Dùng phạm vi khách hàng cùng khóa để tra lần đặt trước.
2. Nếu payload giống, trả kết quả ban đầu; nếu khác, báo xung đột.
3. Kiểm tra hai lần gửi chỉ tạo một đơn và khóa của khách khác vẫn độc lập.

[Mã Java](vi-du-java/Lesson091.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson091.java` từ thư mục gốc.

[Bài trước · 90. Money và currency](../02-quy-tac-nghiep-vu/90-money-va-currency.md) · [Bài tiếp · 92. Optimistic concurrency](92-optimistic-concurrency.md)
