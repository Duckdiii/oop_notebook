# 57. Extract Collaborator

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Giữ chữ ký cũ, chuyển một phần việc có tên miền rõ sang cộng tác viên. Lớp cũ có thể làm điểm chuyển tiếp trong lúc di chuyển caller.

## Mục tiêu học

Tách TicketIds ra khỏi Booking, giữ chữ ký reserve và kiểm tra đầu ra cũ với chuỗi mã tất định.

## Tình huống thực tế

Hệ thống bán vé thay cách cấp mã khi phát hành ở nhiều kênh nhưng ứng dụng quét vé vẫn cần đúng định dạng phản hồi.

## Thực hành

Tách bộ tạo mã khỏi dịch vụ đặt vé. Snapshot kết quả trả về phải giữ nguyên. [Bài tham khảo 57](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/57-extract-collaborator)

## Lời giải Java từng bước

1. Giữ nguyên API `reserve(seats)` và định dạng kết quả.
2. Tách trách nhiệm cấp mã vào `TicketIds` rồi truyền cho dịch vụ.
3. Dùng cùng kỳ vọng đầu ra với các mã được cung cấp tất định.

[Mã Java](vi-du-java/Lesson057.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson057.java` từ thư mục gốc.

## Lỗi thường gặp

Vừa tách cộng tác viên vừa đổi định dạng trả về khiến khó xác định nguyên nhân lỗi. Ghi lại hành vi hiện tại và chỉ chuyển phần cấp mã.

---

[Bài trước · 56. Single Responsibility](56-single-responsibility.md) · [Bài tiếp · 58. Cohesion](58-cohesion.md)
