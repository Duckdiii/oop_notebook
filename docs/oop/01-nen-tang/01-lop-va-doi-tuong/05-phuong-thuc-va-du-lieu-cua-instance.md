# 05. Phương thức và dữ liệu của instance

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bạn cần lời chào cho An trên web và lời chào cho Binh trong email.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo hai người có tên An và Binh.
2. **Xử lý.** Gọi greeting() lần lượt trên hai đối tượng. Hàm dùng tên của người đang nhận lời gọi.
3. **Kết quả.** Nhận hai chuỗi khác nhau. Web và email tự quyết định hiển thị chuỗi thế nào.

**Hiểu theo cách này.** Phương thức instance là thao tác được gọi trên một đối tượng cụ thể. this chỉ đối tượng đang nhận lời gọi.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Person An và Person Binh"] --> B["Gọi greeting trên từng người"]
    B --> C["Hai lời chào dùng hai tên"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Viết phương thức tạo chuỗi từ tên của instance và kiểm tra kết quả qua giá trị trả về.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Giả sử có `Person an` và `Person binh`. Cả hai gọi được `greeting()`. **Phương thức instance** là thao tác được gọi trên một đối tượng cụ thể. Khi bạn gọi `an.greeting()`, `this` trong lần gọi đó là đối tượng An.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Trong sơ đồ, ô đầu chứa hai Person. Ô giữa gọi cùng tên phương thức trên từng người, nên ô cuối cho hai chuỗi với hai tên khác nhau. Phần câu chào dùng chung, còn chỗ điền tên lấy từ đối tượng đang gọi.

### Khi áp dụng

Trả chuỗi cho nơi gọi để web hay email tự chọn cách hiển thị. Nếu `greeting()` tự in ra console, code kiểm thử phải bắt đầu ra console, còn web khó dùng trực tiếp kết quả để đặt vào một thẻ HTML.

Có thể thêm `greetingFor(Person other)`. Khi gọi `an.greetingFor(binh)`, An là người gửi và Binh là tham số người nhận. Hai đối tượng tham gia cùng lời gọi với vai trò riêng, nên đổi thứ tự sẽ đổi nghĩa.

### Tự kiểm lý thuyết

**Câu hỏi.** `this` và tham số `other` luôn là cùng một đối tượng không?

**Đáp án.** Không. `this` là đối tượng ở trước dấu chấm, còn `other` là đối tượng người gọi truyền vào.

## Tình huống thực tế

Trang web và email đều cần lời chào cho cùng khách hàng, nhưng một bên hiển thị HTML và bên kia tạo nội dung thư.

## Thực hành

Tạo hai người và kiểm tra hai lời chào mà không cần đọc console. [Bài tham khảo 05](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/05-person-greeting)

## Lời giải Java từng bước

1. Lưu tên trên từng instance `Person`.
2. Trả lời chào dưới dạng chuỗi để người gọi tùy chọn cách hiển thị.
3. So hai chuỗi trả về từ hai instance.

[Mã Java](vi-du-java/Lesson005.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson005.java` từ thư mục gốc.

## Lỗi thường gặp

In thẳng trong greeting() buộc người gọi phụ thuộc console. Trả chuỗi để gọi từ giao diện, email hoặc test.

---

[Bài trước · 04. Đóng gói trạng thái](04-dong-goi-trang-thai.md) · [Bài tiếp · 06. Hành động bảo vệ số dư](../02-bat-bien-va-gia-tri/06-hanh-dong-bao-ve-so-du.md)
