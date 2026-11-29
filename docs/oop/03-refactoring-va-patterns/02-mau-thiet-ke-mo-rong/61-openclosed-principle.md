# 61. Open–Closed Principle

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Tách điểm biến thiên lặp lại thành một hợp đồng. Nếu thay đổi chạm chính sách chung, chính hợp đồng vẫn có thể cần đổi.

## Mục tiêu học

Thêm policy phí thứ ba mà không sửa hàm quote và kiểm lại hai kết quả cũ.

## Lý thuyết

Open–Closed Principle khuyến khích bổ sung biến thể qua một điểm mở rộng ổn định. Tính đóng là tương đối với loại thay đổi đã chọn, chẳng hạn thêm công thức vận chuyển. Hợp đồng hiện có vẫn có thể cần đổi khi yêu cầu mới làm đổi quy tắc chung.

`quote` kiểm khối lượng rồi gọi `FeePolicy`. Chính sách nhận tại quầy có thể trả 0 mà không sửa phép kiểm chung. Nơi lắp ghép vẫn cần đăng ký hoặc chọn chính sách mới khi ứng dụng hỗ trợ thêm phương thức.

Giữ test cho giao thường và giao nhanh để chứng minh mở rộng không đổi hành vi cũ. Khi chỉ có một biến thể và chưa thấy thay đổi, giữ thiết kế đơn giản rồi tách điểm mở rộng lúc có yêu cầu cụ thể.

## Tình huống thực tế

Cửa hàng thêm hình thức nhận tại quầy miễn phí bên cạnh giao thường và giao nhanh, trong khi các công thức cũ vẫn áp dụng.

## Thực hành

Thêm loại phí thứ ba và đếm tệp cần sửa. Kiểm tra hai loại cũ giữ kết quả. [Bài tham khảo 61](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/61-open-closed)

## Lời giải Java từng bước

1. Đặt công thức phí sau `FeePolicy`.
2. Để `quote` kiểm tra đầu vào và chuyển việc tính sang policy.
3. Thêm loại miễn phí chỉ bằng policy mới và thử lại hai loại cũ.

[Mã Java](vi-du-java/Lesson061.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/02-mau-thiet-ke-mo-rong/vi-du-java/Lesson061.java` từ thư mục gốc.

## Lỗi thường gặp

Đoán trước mọi biến thể rồi tạo nhiều extension point làm khó đọc. Tách hợp đồng ở điểm đã có biến thể cụ thể và giữ kiểm thử cũ.

---

[Bài trước · 60. Law of Demeter](../01-trach-nhiem-va-gan-ket/60-law-of-demeter.md) · [Bài tiếp · 62. Handler registry](62-handler-registry.md)
