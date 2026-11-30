# 25. Registry

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Dữ liệu nhập có cả vnd viết thường lẫn VND viết hoa, nhưng hai cách viết nói đến một loại tiền.

## Ví dụ từng bước

1. **Bắt đầu.** Gửi mã có khoảng trắng ở hai đầu và viết thường.
2. **Xử lý.** Bỏ khoảng trắng, chuyển sang chữ hoa theo quy tắc cố định, rồi tra mã trong danh sách được hỗ trợ.
3. **Kết quả.** Nhận cùng Currency.VND như khi nhập VND. Mã ZZZ bị từ chối.

**Hiểu theo cách này.** Registry là nơi tra cứu đối tượng hoặc giá trị theo mã. Trong bài, enum làm danh sách mã cố định.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Chuỗi vnd có dấu cách"] --> B["Chuẩn hóa rồi tra enum"]
    B --> C["Nhận VND, mã lạ bị chặn"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Chuẩn hóa chuỗi mã và tra từ tập tiền tệ cố định, rồi kiểm tra mã lạ bị từ chối.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Một tệp có cả “vnd” lẫn “VND”. **Registry** là bảng tra từ mã tới giá trị đã được hệ thống hỗ trợ. Enum của bài giữ tập mã đóng, nên mỗi tên như VND chỉ đến một hằng duy nhất.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, dữ liệu đi từ chuỗi có khoảng trắng, qua bước bỏ khoảng trắng và viết hoa, rồi tra enum. Hai cách nhập chọn cùng Currency.VND. Mã ZZZ không thuộc tập nên bị báo lỗi.

### Khi áp dụng

`Locale.ROOT` tránh việc chuyển chữ hoa theo ngôn ngữ mặc định của máy. Nếu danh sách mã có thể thay theo cấu hình đang chạy, map bất biến được nạp lại có thể phù hợp hơn enum. Khi dựng map, kiểm trùng và chốt cách xử lý mã lạ.

Hai lượt tra cùng enum có thể cho đúng một instance trong cùng lớp đã nạp. Với registry nạp lại từ cấu hình, mã có thể giữ nguyên nhưng object mới được tạo. Nếu nghiệp vụ chỉ hỏi cùng mã tiền, so giá trị ổn định hơn phụ thuộc vào `==`.

### Tự kiểm lý thuyết

**Câu hỏi.** Registry nhận “ usd ” thì vì sao không cần thêm một mã riêng có dấu cách?

**Đáp án.** Bước chuẩn hóa bỏ dấu cách và chuyển hoa trước khi tra, nên nó chọn USD đã có.

## Tình huống thực tế

Tệp nhập liệu có cả vnd và VND, nhưng hệ thống thanh toán chỉ nhận danh sách tiền tệ đã được hỗ trợ.

## Thực hành

Tra VND hai lần, thử mã lạ và kiểm tra quy tắc chuẩn hóa mã. [Bài tham khảo 25](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/25-currency-registry)

## Lời giải Java từng bước

1. Dùng enum để cố định tập giá trị tiền tệ dùng chung.
2. Chuẩn hóa mã với `Locale.ROOT` trước khi tra.
3. Kiểm tra cùng mã trả cùng instance và mã ngoài danh sách bị từ chối.

[Mã Java](vi-du-java/Lesson025.java) · Chạy `java --source 17 docs/oop/01-nen-tang/04-khoi-tao-doi-tuong/vi-du-java/Lesson025.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng toUpperCase theo locale mặc định có thể cho kết quả khác trên máy cài ngôn ngữ khác. Chọn Locale.ROOT, bỏ khoảng trắng và từ chối mã ngoài registry.

---

[Bài trước · 24. Builder](24-builder.md) · [Bài tiếp · 26. Hành động nghiệp vụ thay setter](../../02-thiet-ke-doi-tuong/01-dong-goi/26-hanh-dong-nghiep-vu-thay-setter.md)
