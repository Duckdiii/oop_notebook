# Mô hình hóa quy tắc

[Lộ trình](../../README.md) / [OOP trong doanh nghiệp](../README.md) · Bài 86–90

## 86. Domain service

Quy tắc liên quan nhiều đối tượng, không thuộc tự nhiên về một entity, có thể là dịch vụ miền. Application service điều phối lưu trữ và giao tiếp.

**Thực hành.** Viết hàm định giá đầu vào là dòng hàng và chính sách. Test hàm không cần database. [Bài tham khảo 86](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/86-domain-service)

**Lời giải Java từng bước.**

1. Đặt quy tắc tính giá thuần trong `Pricing` với dòng hàng và policy làm đầu vào.
2. Để tầng ứng dụng gọi quy tắc rồi chuyển kết quả vào cổng lưu.
3. Kiểm tra hàm miền riêng và xác nhận tầng ứng dụng lưu đúng kết quả.

[Mã Java](vi-du-java/Lesson086.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/02-quy-tac-nghiep-vu/vi-du-java/Lesson086.java` từ thư mục gốc.

## 87. Specification

Dùng điều kiện có tên để kết hợp và giải thích kết quả. Nếu có phiên bản truy vấn, cần kiểm tra nhất quán với quy tắc miền.

**Thực hành.** Xây điều kiện đủ mức và đúng vùng. Trả danh sách điều kiện trượt rồi so với bộ lọc dữ liệu. [Bài tham khảo 87](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/87-specification)

**Lời giải Java từng bước.**

1. Biểu diễn mỗi điều kiện bằng predicate có mã.
2. Dùng `violations()` để giải thích và dựng predicate tổng hợp cho bộ lọc.
3. So kết quả lọc với kết quả kiểm từng đối tượng.

[Mã Java](vi-du-java/Lesson087.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/02-quy-tac-nghiep-vu/vi-du-java/Lesson087.java` từ thư mục gốc.

## 88. Policy object

Một chính sách đóng gói quyết định có thể đổi theo ngữ cảnh. Đầu vào và đầu ra cần có đơn vị và quy tắc làm tròn.

**Thực hành.** Tạo chính sách phí theo hai vùng. Thêm vùng mới qua cấu hình hoặc triển khai và giữ nguyên test cũ. [Bài tham khảo 88](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/88-policy-object)

**Lời giải Java từng bước.**

1. Bọc cấu hình phí theo vùng và chọn đơn vị VND trong kiểu kết quả.
2. Tính phí từ cấu hình và làm tròn nửa lên ở mức đồng.
3. Thêm vùng trong cấu hình mới và kiểm tra kết quả cũ vẫn giữ nguyên.

[Mã Java](vi-du-java/Lesson088.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/02-quy-tac-nghiep-vu/vi-du-java/Lesson088.java` từ thư mục gốc.

## 89. State Pattern

Mỗi trạng thái có thể sở hữu nhóm hành vi riêng khi máy trạng thái phức tạp. Enum cùng bảng chuyển hợp lệ đủ dùng cho hành vi nhỏ.

**Thực hành.** Vẽ bảng lệnh cho nháp, đã xác nhận và đã giao. Kiểm tra mỗi trạng thái từ chối các lệnh ngoài bảng. [Bài tham khảo 89](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/89-state-pattern)

**Lời giải Java từng bước.**

1. Đặt thao tác chuyển trạng thái vào triển khai riêng của mỗi state.
2. Cho hợp đồng mặc định từ chối lệnh mà state không hỗ trợ.
3. Chạy mọi lệnh bị cấm ở các mốc và kiểm tra đường đúng nháp–xác nhận–giao.

[Mã Java](vi-du-java/Lesson089.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/02-quy-tac-nghiep-vu/vi-du-java/Lesson089.java` từ thư mục gốc.

## 90. Money và currency

Đơn vị tiền là một phần của giá trị. Dùng minor units hoặc BigDecimal với scale và rounding đã thống nhất.

**Thực hành.** Kiểm tra cộng cùng đơn vị, từ chối cộng khác đơn vị và làm tròn nhất quán tại ngưỡng giảm giá. [Bài tham khảo 90](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/90-money-currency)

**Lời giải Java từng bước.**

1. Giữ số tiền nguyên theo đơn vị nhỏ nhất cùng mã tiền tệ.
2. Từ chối cộng khác đơn vị và dùng phép cộng kiểm tràn.
3. Làm tròn giảm giá khi đổi từ `BigDecimal` về đơn vị nhỏ nhất.

[Mã Java](vi-du-java/Lesson090.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/02-quy-tac-nghiep-vu/vi-du-java/Lesson090.java` từ thư mục gốc.
