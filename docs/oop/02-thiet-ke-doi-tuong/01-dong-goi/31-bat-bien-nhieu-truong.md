# 31. Bất biến nhiều trường

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Khoảng thời gian yêu cầu start nhỏ hơn end. Kiểm tra cả cặp trong một thao tác.

## Mục tiêu học

Tạo khoảng thời gian hợp lệ và xác định chính xác giao nhau theo quy ước đầu phải mở.

## Lý thuyết

Một bất biến nhiều trường mô tả quan hệ giữa chúng. Lịch cần start nhỏ hơn end, nên hai giá trị phải được kiểm như một cặp. Hai setter độc lập có thể tạo một khoảng đảo dù mỗi mốc riêng có vẻ hợp lệ.

Với nửa khoảng `[start, end)`, đầu được tính và cuối không được tính. Hai khoảng giao nhau nếu đầu mỗi khoảng nhỏ hơn cuối khoảng kia. Điều kiện này xử lý cả trường hợp một khoảng nằm hoàn toàn trong khoảng còn lại.

Hai ca [9, 10) và [10, 11) chạm ở 10 nhưng được đặt liền kề. Hai ca [9, 10) và [8, 11) giao nhau. Với giờ thật, chọn kiểu thời gian và quy ước múi giờ trước khi kiểm.

### Cơ chế và hợp đồng

Khoảng thời gian có hai đầu, nên quy tắc chỉnh sửa cần xem cặp mới. Một thao tác `reschedule(newStart, newEnd)` kiểm cặp và cập nhật cùng lúc. Hai setter riêng có thể chặn một thay đổi hợp lệ ở bước trung gian, ví dụ dời [9,10) thành [11,12) lần lượt theo từng trường.

### Đối chiếu thiết kế

Điều kiện giao nhau của hai khoảng nửa mở là `startA < endB && startB < endA`. Có thể suy từ phủ định của tách rời: A kết thúc trước hoặc đúng lúc B bắt đầu, hoặc ngược lại. Quy ước cuối mở phải được dùng cả khi đọc dữ liệu lẫn tính trùng.

### Tự kiểm lý thuyết

**Câu hỏi.** Khoảng [9,10) và [10,10) có thể cùng tồn tại không?

**Đáp án.** Theo constructor của bài, khoảng thứ hai bị từ chối vì start phải nhỏ hơn end. Khoảng [10,11) thì hợp lệ và không giao khoảng đầu.

## Tình huống thực tế

Lịch mượn phòng cho phép một ca 9:00–10:00 và ca sau bắt đầu đúng 10:00 mà không báo trùng.

## Thực hành

Tạo hai khoảng chạm biên và quy ước [start, end). Kiểm tra chúng không chồng lấn. [Bài tham khảo 31](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/31-time-slot)

## Lời giải Java từng bước

1. Kiểm tra `start < end` cùng lúc khi tạo khoảng.
2. Quy ước đầu phải mở và so start của mỗi khoảng với end của khoảng kia.
3. Kiểm tra chạm biên, chồng lấn và khoảng rỗng.

[Mã Java](vi-du-java/Lesson031.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson031.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng <= khi dò giao nhau làm hai khoảng chạm biên bị coi là trùng. Dùng so sánh nghiêm ngặt và từ chối start >= end khi tạo.

---

[Bài trước · 30. Bảo vệ dữ liệu nhạy cảm](30-bao-ve-du-lieu-nhay-cam.md) · [Bài tiếp · 32. Máy trạng thái của đơn](32-may-trang-thai-cua-don.md)
