# 32. Máy trạng thái của đơn

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Liệt kê các lệnh hợp lệ theo trạng thái. Báo lỗi trước khi sửa bất kỳ dữ liệu nào.

## Mục tiêu học

Lập bảng trạng thái theo từng lệnh và kiểm thử thao tác hợp lệ, vượt bước và thao tác sau hủy.

## Tình huống thực tế

Ứng dụng giao nhận nhận lệnh giao từ một tiến trình tự động. Khi đơn còn nháp, tiến trình phải nhận lỗi và giữ bản nháp để xử lý tiếp.

## Thực hành

Kiểm tra xác nhận rồi giao, giao từ nháp, và xác nhận lại sau khi hủy. [Bài tham khảo 32](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/32-order-state-machine)

## Lời giải Java từng bước

1. Định nghĩa trạng thái bằng enum và hành động bằng phương thức riêng.
2. Mỗi hành động kiểm tra trạng thái nguồn trước khi ghi trạng thái đích.
3. Thử giao từ nháp, giao sau xác nhận và xác nhận sau hủy.

[Mã Java](vi-du-java/Lesson032.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson032.java` từ thư mục gốc.

## Lỗi thường gặp

Kiểm trạng thái sau khi đã ghi đích làm lần gọi sai vẫn thay đổi đơn. Xác thực trạng thái nguồn trước cập nhật và kiểm cả đường bị từ chối.

---

[Bài trước · 31. Bất biến nhiều trường](31-bat-bien-nhieu-truong.md) · [Bài tiếp · 33. Phân cấp kiểu](../02-ke-thua-va-composition/33-phan-cap-kieu.md)
