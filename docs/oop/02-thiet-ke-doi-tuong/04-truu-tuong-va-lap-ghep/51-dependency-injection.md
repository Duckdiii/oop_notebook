# 51. Dependency injection

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Constructor nhận Clock, repository hoặc bộ sinh mã. Composition root kết nối phiên bản thật.

**Thực hành.** Tiêm Clock cố định và kiểm tra ngày trên đơn theo một múi giờ đã xác định. [Bài tham khảo 51](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/51-dependency-injection)

**Lời giải Java từng bước.**

1. Nhận `Clock` và bộ sinh mã qua constructor.
2. Dùng timezone từ `Clock` khi xác định ngày đặt.
3. Tiêm hai clock cùng instant nhưng khác múi giờ để kiểm tra ngày khác.

[Mã Java](vi-du-java/Lesson051.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson051.java` từ thư mục gốc.

[Bài trước · 50. Repository interface](50-repository-interface.md) · [Bài tiếp · 52. Interface Segregation](52-interface-segregation.md)
