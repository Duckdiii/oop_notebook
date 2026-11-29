# 92. Optimistic concurrency

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Ghi kèm phiên bản đã đọc. Nếu bản ghi không còn đúng phiên bản, ứng dụng xử lý xung đột hoặc đọc lại và kiểm tra lại bất biến.

**Thực hành.** Cho hai client đọc phiên bản 1, sau đó ghi lần lượt. Lần ghi sau báo xung đột và không ghi đè lần trước. [Bài tham khảo 92](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/92-optimistic-concurrency)

**Lời giải Java từng bước.**

1. Cho hai client lấy snapshot có cùng phiên bản ban đầu.
2. Chỉ ghi khi phiên bản dự kiến khớp với phiên bản hiện tại, rồi tăng phiên bản.
3. Ghi theo hai snapshot cũ và kiểm tra lần sau báo xung đột.

[Mã Java](vi-du-java/Lesson092.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson092.java` từ thư mục gốc.

[Bài trước · 91. Idempotency](91-idempotency.md) · [Bài tiếp · 93. Bounded Context](93-bounded-context.md)
