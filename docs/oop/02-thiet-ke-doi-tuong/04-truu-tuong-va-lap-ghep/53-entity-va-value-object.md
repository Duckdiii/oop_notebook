# 53. Entity và value object

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Đơn giữ định danh qua nhiều lần cập nhật. Dòng hàng hoặc địa chỉ gắn với đơn có thể được mô hình hóa theo giá trị.

## Mục tiêu học

So sánh hai snapshot đơn theo mã định danh và so sánh hai địa chỉ theo thành phần giá trị.

## Lý thuyết

Entity có định danh tồn tại qua thay đổi trạng thái. Hai snapshot khác nhau của cùng mã đơn là hai bản quan sát của một entity. Value object biểu diễn dữ liệu theo nội dung, chẳng hạn địa chỉ được so theo những thành phần đã định nghĩa.

Trong bài, `sameOrderAs` so riêng mã, còn `equals` của record snapshot so toàn bộ thành phần, kể cả trạng thái. Làm rõ hai phép so giúp test chọn đúng câu hỏi đang hỏi về danh tính hay dữ liệu.

Một kiểu dữ liệu có thể đóng vai trò khác ở ngữ cảnh khác. Địa chỉ trên đơn có thể là giá trị, trong khi một địa điểm nhận hàng cần theo dõi lịch sử bằng mã. Định danh dựa trên vòng đời miền.

### Cơ chế và hợp đồng

Câu hỏi phân loại hữu ích là nếu hai bản có thuộc tính giống nhau, nghiệp vụ có phân biệt chúng không? Hai đơn cùng giá vẫn là hai đơn nếu mã khác. Hai địa chỉ có thành phần đã chọn giống nhau có thể dùng thay nhau trong việc in nhãn.

### Đối chiếu thiết kế

Một entity được theo dõi qua thay đổi. Một snapshot record có thể giữ cả mã và trạng thái, với equals của snapshot so toàn bộ dữ liệu. Định nghĩa `sameOrderAs` cho câu hỏi về identity. Nếu dùng entity làm khóa, tránh đưa trạng thái mutable vào phép băm.

### Tự kiểm lý thuyết

**Câu hỏi.** Hai snapshot cùng đơn nhưng khác trạng thái có phải cùng bản quan sát không?

**Đáp án.** Không, chúng là hai ảnh trạng thái khác nhau của cùng thực thể. So theo identity hoặc theo toàn bộ snapshot tùy câu hỏi.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Lịch sử chăm sóc khách hàng ghi đơn ở nhiều trạng thái nhưng vẫn gom theo cùng mã. Địa chỉ gửi hàng thì có thể so theo nội dung.

## Thực hành

Tạo hai snapshot cùng mã đơn khác trạng thái và hai giá trị giống nội dung. Giải thích phép so sánh đã chọn. [Bài tham khảo 53](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/53-value-object-vs-entity)

## Lời giải Java từng bước

1. Cho snapshot đơn giữ mã và trạng thái, với phép so định danh riêng.
2. Dùng `record` cho địa chỉ để so theo thành phần.
3. So hai snapshot khác trạng thái của cùng đơn và hai bản địa chỉ độc lập.

[Mã Java](vi-du-java/Lesson053.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson053.java` từ thư mục gốc.

## Lỗi thường gặp

So tất cả trường để quyết định có phải cùng đơn khiến cập nhật trạng thái bị coi là đối tượng khác. Dùng phép so định danh riêng và giữ equals của snapshot theo dữ liệu khi phù hợp.

---

[Bài trước · 52. Interface Segregation](52-interface-segregation.md) · [Bài tiếp · 54. Lỗi miền mang ngữ cảnh](54-loi-mien-mang-ngu-canh.md)
