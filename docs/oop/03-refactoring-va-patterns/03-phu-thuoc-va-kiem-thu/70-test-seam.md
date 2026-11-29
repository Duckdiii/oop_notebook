# 70. Test seam

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Chỗ nối kiểm thử cho phép thay thế I/O với thay đổi nhỏ. Characterization test lưu lại hành vi đang có trước khi refactor.

## Mục tiêu học

Tạo chỗ nối Output và chứng minh định dạng xuất ra vẫn giống hành vi cũ bằng một kỳ vọng chung.

## Lý thuyết

Test seam là điểm có thể thay một cộng tác viên để kiểm hành vi mà không chạy I/O thật. Nó hữu ích khi mã cũ gắn với tệp, mạng hoặc console. Thay đổi nhỏ ở biên có thể giúp quan sát kết quả trước khi refactor lớn.

Bài đưa `Output` vào hàm export để test lưu chuỗi vào danh sách. Dùng dữ liệu mẫu và kết quả của hành vi cũ làm characterization test. Sau khi tách, kiểm cùng định dạng và số lượt ghi.

Chọn seam sát tác dụng ngoài hệ thống để phần nghiệp vụ còn chạy thật. Giả cả quy trình sẽ bỏ qua hành vi cần xác minh. Việc thay đích ghi và việc thay định dạng là hai thay đổi nên được kiểm riêng.

## Tình huống thực tế

Một job báo cáo cũ ghi ra đích khó quan sát trong test. Chuyển đích qua hợp đồng mỏng giúp chụp kết quả mà không cần đổi định dạng.

## Thực hành

Bọc lời gọi xuất báo cáo bằng một interface và kiểm tra định dạng đầu ra trước, sau khi tách. [Bài tham khảo 70](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/70-test-seam)

## Lời giải Java từng bước

1. Chốt chuỗi đầu ra bằng test hành vi của bản cũ.
2. Tạo seam `Output` để viết vào đích thay thế rồi tách phần xuất.
3. Thu đầu ra sau khi tách và dùng lại cùng kỳ vọng.

[Mã Java](vi-du-java/Lesson070.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson070.java` từ thư mục gốc.

## Lỗi thường gặp

Viết lại toàn bộ lớp trước khi chốt hành vi có thể phá output mà test không phát hiện. Ghi kỳ vọng cũ rồi tách điểm gọi I/O nhỏ nhất.

---

[Bài trước · 69. Temporal coupling](69-temporal-coupling.md) · [Bài tiếp · 71. Aggregate Root](../04-vong-doi-va-ranh-gioi/71-aggregate-root.md)
