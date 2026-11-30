# 37. Hành vi chung của tài khoản

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Số dư là 100 và mỗi lần rút tốn thêm 5 phí. Rút 98 có được không?

## Ví dụ từng bước

1. **Bắt đầu.** Gọi withdraw(98) trên tài khoản có phí.
2. **Xử lý.** Tài khoản tính tổng phải trừ là 103. Tổng vượt 100 nên dừng trước khi sửa số dư.
3. **Kết quả.** Rút 98 thất bại. Rút 95 thì tổng đúng 100 và để lại số dư 0.

**Hiểu theo cách này.** Phí là quy tắc có thể thay đổi. Tài khoản vẫn chịu trách nhiệm kiểm cả tiền rút lẫn phí trước khi ghi.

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
    A["Số dư 100, phí 5"]
    A -->|Rút 98| B["Cần trừ 103"]
    B --> X["Từ chối, số dư vẫn 100"]
    A -->|Rút 95| C["Cần trừ đúng 100"]
    C --> Y["Thành công, số dư còn 0"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    X ~~~ MobileSpace
    Y ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tính tổng số tiền rút và phí trước khi đối chiếu với số dư, kể cả trường hợp vừa đủ.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Tài khoản có 100 và mỗi lần rút mất thêm phí 5. **Chính sách phí** là cách tính khoản phụ. **Quy tắc số dư** là tài khoản phải đủ cho cả tiền rút lẫn phí. Hai điều này có thể thay đổi khác nhau.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ đưa tiền rút qua phép cộng phí trước lúc so số dư. Rút 98 cần 103 nên dừng. Rút 95 cần đúng 100 nên thành công và còn 0.

### Khi áp dụng

Notebook truyền quy tắc phí như một hàm. Bài nguồn có thể cho lớp con cung cấp phí trong một quy trình chung. Hai thiết kế đều phải kiểm tiền rút dương, phí hợp lệ, tổng không tràn rồi mới ghi.

Nếu cách tính phí thường thay theo chương trình hoặc loại giao dịch, policy riêng có thể dễ đổi. Nếu loại tài khoản là một kiểu con có thêm hành vi riêng và giữ hợp đồng cha, kế thừa cũng là lựa chọn. Cả hai cần kiểm trường hợp vừa đủ tiền.

### Tự kiểm lý thuyết

**Câu hỏi.** Tại sao kiểm `amount <= balance` chưa đủ?

**Đáp án.** Vì còn phí. Điều phải so là tổng amount và phí.

## Tình huống thực tế

Ví thanh toán miễn phí cho gói cơ bản và thu một mức phí cho giao dịch khác. Số dư phải đủ cho cả hai phần của khoản rút.

## Thực hành

Số dư 100, phí 5, thử rút 98 rồi 95. Lần đầu bị từ chối, lần hai còn 0. [Bài tham khảo 37](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/37-account-types)

## Lời giải Java từng bước

1. Tiêm công thức phí vào tài khoản qua constructor.
2. Tính tổng cần trừ gồm số rút và phí trước khi so số dư.
3. Thử rút 98 rồi 95 từ số dư 100 với phí 5.

[Mã Java](vi-du-java/Lesson037.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/02-ke-thua-va-composition/vi-du-java/Lesson037.java` từ thư mục gốc.

## Lỗi thường gặp

Chỉ đối chiếu số tiền rút sẽ có thể để số dư âm sau khi áp phí. Tính tổng bằng phép cộng có kiểm tràn trước khi ghi.

---

[Bài trước · 36. Template Method](36-template-method.md) · [Bài tiếp · 38. Phạm vi truy cập](38-pham-vi-truy-cap.md)
