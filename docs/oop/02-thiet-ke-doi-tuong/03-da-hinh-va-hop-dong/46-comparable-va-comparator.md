# 46. Comparable và Comparator

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Danh sách nhân sự muốn xếp theo mã, bảng điểm lại muốn xếp theo điểm.

## Ví dụ từng bước

1. **Bắt đầu.** Dùng cùng danh sách entry cho hai màn hình.
2. **Xử lý.** Sắp xếp mặc định dùng Comparable. Bảng điểm truyền Comparator ưu tiên điểm.
3. **Kết quả.** Cùng dữ liệu có hai thứ tự hợp lệ, vì hai màn hình trả lời hai câu hỏi khác nhau.

**Hiểu theo cách này.** Comparable ghi thứ tự tự nhiên của kiểu. Comparator là quy tắc sắp xếp được chọn ở chỗ sử dụng.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Cùng một danh sách"] --> B["Chọn thứ tự mặc định hoặc theo điểm"]
    B --> C["Hai thứ tự khác nhau"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Phân biệt sắp xếp mặc định với sắp xếp theo điểm và kiểm hai đầu mút của kiểu int.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Danh bạ muốn xếp theo mã. Bảng điểm muốn xếp theo điểm. **Comparable** đặt thứ tự mặc định vào kiểu dữ liệu. **Comparator** cho nơi sử dụng đưa ra một thứ tự phục vụ câu hỏi riêng.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Hình cho cùng danh sách đi qua hai quy tắc. Thứ tự tự nhiên theo mã, rồi điểm nếu cần. Màn hình bảng điểm ưu tiên điểm, rồi dùng mã để xử lý hòa. Vì thế hai đầu ra có thể khác nhau mà cả hai vẫn đúng.

### Khi áp dụng

Một hàm so trả âm, 0 hoặc dương để nêu thứ tự. Dùng `Integer.compare` hoặc `comparingInt` thay cho lấy a − b, vì hiệu hai đầu mút int có thể tràn.

Với TreeSet, phép so bằng 0 có thể làm hai phần tử được coi là trùng về thứ tự. Nếu cần giữ cả hai học viên cùng điểm, thêm tiêu chí phụ thích hợp. Ghi rõ nếu thứ tự tự nhiên không nhất quán với equals.

### Tự kiểm lý thuyết

**Câu hỏi.** Comparator chỉ so điểm được dùng trong TreeSet. Hai người cùng điểm luôn được giữ cả hai không?

**Đáp án.** Không. Bộ so xem hai phần tử tương đương. Cần tiêu chí phụ nếu không muốn gộp chúng.

## Tình huống thực tế

Danh bạ hiển thị mặc định theo mã, còn bảng điểm sắp theo kết quả rồi theo mã khi hòa.

## Thực hành

Dùng Integer.compare hoặc comparingInt. Kiểm tra hai đầu mút kiểu int và trường hợp hòa. [Bài tham khảo 46](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/46-comparable-sorting)

## Lời giải Java từng bước

1. Định nghĩa thứ tự mặc định theo mã bằng `Comparable`, dùng điểm để phân biệt hai giá trị cùng mã.
2. Tạo comparator riêng khi cần thứ tự theo điểm.
3. Dùng hai đầu mút kiểu int để xác nhận phép so sánh không dựa vào phép trừ.

[Mã Java](vi-du-java/Lesson046.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson046.java` từ thư mục gốc.

## Lỗi thường gặp

Trả a − b từ comparator có thể tràn số. Dùng Integer.compare hoặc comparingInt và chọn tiêu chí phụ rõ ràng.

---

[Bài trước · 45. equals và hashCode](45-equals-va-hashcode.md) · [Bài tiếp · 47. Đa hình trong kiểm tra dữ liệu](47-da-hinh-trong-kiem-tra-du-lieu.md)
