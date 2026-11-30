# 89. State Pattern

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Mỗi trạng thái có thể sở hữu nhóm hành vi riêng khi máy trạng thái phức tạp. Enum cùng bảng chuyển hợp lệ đủ dùng cho hành vi nhỏ.

## Mục tiêu học

Cài mỗi trạng thái với hành động cho phép, rồi kiểm cả đường nháp–xác nhận–giao lẫn lệnh bị cấm ở mỗi mốc.

## Lý thuyết

State Pattern chuyển hành vi phụ thuộc trạng thái sang các kiểu trạng thái. Một state xử lý thao tác nó cho phép và có thể trả state mới. Các lệnh không được hỗ trợ đi qua hợp đồng mặc định hoặc quy tắc được chỉ định.

Trong bài, `Draft` biết cách xác nhận, `Confirmed` biết cách giao và `Shipped` là đích cuối. Các phương thức mặc định ném lỗi khi caller gọi hành động ngoài bảng chuyển. Caller cần giữ state mới nếu mô hình dùng giá trị bất biến.

Khi ít trạng thái và mỗi lệnh chỉ chuyển đơn giản, enum với bảng chuyển có thể dễ đọc hơn. State Pattern hữu ích khi nhiều trạng thái có nhóm hành vi riêng cần phát triển độc lập. Vẫn nên kiểm mọi ô có ý nghĩa của bảng chuyển.

### Cơ chế và hợp đồng

Vẽ ma trận trạng thái và hành động trước khi chọn kiểu. Bảng nhỏ minh họa Draft cho confirm, Confirmed cho ship, Shipped từ chối hai lệnh đó. State Pattern đặt hành vi và chuyển tiếp gần state. Enum với switch hoặc bảng pháp lý có thể giản dị hơn khi quy tắc còn ngắn.

### Đối chiếu thiết kế

Tách giá trị trạng thái đang lưu khỏi object triển khai xử lý. Khi rehydrate từ database, ánh xạ mã công bố sang đúng state và phát hiện giá trị không hỗ trợ. Nếu chạy nhiều luồng, phiên bản của aggregate vẫn cần kiểm lúc ghi. State pattern chỉ sắp xếp hành vi, không tự xử lý cạnh tranh.

### Tự kiểm lý thuyết

**Câu hỏi.** Thêm lệnh cancel vào API có tự động làm mọi state hỗ trợ hủy không?

**Đáp án.** Không. Cần quyết định ô nào được phép, đích nào và hiệu ứng gì, rồi kiểm cả trường hợp được phép lẫn bị chặn.

## Tình huống thực tế

Quy trình kho cho phép giao chỉ sau xác nhận. Các công việc như in nhãn hoặc hủy có thể được phân theo giai đoạn khi quy trình lớn dần.

## Sơ đồ minh họa

Các kiểu `Draft`, `Confirmed` và `Shipped` triển khai `State`. Hình tập trung vào những phương thức được từng lớp ghi đè. `Shipped` dùng hành vi mặc định từ chối cả hai lệnh.

```mermaid
classDiagram
    class State {
        <<interface>>
        +confirm() State
        +ship() State
    }
    class Draft {
        +confirm() State
    }
    class Confirmed {
        +ship() State
    }
    class Shipped
    State <|.. Draft
    State <|.. Confirmed
    State <|.. Shipped
    Draft ..> Confirmed : tạo sau confirm
    Confirmed ..> Shipped : tạo sau ship
```

## Thực hành

Vẽ bảng lệnh cho nháp, đã xác nhận và đã giao. Kiểm tra mỗi trạng thái từ chối các lệnh ngoài bảng. [Bài tham khảo 89](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/89-state-pattern)

## Lời giải Java từng bước

1. Đặt thao tác chuyển trạng thái vào triển khai riêng của mỗi state.
2. Cho hợp đồng mặc định từ chối lệnh mà state không hỗ trợ.
3. Chạy mọi lệnh bị cấm ở các mốc và kiểm tra đường đúng nháp–xác nhận–giao.

[Mã Java](vi-du-java/Lesson089.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/02-quy-tac-nghiep-vu/vi-du-java/Lesson089.java` từ thư mục gốc.

## Lỗi thường gặp

Cài mặc định bỏ qua lệnh sai khiến caller tưởng giao hàng thành công. Cho trạng thái mặc định từ chối và viết test theo bảng chuyển.

---

[Bài trước · 88. Policy object](88-policy-object.md) · [Bài tiếp · 90. Money và currency](90-money-va-currency.md)
