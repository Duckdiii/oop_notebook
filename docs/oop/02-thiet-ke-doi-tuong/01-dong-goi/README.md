# Đóng gói

[Lộ trình](../../README.md) / [Thiết kế đối tượng](../README.md) · Bài 26–32

## 26. Hành động nghiệp vụ thay setter

Kho bảo vệ số lượng qua các hành động nhập và xuất. Một setter số lượng bỏ qua lý do nghiệp vụ của thay đổi.

**Thực hành.** Nhập 8, xuất 3 rồi yêu cầu xuất 6. Kiểm tra còn 5 và ghi rõ lỗi. [Bài tham khảo 26](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/26-inventory-item)

**Lời giải Java từng bước.**

1. Giữ tồn kho trong một trường riêng.
2. Chỉ cập nhật qua `receive` và `dispatch`, kiểm tra thiếu hàng trước khi trừ.
3. Sau nhập 8, xuất 3 và thử xuất 6, tồn kho vẫn là 5.

[Mã Java](vi-du-java/Lesson026.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson026.java` từ thư mục gốc.

## 27. Value object và kiểm tra đầu vào

Một kiểu riêng gom chính sách kiểm tra và so sánh. Biểu diễn tương đương phải thống nhất với quy tắc nghiệp vụ.

**Thực hành.** Viết EmailAddress với quy tắc đơn giản và công bố giới hạn. Từ chối thiếu phần trước hoặc sau @. [Bài tham khảo 27](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/27-email-address)

**Lời giải Java từng bước.**

1. Đưa việc kiểm tra vào constructor của `EmailAddress`.
2. Ví dụ chỉ nhận chuỗi có đúng một dấu `@`, hai phần không rỗng và không có khoảng trắng.
3. So hai giá trị cùng nội dung rồi thử thiếu mỗi phần.

[Mã Java](vi-du-java/Lesson027.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson027.java` từ thư mục gốc.

## 28. Defensive copy

List.copyOf tạo snapshot cấu trúc. Phần tử mutable vẫn có thể phải sao chép riêng.

**Thực hành.** Đưa danh sách đầu vào vào roster, sửa danh sách gốc và đối chiếu snapshot trước đó. [Bài tham khảo 28](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/28-defensive-copy)

**Lời giải Java từng bước.**

1. Sao chép cấu trúc danh sách tại biên.
2. Dùng `Member` bất biến để snapshot không chia sẻ phần tử mutable.
3. Sửa thành viên trong danh sách nguồn và thử ghi vào bản đã sao.

[Mã Java](vi-du-java/Lesson028.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson028.java` từ thư mục gốc.

## 29. Thuộc tính tính toán

Giá trị tính được từ bản ghi nguồn có thể tính khi đọc để tránh đồng bộ hai bộ dữ liệu.

**Thực hành.** Lưu số phút từng ca. Sửa một ca và kiểm tra tổng được tính lại đúng. [Bài tham khảo 29](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/29-computed-property)

**Lời giải Java từng bước.**

1. Lưu thời lượng mỗi ca theo mã ca.
2. Tính tổng từ các giá trị hiện có khi đọc.
3. Sửa một ca và kiểm tra tổng phản ánh thay đổi.

[Mã Java](vi-du-java/Lesson029.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson029.java` từ thư mục gốc.

## 30. Bảo vệ dữ liệu nhạy cảm

Đóng gói cả cách hiển thị. toString và DTO phục vụ log cần chủ động bỏ giá trị nhạy cảm.

**Thực hành.** Tạo credential có dữ liệu giả và kiểm tra chuỗi debug chỉ chứa mã định danh. [Bài tham khảo 30](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/30-secret-field)

**Lời giải Java từng bước.**

1. Giữ giá trị nhạy cảm trong trường riêng của `Credential`.
2. Tự viết `toString()` chỉ nêu mã và tạo đối tượng log chỉ mang mã.
3. Dùng dữ liệu giả rồi kiểm tra cả hai chuỗi đều bỏ giá trị nhạy cảm.

[Mã Java](vi-du-java/Lesson030.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson030.java` từ thư mục gốc.

## 31. Bất biến nhiều trường

Khoảng thời gian yêu cầu start nhỏ hơn end. Kiểm tra cả cặp trong một thao tác.

**Thực hành.** Tạo hai khoảng chạm biên và quy ước [start, end). Kiểm tra chúng không chồng lấn. [Bài tham khảo 31](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/31-time-slot)

**Lời giải Java từng bước.**

1. Kiểm tra `start < end` cùng lúc khi tạo khoảng.
2. Quy ước đầu phải mở và so start của mỗi khoảng với end của khoảng kia.
3. Kiểm tra chạm biên, chồng lấn và khoảng rỗng.

[Mã Java](vi-du-java/Lesson031.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson031.java` từ thư mục gốc.

## 32. Máy trạng thái của đơn

Liệt kê các lệnh hợp lệ theo trạng thái. Báo lỗi trước khi sửa bất kỳ dữ liệu nào.

**Thực hành.** Kiểm tra xác nhận rồi giao, giao từ nháp, và xác nhận lại sau khi hủy. [Bài tham khảo 32](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/32-order-state-machine)

**Lời giải Java từng bước.**

1. Định nghĩa trạng thái bằng enum và hành động bằng phương thức riêng.
2. Mỗi hành động kiểm tra trạng thái nguồn trước khi ghi trạng thái đích.
3. Thử giao từ nháp, giao sau xác nhận và xác nhận sau hủy.

[Mã Java](vi-du-java/Lesson032.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson032.java` từ thư mục gốc.
