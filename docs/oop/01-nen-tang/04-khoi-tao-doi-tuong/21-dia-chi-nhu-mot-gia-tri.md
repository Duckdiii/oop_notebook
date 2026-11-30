# 21. Địa chỉ như một giá trị

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Khách chuyển nhà sau khi đặt một đơn giao về địa chỉ cũ.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo đơn với địa chỉ 1 Pine Street đang có trên hồ sơ.
2. **Xử lý.** Cập nhật hồ sơ thành 2 Oak Street. Hành động này chỉ đổi địa chỉ hồ sơ.
3. **Kết quả.** Đơn cũ vẫn hiển thị 1 Pine Street.

**Hiểu theo cách này.** Địa chỉ giao trên đơn là một giá trị được chọn tại lúc đặt, còn hồ sơ giữ địa chỉ hiện tại.

## Sơ đồ minh họa

Hồ sơ chuyển sang một địa chỉ bất biến mới sau khi đặt đơn. Tham chiếu trên đơn cũ vẫn trỏ về giá trị địa chỉ đã chọn ban đầu.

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
    A["Lúc đặt đơn: Profile và Order cùng dùng địa chỉ 1 Pine Street"]
    A --> B["Đổi địa chỉ trên Profile"]
    B --> C["Profile: 2 Oak Street"]
    C --> D["Order cũ vẫn là 1 Pine Street"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    D ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Giữ địa chỉ giao trên đơn dưới dạng giá trị độc lập với thay đổi của hồ sơ.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Khách đặt hàng lúc còn ở Pine rồi chuyển sang Oak. **Giá trị địa chỉ** là dữ liệu cần dùng để giao. Đơn giữ giá trị đã chọn lúc đặt, còn hồ sơ cho biết địa chỉ hiện tại của khách.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ chia làm hai thời điểm. Lúc đặt đơn, Profile và Order đều nhìn địa chỉ Pine. Sau khi đổi hồ sơ, Profile nhìn Oak trong khi Order vẫn nhìn Pine. Địa chỉ là record bất biến nên gán bản mới cho hồ sơ không sửa bản cũ.

### Khi áp dụng

Nếu lưu trên đơn mỗi mã khách rồi lúc nào cũng hỏi hồ sơ lấy địa chỉ mới nhất, đơn lịch sử có thể hiện sai nơi đã giao. Nếu địa chỉ có thể sửa từng trường, tạo snapshot riêng lúc chốt thay vì để đơn dùng chung đối tượng mutable.

Hồ sơ có thể chưa có địa chỉ. `Optional<Address>` có thể nói rõ chưa nhập. Một **Null Object** có thể dùng để hiển thị trạng thái trống, nhưng bước chốt giao vẫn phải đòi địa chỉ thật nếu nghiệp vụ cần.

### Tự kiểm lý thuyết

**Câu hỏi.** Khách chuyển nhà có làm đơn cũ đổi địa chỉ giao không?

**Đáp án.** Không trong mô hình này. Đổi địa chỉ cho chính đơn phải là thao tác riêng và có quy tắc.

## Tình huống thực tế

Khách dọn nhà sau khi đã đặt một món cần giao về địa chỉ cũ. Lịch sử đơn vẫn phải phản ánh địa chỉ đã chọn lúc đặt.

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
