# 38. Phạm vi truy cập

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Tài khoản ưu đãi muốn biết có đủ số dư nhận thưởng mà vẫn dùng cách rút tiền chung.

## Ví dụ từng bước

1. **Bắt đầu.** Tài khoản bắt đầu với số dư 100.
2. **Xử lý.** Lớp con dùng canCover() để đánh giá điều kiện. Khi rút, nó đi qua withdraw() của lớp cha.
3. **Kết quả.** Sau rút 30, số dư không còn đạt ngưỡng ưu đãi. Lớp con không gán thẳng balance.

**Hiểu theo cách này.** Private giữ trường số dư trong lớp. Protected mở một thao tác có chủ đích cho lớp con sử dụng.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["RewardsAccount hỏi đủ tiền"] --> B["canCover kiểm số dư"]
    B --> C["Đọc được điều kiện, không tự sửa"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Chọn private, protected và public cho trạng thái, hành vi hỗ trợ lớp con và hợp đồng với caller.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Tài khoản ưu đãi cần hỏi “còn đủ số dư để nhận thưởng không?”. Nó không cần quyền gán số dư mới. **Phạm vi truy cập** cho biết ai được nhìn thấy từng trường hay phương thức trong lớp.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ cho RewardsAccount gọi `canCover` để hỏi. Số dư vẫn ở trong Account. Khi cần rút, đi qua `withdraw` đã có để giữ phép kiểm chung.

### Khi áp dụng

`private` dành cho phần nội bộ. `public` dành cho giao diện công bố. Không ghi từ khóa cho phép trong cùng package. `protected` có thể dùng trong cùng package và được lớp con ngoài package truy cập theo quy tắc của Java.

Mở `protected` cho một thao tác rõ như canCover giúp lớp con đọc điều nó cần. Mở thẳng trường balance sẽ cho nhiều cách sửa ngoài luật. Mỗi phương thức protected cũng trở thành phần mà lớp con có thể dựa vào khi refactor.

### Tự kiểm lý thuyết

**Câu hỏi.** Protected có nghĩa chỉ lớp con sử dụng được không?

**Đáp án.** Không. Mã cùng package cũng có thể dùng. Ngoài package, lớp con còn chịu quy tắc về cách truy cập thành viên.

## Tình huống thực tế

Một tài khoản ưu đãi cần kiểm ngưỡng số dư để xác định quyền lợi, còn lớp cơ sở giữ quyền thực hiện việc rút tiền.

## Thực hành

Giữ số dư private, cung cấp phương thức kiểm tra hạn mức cho lớp con và giữ phép cập nhật bên trong lớp sở hữu. [Bài tham khảo 38](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/38-access-levels)

## Lời giải Java từng bước

1. Giữ `balance` private trong lớp cha.
2. Cung cấp `canCover()` protected và giữ thay đổi tiền trong `withdraw()`.
3. Lớp con kiểm tra khoảng dự phòng qua API có sẵn.

[Mã Java](vi-du-java/Lesson038.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/02-ke-thua-va-composition/vi-du-java/Lesson038.java` từ thư mục gốc.

## Lỗi thường gặp

Khai báo balance là protected để lớp con tự trừ phá vỡ kiểm tra chung. Giữ trường private và công bố thao tác protected cụ thể như canCover.

---

[Bài trước · 37. Hành vi chung của tài khoản](37-hanh-vi-chung-cua-tai-khoan.md) · [Bài tiếp · 39. Ưu tiên composition khi chỉ tái sử dụng](39-uu-tien-composition-khi-chi-tai-su-dung.md)
