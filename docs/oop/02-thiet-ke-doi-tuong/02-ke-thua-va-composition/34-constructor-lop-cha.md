# 34. Constructor lớp cha

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

super truyền dữ liệu chung cho nơi sở hữu bất biến. Tránh gọi hook có thể override trong constructor.

## Mục tiêu học

Gọi super để dùng chung quy tắc mã nhân viên và kiểm tra cả hai subtype từ chối mã rỗng.

## Tình huống thực tế

Hệ thống nhân sự nhập nhân viên chính thức và nhà thầu từ hai nguồn. Hai loại đều phải có mã trước khi xuất báo cáo.

## Thực hành

Tạo hai loại nhân viên. Cả hai đều từ chối cùng một mã rỗng. [Bài tham khảo 34](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/34-super-constructor)

## Lời giải Java từng bước

1. Đặt kiểm tra mã chung trong constructor lớp cha.
2. Hai constructor lớp con chuyển mã vào `super`.
3. Dựng hai loại hợp lệ rồi thử mã trống trên cả hai.

[Mã Java](vi-du-java/Lesson034.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/02-ke-thua-va-composition/vi-du-java/Lesson034.java` từ thư mục gốc.

## Lỗi thường gặp

Chép xác thực sang từng lớp con dễ khiến quy tắc lệch nhau. Chuyển dữ liệu vào constructor lớp cha, đồng thời tránh gọi phương thức override từ constructor.

---

[Bài trước · 33. Phân cấp kiểu](33-phan-cap-kieu.md) · [Bài tiếp · 35. Override và overload](35-override-va-overload.md)
