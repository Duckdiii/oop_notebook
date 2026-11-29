# 48. Lớp trừu tượng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Dùng lớp trừu tượng khi các subtype cùng chia sẻ trạng thái, bất biến hoặc quy trình ổn định.

## Mục tiêu học

Chia sẻ phép kiểm tra hạn trong Plan và chứng minh hai subtype tính giá khác nhau trên cùng ngày.

## Lý thuyết

Lớp trừu tượng có thể giữ trạng thái và cài một phần hành vi nhưng không được trực tiếp tạo bằng `new`. Nó thích hợp khi nhiều subtype thực sự dùng chung bất biến hoặc quy trình. Lớp cụ thể phải cài các phương thức trừu tượng còn thiếu.

Trong `Plan`, constructor giữ ngày hết hạn, còn `activeOn` áp dụng cùng quy tắc cho mọi gói. `monthlyPrice` là điểm khác nhau. Điều này phân tách hành vi ổn định với phần cần từng loại tự chọn.

Lớp trừu tượng có thể cho caller làm việc qua một kiểu chung mà vẫn có cài đặt dùng lại. Nếu loại mới chỉ chia sẻ một vai trò và không cần trạng thái hay quy trình chung, một interface thường nhẹ hơn.

### Cơ chế và hợp đồng

Abstract class phù hợp khi kiểu cha có ý nghĩa nhưng cần thông tin subtype để hoàn thành hành vi. Constructor cha vẫn chạy mỗi khi dựng subtype. Nó có thể cất trạng thái chung và từ chối dữ liệu làm hỏng hợp đồng.

### Đối chiếu thiết kế

`Plan.activeOn` dùng ngày kết thúc chung, còn giá tháng phải do kiểu cụ thể cung cấp. Giữ activeOn final khi mọi subtype phải dùng đúng ranh giới ngày. Bản cài đặt mới có thể mở rộng phép tính giá mà không cần thêm nhánh trong caller.

### Tự kiểm lý thuyết

**Câu hỏi.** Khai báo `Plan p = new Basic(...)` có hợp lệ dù Plan abstract không?

**Đáp án.** Có. Biến mang kiểu cha, còn đối tượng được tạo là Basic cụ thể.

Đọc thêm. [Đặc tả Java 17 về lớp](https://docs.oracle.com/javase/specs/jls/se17/html/jls-8.html)

## Tình huống thực tế

Nền tảng đăng ký có gói cơ bản và nâng cao cùng hết hạn tại một mốc nhưng có mức phí tháng khác nhau.

## Thực hành

Viết hai gói dịch vụ cùng kiểm tra thời hạn, nhưng tính giá khác nhau. [Bài tham khảo 48](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/48-abstract-class)

## Lời giải Java từng bước

1. Đưa kiểm tra hạn gói vào lớp trừu tượng `Plan`.
2. Mỗi lớp con cài đặt `monthlyPrice()` theo mức giá của mình.
3. Cùng một ngày hết hạn được đánh giá giống nhau ở cả hai gói.

[Mã Java](vi-du-java/Lesson048.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson048.java` từ thư mục gốc.

## Lỗi thường gặp

Cho lớp con override luôn activeOn có thể làm cách tính ngày hết hạn bị lệch. Giữ hợp đồng thời hạn ở lớp cơ sở và mở điểm thay đổi cho giá.

---

[Bài trước · 47. Đa hình trong kiểm tra dữ liệu](../03-da-hinh-va-hop-dong/47-da-hinh-trong-kiem-tra-du-lieu.md) · [Bài tiếp · 49. Chọn interface hoặc abstract class](49-chon-interface-hoac-abstract-class.md)
