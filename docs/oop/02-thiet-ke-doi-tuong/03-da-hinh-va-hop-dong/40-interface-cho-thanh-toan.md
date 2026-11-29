# 40. Interface cho thanh toán

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Checkout nhận hợp đồng thanh toán. Triển khai cụ thể ánh xạ kết quả của từng nhà cung cấp về kết quả thống nhất.

## Mục tiêu học

Gọi thanh toán qua PaymentGateway và kiểm cả trạng thái chấp nhận lẫn từ chối với hai cài đặt.

## Tình huống thực tế

Cửa hàng đổi nhà cung cấp thanh toán cho một thị trường, nhưng màn hình checkout vẫn xử lý cùng hai kết quả nghiệp vụ.

## Thực hành

Thêm cổng thanh toán giả. Kiểm tra checkout không phụ thuộc tên nhà cung cấp. [Bài tham khảo 40](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/40-payment-method)

## Lời giải Java từng bước

1. Định nghĩa `PaymentGateway` trả trạng thái thanh toán.
2. Cho checkout chuyển số tiền qua interface.
3. Thay lần lượt cổng giả chấp nhận và cổng giả từ chối để kiểm hợp đồng.

[Mã Java](vi-du-java/Lesson040.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson040.java` từ thư mục gốc.

## Lỗi thường gặp

Để checkout phụ thuộc mã trạng thái riêng của SDK sẽ kéo thay đổi nhà cung cấp vào use case. Ánh xạ kết quả trong adapter về hợp đồng chung.

---

[Bài trước · 39. Ưu tiên composition khi chỉ tái sử dụng](../02-ke-thua-va-composition/39-uu-tien-composition-khi-chi-tai-su-dung.md) · [Bài tiếp · 41. Strategy cho vận chuyển](41-strategy-cho-van-chuyen.md)
