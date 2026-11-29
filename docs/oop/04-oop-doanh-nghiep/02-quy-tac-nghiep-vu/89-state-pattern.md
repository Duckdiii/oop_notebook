# 89. State Pattern

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Mỗi trạng thái có thể sở hữu nhóm hành vi riêng khi máy trạng thái phức tạp. Enum cùng bảng chuyển hợp lệ đủ dùng cho hành vi nhỏ.

**Thực hành.** Vẽ bảng lệnh cho nháp, đã xác nhận và đã giao. Kiểm tra mỗi trạng thái từ chối các lệnh ngoài bảng. [Bài tham khảo 89](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/89-state-pattern)

**Lời giải Java từng bước.**

1. Đặt thao tác chuyển trạng thái vào triển khai riêng của mỗi state.
2. Cho hợp đồng mặc định từ chối lệnh mà state không hỗ trợ.
3. Chạy mọi lệnh bị cấm ở các mốc và kiểm tra đường đúng nháp–xác nhận–giao.

[Mã Java](vi-du-java/Lesson089.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/02-quy-tac-nghiep-vu/vi-du-java/Lesson089.java` từ thư mục gốc.

[Bài trước · 88. Policy object](88-policy-object.md) · [Bài tiếp · 90. Money và currency](90-money-va-currency.md)
