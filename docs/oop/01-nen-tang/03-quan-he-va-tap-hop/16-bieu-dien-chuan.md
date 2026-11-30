# 16. Biểu diễn chuẩn

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Hai người nhập 2/4 và 1/2. Ứng dụng cần nhận ra chúng cùng giá trị.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo phân số 2/4. Tử và mẫu cùng chia hết cho 2.
2. **Xử lý.** Chia cả hai cho 2 để lưu dưới dạng 1/2. Với mẫu âm, chuyển dấu lên tử.
3. **Kết quả.** So với phân số nhập trực tiếp là 1/2, hai giá trị bằng nhau.

**Hiểu theo cách này.** Biểu diễn chuẩn là dạng duy nhất được chọn để lưu cùng một giá trị.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Hai đầu vào 2/4 và 1/2"] --> B["Rút gọn và chuẩn hóa dấu"]
    B --> C["Cùng dạng 1/2"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Chuẩn hóa phân số về dạng rút gọn với mẫu dương và kiểm tra hai biểu diễn tương đương bằng nhau.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Hai phân số 2/4 và 1/2 trông khác nhau, nhưng cùng là một nửa. **Biểu diễn chuẩn** là cách chọn một dạng lưu duy nhất cho các cách viết có cùng ý nghĩa. Bài chọn dạng rút gọn và mẫu dương.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ gom 2/4 và 1/2 về cùng 1/2. Với 2/4, chia tử và mẫu cho ước chung lớn nhất là 2. Với mẫu âm, chuyển dấu lên tử. Với mẫu 0, dừng trước mọi phép chia.

### Khi áp dụng

Nhờ chuẩn hóa lúc tạo, phép `equals` của record chỉ cần so tử và mẫu để nhận diện cùng giá trị. Số 0 được lưu thành 0/1. `BigInteger` giúp tránh tràn của kiểu int hay long khi xử lý các giá trị lớn.

Khi cộng hai phân số, tạo kết quả từ công thức rồi để constructor rút gọn. Ví dụ 1/6 + 1/3 cho 9/18, sau đó thành 1/2. Hai đối tượng dùng làm đầu vào không cần thay đổi.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao chuẩn hóa dấu về một chỗ?

**Đáp án.** Để các cách viết 2/−4 và −2/4 cho cùng cặp tử, mẫu và được so bằng nhau.

## Tình huống thực tế

Công cụ lập công thức lưu 1/2 khẩu phần và 2/4 khẩu phần dưới cùng một giá trị để so công thức.

## Thực hành

Kiểm tra 2/4 bằng 1/2, mẫu âm dồn dấu về tử và mẫu bằng 0 bị từ chối. [Bài tham khảo 16](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/16-fraction)

## Lời giải Java từng bước

1. Từ chối mẫu 0 tại constructor.
2. Dùng ước chung lớn nhất của tử và mẫu rồi chuyển dấu xuống quy tắc mẫu dương.
3. So `2/4`, `1/2` và `-2/-4`, sau đó thử mẫu 0.

[Mã Java](vi-du-java/Lesson016.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson016.java` từ thư mục gốc.

## Lỗi thường gặp

Rút gọn mà quên chuẩn hóa dấu sẽ khiến −2/−4 khác 1/2. Kiểm tra mẫu khác 0 và chọn dấu của ước chung để mẫu luôn dương.

---

[Bài trước · 15. Enum và chuyển trạng thái](15-enum-va-chuyen-trang-thai.md) · [Bài tiếp · 17. Snapshot danh sách](17-snapshot-danh-sach.md)
