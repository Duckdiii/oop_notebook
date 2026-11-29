# 25. Registry

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một registry dùng chung các giá trị bất biến theo mã. Với tập mã đóng, dùng map cố định hoặc enum.

## Mục tiêu học

Chuẩn hóa chuỗi mã và tra từ tập tiền tệ cố định, rồi kiểm tra mã lạ bị từ chối.

## Lý thuyết

Registry ánh xạ khóa tới một tập giá trị được hỗ trợ. Với tập đóng và mỗi mã chỉ có một giá trị, enum cung cấp danh sách hữu hạn và các instance dùng chung. `valueOf` tra tên hằng theo đúng chuỗi nhận vào.

Chuẩn hóa trước khi tra giúp ` vnd ` và `VND` chọn cùng giá trị. `Locale.ROOT` cho quy tắc chữ hoa độc lập thiết lập ngôn ngữ máy. Mã ngoài tập trả lỗi thay vì tự tạo giá trị lạ.

Tập mã cấu hình thay đổi khi chạy có thể phù hợp với map bất biến được nạp từ cấu hình hơn enum. Khi đó, cần xác định cách phát hiện mã trùng và quy tắc xử lý bản cấu hình mới.

## Tình huống thực tế

Tệp nhập liệu có cả vnd và VND, nhưng hệ thống thanh toán chỉ nhận danh sách tiền tệ đã được hỗ trợ.

## Thực hành

Tra VND hai lần, thử mã lạ và kiểm tra quy tắc chuẩn hóa mã. [Bài tham khảo 25](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/25-currency-registry)

## Lời giải Java từng bước

1. Dùng enum để cố định tập giá trị tiền tệ dùng chung.
2. Chuẩn hóa mã với `Locale.ROOT` trước khi tra.
3. Kiểm tra cùng mã trả cùng instance và mã ngoài danh sách bị từ chối.

[Mã Java](vi-du-java/Lesson025.java) · Chạy `java --source 17 docs/oop/01-nen-tang/04-khoi-tao-doi-tuong/vi-du-java/Lesson025.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng toUpperCase theo locale mặc định có thể cho kết quả khác trên máy cài ngôn ngữ khác. Chọn Locale.ROOT, bỏ khoảng trắng và từ chối mã ngoài registry.

---

[Bài trước · 24. Builder](24-builder.md) · [Bài tiếp · 26. Hành động nghiệp vụ thay setter](../../02-thiet-ke-doi-tuong/01-dong-goi/26-hanh-dong-nghiep-vu-thay-setter.md)
