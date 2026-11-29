# 69. Temporal coupling

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Các lời gọi bắt buộc theo thứ tự nên được làm rõ trong API. Constructor hoặc factory có thể trả đối tượng đã sẵn sàng.

## Mục tiêu học

Tạo Formatter đủ cấu hình ngay trong constructor và xác nhận dùng được mà không gọi init trước.

## Tình huống thực tế

Một dịch vụ định dạng mã hóa đơn được tạo khi khởi động. Caller phải dùng ngay được dù các bước dựng phụ thuộc thay đổi thứ tự.

## Thực hành

Thay chuỗi khởi tạo bằng constructor có đối số bắt buộc. Test yêu cầu thiếu cấu hình ngay lúc tạo. [Bài tham khảo 69](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/69-temporal-coupling)

## Lời giải Java từng bước

1. Chuyển dữ liệu bắt buộc sang constructor để đối tượng có thể sử dụng ngay.
2. Kiểm tra cấu hình trước khi cho phép tạo instance.
3. Gọi formatter ngay sau khi tạo và thử tiền tố thiếu.

[Mã Java](vi-du-java/Lesson069.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson069.java` từ thư mục gốc.

## Lỗi thường gặp

Để object ở trạng thái chưa cấu hình sau new làm nơi gọi dễ quên init. Dùng constructor hoặc factory buộc truyền đủ thông tin.

---

[Bài trước · 68. In-memory fake](68-in-memory-fake.md) · [Bài tiếp · 70. Test seam](70-test-seam.md)
