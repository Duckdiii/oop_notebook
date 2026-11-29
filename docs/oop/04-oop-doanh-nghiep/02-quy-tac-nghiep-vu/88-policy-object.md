# 88. Policy object

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một chính sách đóng gói quyết định có thể đổi theo ngữ cảnh. Đầu vào và đầu ra cần có đơn vị và quy tắc làm tròn.

## Mục tiêu học

Tính phí theo vùng từ cấu hình, khai báo đơn vị và làm tròn rõ, sau đó thêm vùng mới mà các kết quả cũ giữ nguyên.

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
