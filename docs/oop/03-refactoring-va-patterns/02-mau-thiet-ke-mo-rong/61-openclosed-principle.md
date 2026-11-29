# 61. Open–Closed Principle

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Tách điểm biến thiên lặp lại thành một hợp đồng. Nếu thay đổi chạm chính sách chung, chính hợp đồng vẫn có thể cần đổi.

## Mục tiêu học

Thêm policy phí thứ ba mà không sửa hàm quote và kiểm lại hai kết quả cũ.

## Lý thuyết

Open–Closed Principle khuyến khích bổ sung biến thể qua một điểm mở rộng ổn định. Tính đóng là tương đối với loại thay đổi đã chọn, chẳng hạn thêm công thức vận chuyển. Hợp đồng hiện có vẫn có thể cần đổi khi yêu cầu mới làm đổi quy tắc chung.

`quote` kiểm khối lượng rồi gọi `FeePolicy`. Chính sách nhận tại quầy có thể trả 0 mà không sửa phép kiểm chung. Nơi lắp ghép vẫn cần đăng ký hoặc chọn chính sách mới khi ứng dụng hỗ trợ thêm phương thức.

Giữ test cho giao thường và giao nhanh để chứng minh mở rộng không đổi hành vi cũ. Khi chỉ có một biến thể và chưa thấy thay đổi, giữ thiết kế đơn giản rồi tách điểm mở rộng lúc có yêu cầu cụ thể.

### Cơ chế và hợp đồng

Xác định loại thay đổi muốn bảo vệ. Thêm loại phí là mở rộng tập triển khai `FeePolicy`, còn đổi đơn vị đầu vào từ gam sang một cấu trúc mới làm thay đổi cả hợp đồng. OCP không đòi mọi yêu cầu tương lai đều thêm class mà không chỉnh mã.

### Đối chiếu thiết kế

Một thiết kế có thể đặt kiểm điều kiện chung trong quote và giữ biến thể ở policy. Lắp policy mới ở biên, rồi chạy test cũ. Nếu mới chỉ cần một công thức, thêm điểm mở rộng trước thời điểm có biến thể có thể tạo phụ thuộc dư. Quan sát loại thay đổi lặp lại trước khi tách.

### Tự kiểm lý thuyết

**Câu hỏi.** Thêm phí nhận tại quầy 0 đồng và đổi chính sách đầu vào chung có cùng mức tác động không?

**Đáp án.** Không. Ca đầu thêm biến thể. Ca sau đổi điều các policy cùng cam kết và có thể cần cập nhật hợp đồng, adapter và tests.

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
