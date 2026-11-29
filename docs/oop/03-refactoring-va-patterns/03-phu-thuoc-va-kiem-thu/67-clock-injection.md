# 67. Clock injection

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Clock cung cấp thời điểm theo lịch. Đo khoảng chạy cần một nguồn thời gian đơn điệu như System.nanoTime.

## Mục tiêu học

Chọn Clock cho thời điểm lịch và nguồn tick đơn điệu cho thời lượng, rồi kiểm thử hai loại thời gian bằng nguồn giả.

## Tình huống thực tế

Một vé hết hạn theo mốc lịch, còn báo cáo hiệu năng đo thời gian xử lý yêu cầu qua chênh lệch giữa hai lần đọc.

## Thực hành

Test ngày hết hạn bằng Clock.fixed. Đo thời lượng bằng hiệu hai lần gọi nanoTime. [Bài tham khảo 67](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/67-clock-injection)

## Lời giải Java từng bước

1. Dùng `Clock` cho hạn hiệu lực theo lịch.
2. Dùng nguồn số tick riêng cho đo khoảng thời gian và lấy hiệu hai lần đọc.
3. Tiêm `Clock.fixed` và tick giả để khẳng định chính xác hai kết quả.

[Mã Java](vi-du-java/Lesson067.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson067.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng giờ hệ thống để đo elapsed có thể sai khi máy chỉnh đồng hồ. Dùng nguồn đơn điệu cho khoảng thời gian và Clock.fixed cho test mốc lịch.

---

[Bài trước · 66. Dependency Inversion](66-dependency-inversion.md) · [Bài tiếp · 68. In-memory fake](68-in-memory-fake.md)
