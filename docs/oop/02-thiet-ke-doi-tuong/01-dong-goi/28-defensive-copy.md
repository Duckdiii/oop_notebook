# 28. Defensive copy

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

List.copyOf tạo snapshot cấu trúc. Phần tử mutable vẫn có thể phải sao chép riêng.

## Mục tiêu học

Sao chép danh sách khi tạo roster và kiểm tra việc thay phần tử trong dữ liệu nguồn không làm đổi roster.

## Lý thuyết

Defensive copy tách dữ liệu người gọi đang sở hữu khỏi trạng thái lớp cần bảo vệ. Sao ở đầu vào chặn các thay đổi tiếp theo trên danh sách gốc. Trả bản chỉ đọc hoặc bản sao ở đầu ra chặn caller ghi trực tiếp.

`List.copyOf` chỉ sao cấu trúc. Ví dụ dùng `Member` dạng record chứa `String`, nên cả phần tử cũng bất biến. Nếu mỗi phần tử có trường sửa được, hai danh sách vẫn có thể nhìn thấy cùng thay đổi qua cùng tham chiếu.

Với roster cần giữ đúng danh sách khi chốt, hãy kiểm cả thao tác thay phần tử ở nguồn và sửa danh sách trả ra. Nếu số lượng phần tử lớn, cân nhắc chụp ở đúng ranh giới thay vì sao lại mỗi lần đọc.

### Cơ chế và hợp đồng

Quyền sửa có thể lọt qua alias dù field riêng và final. Có hai cửa: danh sách được caller truyền vào và danh sách lớp trả ra. Cắt alias tại đầu vào nếu cần snapshot, rồi chỉ công bố cấu trúc không sửa được hoặc truy vấn theo mục đích tại đầu ra.

### Đối chiếu thiết kế

Một shallow copy sao các vị trí nhưng giữ tham chiếu phần tử. Nếu roster giữ `Member` mutable và caller sửa tên qua một tham chiếu cũ, một `List.copyOf` vẫn thấy tên mới. Deep copy không phải luôn cần, nhưng lựa chọn phần tử bất biến phải khớp cam kết chụp dữ liệu.

### Tự kiểm lý thuyết

**Câu hỏi.** Một danh sách immutable chứa `StringBuilder` có được xem là snapshot bất biến hoàn toàn không?

**Đáp án.** Không. Danh sách không thay vị trí được, nhưng nội dung từng builder có thể bị sửa qua alias.

Đọc thêm. [Tài liệu List.copyOf của Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/List.html#copyOf%28java.util.Collection%29)

## Tình huống thực tế

Hệ thống thi gửi danh sách thí sinh cho giám thị trước giờ thi trong khi nhóm điều phối vẫn chỉnh danh sách nguồn.

## Thực hành

Đưa danh sách đầu vào vào roster, sửa danh sách gốc và đối chiếu snapshot trước đó. [Bài tham khảo 28](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/28-defensive-copy)

## Lời giải Java từng bước

1. Sao chép cấu trúc danh sách tại biên.
2. Dùng `Member` bất biến để snapshot không chia sẻ phần tử mutable.
3. Sửa thành viên trong danh sách nguồn và thử ghi vào bản đã sao.

[Mã Java](vi-du-java/Lesson028.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson028.java` từ thư mục gốc.

## Lỗi thường gặp

Bản sao danh sách vẫn chia sẻ các phần tử nếu chúng mutable. Chọn Member bất biến, hoặc sao chép trạng thái của các phần tử tại biên.

---

[Bài trước · 27. Value object và kiểm tra đầu vào](27-value-object-va-kiem-tra-dau-vao.md) · [Bài tiếp · 29. Thuộc tính tính toán](29-thuoc-tinh-tinh-toan.md)
