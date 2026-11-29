# 10. Trạng thái và thời điểm

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Truyền thời điểm vào thao tác giúp kiểm tra quy tắc hết hạn ngay tại ranh giới.

## Mục tiêu học

Kiểm tra vé còn hiệu lực ngay trước hạn và hết hiệu lực ngay tại hoặc sau hạn bằng Instant.

## Lý thuyết

`Instant` biểu diễn một mốc trên trục thời gian. Hai máy có thể hiển thị giờ địa phương khác nhau cho cùng một instant. Chuyển về instant trước khi kiểm hạn giúp phép so không phụ thuộc máy gọi.

Bài dùng quy ước còn hiệu lực khi `now.isBefore(expiresAt)`. Đây là nửa khoảng kết thúc mở. Ngay đúng mốc expiresAt, kết quả là hết hạn. Truyền `now` vào phương thức giúp tái tạo chính xác các mốc cần thử.

Với hạn 10:00 UTC, 09:59:59.999999999 vẫn hợp lệ còn 10:00:00 thì hết hạn. Nếu nghiệp vụ quy định theo ngày địa phương, chọn múi giờ trước khi đổi ngày sang mốc so sánh.

### Cơ chế và hợp đồng

Vé có hai chiều mô hình khác nhau: định danh vé và hiệu lực theo thời gian. Bản Java của notebook minh họa hiệu lực bằng `Instant`. Bài nguồn minh họa kiểu dữ liệu lớp bằng bộ đếm tạo mã. Trường instance giữ mã từng vé, còn bộ đếm `static` nếu có được dùng chung trong phạm vi lớp đã nạp.

### Đối chiếu thiết kế

Bộ đếm đơn lẻ trong JVM có thể cấp số cho ví dụ. Nếu nhiều luồng, cần tránh hai lần tăng trùng. Nếu nhiều tiến trình hoặc cần mã tồn tại qua khởi động lại, dùng nguồn định danh bền vững. Quy tắc hết hạn vẫn nên so hai instant và độc lập với cách cấp mã.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu khởi động lại tiến trình, bộ đếm static vừa dùng có tự tiếp tục từ giá trị đã cấp không?

**Đáp án.** Không. Dữ liệu lớp khởi tạo lại. Mã cần tính duy nhất dài hạn phải được cấp hoặc lưu bằng cơ chế phù hợp.

## Tình huống thực tế

Cổng vào sự kiện đóng quyền quét vé lúc 10:00 UTC. Máy quét ở nhiều múi giờ cần áp dụng cùng một mốc.

## Thực hành

Chọn quy tắc hết hạn tại đúng mốc. Kiểm tra ngay trước, ngay tại và ngay sau mốc. [Bài tham khảo 10](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/10-ticket)

## Lời giải Java từng bước

1. Giữ thời điểm hết hạn bằng `Instant`.
2. Dùng `now.isBefore(expiresAt)` làm điều kiện còn hiệu lực.
3. Kiểm tra ngay trước, đúng mốc và ngay sau mốc.

[Mã Java](vi-du-java/Lesson010.java) · Chạy `java --source 17 docs/oop/01-nen-tang/02-bat-bien-va-gia-tri/vi-du-java/Lesson010.java` từ thư mục gốc.

## Lỗi thường gặp

So chuỗi giờ địa phương hoặc dùng điều kiện bao gồm thời điểm hết hạn gây sai ở ranh giới. Truyền Instant của lượt quét và dùng isBefore.

---

[Bài trước · 09. Giá trị và tham chiếu](09-gia-tri-va-tham-chieu.md) · [Bài tiếp · 11. Composition và ủy quyền](../03-quan-he-va-tap-hop/11-composition-va-uy-quyen.md)
