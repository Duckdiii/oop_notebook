# 85. Repository và Unit of Work

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Repository định nghĩa cách đọc và ghi theo nhu cầu miền. Unit of Work phối hợp commit hoặc rollback các thay đổi của một thao tác.

**Thực hành.** Lưu đơn và bản ghi outbox trong cùng transaction. Ép lỗi ở bước lưu thứ hai và kiểm tra cả hai được rollback. [Bài tham khảo 85](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/85-repository-unit-of-work)

**Lời giải Java từng bước.**

1. Cho mỗi `UnitOfWork` giữ bản thay đổi chưa công bố.
2. Ghi cả đơn lẫn mục outbox rồi commit một snapshot bất biến.
3. Ép lỗi khi ghi sự kiện; sau rollback chỉ thấy các thay đổi của lần thành công.

[Mã Java](vi-du-java/Lesson085.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/01-mo-hinh-mien-va-luu-tru/vi-du-java/Lesson085.java` từ thư mục gốc.

[Bài trước · 84. Domain event và outbox](84-domain-event-va-outbox.md) · [Bài tiếp · 86. Domain service](../02-quy-tac-nghiep-vu/86-domain-service.md)
