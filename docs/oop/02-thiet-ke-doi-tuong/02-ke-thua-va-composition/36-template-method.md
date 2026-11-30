# 36. Template Method

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Hai kiểu tệp cần đọc khác nhau, nhưng hệ thống luôn phải kiểm trước khi lưu.

## Ví dụ từng bước

1. **Bắt đầu.** Gửi dòng hợp lệ cho importer văn bản và importer khóa=giá trị.
2. **Xử lý.** Mỗi lớp con đọc theo định dạng riêng. Phần import chung kiểm kết quả và chỉ lưu sau khi hợp lệ.
3. **Kết quả.** Cả hai bản hợp lệ lưu Alpha. Dòng xấu bị loại trước khi ghi.

**Hiểu theo cách này.** Template Method để lớp cha giữ trình tự chung và giao đúng một bước khác nhau cho lớp con.

## Sơ đồ minh họa

`Importer` quyết định thứ tự đọc, kiểm tra và lưu. Lớp con chỉ cài `read(input)`. Đường dữ liệu rỗng kết thúc trước khi thêm vào danh sách.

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
    C["Bên gọi: importRow(input)"]
    C --> I["Importer gọi read(input) của lớp con"]
    I --> H["Lớp con đọc theo định dạng rồi trả row"]
    H --> V{"row có nội dung?"}
    V -->|Không| E["Báo lỗi dữ liệu"]
    V -->|Có| S["Importer thêm row vào rows"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    E ~~~ MobileSpace
    S ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Dùng Template Method để hai importer chung thứ tự đọc, kiểm tra và lưu, rồi thử dòng không hợp lệ.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Hai bộ nhập file khác cách đọc, nhưng đều cần đọc rồi kiểm rồi lưu. **Template Method** là cách đặt thứ tự chung ở lớp cha và để lớp con cung cấp một bước cần thay. Bước thay được thường gọi là **hook**.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Đọc sơ đồ từ trên xuống. Importer nhận `importRow`, gọi `read` của lớp con rồi kiểm dữ liệu. Nhánh dòng rỗng quay về lỗi trước bước thêm vào danh sách. Nhánh hợp lệ lưu dòng.

### Khi áp dụng

Đặt phương thức điều phối `final` nếu mọi lớp con phải giữ đúng trình tự. Chỉ mở hook đọc ở phần cần thay. Hook nên trả dữ liệu đã đọc và tránh tự lưu, vì quyền quyết định lưu nằm ở phần chung.

Khi bộ đọc cần được thay lúc chạy hay dùng chung ngoài cây kế thừa, có thể truyền nó vào dưới dạng một đối tượng. Dù dùng cách nào, test một input sai để xác nhận bước lưu không chạy.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao không cho lớp con override luôn importRow?

**Đáp án.** Nó có thể đảo thứ tự hoặc bỏ bước kiểm. Khi thứ tự là quy tắc chung, chỉ mở bước đọc cần thay.

## Tình huống thực tế

Hệ thống nhận danh mục từ dòng văn bản và dạng khóa=giá trị. Cả hai phải bỏ qua bước lưu nếu không lấy được giá trị hợp lệ.

## Thực hành

Viết quy trình đọc, kiểm tra, nhập với hai nguồn. Đầu vào lỗi phải dừng trước bước lưu. [Bài tham khảo 36](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/36-template-method)

## Lời giải Java từng bước

1. Đặt thứ tự đọc, xác thực, lưu trong `importRow()` cuối cùng.
2. Mỗi adapter con cung cấp bước đọc theo định dạng.
3. Cho hai dòng hợp lệ đi qua và kiểm tra dòng lỗi không được lưu.

[Mã Java](vi-du-java/Lesson036.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/02-ke-thua-va-composition/vi-du-java/Lesson036.java` từ thư mục gốc.

## Lỗi thường gặp

Cho lớp con override toàn bộ quy trình có thể bỏ qua bước validate. Để lớp cha giữ phương thức điều phối final và chỉ mở hook đọc định dạng.

---

[Bài trước · 35. Override và overload](35-override-va-overload.md) · [Bài tiếp · 37. Hành vi chung của tài khoản](37-hanh-vi-chung-cua-tai-khoan.md)
