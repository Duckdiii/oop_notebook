# 81. Ubiquitous Language

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Tên hành động, trạng thái và báo cáo phải mang cùng nghĩa giữa người dùng nghiệp vụ, mã nguồn và test. Số thứ tự enum không diễn tả quy tắc doanh thu.

## Mục tiêu học

Diễn đạt tiêu chí doanh thu bằng tên trạng thái và kiểm tổng với đơn đã đặt, đã thanh toán, đã giao và đã hủy.

## Lý thuyết

Ubiquitous Language là ngôn ngữ nghiệp vụ dùng nhất quán trong trao đổi, mô hình, mã nguồn và test bên trong một bounded context. Một thuật ngữ như doanh thu được xác định theo chính sách của báo cáo đang xét.

Ví dụ `countsAsRevenue` diễn tả tiêu chí gồm đã thanh toán và đã giao. Thứ tự khai báo trạng thái không chứa ý nghĩa kế toán. Đặt tiêu chí thành tên giúp nghiệp vụ và kỹ thuật cùng rà đúng tập trạng thái được tính.

Hai báo cáo có thể hợp lệ khi dùng hai định nghĩa khác nhau, ví dụ tiền đã thu và doanh thu ghi nhận theo kỳ. Khi đó đặt tên riêng cho mỗi phép tính, dùng các ví dụ có đơn hủy hoặc được hoàn tiền để xác nhận phạm vi.

### Cơ chế và hợp đồng

Cùng một từ có thể hợp lệ theo nhiều quy tắc. Kế toán theo ngày ghi nhận và tổng đài theo tiền đã thu có thể nhìn cùng một đơn nhưng hỏi hai số khác nhau. Đặt tên theo câu hỏi, viết ví dụ có đơn hủy hoặc hoàn tiền và cho người nghiệp vụ xác nhận.

### Đối chiếu thiết kế

Tạo ma trận trạng thái → có cộng hay không, rồi ánh xạ thành hàm mang nghĩa. Mã lưu trữ hoặc ordinal chỉ hỗ trợ chuyển dữ liệu và có thể đổi khi thêm enum. Khi tên nghiệp vụ đổi, rà đồng thời thuật ngữ trong test, báo cáo và cổng tích hợp liên quan.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu chèn trạng thái REFUNDED ở cuối enum, một phép `status.ordinal() >= 2` có thể gây lỗi gì?

**Đáp án.** Nó có thể cộng tiền đã hoàn. Dùng tiêu chí có tên dựa vào chính sách của báo cáo rồi test REFUNDED riêng.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Kế toán và nhóm phát triển thống nhất báo cáo này chỉ cộng đơn đã thanh toán hoặc đã giao. Một đơn bị hủy phải bị loại dù có giá trị cao.

## Thực hành

Viết quy tắc doanh thu bằng tên trạng thái và kiểm tra đơn đã hủy không được cộng. [Bài tham khảo 81](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/81-ubiquitous-language)

## Lời giải Java từng bước

1. Nêu rõ doanh thu trong ví dụ gồm tiền của đơn đã thanh toán hoặc đã giao.
2. Viết `countsAsRevenue` theo tên trạng thái nghiệp vụ.
3. Tính tổng có cả đơn đã hủy và xác nhận đơn đó không được cộng.

[Mã Java](vi-du-java/Lesson081.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/01-mo-hinh-mien-va-luu-tru/vi-du-java/Lesson081.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng ordinal hoặc ngưỡng số cho trạng thái làm đổi thứ tự enum đổi luôn báo cáo. Dùng phương thức mang tên nghiệp vụ như countsAsRevenue và kiểm từng trạng thái.

---

[Bài trước · 80. Refactor một lớp ôm nhiều việc](../../03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/80-refactor-mot-lop-om-nhieu-viec.md) · [Bài tiếp · 82. Entity và value object theo ngữ cảnh](82-entity-va-value-object-theo-ngu-canh.md)
