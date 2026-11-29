# 72. Builder cho cấu hình phức tạp

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Builder phù hợp khi nhiều tùy chọn làm lời gọi constructor khó đọc. Phải kiểm tra các tổ hợp ở điểm tạo cuối.

## Mục tiêu học

Dựng gói có tùy chọn ngày nhắc và kiểm trường hợp ngày đúng hạn hoặc sau hạn.

## Lý thuyết

Builder phù hợp khi đối tượng có cấu hình tùy chọn và các quy tắc kết hợp. Nó giữ các lựa chọn trong quá trình lắp ghép, sau đó tạo một giá trị hoàn chỉnh. Tham số bắt buộc có thể được đưa vào constructor của builder.

Ngày nhắc là tùy chọn nhưng nếu có thì phải không muộn hơn ngày kết thúc. `Plan` kiểm cả hai mốc cùng lúc khi tạo. Điều kiện này cũng áp dụng nếu có đường tạo không qua builder.

Kiểm trường hợp bỏ qua ngày nhắc, ngày trùng mốc và ngày sau mốc. Có thể dùng record hoặc factory có tên cho ít tham số. Builder hữu ích khi chuỗi thiết lập giúp caller hiểu các lựa chọn đang phối hợp ra sao.

### Cơ chế và hợp đồng

Builder cải thiện khả năng đọc khi nhiều tham số có cùng kiểu hoặc nhiều tùy chọn. Đặt dữ liệu luôn bắt buộc ngay khi dựng builder để giảm đường thiếu. Khi build, kiểm cả tổ hợp. Nếu một thuộc tính có mặc định, tài liệu và test phải cho biết nó được áp dụng khi nào.

### Đối chiếu thiết kế

Mẫu ngày nhắc cho thấy hai ngày riêng lẻ đều parse được nhưng tổ hợp sau hạn không dùng được. Builder có thể cho sửa lựa chọn nhiều lần trước build. Sản phẩm đã build giữ riêng dữ liệu. Với ít tham số hoặc ngôn ngữ có tùy chọn tên rõ, factory có thể đủ.

### Tự kiểm lý thuyết

**Câu hỏi.** Validator chỉ đặt ở reminder(value) có đủ để giữ quy tắc giữa reminder và end không?

**Đáp án.** Không nếu end có thể đổi sau đó hoặc có đường tạo khác. Kiểm toàn bộ cặp khi tạo sản phẩm.

## Tình huống thực tế

Người dùng cấu hình gói dùng thử với hạn kết thúc và có thể bật nhắc gia hạn vào một ngày trước đó.

## Thực hành

Viết builder gói có lịch nhắc tùy chọn. Từ chối lịch nhắc sau ngày kết thúc. [Bài tham khảo 72](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/72-builder)

## Lời giải Java từng bước

1. Để builder giữ ngày kết thúc và lịch nhắc tùy chọn.
2. Buộc xác thực tổ hợp ngày ở constructor của giá trị cuối.
3. Tạo gói hợp lệ và thử lịch nhắc sau ngày kết thúc.

[Mã Java](vi-du-java/Lesson072.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson072.java` từ thư mục gốc.

## Lỗi thường gặp

Kiểm mỗi ngày riêng mà bỏ quy tắc giữa hai ngày. Kiểm toàn bộ tổ hợp trong constructor của đối tượng cuối để mọi cách khởi tạo đều an toàn.

---

[Bài trước · 71. Aggregate Root](71-aggregate-root.md) · [Bài tiếp · 73. Bất biến và with-method](73-bat-bien-va-with-method.md)
