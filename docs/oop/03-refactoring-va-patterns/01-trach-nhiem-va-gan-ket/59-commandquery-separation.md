# 59. Command–Query Separation

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Query đọc dữ liệu, command thay đổi dữ liệu. Một command có thể trả kết quả của chính thao tác nếu hợp đồng cần.

## Mục tiêu học

Tách ghi doanh thu khỏi đọc tổng và chứng minh truy vấn lặp lại không tăng số giao dịch.

## Lý thuyết

Command–Query Separation phân biệt thao tác thay đổi trạng thái với thao tác đọc. Query nên có thể được gọi lại mà không tạo hiệu ứng nghiệp vụ. Command công bố thay đổi đã yêu cầu, chẳng hạn `recordSale`.

Bài giữ cả tổng và số giao dịch. `total()` chỉ quan sát số liệu. Nếu query vô tình tăng số giao dịch, việc giao diện làm mới sẽ thay đổi báo cáo dù không có giao dịch mới.

Một command có thể trả kết quả mô tả chính thao tác nếu API cần, ví dụ mã đơn vừa tạo. Điểm kiểm chính là caller có thể dự đoán lời gọi nào gây thay đổi. CQRS ở [bài 95](../../04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/95-cqrs-o-muc-don-gian.md) áp dụng ở cấp mô hình đọc và ghi.

### Cơ chế và hợp đồng

CQS bảo vệ những caller thường gọi truy vấn nhiều lần, như UI, log hoặc debug. Hai lần đọc tổng trên cùng trạng thái nên cho kết quả phù hợp và không tăng số giao dịch. Đổi một getter thành hành động ghi sẽ làm số liệu phụ thuộc cách caller quan sát trạng thái.

### Đối chiếu thiết kế

Đôi khi API command phải trả kết quả của tác dụng vừa thực hiện, ví dụ hàng đợi `pop` trả phần tử đã lấy. Nêu rõ tên và tác dụng. Một query nội bộ có thể memoize nếu hiệu ứng đó không làm đổi dữ liệu nghiệp vụ hay hợp đồng caller. CQRS đi xa hơn và tách hình dạng mô hình đọc/ghi.

### Tự kiểm lý thuyết

**Câu hỏi.** Sau khi log gọi total thêm một lượt, số giao dịch có tăng không?

**Đáp án.** Không. Query đọc số hiện tại. Chỉ command ghi giao dịch mới được làm thay đổi số đó.

## Tình huống thực tế

Bảng điều khiển doanh thu tự tải lại mỗi phút. Mỗi lần xem tổng không được tạo một bản ghi bán hàng mới.

## Thực hành

Đọc giá trị hai lần và kiểm tra bộ đếm nghiệp vụ không đổi. Gọi command riêng rồi xác nhận thay đổi. [Bài tham khảo 59](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/59-command-query-separation)

## Lời giải Java từng bước

1. Dùng `recordSale` làm command và `total` làm query.
2. Query trả giá trị hiện có mà không ghi thêm giao dịch.
3. Đọc hai lần trước và sau một command để kiểm sự thay đổi đúng lúc.

[Mã Java](vi-du-java/Lesson059.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson059.java` từ thư mục gốc.

## Lỗi thường gặp

Đưa cập nhật số liệu vào getter làm kết quả đổi theo số lượt đọc. Đặt thay đổi trong command và test hai lần query liên tiếp.

---

[Bài trước · 58. Cohesion](58-cohesion.md) · [Bài tiếp · 60. Law of Demeter](60-law-of-demeter.md)
