# 62. Handler registry

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Map khóa tới handler giúp nơi chọn hành vi không biết toàn bộ cài đặt. Lúc lắp ghép cần phát hiện khóa trùng và thiếu.

## Mục tiêu học

Đăng ký handler theo khóa, chọn handler theo yêu cầu và phát hiện khóa trùng, khóa không tồn tại.

## Lý thuyết

Handler registry chọn cách xử lý theo khóa, ví dụ mã định dạng báo cáo. Mỗi handler cung cấp một hành vi chung và một mã đăng ký. Caller chỉ cần biết hợp đồng gọi handler với dữ liệu nào.

Ở bước lắp ghép, `putIfAbsent` phát hiện hai handler khai cùng mã. Sau đó map chỉ đọc làm cấu hình ổn định trong lúc xử lý. Khi khóa lạ, báo lỗi rõ hoặc dùng fallback đã được quy định.

Registry hữu ích khi danh sách triển khai được lắp từ cấu hình hoặc module. Với tập nhỏ, cố định và kiểm tra được bằng enum, một switch đủ rõ. Tránh tạo mặc định âm thầm nếu mã lạ cần được quan sát.

## Tình huống thực tế

Trang quản trị cho phép xuất báo cáo với các định dạng đăng ký qua cấu hình triển khai.

## Thực hành

Đăng ký một loại báo cáo mới. Thử mã lạ và hai handler trùng mã. [Bài tham khảo 62](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/62-handler-registry)

## Lời giải Java từng bước

1. Dựng registry từ khóa handler và phát hiện trùng khi đăng ký.
2. Tra theo khóa khi xử lý và báo lỗi rõ nếu khóa lạ.
3. Đăng ký hai loại báo cáo rồi thử lỗi trùng và lỗi thiếu.

[Mã Java](vi-du-java/Lesson062.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/02-mau-thiet-ke-mo-rong/vi-du-java/Lesson062.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng put khiến handler cấu hình sau âm thầm ghi đè handler trước. Dùng putIfAbsent lúc lắp ghép và báo lỗi khi mã không có.

---

[Bài trước · 61. Open–Closed Principle](61-openclosed-principle.md) · [Bài tiếp · 63. Decorator](63-decorator.md)
