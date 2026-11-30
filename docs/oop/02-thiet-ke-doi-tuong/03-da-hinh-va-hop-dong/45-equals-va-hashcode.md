# 45. equals và hashCode

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Kho đã lưu tồn theo SKU A. Một yêu cầu đến sau tạo một đối tượng khóa A mới.

## Ví dụ từng bước

1. **Bắt đầu.** Lưu một ProductKey có mã A và số lượng 3 trong map.
2. **Xử lý.** Tạo khóa A khác. equals nhận ra cùng mã, còn hashCode đưa phép tra tới đúng vùng tìm.
3. **Kết quả.** Map vẫn đọc được số lượng 3 dù hai khóa là hai đối tượng khác nhau.

**Hiểu theo cách này.** equals nói khi nào hai khóa bằng nhau. hashCode hỗ trợ tìm nhanh và phải nhất quán với equals.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Hai ProductKey cùng SKU A"] --> B["Tra bằng equals và hashCode"]
    B --> C["Tìm được tồn bằng 3"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Cài equals và hashCode từ cùng mã sản phẩm, rồi tra map bằng một instance tương đương.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Bạn lưu tồn bằng một ProductKey mã A. Sau đó một yêu cầu tạo khóa A khác để tra. **Equals** nói hai khóa có cùng ý nghĩa không. **Hash code** là con số giúp map khoanh vùng tìm trước khi so.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ cho hai khóa SKU A đi qua cả hai phép. `hashCode` giống nhau đưa phép tra về vùng tương ứng, `equals` xác nhận đúng mã. Kết quả tìm lại số lượng 3 dù khóa được dựng hai lần.

### Khi áp dụng

Quy tắc là object bằng nhau phải có hashCode giống nhau. Object không bằng vẫn có thể chung hash, và `equals` dùng để phân biệt. Kiểm phản xạ, đối xứng, bắc cầu và cách xử lý null khi viết phép so riêng.

Dùng cùng trường bất biến cho cả hai hàm. Nếu còn cho đổi SKU sau lúc chèn, map có thể không tra được. Kiểm bằng một instance mới cùng mã thay vì chỉ dùng lại đúng biến đã chèn.

### Tự kiểm lý thuyết

**Câu hỏi.** Override equals nhưng quên hashCode có thể khiến map không tìm thấy không?

**Đáp án.** Có. Phép tra có thể đến vùng khác trước khi gọi equals, dù hai khóa hợp lý ra phải bằng nhau.

Đọc thêm. [Hợp đồng Object trong Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Object.html)

## Tình huống thực tế

Dữ liệu tồn kho ghép SKU từ hai lô nhập riêng nhưng vẫn cần truy cập một bản ghi tồn kho duy nhất cho mỗi mã.

## Thực hành

Chèn một giá trị vào HashMap và lấy ra bằng một instance tương đương. [Bài tham khảo 45](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/45-equals-hashcode)

## Lời giải Java từng bước

1. Chọn mã làm khóa logic cho `ProductKey`.
2. Triển khai `hashCode()` từ cùng trường mà `equals()` so sánh.
3. Ghi vào map bằng một instance và đọc bằng instance khác cùng mã.

[Mã Java](vi-du-java/Lesson045.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson045.java` từ thư mục gốc.

## Lỗi thường gặp

Override equals và để hashCode mặc định có thể khiến lookup sai dù hai khóa bằng nhau. Dùng cùng trường bất biến cho cả hai phép.

---

[Bài trước · 44. Liskov Substitution](44-liskov-substitution.md) · [Bài tiếp · 46. Comparable và Comparator](46-comparable-va-comparator.md)
