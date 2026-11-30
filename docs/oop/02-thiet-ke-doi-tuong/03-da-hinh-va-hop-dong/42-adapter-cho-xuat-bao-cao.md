# 42. Adapter cho xuất báo cáo

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bên gọi làm việc với một giao diện xuất. Mỗi định dạng tự chịu trách nhiệm về quy tắc escape.

## Mục tiêu học

Xuất một ô theo hai adapter và xác nhận quy tắc escape CSV cùng phép giải mã của định dạng thứ hai.

## Lý thuyết

Adapter chuyển một giao diện hoặc biểu diễn đã có sang hợp đồng caller cần. `Exporter` nhận một chuỗi, còn adapter CSV chịu trách nhiệm theo quy tắc của ô CSV và adapter thứ hai mã hóa byte theo định dạng riêng.

Bài CSV bọc cả ô trong ngoặc kép và nhân đôi mọi dấu ngoặc kép bên trong. Dấu phẩy và xuống dòng trong ô có thể được giữ khi đã quote đúng. Base64 đổi byte UTF-8 thành ký tự ASCII để có thể giải ngược.

Một bộ xuất bảng hoàn chỉnh còn phải thống nhất về nhiều ô, thứ tự cột và mã hóa tệp. So fixture chứa dấu phẩy, dấu ngoặc và xuống dòng giúp phân biệt lỗi escape với lỗi chuyển đổi byte.

### Cơ chế và hợp đồng

Thoát ký tự phụ thuộc đích. Ô CSV có thể bọc dấu ngoặc kép và nhân đôi dấu ngoặc kép bên trong. JSON có các quy tắc riêng cho dấu gạch chéo, ngoặc kép và ký tự điều khiển. Base64 là mã hóa byte thành văn bản, có thể giải ngược, và không thay việc serialize JSON.

### Đối chiếu thiết kế

Giữ hợp đồng `Exporter` cấp ứng dụng, còn từng adapter chọn bộ mã hóa phù hợp. Khi thêm định dạng thật, dùng parser hoặc serializer chuẩn cho bảng/nội dung đầy đủ thay vì nối chuỗi tùy ý. Test round-trip qua parser của định dạng, nhất là dữ liệu có dấu phẩy, dấu nháy và xuống dòng.

### Tự kiểm lý thuyết

**Câu hỏi.** Có thể dùng hàm escape CSV rồi nhúng chuỗi đó trực tiếp vào JSON không?

**Đáp án.** Không. Hai định dạng có ngữ pháp khác nhau. Áp dụng bộ mã hóa cho đúng ngữ cảnh đầu ra.

## Tình huống thực tế

Công cụ xuất danh mục cần xử lý mô tả chứa dấu phẩy, ngoặc kép và xuống dòng trước khi gửi cho hệ thống khác.

## Sơ đồ minh họa

Hai exporter cùng nhận một chuỗi. `CsvExporter` xử lý cách thoát ký tự cho một ô CSV. `Base64Exporter` chuyển chuỗi sang byte UTF-8 rồi mã hóa Base64, nên bên giải mã cần dùng lại UTF-8.

```mermaid
classDiagram
    class Exporter {
        <<interface>>
        +export(value) String
    }
    class CsvExporter {
        +export(value) String
    }
    class Base64Exporter {
        +export(value) String
    }
    Exporter <|.. CsvExporter
    Exporter <|.. Base64Exporter
```

## Thực hành

Dùng dữ liệu có dấu phẩy, ngoặc kép và xuống dòng. Round-trip ít nhất một định dạng. [Bài tham khảo 42](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/42-report-exporter)

## Lời giải Java từng bước

1. Dùng chung `Exporter` cho các adapter xuất một ô văn bản.
2. CSV bọc ô và nhân đôi dấu ngoặc kép; định dạng Base64 chuyển từng byte UTF-8 sang ASCII.
3. Dùng dữ liệu có dấu phẩy, ngoặc kép, xuống dòng và kiểm tra giải mã một định dạng.

[Mã Java](vi-du-java/Lesson042.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson042.java` từ thư mục gốc.

## Lỗi thường gặp

Ghép ô CSV bằng dấu phẩy mà bỏ escape sẽ tách sai cột. Để từng adapter chịu trách nhiệm định dạng và thêm fixture có cả ba ký tự đặc biệt.

---

[Bài trước · 41. Strategy cho vận chuyển](41-strategy-cho-van-chuyen.md) · [Bài tiếp · 43. Hợp đồng lỗi và dự phòng](43-hop-dong-loi-va-du-phong.md)
