# 76. Fail fast và đầu vào tương thích

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

API gửi thêm một trường mà màn hình cũ không biết. Màn hình vẫn phải đọc được ID.

## Ví dụ từng bước

1. **Bắt đầu.** Gửi id là chuỗi A cùng trường extra.
2. **Xử lý.** Bỏ qua extra nhưng kiểm id là chuỗi có nội dung.
3. **Kết quả.** Đọc được Customer A. Thiếu id hoặc id là số thì báo lỗi.

**Hiểu theo cách này.** Fail fast là phát hiện dữ liệu bắt buộc bị sai ngay tại biên. Trường mở rộng có thể được bỏ qua theo hợp đồng.

## Sơ đồ minh họa

```mermaid
---
config:
  flowchart:
    nodeSpacing: 16
    rankSpacing: 32
    wrappingWidth: 90
    padding: 7
---
flowchart TD
    A["Dữ liệu có thể có trường extra"] --> B["Bỏ qua extra, kiểm ID"]
    B -->|Chuỗi A hợp lệ| C["Tạo Customer A"]
    B -->|Thiếu ID hoặc ID là số| E["Từ chối ngay tại bộ đọc"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    E ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Đọc trường bắt buộc đúng kiểu, chấp nhận trường tùy chọn chưa biết và từ chối hai dạng thiếu hoặc sai kiểu.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Fail fast nghĩa là từ chối dữ liệu sai ngay tại nơi có đủ thông tin để nhận ra lỗi. Tolerant reader nghĩa là vẫn đọc được khi dữ liệu có thêm những trường mình chưa dùng. Hai cách có thể cùng tồn tại ở một biên đọc.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Nhìn nhánh dữ liệu thêm trường, bộ đọc bỏ qua phần dư và lấy được ID `A`. Nhánh thiếu ID hoặc ID sai kiểu dừng ngay, vì các bước sau cần một mã dạng chuỗi để nhận diện bản ghi.

### Khi áp dụng

Liệt kê phần tối thiểu cần có để một yêu cầu còn có nghĩa. Kiểm tra kiểu và trường bắt buộc tại biên, rồi chuyển dữ liệu sang kiểu nghiệp vụ. Báo cụ thể trường nào khiến dữ liệu bị từ chối.

Giữ các trường mở rộng ngoài phần bắt buộc nếu muốn bên phát có thể nâng cấp trước. Một trường mới mang nghĩa bắt buộc cần có kế hoạch phiên bản hoặc chuyển đổi dữ liệu.

### Tự kiểm lý thuyết

**Câu hỏi.** Đầu vào có ID `A` và một trường lạ có được đọc không?

**Đáp án.** Có, theo hợp đồng của bài. ID đúng kiểu, trường lạ không ảnh hưởng quy tắc đang dùng.

## Tình huống thực tế

API hồ sơ bổ sung một trường cho client mới. Client cũ vẫn đọc được ID, còn bản ghi không có ID phải bị chặn.

## Thực hành

Đọc DTO có trường mới thành công. Vẫn từ chối bản ghi thiếu mã hoặc sai kiểu. [Bài tham khảo 76](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/76-fail-fast)

## Lời giải Java từng bước

1. Đọc đúng trường bắt buộc và kiểm cả kiểu lẫn giá trị.
2. Bỏ qua trường mới khi màn hình chưa sử dụng nó.
3. Thử DTO có trường mở rộng, thiếu ID và ID sai kiểu.

[Mã Java](vi-du-java/Lesson076.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/vi-du-java/Lesson076.java` từ thư mục gốc.

## Lỗi thường gặp

Từ chối mọi trường dư làm thay đổi cộng thêm trở thành lỗi tương thích. Kiểm nghiêm trường bắt buộc và bỏ qua trường bổ sung theo hợp đồng.

---

[Bài trước · 75. Khóa băm và giá trị thay đổi](../04-vong-doi-va-ranh-gioi/75-khoa-bam-va-gia-tri-thay-doi.md) · [Bài tiếp · 77. Result và exception](77-result-va-exception.md)
