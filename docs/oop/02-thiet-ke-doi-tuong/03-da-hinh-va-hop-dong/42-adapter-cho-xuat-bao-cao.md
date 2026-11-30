# 42. Adapter cho xuất báo cáo

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một mô tả có dấu phẩy, dấu nháy và xuống dòng. Nếu xuất sai, chương trình đọc CSV sẽ chia nhầm cột.

## Ví dụ từng bước

1. **Bắt đầu.** Đưa cùng chuỗi vào CsvExporter và Base64Exporter.
2. **Xử lý.** Bản CSV bọc cả ô và nhân đôi dấu nháy bên trong. Bản Base64 mã hóa các byte UTF-8 của chuỗi.
3. **Kết quả.** Bên đọc phải dùng đúng định dạng. Khi giải mã Base64 bằng UTF-8, ta thu được chuỗi gốc.

**Hiểu theo cách này.** Adapter chuyển đầu vào chung sang định dạng mà nơi nhận hiểu được.

## Sơ đồ minh họa

Hai exporter cùng nhận một chuỗi. `CsvExporter` xử lý cách thoát ký tự cho một ô CSV. `Base64Exporter` chuyển chuỗi sang byte UTF-8 rồi mã hóa Base64, nên bên giải mã cần dùng lại UTF-8.

```mermaid
flowchart TD
    A["Exporter: hợp đồng export(value)"]
    A -->|CsvExporter| C["Bọc ô CSV, nhân đôi dấu nháy"]
    A -->|Base64Exporter| B["Mã hóa byte UTF-8 thành Base64"]
    C ~~~ B

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    B ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Xuất một ô theo hai adapter và xác nhận quy tắc escape CSV cùng phép giải mã của định dạng thứ hai.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Một chuỗi có dấu phẩy, ngoặc kép và xuống dòng. Bên đọc CSV và bên nhận Base64 hiểu dữ liệu theo hai quy tắc khác. **Adapter** là phần chuyển từ cách gọi chung sang định dạng một bên hiểu được.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Hình có một interface Exporter và hai cài đặt. Gọi `export(value)` qua cùng kiểu. CsvExporter quote ô và nhân đôi ngoặc kép bên trong. Base64Exporter chuyển chuỗi sang byte UTF-8 rồi mã hóa các byte ấy.

### Khi áp dụng

CSV có quy tắc để dấu phẩy hay xuống dòng vẫn thuộc một ô đã quote. JSON có cách thoát ký tự khác. Base64 cho phép giải ngược byte về chuỗi, nhưng không biến chuỗi thành một cấu trúc JSON.

Với cả bảng báo cáo, còn cần xử lý cột, dòng, mã hóa tệp và môi trường đọc. Dùng bộ serialize/parser phù hợp và test round-trip, tức xuất rồi đọc ngược để xem có khôi phục dữ liệu ban đầu không.

### Tự kiểm lý thuyết

**Câu hỏi.** Có dùng cách thoát CSV lên một giá trị JSON được không?

**Đáp án.** Không. Mỗi định dạng có quy tắc riêng. Chọn đúng bộ mã hóa tại ranh giới xuất.

## Tình huống thực tế

Công cụ xuất danh mục cần xử lý mô tả chứa dấu phẩy, ngoặc kép và xuống dòng trước khi gửi cho hệ thống khác.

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
