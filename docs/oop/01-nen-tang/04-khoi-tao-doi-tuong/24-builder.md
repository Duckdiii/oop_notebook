# 24. Builder

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Builder làm rõ các tùy chọn khi gọi. Bản kết quả chỉ được tạo sau khi đủ đầu vào bắt buộc.

## Mục tiêu học

Dùng Builder để đặt tùy chọn có tên, xác thực trường bắt buộc lúc build và giữ cấu hình cũ khi sửa builder.

## Lý thuyết

Builder giữ tạm dữ liệu trong quá trình lắp một đối tượng. Mỗi phương thức có tên nói rõ tùy chọn, rồi `build()` lấy các giá trị hiện tại để tạo kết quả. Đối tượng kết quả có thể bất biến dù builder còn thay đổi được.

Kiểm tra ở builder có thể báo sớm từng tham số, nhưng constructor của kết quả vẫn là nơi kiểm đủ các trường và bất biến. Điều này giữ mọi lối tạo hợp lệ kể cả khi có nơi không đi qua builder.

Một builder có CPU và RAM tạo cấu hình thiếu ổ đĩa. Thêm tùy chọn ổ đĩa sau đó chỉ đổi lần build tiếp theo. Khi chỉ có một vài tham số rõ nghĩa, factory có tên hoặc constructor có thể diễn đạt đủ ý với ít mã hơn.

### Cơ chế và hợp đồng

Builder và đối tượng sản phẩm có vòng đời riêng. Builder có thể giữ field chưa đầy đủ cho tới lúc build, còn Computer phải hợp lệ sau constructor. API fluent trên builder chỉ mô tả cách điền dữ liệu, không phải bằng chứng sản phẩm bất biến.

### Đối chiếu thiết kế

Nếu thêm danh sách ổ đĩa hoặc thiết bị, cần sao snapshot khi build để cấu hình cũ không bị đổi bởi thao tác tiếp theo. Nếu trợ giúp có mặc định, ghi rõ giá trị nào cố định và giá trị có thể đặt lại. Đối tượng với vài trường bắt buộc có thể dùng factory tên rõ thay cho builder.

### Tự kiểm lý thuyết

**Câu hỏi.** Build hai lần từ một builder rồi sửa RAM, bản đã build trước có đổi không?

**Đáp án.** Không, nếu sản phẩm giữ trạng thái riêng và sao dữ liệu con mutable tại thời điểm build.

## Tình huống thực tế

Màn hình lắp máy có nhiều thành phần tùy chọn. Người dùng có thể lưu hai phương án khác ổ đĩa từ cùng lựa chọn ban đầu.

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
