# 13. Static factory có tên

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một cảm biến báo 32 °F, cảm biến khác báo 0 °C. Hai số khác nhau nói về cùng nhiệt độ.

## Ví dụ từng bước

1. **Bắt đầu.** Gọi fromFahrenheit(32) với cảm biến thứ nhất và fromCelsius(0) với cảm biến thứ hai.
2. **Xử lý.** Hàm có chữ Fahrenheit đổi đơn vị sang Celsius. Hàm còn lại giữ số 0.
3. **Kết quả.** Cả hai giá trị bên trong đều là 0 °C.

**Hiểu theo cách này.** Static factory là một hàm tạo có tên. Tên hàm ở đây cho biết người gọi đang truyền đơn vị nào.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["32 °F và 0 °C"] --> B["Đổi về cùng đơn vị"]
    B --> C["Cùng 0 °C"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tạo hai factory có tên theo đơn vị và chứng minh 0 °C tương đương 32 °F.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Hai người đưa vào 32 và 0 nhưng một số là Fahrenheit, một số là Celsius. Cùng một kiểu `double` chưa nói được đơn vị. **Static factory** là hàm tạo có tên, như `fromFahrenheit` và `fromCelsius`, để người gọi chọn cách diễn giải rõ.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ cho hai đầu vào đi qua ô đổi về cùng đơn vị. Với 32 °F, phép tính `(32 - 32) * 5 / 9` ra 0 °C. Bản đi vào bằng Celsius đã là 0 nên có cùng dữ liệu lưu.

### Khi áp dụng

Hai constructor đều nhận một double không thể phân biệt chỉ vì tên tham số khác nhau. Hai tên factory giải quyết nhầm lẫn ở chỗ gọi. Nếu phải bắt buộc dùng factory, một lớp thường có thể đặt constructor riêng tư. Record ví dụ vẫn cho tạo thẳng theo thành phần đã khai báo.

Giá trị số thực có thể lệch rất nhỏ sau quy đổi. Các mốc 0/32 và −40 được dùng để thấy công thức. Nếu so nhiệt độ đo thật, chọn độ chính xác cần so thay vì mặc định kết quả bit nào cũng giống.

### Tự kiểm lý thuyết

**Câu hỏi.** Đổi tên tham số constructor từ `celsius` thành `fahrenheit` có tạo được nạp chồng không?

**Đáp án.** Không. Java nhìn kiểu tham số. Dùng tên factory khác nhau để diễn tả đơn vị nhận.

## Tình huống thực tế

Trạm thời tiết nhận dữ liệu Fahrenheit từ một cảm biến và Celsius từ cảm biến khác, rồi đưa vào cùng báo cáo.

## Thực hành

Kiểm tra 0 °C tương ứng 32 °F và −40 bằng nhau ở hai thang. [Bài tham khảo 13](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/13-temperature)

## Lời giải Java từng bước

1. Chọn Celsius làm biểu diễn nội bộ.
2. Tạo hai factory có tên nêu đơn vị đầu vào, với công thức `(F - 32) * 5 / 9`.
3. So hai cặp mốc 0/32 và −40/−40.

[Mã Java](vi-du-java/Lesson013.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson013.java` từ thư mục gốc.

## Lỗi thường gặp

Đưa hai con số qua cùng constructor không ghi đơn vị làm người gọi dễ gửi nhầm. Chuẩn hóa về Celsius tại factory và dùng phép tính số thực.

---

[Bài trước · 12. Đối tượng sở hữu tập hợp](12-doi-tuong-so-huu-tap-hop.md) · [Bài tiếp · 14. Tổng hợp đối tượng con](14-tong-hop-doi-tuong-con.md)
