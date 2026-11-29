# 98. Hexagonal Architecture

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Lõi định nghĩa use case và cổng cần dùng. Adapter chuyển dữ liệu từ HTTP, DB hoặc bộ nhớ mà không kéo framework vào miền.

**Thực hành.** Chạy use case qua adapter bộ nhớ, rồi lập thiết kế adapter HTTP sử dụng cùng hợp đồng. [Bài tham khảo 98](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/98-hexagonal)

**Lời giải Java từng bước.**

1. Định nghĩa cổng vào `PlaceOrder`, use case và cổng ra `Orders`.
2. Gắn adapter bộ nhớ với cổng ra và adapter request mỏng với cổng vào.
3. Gọi use case qua hai đường và xác nhận cả hai áp dụng cùng luật số lượng.

[Mã Java](vi-du-java/Lesson098.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/04-kien-truc-va-kiem-thu/vi-du-java/Lesson098.java` từ thư mục gốc.

[Bài trước · 97. Saga và bù trừ](../03-nhat-quan-va-tich-hop/97-saga-va-bu-tru.md) · [Bài tiếp · 99. Kiểm thử miền, adapter và luồng](99-kiem-thu-mien-adapter-va-luong.md)
