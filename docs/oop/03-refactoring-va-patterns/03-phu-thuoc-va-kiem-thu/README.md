# Phụ thuộc và kiểm thử

[Lộ trình](../../README.md) / [Refactoring và mẫu thiết kế](../README.md) · Bài 66–70

## 66. Dependency Inversion

Quy tắc nghiệp vụ định nghĩa cổng theo nhu cầu của nó. Adapter bên ngoài triển khai cổng đó.

**Thực hành.** Tách cổng gửi thông báo khỏi SDK. Biên dịch phần tính giá khi chưa có thư viện SDK. [Bài tham khảo 66](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/66-dependency-inversion)

**Lời giải Java từng bước.**

1. Để lõi khai báo `NotificationPort` theo điều nó cần.
2. Cho adapter triển khai cổng và tiêm cổng lúc lắp ghép.
3. Kiểm tra tính phí riêng và xác nhận chỉ phụ thuộc hợp đồng gửi.

[Mã Java](vi-du-java/Lesson066.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson066.java` từ thư mục gốc.

## 67. Clock injection

Clock cung cấp thời điểm theo lịch. Đo khoảng chạy cần một nguồn thời gian đơn điệu như System.nanoTime.

**Thực hành.** Test ngày hết hạn bằng Clock.fixed. Đo thời lượng bằng hiệu hai lần gọi nanoTime. [Bài tham khảo 67](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/67-clock-injection)

**Lời giải Java từng bước.**

1. Dùng `Clock` cho hạn hiệu lực theo lịch.
2. Dùng nguồn số tick riêng cho đo khoảng thời gian và lấy hiệu hai lần đọc.
3. Tiêm `Clock.fixed` và tick giả để khẳng định chính xác hai kết quả.

[Mã Java](vi-du-java/Lesson067.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson067.java` từ thư mục gốc.

## 68. In-memory fake

Fake thực thi một phiên bản nhỏ của hợp đồng, giúp test hành vi. Contract test chung phát hiện sai khác với adapter thật.

**Thực hành.** Dùng cùng kịch bản tạo trùng, tìm thiếu và cập nhật cho fake và adapter có lưu trữ. [Bài tham khảo 68](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/68-in-memory-fake)

**Lời giải Java từng bước.**

1. Định nghĩa hành vi tạo, sửa và đọc chung cho repository.
2. Cài fake bằng map và một adapter file đơn giản cho cùng hợp đồng.
3. Chạy cùng một contract test trên cả hai và kiểm tra dữ liệu vẫn đọc được khi mở lại file.

[Mã Java](vi-du-java/Lesson068.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson068.java` từ thư mục gốc.

## 69. Temporal coupling

Các lời gọi bắt buộc theo thứ tự nên được làm rõ trong API. Constructor hoặc factory có thể trả đối tượng đã sẵn sàng.

**Thực hành.** Thay chuỗi khởi tạo bằng constructor có đối số bắt buộc. Test yêu cầu thiếu cấu hình ngay lúc tạo. [Bài tham khảo 69](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/69-temporal-coupling)

**Lời giải Java từng bước.**

1. Chuyển dữ liệu bắt buộc sang constructor để đối tượng có thể sử dụng ngay.
2. Kiểm tra cấu hình trước khi cho phép tạo instance.
3. Gọi formatter ngay sau khi tạo và thử tiền tố thiếu.

[Mã Java](vi-du-java/Lesson069.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson069.java` từ thư mục gốc.

## 70. Test seam

Chỗ nối kiểm thử cho phép thay thế I/O với thay đổi nhỏ. Characterization test lưu lại hành vi đang có trước khi refactor.

**Thực hành.** Bọc lời gọi xuất báo cáo bằng một interface và kiểm tra định dạng đầu ra trước, sau khi tách. [Bài tham khảo 70](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/70-test-seam)

**Lời giải Java từng bước.**

1. Chốt chuỗi đầu ra bằng test hành vi của bản cũ.
2. Tạo seam `Output` để viết vào đích thay thế rồi tách phần xuất.
3. Thu đầu ra sau khi tách và dùng lại cùng kỳ vọng.

[Mã Java](vi-du-java/Lesson070.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson070.java` từ thư mục gốc.
