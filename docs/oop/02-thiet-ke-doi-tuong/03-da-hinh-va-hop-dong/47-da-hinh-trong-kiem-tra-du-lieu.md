# 47. Đa hình trong kiểm tra dữ liệu

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Mỗi quy tắc có thể trả lỗi có mã, rồi lớp điều phối kết hợp các kết quả theo thứ tự công bố.

## Mục tiêu học

Viết nhiều Rule độc lập và xác nhận kết quả lỗi giữ thứ tự đăng ký đã công bố.

## Lý thuyết

Đa hình có thể tổ chức kiểm tra dữ liệu theo từng `Rule`. Mỗi rule chấp nhận cùng kiểu đầu vào và trả một vi phạm có thể vắng mặt. Bộ điều phối duyệt các rule thay vì nhúng tất cả điều kiện vào một phương thức.

Bài dùng danh sách có thứ tự và gom các vi phạm. Chế độ gom hết giúp caller sửa nhiều lỗi trong một lượt. Chế độ dừng ở lỗi đầu có thể phù hợp khi rule sau phụ thuộc dữ liệu đã qua bước kiểm trước.

Giữ rule thuần để chạy riêng và tránh việc thứ tự vô tình thay đổi dữ liệu. Quy tắc có phụ thuộc cần ghi rõ tiền điều kiện hoặc gom thành một bước. Mã lỗi ổn định giúp caller ánh xạ sang thông báo theo ngôn ngữ.

### Cơ chế và hợp đồng

Một danh sách rule nhỏ tạo chỗ mở rộng khi điều kiện độc lập, có thể lắp theo use case. Mỗi rule phát hiện một vi phạm và trả mã thay vì in ra hoặc tự ghi dữ liệu. Bộ điều phối quyết định trình tự và chiến lược gom lỗi.

### Đối chiếu thiết kế

Nếu rule kiểm tổng chỉ hợp lệ sau khi mọi giá được parse, không nên chạy nó trên số liệu lỗi. Chia bước xác thực cấu trúc và bước luật miền. Với vài điều kiện bắt buộc và ổn định, những if trực tiếp có thể rõ hơn registry nhiều lớp.

### Tự kiểm lý thuyết

**Câu hỏi.** Thêm một rule mới có cần cập nhật mọi màn hình không?

**Đáp án.** Không nếu các màn hình đã dùng tập rule phù hợp và cùng hiểu mã lỗi. Nếu màn hình hiển thị thông báo theo mã, cần bổ sung ánh xạ cho lỗi mới.

## Tình huống thực tế

Biểu mẫu nhập đơn có thể báo cùng lúc lỗi đơn trống và lỗi dòng dữ liệu để nhân viên sửa một lượt.

## Thực hành

Kiểm tra đơn trống và dòng hàng lỗi cùng lúc. Quy định rõ dừng ở lỗi đầu hay trả cả hai. [Bài tham khảo 47](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/47-polymorphic-validation)

## Lời giải Java từng bước

1. Dùng mỗi `Rule` để kiểm một điều kiện và trả mã lỗi có thể vắng mặt.
2. Kết hợp tất cả theo thứ tự đăng ký thay vì dừng ở lỗi đầu.
3. Kiểm tra một đơn trống đồng thời có dòng lỗi và một đơn hợp lệ.

[Mã Java](vi-du-java/Lesson047.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson047.java` từ thư mục gốc.

## Lỗi thường gặp

Đưa cả kiểm tra lẫn hiệu ứng phụ vào chuỗi luật làm thứ tự ảnh hưởng ngoài dự kiến. Giữ quy tắc chỉ trả mã lỗi và quyết định rõ gom hết hay dừng ở lỗi đầu.

---

[Bài trước · 46. Comparable và Comparator](46-comparable-va-comparator.md) · [Bài tiếp · 48. Lớp trừu tượng](../04-truu-tuong-va-lap-ghep/48-lop-truu-tuong.md)
