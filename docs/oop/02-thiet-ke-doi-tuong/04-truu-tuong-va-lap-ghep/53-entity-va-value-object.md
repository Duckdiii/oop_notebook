# 53. Entity và value object

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bản chụp đơn lúc nháp và lúc đã giao khác dữ liệu, nhưng vẫn nói về cùng đơn.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo hai snapshot có cùng mã A, một nháp và một đã giao.
2. **Xử lý.** sameOrderAs chỉ hỏi hai bản có cùng mã không; equals của snapshot còn kiểm trạng thái.
3. **Kết quả.** Hai bản là của cùng một đơn, nhưng không phải hai snapshot bằng nhau.

**Hiểu theo cách này.** Entity giữ danh tính xuyên suốt thay đổi. Value object được so theo các giá trị tạo nên nó.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Hai snapshot cùng mã A"] --> B["Xét mã hoặc mọi trường"]
    B --> C["Cùng đơn, khác trạng thái"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

So sánh hai snapshot đơn theo mã định danh và so sánh hai địa chỉ theo thành phần giá trị.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Đơn A ở nháp rồi giao xong vẫn là đơn A. **Entity** là đối tượng được theo dõi qua một mã dù nội dung đổi. **Value object** là dữ liệu chủ yếu được so theo các thành phần, chẳng hạn một địa chỉ dùng để ghi nhãn.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ bắt đầu từ hai bản chụp cùng mã A. Nếu nhìn mã, chúng chỉ cùng một đơn. Nếu nhìn toàn bộ bản chụp, trạng thái khác. Bài dùng `sameOrderAs` cho câu hỏi thứ nhất và `equals` cho câu hỏi thứ hai.

### Khi áp dụng

Hai bản ghi cùng địa chỉ có thể thay nhau khi in nhãn nếu các thành phần cần in bằng nhau. Hai đơn cùng giá vẫn khác nếu mã khác. Khi đưa entity làm khóa băm, tránh dùng tình trạng giao hay dữ liệu có thể sửa.

Một kiểu trong database có khóa kỹ thuật chưa nói được nó là entity của nghiệp vụ. Hỏi có cần theo dõi đối tượng qua nhiều trạng thái hay chỉ giữ một giá trị tại thời điểm dùng.

### Tự kiểm lý thuyết

**Câu hỏi.** Đơn nháp A và đơn đã giao A có equals giống nhau không?

**Đáp án.** Với snapshot của bài, không. Chúng chỉ cùng mã entity, còn dữ liệu của bản chụp khác.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Lịch sử chăm sóc khách hàng ghi đơn ở nhiều trạng thái nhưng vẫn gom theo cùng mã. Địa chỉ gửi hàng thì có thể so theo nội dung.

## Thực hành

Tạo hai snapshot cùng mã đơn khác trạng thái và hai giá trị giống nội dung. Giải thích phép so sánh đã chọn. [Bài tham khảo 53](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/53-value-object-vs-entity)

## Lời giải Java từng bước

1. Cho snapshot đơn giữ mã và trạng thái, với phép so định danh riêng.
2. Dùng `record` cho địa chỉ để so theo thành phần.
3. So hai snapshot khác trạng thái của cùng đơn và hai bản địa chỉ độc lập.

[Mã Java](vi-du-java/Lesson053.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson053.java` từ thư mục gốc.

## Lỗi thường gặp

So tất cả trường để quyết định có phải cùng đơn khiến cập nhật trạng thái bị coi là đối tượng khác. Dùng phép so định danh riêng và giữ equals của snapshot theo dữ liệu khi phù hợp.

---

[Bài trước · 52. Interface Segregation](52-interface-segregation.md) · [Bài tiếp · 54. Lỗi miền mang ngữ cảnh](54-loi-mien-mang-ngu-canh.md)
