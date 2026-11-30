# 77. Result và exception

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Màn hình bán vé cần phân biệt hết chỗ với mất kết nối kho.

## Ví dụ từng bước

1. **Bắt đầu.** Thử kho báo còn 1 chỗ, rồi kho báo 0 chỗ.
2. **Xử lý.** Hai con số đi qua cùng phép kiểm. Một lần kho ném lỗi được xử lý theo đường ngoại lệ.
3. **Kết quả.** 0 chỗ trả SOLD_OUT. Mất kết nối không biến thành thông báo hết vé.

**Hiểu theo cách này.** Result phù hợp với kết cục thường gặp. Exception báo hành vi không hoàn tất vì lỗi cần xử lý riêng.

## Sơ đồ minh họa

```mermaid
---
config:
  flowchart:
    nodeSpacing: 16
    rankSpacing: 32
    wrappingWidth: 90
    padding: 7
---
flowchart TD
    A["Kiểm chỗ qua kho"]
    A --> B["Còn 1 chỗ: ACCEPTED<br/>Còn 0 chỗ: SOLD_OUT"]
    A --> D["Kho ném lỗi: chưa biết số ghế"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    B ~~~ MobileSpace
    D ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Biểu diễn hết chỗ bằng giá trị kết quả và giữ lỗi hạ tầng tách biệt để caller có thể phục hồi đúng.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Result là giá trị mô tả kết quả nghiệp vụ mà người gọi có thể dự đoán. Kiểm tra vé khi còn 0 ghế trả kết quả hết chỗ. Kho dữ liệu không truy cập được là sự cố kỹ thuật và cần đường xử lý lỗi riêng.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ tách ba kết quả. Kho báo còn 1 chỗ thì nhận `ACCEPTED`. Kho báo 0 thì nhận `SOLD_OUT`. Nếu kho ném lỗi, chương trình chưa biết số ghế và đi theo đường lỗi kỹ thuật.

### Khi áp dụng

Dùng kết quả có tên rõ để phía hiển thị chọn đúng thông báo hoặc bước tiếp theo. Exception có thể mang nguyên nhân kỹ thuật để phía xử lý phục hồi, ghi nhận hoặc báo dịch vụ tạm thời lỗi.

Ranh giới phụ thuộc vào hợp đồng. Chọn cách biểu diễn sao cho phía gọi phân biệt được một từ chối có nghĩa nghiệp vụ với tình trạng chương trình chưa thể đưa ra quyết định.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao kho mất kết nối không nên trả hết chỗ?

**Đáp án.** Chương trình chưa xác định được số ghế. Trả hết chỗ sẽ đưa người dùng một kết luận sai về dữ liệu.

## Tình huống thực tế

Màn hình bán vé thông báo đã bán hết khi kho trả 0. Nếu kho mất kết nối, màn hình cần báo thử lại thay vì nói hết vé.

## Thực hành

Phân biệt hết chỗ với mất kết nối. Kiểm tra client thấy hai kết quả khác nhau. [Bài tham khảo 77](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/77-result-vs-exception)

## Lời giải Java từng bước

1. Diễn tả hết chỗ bằng kết quả nghiệp vụ mà người gọi có thể dự đoán.
2. Để lỗi đọc từ hạ tầng truyền tới tầng có thể khôi phục.
3. Chạy tình huống còn chỗ, hết chỗ và adapter bị lỗi.

[Mã Java](vi-du-java/Lesson077.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/vi-du-java/Lesson077.java` từ thư mục gốc.

## Lỗi thường gặp

Bắt ngoại lệ rồi trả SOLD_OUT che sự cố lưu trữ. Dùng kết quả cho trường hợp nghiệp vụ dự kiến, chuyển lỗi kỹ thuật đến tầng xử lý.

---

[Bài trước · 76. Fail fast và đầu vào tương thích](76-fail-fast-va-dau-vao-tuong-thich.md) · [Bài tiếp · 78. Ánh xạ DTO](78-anh-xa-dto.md)
