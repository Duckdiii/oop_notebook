# 68. In-memory fake

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Fake thực thi một phiên bản nhỏ của hợp đồng, giúp test hành vi. Contract test chung phát hiện sai khác với adapter thật.

**Thực hành.** Dùng cùng kịch bản tạo trùng, tìm thiếu và cập nhật cho fake và adapter có lưu trữ. [Bài tham khảo 68](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/68-in-memory-fake)

**Lời giải Java từng bước.**

1. Định nghĩa hành vi tạo, sửa và đọc chung cho repository.
2. Cài fake bằng map và một adapter file đơn giản cho cùng hợp đồng.
3. Chạy cùng một contract test trên cả hai và kiểm tra dữ liệu vẫn đọc được khi mở lại file.

[Mã Java](vi-du-java/Lesson068.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson068.java` từ thư mục gốc.

[Bài trước · 67. Clock injection](67-clock-injection.md) · [Bài tiếp · 69. Temporal coupling](69-temporal-coupling.md)
