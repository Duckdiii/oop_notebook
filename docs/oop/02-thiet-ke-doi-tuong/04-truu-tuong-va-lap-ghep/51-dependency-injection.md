# 51. Dependency injection

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Constructor nhận Clock, repository hoặc bộ sinh mã. Composition root kết nối phiên bản thật.

## Mục tiêu học

Tiêm Clock và bộ cấp mã, rồi kiểm cùng một instant cho ra ngày khác nhau ở hai múi giờ.

## Lý thuyết

Dependency injection nghĩa là đưa cộng tác viên từ ngoài vào đối tượng. Khi constructor nhận `Clock` và bộ sinh mã, việc tạo đơn không phải tự tra đồng hồ hay tự chọn thuật toán cấp mã. Nơi lắp ghép chọn cài đặt cho từng môi trường.

`Clock` mang instant và múi giờ. `LocalDate.now(clock)` suy ra ngày trong zone của clock. Cùng mốc 20:00 UTC có ngày khác khi đổi sang UTC+7, nên test ngày cần nêu múi giờ rõ.

Tiêm clock cố định và bộ sinh mã tất định giúp test không phụ thuộc lúc chạy. Dùng constructor cho các dependency bắt buộc để đối tượng dùng được ngay, rồi bàn giao lựa chọn production cho nơi lắp ghép.

### Cơ chế và hợp đồng

Dependency injection thủ công không cần container. Constructor khai báo dependencies mà lớp cần, và composition root tạo phiên bản phù hợp. `Clock` và bộ tạo mã minh họa hai dependency dễ bị dùng ẩn qua lời gọi static hoặc ngẫu nhiên. Cấu hình đặt bên ngoài khiến test chọn được giá trị nhất quán.

### Đối chiếu thiết kế

Ví dụ cùng 20:00 UTC là 03:00 hôm sau tại UTC+7. Nếu tính ngày báo cáo theo zone máy chủ thì kết quả có thể đổi khi deploy. Dùng fixed clock ở test, clock với zone nghiệp vụ ở production và chọn nơi lắp ghép một lần.

### Tự kiểm lý thuyết

**Câu hỏi.** Viết test dựa vào `LocalDate.now()` lúc chạy thực có bắt được biên đổi ngày đáng tin không?

**Đáp án.** Không. Đưa Clock vào rồi cố định instant sát ranh giới và chọn zone rõ để lặp lại test bất kỳ lúc nào.

Đọc thêm. [Tài liệu Clock của Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/time/Clock.html)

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
