# 11. Composition và ủy quyền

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Người lái yêu cầu xe khởi động. Động cơ mới là bộ phận thực hiện thao tác đó.

## Ví dụ từng bước

1. **Bắt đầu.** Lắp một Engine đếm số lần khởi động vào Car.
2. **Xử lý.** Gọi start() trên Car. Car chuyển tiếp yêu cầu sang Engine đã được lắp.
3. **Kết quả.** Engine ghi nhận đúng một lần. Muốn thử loại động cơ khác thì thay Engine lúc tạo xe.

**Hiểu theo cách này.** Ủy quyền nghĩa là Car nhận yêu cầu rồi giao Engine thực hiện hành động khởi động.

## Sơ đồ minh họa

`Car` giữ một `Engine` đã được truyền vào và ủy quyền `start()`. Mũi tên nét đứt biểu diễn `CountingEngine` thực hiện interface. Ví dụ kiểm số lần ủy quyền và để ngỏ quyền sở hữu vòng đời động cơ.

```mermaid
classDiagram
    class Car {
        +start()
    }
    class Engine {
        <<interface>>
        +start()
    }
    class CountingEngine {
        -int starts
        +start()
    }
    Car --> "1" Engine : giữ tham chiếu
    Engine <|.. CountingEngine : triển khai
```

## Mục tiêu học

Lắp Engine vào Car và xác minh mỗi lệnh start được chuyển đúng một lần.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Khi người lái nói “khởi động xe”, chiếc xe nhận lệnh, còn động cơ làm việc khởi động. **Composition** là ghép các đối tượng để cùng làm việc. **Ủy quyền** là đưa một việc cụ thể cho đúng bộ phận làm.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ lớp có mũi tên từ Car đến Engine. Đọc là Car giữ một Engine để dùng. Mũi tên nét đứt chỉ CountingEngine thực hiện interface Engine. Nếu gọi Car.start(), xe gọi Engine.start(), và đối tượng đếm ghi một lượt.

### Khi áp dụng

Interface là danh sách thao tác mà Car có quyền dùng. Truyền Engine khi tạo Car giúp đổi động cơ mà không sửa cách xe chuyển tiếp lệnh. Trong test, dùng động cơ đếm để thấy xe gọi đúng một lần.

Tách việc ai tạo và ai sở hữu động cơ. Car nhận động cơ qua tham số chưa cho biết động cơ có thể chia sẻ hay ai chịu trách nhiệm đóng tài nguyên. Vì thế sơ đồ thể hiện quan hệ giữ tham chiếu thay vì khẳng định vòng đời luôn gắn chặt.

### Tự kiểm lý thuyết

**Câu hỏi.** Thay CountingEngine bằng một Engine khác có phải sửa Car.start() không?

**Đáp án.** Không nếu Engine mới vẫn thực hiện đúng hợp đồng start. Nơi lắp ghép chọn đối tượng thay thế.

## Tình huống thực tế

Nhà sản xuất dùng cùng quy trình khởi động xe cho động cơ điện và động cơ xăng, mỗi loại nhận lệnh theo cách riêng.

## Thực hành

Dùng động cơ giả đếm lời gọi. Khởi động xe một lần phải chuyển đúng một lời gọi. [Bài tham khảo 11](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/11-car-engine)

## Lời giải Java từng bước

1. Để `Car` giữ một tham chiếu `Engine`.
2. Chuyển tiếp thao tác `start()` sang động cơ đã nhận.
3. Lắp động cơ đếm lời gọi rồi xác nhận xe chuyển đúng một lần.

[Mã Java](vi-du-java/Lesson011.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson011.java` từ thư mục gốc.

## Lỗi thường gặp

Car tự tạo một động cơ cố định sẽ khó đổi cài đặt và khó quan sát lời gọi. Nhận Engine qua tham số rồi kiểm tra với bản đếm lời gọi.

---

[Bài trước · 10. Trạng thái và thời điểm](../02-bat-bien-va-gia-tri/10-trang-thai-va-thoi-diem.md) · [Bài tiếp · 12. Đối tượng sở hữu tập hợp](12-doi-tuong-so-huu-tap-hop.md)
