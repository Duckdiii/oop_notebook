# 88. Policy object

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Cửa hàng mở thêm một khu vực và cần báo phí theo tỷ lệ đã thỏa thuận.

## Ví dụ từng bước

1. **Bắt đầu.** Vùng A có tỷ lệ 5%, vùng C được thêm với tỷ lệ 15%.
2. **Xử lý.** Tính trên 30 đồng rồi làm tròn nửa lên tới một đồng.
3. **Kết quả.** A vẫn có phí 2; vùng C được phí 5. Nếu bảng chưa có C, lệnh báo lỗi.

**Hiểu theo cách này.** Policy là phần giữ quyết định hay thay đổi. Ở đây bảng vùng, tỷ lệ và cách làm tròn tạo thành quy tắc báo phí.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Tổng 30, vùng A hoặc C"] --> B["Tra tỷ lệ rồi làm tròn"]
    B --> C["Phí 2 hoặc 5"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tính phí theo vùng từ cấu hình, khai báo đơn vị và làm tròn rõ, sau đó thêm vùng mới mà các kết quả cũ giữ nguyên.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Một policy là quy tắc có thể chọn theo tình huống. `RegionalFee` tra tỷ lệ của từng vùng từ bảng. Với giá trị 30, vùng A dùng 5%, còn C dùng 15%. Tách bảng tỷ lệ khỏi phép tính làm thay đổi cấu hình dễ nhìn thấy.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Đọc từ mã vùng đến bảng tỷ lệ rồi đi qua bước nhân và làm tròn. Ở A thu được 1,5 rồi làm tròn thành 2. Ở C thu được 4,5 rồi làm tròn thành 5. Mã vùng chưa biết đi vào đường từ chối.

### Khi áp dụng

`HALF_UP` chọn phía xa 0 khi giá trị ở đúng nửa bước làm tròn. Dùng `BigDecimal` và chỉ định số chữ số cùng cách làm tròn ở đúng điểm mà hợp đồng yêu cầu.

Làm tròn mỗi dòng rồi cộng có thể cho kết quả khác cộng rồi mới làm tròn. Việc chọn điểm làm tròn, cách xử lý vùng lạ và thời hạn hiệu lực tỷ lệ thuộc về nghiệp vụ.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu bảng thiếu vùng được gửi lên, có mặc định phí 0 không?

**Đáp án.** Bài từ chối mã chưa biết. Phí 0 chỉ có nghĩa khi bảng hoặc hợp đồng quy định rõ.

Đọc thêm. [Tài liệu BigDecimal của Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/math/BigDecimal.html)

## Tình huống thực tế

Cửa hàng mở thêm khu vực giao với phụ phí 15%. Hóa đơn và màn hình báo giá phải xử lý giống nhau khi kết quả ra tới nửa đồng.

## Thực hành

Tạo chính sách phí theo hai vùng. Thêm vùng mới qua cấu hình hoặc triển khai và giữ nguyên test cũ. [Bài tham khảo 88](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/88-policy-object)

## Lời giải Java từng bước

1. Bọc cấu hình phí theo vùng và chọn đơn vị VND trong kiểu kết quả.
2. Tính phí từ cấu hình và làm tròn nửa lên ở mức đồng.
3. Thêm vùng trong cấu hình mới và kiểm tra kết quả cũ vẫn giữ nguyên.

[Mã Java](vi-du-java/Lesson088.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/02-quy-tac-nghiep-vu/vi-du-java/Lesson088.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng double rồi ép sang long sẽ làm mất phần lẻ theo quy tắc ngầm. Dùng BigDecimal với RoundingMode công bố và thử mốc nửa đơn vị.

---

[Bài trước · 87. Specification](87-specification.md) · [Bài tiếp · 89. State Pattern](89-state-pattern.md)
