# 37. Hành vi chung của tài khoản

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một thao tác chung có thể gọi chính sách phí. Hạn mức phải xét cả số rút và phí.

## Mục tiêu học

Tính tổng số tiền rút và phí trước khi đối chiếu với số dư, kể cả trường hợp vừa đủ.

## Lý thuyết

Tiền rút và phí cùng tiêu thụ số dư. Hành động rút cần so số dư với tổng khoản trừ. Việc đưa phí vào policy cho phép cùng một tài khoản áp dụng nhiều cách tính mà giữ chung thứ tự kiểm và cập nhật.

Ví dụ kiểm tiền dương, phí không âm rồi dùng `Math.addExact` tính tổng. Chỉ trừ nếu tổng không vượt số dư. Nếu không đủ hoặc tràn số, trạng thái tài khoản giữ nguyên.

Số dư 100 với phí 5 không đủ để rút 98 nhưng vừa đủ để rút 95. Khi đổi biểu phí theo loại tài khoản, chỉ thay policy. Khi nghiệp vụ chấp nhận nhiều tiền tệ, khoản phí cũng cần cùng loại tiền trước khi cộng.

### Cơ chế và hợp đồng

Tài khoản có bất biến số dư, còn phí là quy tắc thay đổi theo loại. Bài nguồn chia sẻ quy trình rút ở lớp cha và dùng hook cho phí. Notebook nhận hàm phí qua composition. Cả hai phải bảo vệ cùng chuỗi tính phí → kiểm tổng → ghi một lần.

### Đối chiếu thiết kế

Với gói miễn phí, policy trả 0. Với gói thu phí, kiểm phí không âm và cộng có kiểm tràn. Nếu nghiệp vụ có giới hạn theo ngày, tính tổng cần đối chiếu cả số dư lẫn hạn mức ngày. Chọn kế thừa khi subtype giữ hợp đồng, policy riêng khi chỉ thuật toán phí thay đổi.

### Tự kiểm lý thuyết

**Câu hỏi.** Tài khoản có 100, rút 95 và phí 5. Điều kiện đủ nên dùng `<` hay `<=`?

**Đáp án.** Tổng phải nhỏ hơn hoặc bằng số dư nếu cho phép rút hết. Sau lệnh hợp lệ còn 0.

## Tình huống thực tế

Ví thanh toán miễn phí cho gói cơ bản và thu một mức phí cho giao dịch khác. Số dư phải đủ cho cả hai phần của khoản rút.

## Thực hành

Số dư 100, phí 5, thử rút 98 rồi 95. Lần đầu bị từ chối, lần hai còn 0. [Bài tham khảo 37](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/37-account-types)

## Lời giải Java từng bước

1. Tiêm công thức phí vào tài khoản qua constructor.
2. Tính tổng cần trừ gồm số rút và phí trước khi so số dư.
3. Thử rút 98 rồi 95 từ số dư 100 với phí 5.

[Mã Java](vi-du-java/Lesson037.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/02-ke-thua-va-composition/vi-du-java/Lesson037.java` từ thư mục gốc.

## Lỗi thường gặp

Chỉ đối chiếu số tiền rút sẽ có thể để số dư âm sau khi áp phí. Tính tổng bằng phép cộng có kiểm tràn trước khi ghi.

---

[Bài trước · 36. Template Method](36-template-method.md) · [Bài tiếp · 38. Phạm vi truy cập](38-pham-vi-truy-cap.md)
