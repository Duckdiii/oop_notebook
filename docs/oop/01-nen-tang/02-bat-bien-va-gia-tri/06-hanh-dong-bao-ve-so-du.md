# 06. Hành động bảo vệ số dư

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Kiểm tra số tiền và hạn mức trước khi cập nhật đảm bảo lần rút bị từ chối giữ nguyên số dư.

## Mục tiêu học

Kiểm tra số tiền và số dư trước khi ghi, rồi chứng minh giao dịch bị từ chối giữ nguyên số dư.

## Lý thuyết

Số dư không âm là bất biến. Nạp và rút là các hành động miền với tiền dương. Rút còn có tiền điều kiện số tiền không vượt số dư. Bên ngoài có thể hiểu ý nghĩa của thay đổi qua tên thao tác.

Thực hiện kiểm tra trước rồi mới cập nhật. Khi rút thất bại, số dư cũ vẫn hợp lệ. Khi nạp, `Math.addExact` báo tràn kiểu `long` trước khi ghi thay vì âm thầm quấn sang một giá trị khác.

Sau nạp 100 và rút 40, số dư 60. Yêu cầu rút tiếp 70 bị chặn trước phép trừ. Chuỗi kiểm rồi ghi ở đây minh họa một lần gọi tuần tự. Nếu nhiều tiến trình cùng ghi số dư, cần đặt kiểm tra và ghi trong ranh giới nhất quán của kho.

### Cơ chế và hợp đồng

Viết hợp đồng theo tiền và hậu điều kiện. Nạp n chỉ hợp lệ nếu n dương và số dư mới biểu diễn được, sau thành công số dư tăng n. Rút n chỉ hợp lệ nếu n dương và n không vượt số dư, sau thành công số dư giảm n. Ở nhánh từ chối, số dư trước và sau phải bằng nhau.

### Đối chiếu thiết kế

Giữ số tiền bằng số nguyên khi đơn vị nhỏ nhất cố định. `long` có giới hạn nên phép cộng an toàn vẫn cần rõ. Ngoại lệ cho đầu vào sai phù hợp trong bài. Với yêu cầu hết số dư thường xuyên, API có thể trả kết quả nghiệp vụ có mã lý do để caller phân biệt với lỗi kết nối.

### Tự kiểm lý thuyết

**Câu hỏi.** Nạp 100 rồi rút đúng 100. Lần rút 1 tiếp theo trả gì và trạng thái cuối ra sao?

**Đáp án.** Lần rút đầu hợp lệ, để số dư 0. Lần tiếp theo thất bại và số dư giữ 0.

## Tình huống thực tế

Ví trả trước chỉ thực hiện thanh toán nếu số dư đủ cho khoản chi, kể cả khi khách gửi một số tiền âm do nhập sai.

## Thực hành

Nạp 100, rút 40, thử rút tiếp 70 và thử nạp 0. Số dư cuối là 60. [Bài tham khảo 06](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/06-bank-account)

## Lời giải Java từng bước

1. Chỉ cho phép đổi số dư qua `deposit` và `withdraw`.
2. Kiểm tra số tiền và hạn mức trước khi trừ.
3. Kiểm tra hai lệnh lỗi giữ số dư ở 60.

[Mã Java](vi-du-java/Lesson006.java) · Chạy `java --source 17 docs/oop/01-nen-tang/02-bat-bien-va-gia-tri/vi-du-java/Lesson006.java` từ thư mục gốc.

## Lỗi thường gặp

Trừ trước rồi mới kiểm tra sẽ lưu số dư sai nếu có ngoại lệ. Chặn số tiền không dương và tính đủ điều kiện trước khi đổi trạng thái.

---

[Bài trước · 05. Phương thức và dữ liệu của instance](../01-lop-va-doi-tuong/05-phuong-thuc-va-du-lieu-cua-instance.md) · [Bài tiếp · 07. Đối tượng bất biến](07-doi-tuong-bat-bien.md)
