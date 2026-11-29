# 51. Dependency injection

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Constructor nhận Clock, repository hoặc bộ sinh mã. Composition root kết nối phiên bản thật.

## Mục tiêu học

Tiêm Clock và bộ cấp mã, rồi kiểm cùng một instant cho ra ngày khác nhau ở hai múi giờ.

## Tình huống thực tế

Một đơn đặt lúc 20:00 UTC được ghi nhận sang ngày hôm sau tại Việt Nam. Báo cáo theo ngày cần dùng múi giờ nghiệp vụ công bố.

## Thực hành

Tiêm Clock cố định và kiểm tra ngày trên đơn theo một múi giờ đã xác định. [Bài tham khảo 51](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/51-dependency-injection)

## Lời giải Java từng bước

1. Nhận `Clock` và bộ sinh mã qua constructor.
2. Dùng timezone từ `Clock` khi xác định ngày đặt.
3. Tiêm hai clock cùng instant nhưng khác múi giờ để kiểm tra ngày khác.

[Mã Java](vi-du-java/Lesson051.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson051.java` từ thư mục gốc.

## Lỗi thường gặp

Gọi LocalDate.now() ở bên trong use case lấy mặc định của máy chủ. Nhận Clock có zone đúng và test gần ranh giới ngày bằng Clock.fixed.

---

[Bài trước · 50. Repository interface](50-repository-interface.md) · [Bài tiếp · 52. Interface Segregation](52-interface-segregation.md)
