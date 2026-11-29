# Trách nhiệm, gắn kết và hành vi

[Lộ trình](../../README.md) / [Refactoring và mẫu thiết kế](../README.md) · Bài 56–60

## 56. Single Responsibility

Xác định ai yêu cầu thay đổi và dữ liệu nào đổi cùng nhau. Thuế, định dạng và gửi hóa đơn thường có lịch thay đổi riêng.

**Thực hành.** Tách cách trình bày khỏi tính tiền. Dùng cùng test tổng trước và sau thay đổi. [Bài tham khảo 56](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/56-single-responsibility)

**Lời giải Java từng bước.**

1. Giữ quy tắc tính tiền trong `Invoice`.
2. Tách trình bày sang `render` để định dạng thay đổi độc lập.
3. Kiểm tra đầu ra cũ và xác nhận đổi nhãn không đổi tổng.

[Mã Java](vi-du-java/Lesson056.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson056.java` từ thư mục gốc.

## 57. Extract Collaborator

Giữ chữ ký cũ, chuyển một phần việc có tên miền rõ sang cộng tác viên. Lớp cũ có thể làm điểm chuyển tiếp trong lúc di chuyển caller.

**Thực hành.** Tách bộ tạo mã khỏi dịch vụ đặt vé. Snapshot kết quả trả về phải giữ nguyên. [Bài tham khảo 57](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/57-extract-collaborator)

**Lời giải Java từng bước.**

1. Giữ nguyên API `reserve(seats)` và định dạng kết quả.
2. Tách trách nhiệm cấp mã vào `TicketIds` rồi truyền cho dịch vụ.
3. Dùng cùng kỳ vọng đầu ra với các mã được cung cấp tất định.

[Mã Java](vi-du-java/Lesson057.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson057.java` từ thư mục gốc.

## 58. Cohesion

Dùng bảng phương thức và trường để phát hiện cụm công việc. Cụm dùng chung dữ liệu có thể cần ở cùng nhau vì cùng bảo vệ bất biến.

**Thực hành.** Vẽ nhóm thao tác tính giá và gửi thông báo. Giải thích một trường dùng chung thật sự có lý do gì. [Bài tham khảo 58](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/58-cohesion)

**Lời giải Java từng bước.**

1. Lập bảng trường mà mỗi phương thức sử dụng.
2. Nối phương thức nếu chúng chia sẻ một trường, kể cả nối bắc cầu.
3. Kiểm tra tính giá và gửi thông báo tách thành hai cụm.

[Mã Java](vi-du-java/Lesson058.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson058.java` từ thư mục gốc.

## 59. Command–Query Separation

Query đọc dữ liệu, command thay đổi dữ liệu. Một command có thể trả kết quả của chính thao tác nếu hợp đồng cần.

**Thực hành.** Đọc giá trị hai lần và kiểm tra bộ đếm nghiệp vụ không đổi. Gọi command riêng rồi xác nhận thay đổi. [Bài tham khảo 59](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/59-command-query-separation)

**Lời giải Java từng bước.**

1. Dùng `recordSale` làm command và `total` làm query.
2. Query trả giá trị hiện có mà không ghi thêm giao dịch.
3. Đọc hai lần trước và sau một command để kiểm sự thay đổi đúng lúc.

[Mã Java](vi-du-java/Lesson059.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson059.java` từ thư mục gốc.

## 60. Law of Demeter

Tránh phụ thuộc vào cấu trúc sâu của object khác. Đặt câu hỏi theo nghiệp vụ ở nơi biết dữ liệu phù hợp.

**Thực hành.** Thay chuỗi truy xuất địa chỉ bằng thao tác tính phí theo vùng. Kiểm tra thay đổi cách lưu địa chỉ không phải sửa caller. [Bài tham khảo 60](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/60-law-of-demeter)

**Lời giải Java từng bước.**

1. Đưa câu hỏi về vùng giao vào đối tượng đơn hàng.
2. Để bộ tính phí chỉ gọi `deliveryZone()` thay vì duyệt hồ sơ và địa chỉ.
3. Kiểm tra adapter giữ vùng dưới hai biểu diễn cho cùng phí.

[Mã Java](vi-du-java/Lesson060.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson060.java` từ thư mục gốc.
