# 40. Interface cho thanh toán

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Cửa hàng muốn đổi bên xử lý thanh toán mà không viết lại màn hình checkout.

## Ví dụ từng bước

1. **Bắt đầu.** Checkout nhận một PaymentGateway đã chọn.
2. **Xử lý.** Checkout chuyển số tiền sang gateway. Gateway trả kết quả theo cùng hợp đồng.
3. **Kết quả.** Gateway thử nghiệm có thể nhận 100 và từ chối 200. Thay gateway thì đổi kết quả mà checkout vẫn gọi cùng phương thức.

**Hiểu theo cách này.** Interface là thỏa thuận về cách gọi và kết quả cần hiểu. Mỗi nhà cung cấp có cách làm riêng phía sau.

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
    Checkout --> "1" PaymentGateway : truyền qua constructor
    PaymentGateway ..> Payment : trả kết quả
```

## Mục tiêu học

Gọi thanh toán qua PaymentGateway và kiểm cả trạng thái chấp nhận lẫn từ chối với hai cài đặt.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Checkout cần gửi một số tiền đi thanh toán và hiểu kết quả. **Interface** như PaymentGateway là hợp đồng về cách gọi và cách đọc kết quả, để bên xử lý thanh toán cụ thể có thể thay đổi.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Mũi tên trong sơ đồ đi từ Checkout tới PaymentGateway. Cổng trả kiểu Payment gồm ACCEPTED hoặc DECLINED trong ví dụ. Chọn gateway khác lúc lắp có thể đổi quyết định mà không đổi cách gọi `pay`.

### Khi áp dụng

Tách chọn nhà cung cấp khỏi logic đặt đơn. Một adapter có thể chuyển mã lỗi hay dữ liệu riêng của SDK về kiểu chung. Phép tính phí thuần và hành động thu tiền có I/O có thể thuộc hai hợp đồng riêng.

Trong hệ thật, timeout có thể là chưa biết tiền đã bị trừ hay chưa. Gộp mọi kết quả chưa rõ vào DECLINED có thể làm retry sai. Định nghĩa kết quả đó riêng và chọn cách đối soát hoặc gửi lại an toàn.

### Tự kiểm lý thuyết

**Câu hỏi.** Khi thay bên thanh toán, checkout có cần biết mã lỗi riêng của họ không?

**Đáp án.** Không nếu adapter ánh xạ đúng vào các kết quả đã thỏa thuận và không làm mất thông tin cần quyết định.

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
