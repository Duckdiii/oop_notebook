# Kiến trúc, kiểm thử và bài tổng hợp

[Lộ trình](../../README.md) / [OOP trong doanh nghiệp](../README.md) · Bài 98–100

## 98. Hexagonal Architecture

Lõi định nghĩa use case và cổng cần dùng. Adapter chuyển dữ liệu từ HTTP, DB hoặc bộ nhớ mà không kéo framework vào miền.

**Thực hành.** Chạy use case qua adapter bộ nhớ, rồi lập thiết kế adapter HTTP sử dụng cùng hợp đồng. [Bài tham khảo 98](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/98-hexagonal)

**Lời giải Java từng bước.**

1. Định nghĩa cổng vào `PlaceOrder`, use case và cổng ra `Orders`.
2. Gắn adapter bộ nhớ với cổng ra và adapter request mỏng với cổng vào.
3. Gọi use case qua hai đường và xác nhận cả hai áp dụng cùng luật số lượng.

[Mã Java](vi-du-java/Lesson098.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/04-kien-truc-va-kiem-thu/vi-du-java/Lesson098.java` từ thư mục gốc.

## 99. Kiểm thử miền, adapter và luồng

Test miền kiểm hành vi thuần. Contract test kiểm cổng, test tích hợp kiểm transaction và lệnh cạnh tranh, E2E kiểm đường đi người dùng.

**Thực hành.** Kiểm tra đơn rỗng bằng test miền, cập nhật tranh chấp bằng test persistence, và luồng đặt thành công tại biên. [Bài tham khảo 99](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/99-testing-the-domain)

**Lời giải Java từng bước.**

1. Kiểm trực tiếp bất biến đơn rỗng ở tầng miền.
2. Chạy hợp đồng adapter cho lưu và xung đột phiên bản trên kho bộ nhớ.
3. Kiểm luồng qua biên request để xác nhận việc chuyển dữ liệu và lưu đơn.

[Mã Java](vi-du-java/Lesson099.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/04-kien-truc-va-kiem-thu/vi-du-java/Lesson099.java` từ thư mục gốc.

## 100. Thiết kế hệ đặt hàng

Ghép các quyết định dựa trên yêu cầu vận hành. Outbox, khóa phiên bản và idempotency giải quyết ba tình huống lỗi khác nhau.

**Thực hành.** Chạy [bài tổng hợp Java](../../05-du-an-dat-hang/README.md), sau đó thiết kế adapter SQL với transaction và viết tiêu chí cho replay, khởi động lại và xử lý lỗi. [Bài tham khảo 100](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/100-capstone-order-system)

**Lời giải Java từng bước.**

1. Chạy ví dụ tổng hợp với kho bộ nhớ, khóa yêu cầu và phiên bản đơn.
2. Ghi trạng thái xác nhận cùng bản ghi outbox, giữ cả hai nguyên vẹn nếu ghi thất bại.
3. Thử gửi lặp, ghi cạnh tranh và rollback, rồi đối chiếu tiêu chí SQL để mở rộng.

[Mã Java](vi-du-java/Lesson100.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/04-kien-truc-va-kiem-thu/vi-du-java/Lesson100.java` từ thư mục gốc.
