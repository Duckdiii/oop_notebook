# 88. Policy object

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một chính sách đóng gói quyết định có thể đổi theo ngữ cảnh. Đầu vào và đầu ra cần có đơn vị và quy tắc làm tròn.

## Mục tiêu học

Tính phí theo vùng từ cấu hình, khai báo đơn vị và làm tròn rõ, sau đó thêm vùng mới mà các kết quả cũ giữ nguyên.

## Lý thuyết

Policy object đóng gói một quyết định có thể thay đổi theo vùng, nhóm khách hoặc thời điểm. Hợp đồng nói rõ đầu vào, đơn vị và kết quả. Quy tắc chọn policy có thể nằm ở nơi lắp ghép hoặc thuộc use case tùy bài toán.

Ví dụ map vùng sang tỷ lệ `BigDecimal`. Khi tính phí bằng VND, kết quả được làm tròn đến đồng theo `HALF_UP`. Bên gọi không cần biết từng tỷ lệ được lấy từ cấu hình hay được tính bằng thuật toán riêng.

Nếu công thức chung chỉ khác các tỷ lệ, bảng cấu hình đủ đơn giản. Nếu mỗi vùng cần quy tắc khác, policy có thể có triển khai riêng. Nêu rõ làm tròn từng dòng hay làm tròn sau khi cộng vì hai cách có thể cho tổng khác.

### Cơ chế và hợp đồng

Tách đầu vào chính sách, cách chọn và công thức. Tỷ lệ giống công thức nhưng khác vùng có thể nằm trong bảng. Điều kiện miễn phí hoặc phí tối thiểu phức tạp có thể cần policy riêng. Công bố thêm ngày hiệu lực nếu kết quả cũ cần tái tạo sau khi thay cấu hình.

### Đối chiếu thiết kế

Phân biệt vùng hợp lệ có phí 0 với mã không hỗ trợ. Nếu fallback 0 cho vùng lạ, caller có thể báo giá miễn phí sai. Làm tròn ở đúng bước. Với hai dòng cùng phí thô 1,5 đồng, làm tròn riêng cho tổng 4, còn cộng thô trước rồi làm tròn cho 3.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu khách gửi mã vùng không có trong cấu hình, có nên luôn trả 0?

**Đáp án.** Không. 0 có thể là mức phí có chủ đích. Báo trạng thái không hỗ trợ hoặc dùng quy tắc fallback đã công bố.

Đọc thêm. [Tài liệu BigDecimal của Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/math/BigDecimal.html)

## Tình huống thực tế

Cửa hàng mở thêm khu vực giao với phụ phí 15%. Hóa đơn và màn hình báo giá phải xử lý giống nhau khi kết quả ra tới nửa đồng.

## Thực hành

Tạo chính sách phí theo hai vùng. Thêm vùng mới qua cấu hình hoặc triển khai và giữ nguyên test cũ. [Bài tham khảo 88](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/88-policy-object)

## Lời giải Java từng bước

1. Bọc cấu hình phí theo vùng và chọn đơn vị VND trong kiểu kết quả.
2. Tính phí từ cấu hình và làm tròn nửa lên ở mức đồng.
3. Thêm vùng trong cấu hình mới và kiểm tra kết quả cũ vẫn giữ nguyên.

[Mã Java](vi-du-java/Lesson088.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/02-quy-tac-nghiep-vu/vi-du-java/Lesson088.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng double rồi ép sang long sẽ làm mất phần lẻ theo quy tắc ngầm. Dùng BigDecimal với RoundingMode công bố và thử mốc nửa đơn vị.

---

[Bài trước · 87. Specification](87-specification.md) · [Bài tiếp · 89. State Pattern](89-state-pattern.md)
