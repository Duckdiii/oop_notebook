# 46. Comparable và Comparator

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Comparable đặt thứ tự mặc định. Comparator diễn tả thứ tự theo từng màn hình hay use case.

## Mục tiêu học

Phân biệt sắp xếp mặc định với sắp xếp theo điểm và kiểm hai đầu mút của kiểu int.

## Tình huống thực tế

Danh bạ hiển thị mặc định theo mã, còn bảng điểm sắp theo kết quả rồi theo mã khi hòa.

## Thực hành

Dùng Integer.compare hoặc comparingInt. Kiểm tra hai đầu mút kiểu int và trường hợp hòa. [Bài tham khảo 46](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/46-comparable-sorting)

## Lời giải Java từng bước

1. Định nghĩa thứ tự mặc định theo mã bằng `Comparable`, dùng điểm để phân biệt hai giá trị cùng mã.
2. Tạo comparator riêng khi cần thứ tự theo điểm.
3. Dùng hai đầu mút kiểu int để xác nhận phép so sánh không dựa vào phép trừ.

[Mã Java](vi-du-java/Lesson046.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson046.java` từ thư mục gốc.

## Lỗi thường gặp

Trả a − b từ comparator có thể tràn số. Dùng Integer.compare hoặc comparingInt và chọn tiêu chí phụ rõ ràng.

---

[Bài trước · 45. equals và hashCode](45-equals-va-hashcode.md) · [Bài tiếp · 47. Đa hình trong kiểm tra dữ liệu](47-da-hinh-trong-kiem-tra-du-lieu.md)
