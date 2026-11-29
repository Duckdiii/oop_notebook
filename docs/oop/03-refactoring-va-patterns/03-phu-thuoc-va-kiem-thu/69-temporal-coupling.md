# 69. Temporal coupling

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Các lời gọi bắt buộc theo thứ tự nên được làm rõ trong API. Constructor hoặc factory có thể trả đối tượng đã sẵn sàng.

## Mục tiêu học

Tạo Formatter đủ cấu hình ngay trong constructor và xác nhận dùng được mà không gọi init trước.

## Lý thuyết

Temporal coupling xuất hiện khi một thao tác chỉ hợp lệ sau một bước khác mà API chưa thể hiện rõ. Constructor rỗng rồi bắt buộc gọi init tạo trạng thái trung gian mà caller có thể dùng nhầm.

`Formatter` nhận tiền tố khi tạo và từ chối giá trị thiếu. Vì trạng thái hợp lệ được thiết lập trước khi constructor trả về, caller có thể format ngay. Cách này biến phụ thuộc theo thời gian thành tham số rõ ràng.

Một quy trình có giai đoạn tự nhiên, như đơn nháp rồi xác nhận, vẫn cần thứ tự. Khi đó mô hình trạng thái hoặc các kiểu riêng có thể diễn tả bước nào hợp lệ, thay vì yêu cầu caller nhớ thứ tự qua tài liệu.

### Cơ chế và hợp đồng

Temporal coupling thường thể hiện thành `new → init → use`. Chữ ký cho phép caller quên init, đồng thời test dễ dựng một object chưa hợp lệ. Chuyển dữ liệu bắt buộc vào constructor hoặc factory giữ tiền điều kiện trước lúc object xuất hiện trong API.

### Đối chiếu thiết kế

Nếu thật sự có quá trình bắt đầu và dừng như tài nguyên mạng, có thể biểu diễn trạng thái qua các phương thức có kiểm, hoặc các kiểu riêng như ConfiguredClient và RunningClient. Khi đó caller thấy hợp đồng theo từng bước. Chọn cách nhẹ nhất bao phủ các chuyển tiếp thực sự tồn tại.

### Tự kiểm lý thuyết

**Câu hỏi.** Một Formatter cần prefix có nên chờ tới format mới báo prefix chưa cấu hình?

**Đáp án.** Không nếu thiếu prefix là lỗi khởi tạo. Từ chối tại constructor để đảm bảo mọi Formatter có thể dùng ngay.

## Tình huống thực tế

Một dịch vụ định dạng mã hóa đơn được tạo khi khởi động. Caller phải dùng ngay được dù các bước dựng phụ thuộc thay đổi thứ tự.

## Thực hành

Thay chuỗi khởi tạo bằng constructor có đối số bắt buộc. Test yêu cầu thiếu cấu hình ngay lúc tạo. [Bài tham khảo 69](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/69-temporal-coupling)

## Lời giải Java từng bước

1. Chuyển dữ liệu bắt buộc sang constructor để đối tượng có thể sử dụng ngay.
2. Kiểm tra cấu hình trước khi cho phép tạo instance.
3. Gọi formatter ngay sau khi tạo và thử tiền tố thiếu.

[Mã Java](vi-du-java/Lesson069.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson069.java` từ thư mục gốc.

## Lỗi thường gặp

Để object ở trạng thái chưa cấu hình sau new làm nơi gọi dễ quên init. Dùng constructor hoặc factory buộc truyền đủ thông tin.

---

[Bài trước · 68. In-memory fake](68-in-memory-fake.md) · [Bài tiếp · 70. Test seam](70-test-seam.md)
