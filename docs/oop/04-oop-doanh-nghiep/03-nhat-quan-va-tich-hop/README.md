# Nhất quán và tích hợp

[Lộ trình](../../README.md) / [OOP trong doanh nghiệp](../README.md) · Bài 91–97

## 91. Idempotency

Một khóa đại diện cho một ý định trong phạm vi đã xác định. Khóa trùng cùng payload trả kết quả cũ, khác payload báo xung đột.

**Thực hành.** Gửi cùng lệnh hai lần và chỉ tạo một đơn. Sau đó đổi số lượng với cùng khóa và kiểm tra bị từ chối. [Bài tham khảo 91](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/91-idempotency)

**Lời giải Java từng bước.**

1. Dùng phạm vi khách hàng cùng khóa để tra lần đặt trước.
2. Nếu payload giống, trả kết quả ban đầu; nếu khác, báo xung đột.
3. Kiểm tra hai lần gửi chỉ tạo một đơn và khóa của khách khác vẫn độc lập.

[Mã Java](vi-du-java/Lesson091.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson091.java` từ thư mục gốc.

## 92. Optimistic concurrency

Ghi kèm phiên bản đã đọc. Nếu bản ghi không còn đúng phiên bản, ứng dụng xử lý xung đột hoặc đọc lại và kiểm tra lại bất biến.

**Thực hành.** Cho hai client đọc phiên bản 1, sau đó ghi lần lượt. Lần ghi sau báo xung đột và không ghi đè lần trước. [Bài tham khảo 92](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/92-optimistic-concurrency)

**Lời giải Java từng bước.**

1. Cho hai client lấy snapshot có cùng phiên bản ban đầu.
2. Chỉ ghi khi phiên bản dự kiến khớp với phiên bản hiện tại, rồi tăng phiên bản.
3. Ghi theo hai snapshot cũ và kiểm tra lần sau báo xung đột.

[Mã Java](vi-du-java/Lesson092.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson092.java` từ thư mục gốc.

## 93. Bounded Context

Mỗi ngữ cảnh có thuật ngữ và mô hình riêng. Đặt hàng và tồn kho có thể dùng chung SKU nhưng sở hữu các quy tắc khác nhau.

**Thực hành.** Vẽ hai module, mô tả ý nghĩa SKU và ký kết dữ liệu tối thiểu qua biên. [Bài tham khảo 93](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/93-bounded-context)

**Lời giải Java từng bước.**

1. Đặt mô hình đặt hàng và tồn kho trong hai phạm vi riêng.
2. Đặt hàng giữ dòng và giá; thông điệp qua biên chỉ gửi mã đơn, SKU và số lượng cần giữ.
3. Tồn kho áp dụng quy tắc tồn khả dụng và thử hai lần giữ vượt và vừa đủ.

[Mã Java](vi-du-java/Lesson093.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson093.java` từ thư mục gốc.

## 94. Anti-corruption Layer

Một adapter dịch mã và nghĩa của hệ thống ngoài thành ngôn ngữ nội bộ. Giá trị chưa biết cần chính sách xử lý rõ.

**Thực hành.** Dịch hai mã vận chuyển đã biết, gửi mã lạ và kiểm tra lỗi có cấu trúc. [Bài tham khảo 94](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/94-anti-corruption-layer)

**Lời giải Java từng bước.**

1. Đặt mã vận chuyển bên ngoài ở adapter ánh xạ.
2. Chuyển mã đã biết về enum nội bộ và biểu diễn lỗi chưa biết với dữ liệu kèm theo.
3. Thử hai ánh xạ thành công và một mã lạ.

[Mã Java](vi-du-java/Lesson094.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson094.java` từ thư mục gốc.

## 95. CQRS ở mức đơn giản

Tách mô hình cập nhật khỏi mô hình đọc khi truy vấn cần dữ liệu và hình dạng khác. Cùng một database vẫn có thể phục vụ cả hai.

**Thực hành.** Đọc một trang đơn với một lượt truy vấn. Nếu dùng projection bất đồng bộ, kiểm tra hành vi khi dữ liệu còn trễ. [Bài tham khảo 95](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/95-cqrs-lite)

**Lời giải Java từng bước.**

1. Tách lệnh tạo đơn khỏi truy vấn trả một trang dòng hiển thị.
2. Mô phỏng projection được cập nhật riêng sau lệnh.
3. Kiểm tra độ trễ trước khi đồng bộ và mỗi trang chỉ đọc một lần từ cổng truy vấn.

[Mã Java](vi-du-java/Lesson095.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson095.java` từ thư mục gốc.

## 96. Event sourcing

Event sourcing dùng chuỗi sự kiện làm nguồn trạng thái có thẩm quyền. Ghi version, hỗ trợ replay và định nghĩa tương thích dữ liệu sự kiện.

**Thực hành.** Replay các sự kiện để dựng lại đơn, thử phát lại hai lần với projection và kiểm tra quy tắc chống ghi trùng. [Bài tham khảo 96](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/96-event-sourcing)

**Lời giải Java từng bước.**

1. Dùng event có số thứ tự và chỉ chấp nhận replay liên tục để dựng trạng thái.
2. Áp dụng phép thay đổi của từng event lên snapshot mới.
3. Dùng mã event để projection bỏ lượt đọc trùng và thử một luồng thiếu sự kiện.

[Mã Java](vi-du-java/Lesson096.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson096.java` từ thư mục gốc.

## 97. Saga và bù trừ

Saga điều phối nhiều bước, mỗi bước commit cục bộ. Bù trừ là hành động nghiệp vụ mới, nên cần theo dõi và thử lại được.

**Thực hành.** Sau khi giữ hàng, mô phỏng thanh toán thất bại. Kiểm tra tồn kho được trả đúng một lần kể cả khi nhận lại sự kiện. [Bài tham khảo 97](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/97-saga)

**Lời giải Java từng bước.**

1. Giữ lượng tồn được đặt trước theo mã đơn.
2. Khi thanh toán thất bại, bù trừ bằng cách trả lại phần đặt trước và bỏ giữ chỗ.
3. Giao hai lần cùng thông báo thất bại để kiểm tồn chỉ tăng lại một lần.

[Mã Java](vi-du-java/Lesson097.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson097.java` từ thư mục gốc.
