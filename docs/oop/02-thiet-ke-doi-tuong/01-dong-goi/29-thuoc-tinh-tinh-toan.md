# 29. Thuộc tính tính toán

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Giá trị tính được từ bản ghi nguồn có thể tính khi đọc để tránh đồng bộ hai bộ dữ liệu.

## Mục tiêu học

Tính tổng phút từ dữ liệu ca và kiểm tra tổng tự phản ánh việc sửa một ca.

## Lý thuyết

Computed property lấy giá trị từ các trường nguồn khi caller đọc. Bảng công có từng ca và số phút của ca, do đó tổng được xác định bởi các bản ghi hiện có. Dùng khóa ca cho phép cập nhật đúng một ca.

Map lưu một giá trị cho mỗi mã ca. Khi sửa 90 phút thành 30, phép tính tổng duyệt giá trị mới ngay lần đọc tiếp theo. Tổng trả về `long` dù số phút từng ca là `int` để có phạm vi lớn hơn.

Tính mỗi lần đọc có chi phí theo số ca. Nếu tổng cần được đọc rất thường xuyên, cache hoặc lưu tổng có thể hợp lý, nhưng phải xác định cách cập nhật và kiểm nhất quán khi thêm, sửa hoặc xóa dữ liệu nguồn.

### Cơ chế và hợp đồng

Một giá trị dẫn xuất có thể được tính khi đọc, cache trong đối tượng, hoặc materialize ở kho dữ liệu. Mỗi lựa chọn đổi chi phí. Tính theo n ca tốn O(n) mỗi lần đọc nhưng không có cache cần làm mới. Tổng lưu sẵn đọc nhanh nhưng phải sửa đúng ở mọi đường ghi.

### Đối chiếu thiết kế

Nếu chấm công đọc tổng rất thường xuyên, có thể lưu tổng theo tháng và cập nhật cùng transaction với thêm, sửa, xóa ca. Khi cho phép thay một ca, cập nhật tổng phải trừ bản cũ rồi cộng bản mới. Thuộc tính có ràng buộc làm tròn nên tính theo đơn vị đã thống nhất.

### Tự kiểm lý thuyết

**Câu hỏi.** Ca sáng 90 và chiều 60, sửa sáng thành 30. Tổng lưu sẵn nên cập nhật thế nào?

**Đáp án.** Tổng mới là 150 − 90 + 30 = 90. Cộng 30 trực tiếp sẽ tính ca sáng hai lần.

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
