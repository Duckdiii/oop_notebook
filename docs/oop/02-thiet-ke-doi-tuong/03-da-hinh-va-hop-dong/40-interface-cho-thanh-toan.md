# 40. Interface cho thanh toán

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Checkout nhận hợp đồng thanh toán. Triển khai cụ thể ánh xạ kết quả của từng nhà cung cấp về kết quả thống nhất.

## Mục tiêu học

Gọi thanh toán qua PaymentGateway và kiểm cả trạng thái chấp nhận lẫn từ chối với hai cài đặt.

## Lý thuyết

Interface thanh toán mô tả những gì checkout cần biết, chẳng hạn số tiền và kết quả nghiệp vụ. Checkout dùng cổng còn adapter chịu trách nhiệm biến đổi dữ liệu từ nhà cung cấp. Nơi lắp ghép quyết định cài đặt thật hay giả.

Trong ví dụ, gateway trả `ACCEPTED` hoặc `DECLINED` và caller không cần đọc mã SDK. Khi mở rộng hệ thật, phân biệt từ chối nghiệp vụ với timeout hoặc kết quả chưa rõ, vì cách phản hồi và thử lại khác nhau.

Có thể test cùng checkout với gateway luôn từ chối hoặc cổng chấp nhận một số tiền. Kiểm thử adapter thật cần kiểm việc ánh xạ và tương thích nhà cung cấp riêng, ngoài test hợp đồng ở lõi.

### Cơ chế và hợp đồng

Tách quyết định chọn nhà cung cấp khỏi luồng thanh toán. Checkout cần kiểu kết quả đã chuẩn hóa và tiền điều kiện số tiền. Một bảng tra hoặc cấu hình ánh xạ phương thức thanh toán tới gateway giữ việc chọn triển khai ở một nơi, thay vì kiểm chuỗi nhà cung cấp ở mỗi bước.

### Đối chiếu thiết kế

Phí thanh toán và tác dụng thu tiền có thể là hai hợp đồng. Phép tính phí thường thuần, còn charge có I/O. Bài nguồn minh họa đa hình cho phí, notebook minh họa cổng trả kết quả. Khi gặp timeout lúc charge, chưa biết thất bại và có thể cần đối soát hoặc retry có khóa.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu thiết kế chỉ có `ACCEPTED` và `DECLINED`, timeout nên tự động ánh xạ thành DECLINED không?

**Đáp án.** Không nếu ý nghĩa là chưa biết giao dịch đã thực hiện chưa. Mở rộng hợp đồng để caller phân biệt kết quả chưa xác định.

## Tình huống thực tế

Cửa hàng đổi nhà cung cấp thanh toán cho một thị trường, nhưng màn hình checkout vẫn xử lý cùng hai kết quả nghiệp vụ.

## Sơ đồ minh họa

`Checkout` gọi `PaymentGateway` qua interface và nhận `Payment`. Nơi lắp ráp chọn gateway cụ thể. Hai gateway trong ví dụ là các lambda tuân cùng hợp đồng.

```mermaid
classDiagram
    class Checkout {
        +pay(amount) Payment
    }
    class PaymentGateway {
        <<interface>>
        +pay(amount) Payment
    }
    class Payment {
        <<enumeration>>
        ACCEPTED
        DECLINED
    }
    Checkout --> "1" PaymentGateway : cổng được tiêm
    PaymentGateway ..> Payment : trả kết quả
```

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
