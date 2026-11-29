# 29. Thuộc tính tính toán

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Giá trị tính được từ bản ghi nguồn có thể tính khi đọc để tránh đồng bộ hai bộ dữ liệu.

## Mục tiêu học

Tính tổng phút từ dữ liệu ca và kiểm tra tổng tự phản ánh việc sửa một ca.

## Lý thuyết

Computed property lấy giá trị từ các trường nguồn khi caller đọc. Bảng công có từng ca và số phút của ca, do đó tổng được xác định bởi các bản ghi hiện có. Dùng khóa ca cho phép cập nhật đúng một ca.

Map lưu một giá trị cho mỗi mã ca. Khi sửa 90 phút thành 30, phép tính tổng duyệt giá trị mới ngay lần đọc tiếp theo. Tổng trả về `long` dù số phút từng ca là `int` để có phạm vi lớn hơn.

Tính mỗi lần đọc có chi phí theo số ca. Nếu tổng cần được đọc rất thường xuyên, cache hoặc lưu tổng có thể hợp lý, nhưng phải xác định cách cập nhật và kiểm nhất quán khi thêm, sửa hoặc xóa dữ liệu nguồn.

## Tình huống thực tế

Bảng công cho phép điều chỉnh ca sáng trước khi chốt tháng. Tổng thời gian cần tính lại từ các bản ghi ca hiện tại.

## Thực hành

Lưu số phút từng ca. Sửa một ca và kiểm tra tổng được tính lại đúng. [Bài tham khảo 29](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/29-computed-property)

## Lời giải Java từng bước

1. Lưu thời lượng mỗi ca theo mã ca.
2. Tính tổng từ các giá trị hiện có khi đọc.
3. Sửa một ca và kiểm tra tổng phản ánh thay đổi.

[Mã Java](vi-du-java/Lesson029.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson029.java` từ thư mục gốc.

## Lỗi thường gặp

Vừa lưu tổng vừa sửa bản ghi ca làm hai giá trị dễ lệch khi bỏ sót một đường cập nhật. Tính từ nguồn hoặc đồng bộ trong cùng thao tác nếu cần lưu tổng.

---

[Bài trước · 28. Defensive copy](28-defensive-copy.md) · [Bài tiếp · 30. Bảo vệ dữ liệu nhạy cảm](30-bao-ve-du-lieu-nhay-cam.md)
