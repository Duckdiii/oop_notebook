# 79. Tiến hóa hợp đồng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Đổi mặc định, nullability hoặc quy tắc trạng thái có thể phá client dù mã vẫn biên dịch.

## Mục tiêu học

Dùng fixture cũ và mới để xác nhận trường tùy chọn mới vẫn giữ mặc định cho client hiện có.

## Lý thuyết

Tương thích hợp đồng bao gồm định dạng, mặc định và hành vi quan sát được. Client cũ vẫn cần nhận phản hồi theo ý nghĩa đã thỏa thuận khi gửi dữ liệu hợp lệ trước đây. Biên dịch thành công chưa đủ để kiểm điều đó.

Bài thêm tùy chọn `label`. Khi khóa chưa được gửi, mặc định vẫn là `Order`. Khi caller gửi `Invoice`, kết quả thay đổi có chủ đích. Fixture cho hai đường này giữ rõ hành vi cũ và nơi hành vi mới bắt đầu.

Thay kiểu, đổi giá trị mặc định hoặc đổi ý nghĩa null có thể là thay đổi phá vỡ. Ghi lại hợp đồng và dùng test chạy với mẫu request thật đã hỗ trợ trước khi quyết định kế hoạch chuyển đổi.

### Cơ chế và hợp đồng

Tương thích chữ ký, tương thích nhị phân và tương thích hành vi là ba câu hỏi. Java interface có thể thêm default method để giảm yêu cầu sửa các lớp triển khai, nhưng mặc định mới vẫn có thể làm thay đổi hành vi hoặc gây xung đột khi có nhiều interface.

### Đối chiếu thiết kế

Bài minh họa thêm field `label` vào request và giữ mặc định cũ. Dùng cả fixture client cũ và mới để kiểm. Nếu dự định bỏ tên cũ hoặc đổi giá trị mặc định, công bố giai đoạn tương thích và kiểm cả client đã lưu payload cũ. Hợp đồng dữ liệu chi phối hành vi qua nhiều bản deploy.

### Tự kiểm lý thuyết

**Câu hỏi.** Thêm một phương thức default hoặc field tùy chọn có luôn tương thích không?

**Đáp án.** Không. Còn phải xem mặc định, xung đột, serialization và kết quả mà các caller hiện tại quan sát được.

## Tình huống thực tế

API xuất đơn thêm nhãn tùy chọn cho client mới. Client in hóa đơn cũ vẫn cần cùng nội dung khi không gửi nhãn.

## Thực hành

Dùng fixture request cũ và mới. Kiểm tra thêm một trường tùy chọn giữ nguyên kết quả client cũ. [Bài tham khảo 79](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/79-contract-evolution)

## Lời giải Java từng bước

1. Chốt fixture request cũ chứa ID và cách phản hồi cũ.
2. Đọc thêm trường tùy chọn với mặc định tương thích.
3. Kiểm tra request cũ, request mới có mặc định và request chủ động thay đổi tùy chọn.

[Mã Java](vi-du-java/Lesson079.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/vi-du-java/Lesson079.java` từ thư mục gốc.

## Lỗi thường gặp

Thay mặc định cùng lúc thêm trường tạo lỗi dù request cũ vẫn biên dịch. So phản hồi cũ và mới bằng fixture có và không có trường thêm.

---

[Bài trước · 78. Ánh xạ DTO](78-anh-xa-dto.md) · [Bài tiếp · 80. Refactor một lớp ôm nhiều việc](80-refactor-mot-lop-om-nhieu-viec.md)
