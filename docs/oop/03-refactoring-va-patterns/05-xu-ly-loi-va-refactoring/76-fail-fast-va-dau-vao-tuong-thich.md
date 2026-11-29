# 76. Fail fast và đầu vào tương thích

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Từ chối sớm khi thiếu dữ liệu bắt buộc. Với hợp đồng phiên bản có mở rộng, client có thể bỏ qua trường tùy chọn chưa biết.

## Mục tiêu học

Đọc trường bắt buộc đúng kiểu, chấp nhận trường tùy chọn chưa biết và từ chối hai dạng thiếu hoặc sai kiểu.

## Lý thuyết

Fail fast xác thực các điều kiện cần để dữ liệu dùng được ngay tại biên. Tolerant reader chỉ bỏ qua phần mở rộng mà chính sách tương thích cho phép. Hai ý có thể cùng áp dụng với một DTO.

Bài yêu cầu `id` là chuỗi có nội dung, đồng thời bỏ qua trường chưa biết. Lỗi thiếu hoặc sai kiểu được chặn sớm. Trường thêm mà client cũ không cần không làm thay đổi dữ liệu miền được dựng.

Cần phân biệt thiếu, null và giá trị mặc định nếu giao thức gán nghĩa khác nhau cho chúng. Khi trường mới là bắt buộc hoặc thay đổi ngữ nghĩa cũ, chọn kế hoạch phiên bản hoặc di trú phù hợp.

### Cơ chế và hợp đồng

Không phải mọi dữ liệu chưa biết đều là lỗi. Fail fast đúng cho thông tin bắt buộc để nghiệp vụ chạy an toàn, ví dụ ID sai kiểu. Tolerant reader phù hợp khi giao thức cho mở rộng với trường tùy chọn. Xác định đầu vào nào là lỗi, trường nào được bỏ qua và nơi báo.

### Đối chiếu thiết kế

Một client cũ có thể đọc DTO mới khi field bổ sung không đổi nghĩa cũ. Nhưng trường giống tên, đổi kiểu hoặc đổi mặc định vẫn có thể phá hợp đồng. Nếu bản ghi thiếu ID, chặn tại adapter thay vì tạo entity nửa hợp lệ. Nếu đầu vào batch, có thể ghi lỗi từng dòng thay vì làm hỏng cả lô nếu nghiệp vụ cho phép.

### Tự kiểm lý thuyết

**Câu hỏi.** Một trường trạng thái có mã mới có nên bị bỏ qua như một field mới không?

**Đáp án.** Không nhất thiết. Đó là giá trị lạ của trường đã biết và có thể ảnh hưởng quyết định. Quy định xử lý theo hợp đồng phiên bản.

## Tình huống thực tế

API hồ sơ bổ sung một trường cho client mới. Client cũ vẫn đọc được ID, còn bản ghi không có ID phải bị chặn.

## Thực hành

Đọc DTO có trường mới thành công. Vẫn từ chối bản ghi thiếu mã hoặc sai kiểu. [Bài tham khảo 76](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/76-fail-fast)

## Lời giải Java từng bước

1. Đọc đúng trường bắt buộc và kiểm cả kiểu lẫn giá trị.
2. Bỏ qua trường mới khi màn hình chưa sử dụng nó.
3. Thử DTO có trường mở rộng, thiếu ID và ID sai kiểu.

[Mã Java](vi-du-java/Lesson076.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/vi-du-java/Lesson076.java` từ thư mục gốc.

## Lỗi thường gặp

Từ chối mọi trường dư làm thay đổi cộng thêm trở thành lỗi tương thích. Kiểm nghiêm trường bắt buộc và bỏ qua trường bổ sung theo hợp đồng.

---

[Bài trước · 75. Khóa băm và giá trị thay đổi](../04-vong-doi-va-ranh-gioi/75-khoa-bam-va-gia-tri-thay-doi.md) · [Bài tiếp · 77. Result và exception](77-result-va-exception.md)
