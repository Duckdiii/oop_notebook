# 06. Hành động bảo vệ số dư

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Trong ví còn 60 đồng. Có người yêu cầu rút 70 đồng.

## Ví dụ từng bước

1. **Bắt đầu.** Nạp 100 rồi rút 40, ví còn 60.
2. **Xử lý.** Khi nhận yêu cầu rút 70, tài khoản so 70 với số dư hiện tại trước khi trừ.
3. **Kết quả.** Lệnh bị từ chối và ví vẫn còn 60.

**Hiểu theo cách này.** Bất biến là điều phải luôn đúng. Với ví này, số dư không được âm, kể cả sau thao tác thất bại.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Số dư 60, yêu cầu rút 70"] --> B["Kiểm có đủ tiền không"]
    B --> C["Từ chối, vẫn còn 60"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Kiểm tra số tiền và số dư trước khi ghi, rồi chứng minh giao dịch bị từ chối giữ nguyên số dư.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Ví có 60 đồng và người dùng muốn rút 70. Ví phải giữ quy tắc **số dư không âm**. Đây là bất biến. Một **hành động nghiệp vụ** như nạp hoặc rút có tên và quy tắc riêng, nên caller không cần tự gán số dư mới.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Ô giữa của sơ đồ kiểm 70 có vượt số dư 60 hay không. Vì không đủ tiền, ô cuối giữ số dư cũ. Trong code, đặt kiểm số tiền dương và đủ số dư trước phép trừ. Đừng trừ trước rồi trông đợi ngoại lệ tự khôi phục số.

### Khi áp dụng

Nếu rút đúng 60 thì kết quả hợp lệ là 0. Nạp 0 bị từ chối. Khi nạp số rất lớn, `Math.addExact` báo tràn số trước khi gán để số dư không quấn sang giá trị khác.

Ví dụ chạy tuần tự. Nếu hai quầy cùng rút từ một ví lưu trong database, cả hai có thể nhìn số cũ. Hệ thật cần bảo vệ phép kiểm đủ tiền và cập nhật số dư trong cùng ranh giới ghi.

### Tự kiểm lý thuyết

**Câu hỏi.** Rút 70 thất bại có được giữ lại một phần 60 đồng đã trừ không?

**Đáp án.** Không. Hợp đồng của thao tác là rút đủ 70 hoặc giữ nguyên số dư.

## Tình huống thực tế

Ví trả trước chỉ thực hiện thanh toán nếu số dư đủ cho khoản chi, kể cả khi khách gửi một số tiền âm do nhập sai.

## Thực hành

Nạp 100, rút 40, thử rút tiếp 70 và thử nạp 0. Số dư cuối là 60. [Bài tham khảo 06](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/06-bank-account)

## Lời giải Java từng bước

1. Chỉ cho phép đổi số dư qua `deposit` và `withdraw`.
2. Kiểm tra số tiền và hạn mức trước khi trừ.
3. Kiểm tra hai lệnh lỗi giữ số dư ở 60.

[Mã Java](vi-du-java/Lesson006.java) · Chạy `java --source 17 docs/oop/01-nen-tang/02-bat-bien-va-gia-tri/vi-du-java/Lesson006.java` từ thư mục gốc.

## Lỗi thường gặp

Trừ trước rồi mới kiểm tra sẽ lưu số dư sai nếu có ngoại lệ. Chặn số tiền không dương và tính đủ điều kiện trước khi đổi trạng thái.

---

[Bài trước · 05. Phương thức và dữ liệu của instance](../01-lop-va-doi-tuong/05-phuong-thuc-va-du-lieu-cua-instance.md) · [Bài tiếp · 07. Đối tượng bất biến](07-doi-tuong-bat-bien.md)
