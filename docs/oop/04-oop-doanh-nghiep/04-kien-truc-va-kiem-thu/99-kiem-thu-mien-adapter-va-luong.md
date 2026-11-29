# 99. Kiểm thử miền, adapter và luồng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Test miền kiểm hành vi thuần. Contract test kiểm cổng, test tích hợp kiểm transaction và lệnh cạnh tranh, E2E kiểm đường đi người dùng.

**Thực hành.** Kiểm tra đơn rỗng bằng test miền, cập nhật tranh chấp bằng test persistence, và luồng đặt thành công tại biên. [Bài tham khảo 99](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/99-testing-the-domain)

**Lời giải Java từng bước.**

1. Kiểm trực tiếp bất biến đơn rỗng ở tầng miền.
2. Chạy hợp đồng adapter cho lưu và xung đột phiên bản trên kho bộ nhớ.
3. Kiểm luồng qua biên request để xác nhận việc chuyển dữ liệu và lưu đơn.

[Mã Java](vi-du-java/Lesson099.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/04-kien-truc-va-kiem-thu/vi-du-java/Lesson099.java` từ thư mục gốc.

[Bài trước · 98. Hexagonal Architecture](98-hexagonal-architecture.md) · [Bài tiếp · 100. Thiết kế hệ đặt hàng](100-thiet-ke-he-dat-hang.md)
