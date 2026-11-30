# 36. Template Method

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Lớp cha giữ thứ tự các bước cố định. Lớp con cung cấp phần phụ thuộc định dạng.

## Mục tiêu học

Dùng Template Method để hai importer chung thứ tự đọc, kiểm tra và lưu, rồi thử dòng không hợp lệ.

## Lý thuyết

Template Method để lớp cha giữ trình tự thuật toán, còn lớp con điền bước biến thiên. Ở bài này `importRow` luôn đọc, kiểm tra rồi lưu. Hook `read` xử lý sự khác nhau giữa hai định dạng.

Đánh dấu phương thức điều phối `final` ngăn lớp con đổi thứ tự hoặc bỏ qua xác thực. Chỉ các hook cần linh hoạt mới là điểm mở rộng. Trạng thái lưu có thể nằm riêng trong lớp cha để các bản cài giữ cùng luật.

Nếu importer cần dùng nhiều bộ đọc thay đổi lúc chạy, composition với một reader được tiêm có thể phù hợp hơn một phân cấp lớp. Template Method phù hợp khi quy trình chung ổn định và các biến thể là phần nhỏ của quy trình.

### Cơ chế và hợp đồng

Ghi quy trình thành các bước có quyền rõ: bước bắt buộc như validate nằm trong template, bước khác theo định dạng như read là hook. Phương thức final có thể giữ thứ tự đọc → kiểm → lưu. Nếu read thất bại, hậu điều kiện là không có dòng mới.

### Đối chiếu thiết kế

Hook nên nhận và trả dữ liệu cần thiết, hạn chế quyền sửa trạng thái lưu trữ. Nếu nhiều thuật toán phải phối hợp theo cấu hình runtime, tiêm reader qua composition giúp đổi biến thể mà không tăng cây lớp. Cả hai cần test đường lỗi để xác nhận bước sau không chạy.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu để subclass override toàn bộ phương thức importRow, tính chất nào có thể mất?

**Đáp án.** Trình tự chung không còn được bảo đảm. Một subclass có thể lưu trước khi xác thực.

## Tình huống thực tế

Hệ thống nhận danh mục từ dòng văn bản và dạng khóa=giá trị. Cả hai phải bỏ qua bước lưu nếu không lấy được giá trị hợp lệ.

## Sơ đồ minh họa

`Importer` quyết định thứ tự đọc, kiểm tra và lưu. Lớp con chỉ cài `read(input)`. Đường dữ liệu rỗng kết thúc trước khi thêm vào danh sách.

```mermaid
sequenceDiagram
    participant C as Bên gọi
    participant I as Importer
    participant H as Hook read của lớp con
    C->>I: importRow(input)
    I->>H: read(input)
    H-->>I: row
    alt row rỗng hoặc chỉ có khoảng trắng
        I-->>C: IllegalArgumentException
    else row hợp lệ
        I->>I: Thêm row vào rows
        I-->>C: Hoàn tất import
    end
```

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
