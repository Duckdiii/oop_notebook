# 77. Result và exception

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Result có kiểu phù hợp với kết quả nghiệp vụ thường gặp. Exception truyền lỗi kỹ thuật bất thường tới tầng có cách phục hồi.

## Mục tiêu học

Biểu diễn hết chỗ bằng giá trị kết quả và giữ lỗi hạ tầng tách biệt để caller có thể phục hồi đúng.

## Lý thuyết

Result biểu diễn các kết cục dự kiến bằng kiểu mà caller xử lý như luồng bình thường. Exception truyền một lỗi sang nơi có đủ thông tin để xử lý hoặc phục hồi. Ranh giới giữa hai loại phụ thuộc hợp đồng của use case.

Hết vé là kết cục hợp lệ nên trả `SOLD_OUT`. Mất kết nối kho khiến ứng dụng chưa biết còn vé hay không. Truyền lỗi hạ tầng giúp tầng trên chọn thử lại hoặc báo trạng thái chưa xác định.

Có thể dùng enum cho tập kết quả đơn giản, hoặc các kiểu có dữ liệu đi kèm khi cần lý do. Tránh bắt ngoại lệ rộng rồi gán cùng một kết quả nghiệp vụ, vì caller sẽ không biết đã xảy ra sự cố nào.

### Cơ chế và hợp đồng

Result mô hình hóa các kết quả dự kiến như được đặt hoặc hết chỗ. Kiểu có thể mang lý do và buộc caller xét từng nhánh. Exception dùng khi không thể hoàn tất hành vi đã cam kết, hoặc để chuyển lỗi qua những tầng thiếu ngữ cảnh phục hồi.

### Đối chiếu thiết kế

Chọn theo mức thường gặp và nơi xử lý. Hết chỗ trả kết quả để UI hiển thị. Mất kết nối không đồng nghĩa hết chỗ, nên có thể đưa lỗi kỹ thuật cho tầng retry. Cả Result và exception đều cần hợp đồng rõ. Bắt quá rộng và bỏ nguyên nhân khiến việc khôi phục mù mờ.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu query kho thất bại, trả SOLD_OUT có làm API đơn giản hơn theo hướng hữu ích không?

**Đáp án.** Không. Nó báo một kết cục nghiệp vụ chưa được xác minh và ngăn caller chọn thử lại đúng cách.

## Tình huống thực tế

Màn hình bán vé thông báo đã bán hết khi kho trả 0. Nếu kho mất kết nối, màn hình cần báo thử lại thay vì nói hết vé.

## Thực hành

Phân biệt hết chỗ với mất kết nối. Kiểm tra client thấy hai kết quả khác nhau. [Bài tham khảo 77](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/77-result-vs-exception)

## Lời giải Java từng bước

1. Diễn tả hết chỗ bằng kết quả nghiệp vụ mà người gọi có thể dự đoán.
2. Để lỗi đọc từ hạ tầng truyền tới tầng có thể khôi phục.
3. Chạy tình huống còn chỗ, hết chỗ và adapter bị lỗi.

[Mã Java](vi-du-java/Lesson077.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/vi-du-java/Lesson077.java` từ thư mục gốc.

## Lỗi thường gặp

Bắt ngoại lệ rồi trả SOLD_OUT che sự cố lưu trữ. Dùng kết quả cho trường hợp nghiệp vụ dự kiến, chuyển lỗi kỹ thuật đến tầng xử lý.

---

[Bài trước · 76. Fail fast và đầu vào tương thích](76-fail-fast-va-dau-vao-tuong-thich.md) · [Bài tiếp · 78. Ánh xạ DTO](78-anh-xa-dto.md)
