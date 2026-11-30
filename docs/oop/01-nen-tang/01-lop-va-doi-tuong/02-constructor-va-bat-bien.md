# 02. Constructor và bất biến

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Sổ điểm phải lưu được cả điểm 0 lẫn điểm 10, nhưng điểm 11 là dữ liệu sai.

## Ví dụ từng bước

1. **Bắt đầu.** Yêu cầu tạo hồ sơ S1, điểm 0.
2. **Xử lý.** Lúc tạo, Java chạy constructor để kiểm mã và điểm. Điểm 0 thỏa từ 0 đến 10.
3. **Kết quả.** Hồ sơ S1 được tạo. Với điểm 11, thao tác báo lỗi và không trả về hồ sơ.

**Hiểu theo cách này.** Constructor là đoạn chạy lúc tạo đối tượng. Điều kiện điểm luôn nằm từ 0 đến 10 là một bất biến.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Mã S1, điểm 0 hoặc 11"] --> B["Kiểm từ 0 đến 10"]
    B --> C["0 được nhận, 11 bị chặn"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Viết constructor chỉ tạo hồ sơ có mã hợp lệ và điểm từ 0 đến 10, kể cả hai đầu mút.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Khi bạn viết `new Student("S1", 0)`, Java chạy một đoạn tạo hồ sơ gọi là **constructor**. Đoạn này phải bảo đảm hồ sơ có mã và điểm nằm từ 0 đến 10. Điều kiện phải luôn đúng với hồ sơ hợp lệ được gọi là **bất biến**.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Ô đầu đưa hai điểm 0 và 11 qua cùng một phép kiểm. Ô cuối cho thấy 0 được nhận còn 11 bị loại. Với Java, điều kiện từ chối là `score < 0 || score > 10`, nên 10 cũng được nhận. Constructor báo lỗi trước khi trả hồ sơ ra ngoài.

### Khi áp dụng

Trong record, phần constructor viết gọn có thể kiểm tham số trước khi Java gán chúng cho các trường. `isBlank()` giúp loại cả mã chỉ có dấu cách. Nếu sau này cho sửa điểm, phương thức sửa cũng cần kiểm như lúc tạo.

Điểm hợp lệ và điểm đậu là hai chuyện khác nhau. Điểm 4 là dữ liệu hợp lệ dù ngưỡng đậu là 5. Nếu trường thay đổi ngưỡng đậu, đổi quy tắc xét đậu mà không đổi điều kiện dùng để lưu hồ sơ.

### Tự kiểm lý thuyết

**Câu hỏi.** Điểm 0 và điểm 10 có bị loại không?

**Đáp án.** Không. Hai số này là hai đầu mút hợp lệ. Âm một và 11 mới nằm ngoài khoảng.

Đọc thêm. [Đặc tả Java 17 về lớp](https://docs.oracle.com/javase/specs/jls/se17/html/jls-8.html)

## Tình huống thực tế

Ứng dụng nhập điểm từ bảng tính cần chặn dòng sai ngay trước khi tạo hồ sơ và lưu vào sổ điểm.

## Thực hành

Viết hồ sơ có mã và điểm trong khoảng 0–10. Chấp nhận hai đầu mút, từ chối điểm ngoài khoảng và mã rỗng. [Bài tham khảo 02](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/02-student-record)

## Lời giải Java từng bước

1. Gom mã và điểm vào `Student`.
2. Từ chối mã trống và điểm ngoài đoạn đóng 0–10 trong constructor.
3. Kiểm tra hai đầu mút, điểm vượt giới hạn và mã trắng.

[Mã Java](vi-du-java/Lesson002.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson002.java` từ thư mục gốc.

## Lỗi thường gặp

Chỉ kiểm tra khi hiển thị, hoặc dùng > 0 và < 10 làm mất hai điểm hợp lệ. Kiểm tra trong constructor và thử đủ 0, 10, −1, 11.

---

[Bài trước · 01. Lớp và đối tượng](01-lop-va-doi-tuong.md) · [Bài tiếp · 03. Giá trị tính từ dữ liệu gốc](03-gia-tri-tinh-tu-du-lieu-goc.md)
