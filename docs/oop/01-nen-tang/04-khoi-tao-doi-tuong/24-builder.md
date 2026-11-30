# 24. Builder

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bạn muốn cấu hình máy có RAM trước rồi chọn CPU sau. Bản cấu hình chỉ được lưu khi đã đủ dữ liệu cần thiết.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo Builder rồi đặt RAM. Thử build khi chưa có CPU.
2. **Xử lý.** Builder chuyển dữ liệu sang constructor của Computer. Constructor từ chối bộ thông tin còn thiếu.
3. **Kết quả.** Bổ sung CPU thì build được. Thêm ổ đĩa rồi build lần nữa không làm thay đổi máy đã tạo trước đó.

**Hiểu theo cách này.** Builder giữ lựa chọn đang điền. Computer là sản phẩm đã tạo sau khi kiểm đủ dữ liệu.

## Sơ đồ minh họa

Các setter fluent trả lại `Builder` để nối thêm tùy chọn. Đến `build()`, giá trị hiện tại mới đi vào constructor của `Computer` để kiểm và tạo cấu hình độc lập.

```mermaid
classDiagram
    class Builder {
        +cpu(value) Builder
        +ram(value) Builder
        +disk(value) Builder
        +build() Computer
    }
    class Computer {
        +cpu() String
        +ramGb() int
        +diskGb() int
    }
    Builder ..> Computer : tạo tại build
```

## Mục tiêu học

Dùng Builder để đặt tùy chọn có tên, xác thực trường bắt buộc lúc build và giữ cấu hình cũ khi sửa builder.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Bạn đang chọn CPU, RAM và tùy chọn ổ đĩa. **Builder** giữ các lựa chọn đang điền. **Sản phẩm** là Computer đã được tạo và có dữ liệu đầy đủ. Hai đối tượng có vai trò khác nhau.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ nối Builder đến Computer qua `build()`. Thử chỉ đặt RAM rồi build, bạn nhận lỗi vì thiếu CPU. Sau khi bổ sung CPU, build thành công. Thay builder rồi build tiếp không đổi cấu hình đã tạo trước đó.

### Khi áp dụng

Dùng các tên như `ram(16)` hoặc `disk(512)` để người đọc hiểu mỗi số chỉ gì. Chốt các trường bắt buộc và các quy tắc kết hợp trong constructor của Computer, để mọi đường tạo đều phải thỏa chúng.

Nếu thêm lựa chọn dạng danh sách, chụp lại lúc tạo sản phẩm để caller sửa builder không đổi bản đã lưu. Với ít tham số rõ nghĩa, constructor hoặc hàm tạo có tên có thể đơn giản hơn thêm builder.

### Tự kiểm lý thuyết

**Câu hỏi.** Tại sao Builder có thể thiếu CPU mà Computer hoàn chỉnh không thể thiếu?

**Đáp án.** Builder là phần đang soạn. Computer chỉ được công bố sau khi đã qua kiểm tra.

## Tình huống thực tế

Màn hình lắp máy có nhiều thành phần tùy chọn. Người dùng có thể lưu hai phương án khác ổ đĩa từ cùng lựa chọn ban đầu.

## Thực hành

Xây cấu hình có CPU và RAM bắt buộc. Thiếu CPU bị từ chối, sửa builder sau đó không đổi cấu hình đã tạo. [Bài tham khảo 24](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/24-computer-builder)

## Lời giải Java từng bước

1. Đưa các tùy chọn vào `Builder` qua phương thức có tên rõ nghĩa.
2. Dồn kiểm tra CPU và RAM vào constructor của `Computer` và gọi khi `build()`.
3. Đổi builder sau khi build và kiểm tra cấu hình cũ giữ nguyên.

[Mã Java](vi-du-java/Lesson024.java) · Chạy `java --source 17 docs/oop/01-nen-tang/04-khoi-tao-doi-tuong/vi-du-java/Lesson024.java` từ thư mục gốc.

## Lỗi thường gặp

Chỉ kiểm tra trong từng setter khiến việc bỏ qua CPU vẫn có thể tạo máy. Xác thực tại điểm tạo đối tượng cuối và trả giá trị độc lập.

---

[Bài trước · 23. Hàm static](23-ham-static.md) · [Bài tiếp · 25. Registry](25-registry.md)
