# 67. Clock injection

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Clock cung cấp thời điểm theo lịch. Đo khoảng chạy cần một nguồn thời gian đơn điệu như System.nanoTime.

## Mục tiêu học

Chọn Clock cho thời điểm lịch và nguồn tick đơn điệu cho thời lượng, rồi kiểm thử hai loại thời gian bằng nguồn giả.

## Lý thuyết

Wall clock biểu diễn thời điểm theo lịch và có thể bị chỉnh khi đồng bộ giờ. Nguồn đơn điệu dùng để đo số thời gian đã trôi qua trong một tiến trình. Hai loại giải quyết hai câu hỏi khác nhau.

Vé so instant hiện tại với hạn qua `Clock`. Đo thời lượng dùng hiệu của hai giá trị `System.nanoTime()` đọc từ cùng nguồn. Giá trị thô của `nanoTime` không biểu diễn ngày giờ và không nên lưu như timestamp.

Test hạn dùng `Clock.fixed` để chọn mốc sát ranh giới. Test thời lượng truyền nguồn tick giả để mô phỏng công việc tăng 25 đơn vị. Cách này tránh chờ thật và cho kết quả tất định.

### Cơ chế và hợp đồng

Wall clock trả lời thời điểm đặt trên lịch, còn nguồn elapsed time trả lời bao lâu đã qua. `Instant` so hạn trên trục chung. `LocalDate` phụ thuộc zone. `System.nanoTime` chỉ có nghĩa khi lấy chênh trong cùng JVM, không thể biến thành ngày giờ.

### Đối chiếu thiết kế

Dùng `Clock.fixed` kiểm trước hạn, đúng hạn, sau hạn. Với timer giả, cho tick tăng đúng 25 để không phải ngủ. Thay đổi giờ hệ thống hoặc daylight saving có thể đổi phép tính theo calendar. Nếu quy tắc là trong 24 giờ thì phải phân biệt với hết ngày hôm sau tại một zone.

### Tự kiểm lý thuyết

**Câu hỏi.** Điều kiện dùng 30 giây timeout nên dựa trực tiếp vào ngày giờ của hệ thống không?

**Đáp án.** Dùng chênh lệch từ nguồn đơn điệu để đo khoảng thời gian. Dùng Clock để xác định hạn theo lịch nếu đó là yêu cầu nghiệp vụ.

Đọc thêm. [Tài liệu Clock của Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/time/Clock.html) · [Tài liệu System.nanoTime của Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/System.html#nanoTime%28%29)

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
