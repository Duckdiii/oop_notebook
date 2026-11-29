# 57. Extract Collaborator

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Giữ chữ ký cũ, chuyển một phần việc có tên miền rõ sang cộng tác viên. Lớp cũ có thể làm điểm chuyển tiếp trong lúc di chuyển caller.

## Mục tiêu học

Tách TicketIds ra khỏi Booking, giữ chữ ký reserve và kiểm tra đầu ra cũ với chuỗi mã tất định.

## Lý thuyết

Extract Collaborator chuyển một phần công việc có nhiệm vụ rõ ra khỏi lớp hiện tại. Một collaborator có thể là hàm, đối tượng hoặc interface tùy mức biến thiên. Dịch vụ giữ quy trình điều phối và hợp đồng với caller.

`Booking` giữ `reserve(seats)`. Khi số ghế hợp lệ, nó nhờ `TicketIds` cấp mã. Trình tự kiểm trước khi cấp mã là một phần hành vi, vì lệnh sai không được tiêu thụ mã tiếp theo.

Chốt dữ liệu vào, kết quả và những hiệu ứng quan sát được trước khi tách. Bản cấp mã tất định giúp test phát hiện nếu thứ tự lời gọi đổi. Nếu collaborator chỉ có một phép tính thuần cố định, tách thành phương thức nhỏ có thể đã đủ.

### Cơ chế và hợp đồng

Tìm một cụm dữ liệu và phép toán thường đi cùng nhau. Bài nguồn dùng mã vùng và số điện thoại/fax làm dấu hiệu trích một kiểu giá trị có xác thực và định dạng chung. Notebook tách nguồn cấp mã vé để minh họa collaborator cho một hành vi. Hai cách đều giữ API công khai ổn định.

### Đối chiếu thiết kế

Chốt hành vi hiện tại trước, tạo collaborator, chuyển từng phép toán rồi cho API cũ ủy quyền. Với cấp mã, kiểm lệnh ghế không hợp lệ không tiêu thụ mã. Với dữ liệu điện thoại, kiểm mỗi cặp dùng cùng chính sách mà vẫn giữ được định dạng cũ.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu sau khi tách, mã vé của lần đặt hợp lệ thứ hai nhảy từ T-2 sang T-3, nên kiểm đâu?

**Đáp án.** Kiểm thứ tự xác thực và cấp mã. Một lời gọi bị từ chối có thể đã vô tình trừ mất một lượt cấp.

Đọc thêm. [Refactoring của Martin Fowler](https://martinfowler.com/books/refactoring.html)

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
