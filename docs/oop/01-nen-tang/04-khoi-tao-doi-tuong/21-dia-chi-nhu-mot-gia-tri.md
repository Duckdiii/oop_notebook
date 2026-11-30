# 21. Địa chỉ như một giá trị

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Địa chỉ giao của đơn thường là snapshot. Khi hồ sơ thay đổi, đơn cũ cần giữ dữ liệu tại lúc đặt.

## Mục tiêu học

Giữ địa chỉ giao trên đơn dưới dạng giá trị độc lập với thay đổi của hồ sơ.

## Lý thuyết

Value object mô tả dữ liệu có nghĩa theo nội dung. Trong ví dụ, địa chỉ giao của đơn là một giá trị tại lúc đặt. Việc giữ tham chiếu tới value object bất biến cho cùng hiệu lực như giữ dữ liệu đó riêng.

Địa chỉ của hồ sơ và địa chỉ đã chọn cho đơn phục vụ hai mục đích. Sửa hồ sơ bằng cách gán value object mới không thay đổi tham chiếu cũ của đơn. Nếu địa chỉ mutable, cần snapshot riêng trước khi lưu.

Địa chỉ giao trên đơn có thể cần theo dõi người sửa và thời điểm sửa nếu ứng dụng cho đổi sau đặt. Khi đó thực hiện hành động đổi riêng cho đơn, giữ lịch sử hoặc snapshot phù hợp với quy trình giao hàng.

### Cơ chế và hợp đồng

Hồ sơ có thể thiếu địa chỉ, còn một đơn giao tận nơi thường phải có địa chỉ đã chọn. Hai ranh giới cần hợp đồng khác nhau. Dùng `Optional<Address>` diễn tả thiếu giá trị. Null Object chỉ phù hợp nếu biểu diễn vắng mặt có hành vi trung tính, ví dụ phần hiển thị hồ sơ đọc được nhãn chưa nhập.

### Đối chiếu thiết kế

Không cho địa chỉ trống dùng như địa chỉ giao hợp lệ. Khi chốt giao, chọn địa chỉ hợp lệ và tạo snapshot. Bài nguồn luyện Null Object, còn notebook luyện tách giá trị lịch sử khỏi hồ sơ. Hai cách bổ sung cho hai bước trước và sau khi đặt.

### Tự kiểm lý thuyết

**Câu hỏi.** Có thể dùng địa chỉ trống để qua bước tạo đơn giao hàng không?

**Đáp án.** Chỉ khi use case công bố trạng thái còn thiếu và chặn giao sau đó. Một Null Object hiển thị không tự thỏa điều kiện giao.

## Tình huống thực tế

Khách dọn nhà sau khi đã đặt một món cần giao về địa chỉ cũ. Lịch sử đơn vẫn phải phản ánh địa chỉ đã chọn lúc đặt.

## Sơ đồ minh họa

Hồ sơ chuyển sang một địa chỉ bất biến mới sau khi đặt đơn. Tham chiếu trên đơn cũ vẫn trỏ về giá trị địa chỉ đã chọn ban đầu.

```mermaid
flowchart LR
    subgraph Before["Tại lúc đặt đơn"]
        P1["Profile"] --> A1["Address A"]
        O1["Order"] --> A1
    end
    subgraph After["Sau khi đổi hồ sơ"]
        P2["Profile"] --> A2["Address B"]
        O2["Order"] --> A3["Address A"]
    end
    Before --> After
```

## Thực hành

Đặt đơn, đổi địa chỉ hồ sơ và kiểm tra đơn vẫn giữ địa chỉ trước đó. [Bài tham khảo 21](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/21-customer-address)

## Lời giải Java từng bước

1. Biểu diễn địa chỉ bằng một giá trị bất biến.
2. Khi tạo đơn, lưu địa chỉ hiện tại của hồ sơ.
3. Đổi địa chỉ trên hồ sơ và kiểm tra địa chỉ trên đơn cũ.

[Mã Java](vi-du-java/Lesson021.java) · Chạy `java --source 17 docs/oop/01-nen-tang/04-khoi-tao-doi-tuong/vi-du-java/Lesson021.java` từ thư mục gốc.

## Lỗi thường gặp

Đọc địa chỉ mới nhất từ hồ sơ mỗi khi xem đơn sẽ đổi dữ liệu lịch sử. Gắn snapshot địa chỉ bất biến ngay khi đặt.

---

[Bài trước · 20. Giỏ hàng và khóa gộp](../03-quan-he-va-tap-hop/20-gio-hang-va-khoa-gop.md) · [Bài tiếp · 22. Comparator và tiêu chí hòa](22-comparator-va-tieu-chi-hoa.md)
