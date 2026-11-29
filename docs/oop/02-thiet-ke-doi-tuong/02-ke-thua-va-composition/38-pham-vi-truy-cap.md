# 38. Phạm vi truy cập

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

public dành cho hợp đồng công khai. protected tạo điểm phụ thuộc cho lớp con. private giữ phần cài đặt có thể đổi.

## Mục tiêu học

Chọn private, protected và public cho trạng thái, hành vi hỗ trợ lớp con và hợp đồng với caller.

## Tình huống thực tế

Một tài khoản ưu đãi cần kiểm ngưỡng số dư để xác định quyền lợi, còn lớp cơ sở giữ quyền thực hiện việc rút tiền.

## Thực hành

Giữ số dư private, cung cấp phương thức kiểm tra hạn mức cho lớp con và giữ phép cập nhật bên trong lớp sở hữu. [Bài tham khảo 38](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/38-access-levels)

## Lời giải Java từng bước

1. Giữ `balance` private trong lớp cha.
2. Cung cấp `canCover()` protected và giữ thay đổi tiền trong `withdraw()`.
3. Lớp con kiểm tra khoảng dự phòng qua API có sẵn.

[Mã Java](vi-du-java/Lesson038.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/02-ke-thua-va-composition/vi-du-java/Lesson038.java` từ thư mục gốc.

## Lỗi thường gặp

Khai báo balance là protected để lớp con tự trừ phá vỡ kiểm tra chung. Giữ trường private và công bố thao tác protected cụ thể như canCover.

---

[Bài trước · 37. Hành vi chung của tài khoản](37-hanh-vi-chung-cua-tai-khoan.md) · [Bài tiếp · 39. Ưu tiên composition khi chỉ tái sử dụng](39-uu-tien-composition-khi-chi-tai-su-dung.md)
