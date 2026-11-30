# 30. Bảo vệ dữ liệu nhạy cảm

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Nhân viên hỗ trợ cần biết mã khóa nào gặp sự cố khi đọc log.

## Ví dụ từng bước

1. **Bắt đầu.** Một Credential có mã demo và một giá trị bí mật giả.
2. **Xử lý.** toString() và đối tượng tóm tắt chỉ chọn trường id để hiển thị.
3. **Kết quả.** Log hiện mã demo; giá trị giả không xuất hiện trong hai đầu ra được kiểm.

**Hiểu theo cách này.** Đặt field private chặn truy cập trực tiếp. Để bảo vệ log, còn phải chọn rõ dữ liệu nào được phép in ra.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Credential có mã và bí mật"] --> B["Chọn trường id để ghi log"]
    B --> C["Log chỉ hiện mã demo"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Thiết kế toString và dữ liệu ghi log chỉ chứa mã định danh, rồi kiểm tra bằng giá trị nhạy cảm giả.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Nhóm hỗ trợ muốn biết khóa nào lỗi. Họ cần mã định danh, không cần nội dung bí mật. **Đóng gói** đặt giới hạn truy cập. **Biểu diễn để ghi log** quyết định dữ liệu nào thực sự được phát ra.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ lấy Credential có cả mã và bí mật, nhưng bước ghi log chỉ chọn id. Bài kiểm hai đường là `toString()` và đối tượng tóm tắt. Kết quả cả hai chỉ nhắc đến demo.

### Khi áp dụng

Đặt trường `private` chưa đủ nếu hàm in hoặc thư viện chuyển object sang dữ liệu tự đọc trường đó. Chọn danh sách trường được phép công bố. Ví dụ record có thể sinh `toString` chứa các thành phần, nên cần xem đúng kiểu trước khi log.

Dùng giá trị giả trong kiểm thử. Trong ứng dụng thật, rà đúng đầu ra đang bật như log có cấu trúc, thông báo lỗi và DTO. Bài tập kiểm việc không in bí mật, còn lưu trữ và xác thực khóa là các bài toán khác.

### Tự kiểm lý thuyết

**Câu hỏi.** Có nên gọi `logger.info(credential.toString())` khi chưa kiểm toString in gì?

**Đáp án.** Không. Dùng bản tóm tắt đã chọn trường an toàn hoặc kiểm rõ đầu ra trước.

## Tình huống thực tế

Dịch vụ tích hợp lưu thông tin định danh của khóa API để hỗ trợ gỡ lỗi. Log vận hành chỉ cần mã khóa để tra cứu sự cố.

## Thực hành

Tạo credential có dữ liệu giả và kiểm tra chuỗi debug chỉ chứa mã định danh. [Bài tham khảo 30](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/30-secret-field)

## Lời giải Java từng bước

1. Giữ giá trị nhạy cảm trong trường riêng của `Credential`.
2. Tự viết `toString()` chỉ nêu mã và tạo đối tượng log chỉ mang mã.
3. Dùng dữ liệu giả rồi kiểm tra cả hai chuỗi đều bỏ giá trị nhạy cảm.

[Mã Java](vi-du-java/Lesson030.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson030.java` từ thư mục gốc.

## Lỗi thường gặp

In cả object hay DTO gốc có thể ghi cả bí mật, kể cả khi trường private. Chọn rõ trường được ghi và kiểm tra chuỗi log với giá trị giả.

---

[Bài trước · 29. Thuộc tính tính toán](29-thuoc-tinh-tinh-toan.md) · [Bài tiếp · 31. Bất biến nhiều trường](31-bat-bien-nhieu-truong.md)
