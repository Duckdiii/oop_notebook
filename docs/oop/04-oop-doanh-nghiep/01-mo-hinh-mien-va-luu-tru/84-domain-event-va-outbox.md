# 84. Domain event và outbox

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Sự kiện mô tả điều đã xảy ra. Khi cần phát đáng tin cậy, lưu outbox cùng transaction với thay đổi trạng thái, rồi gửi qua worker.

## Mục tiêu học

Mô phỏng ghi trạng thái cùng mục outbox và kiểm rollback không để lại sự kiện, đồng thời kiểm phía nhận xử lý an toàn khi giao lặp.

## Lý thuyết

Domain event ghi nhận một điều đã xảy ra trong miền, thường dùng tên diễn tả hành động đã hoàn tất. Một sự kiện như `OrderConfirmed` có thể được chuyển thành thông điệp tích hợp sau khi trạng thái đã được commit.

Transactional outbox ghi thay đổi nghiệp vụ và một bản ghi chờ phát trong cùng giao dịch. Worker gửi sau commit. Nếu tiến trình dừng sau khi gửi nhưng trước khi đánh dấu đã gửi, worker có thể giao lại, nên phía nhận cần nhận diện mã sự kiện ổn định.

Ví dụ gộp trạng thái và outbox vào snapshot bộ nhớ để quan sát lỗi trước khi công bố. Với hệ thật, test rollback transaction và cơ chế giao lại bằng adapter bền vững. Khi xử lý thông điệp, lưu dấu đã nhận cùng hiệu ứng của consumer nếu cần tính nguyên tử.

Đọc thêm. [Transactional Outbox trên Microsoft Learn](https://learn.microsoft.com/en-us/azure/architecture/databases/guide/transactional-out-box-cosmos)

## Tình huống thực tế

Sau khi xác nhận đơn, dịch vụ gửi thông báo. Ghi đơn có thể thành công trong lúc broker tạm ngừng, nên yêu cầu gửi cần được lưu để thử lại.

## Thực hành

Mô phỏng rollback và kiểm tra không có bản ghi để gửi. Mô phỏng gửi lặp để kiểm tra phía nhận. [Bài tham khảo 84](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/84-domain-event)

## Lời giải Java từng bước

1. Tạo `OrderConfirmed` với mã sự kiện ổn định.
2. Chuẩn bị đơn và outbox trong một snapshot, rồi công bố cả hai cùng lúc nếu commit thành công.
3. Mô phỏng rollback và giao trùng, kiểm tra phía nhận chỉ ghi nhận một lần.

[Mã Java](vi-du-java/Lesson084.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/01-mo-hinh-mien-va-luu-tru/vi-du-java/Lesson084.java` từ thư mục gốc.

## Lỗi thường gặp

Gửi thông báo trước commit có thể báo một đơn chưa tồn tại. Với kho thật, ghi outbox trong cùng giao dịch và dùng mã sự kiện ổn định để phía nhận deduplicate.

---

[Bài trước · 83. Ranh giới aggregate](83-ranh-gioi-aggregate.md) · [Bài tiếp · 85. Repository và Unit of Work](85-repository-va-unit-of-work.md)
