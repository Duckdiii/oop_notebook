# 47. Đa hình trong kiểm tra dữ liệu

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một đơn vừa rỗng vừa có dữ liệu dòng hỏng. Nhân viên muốn thấy cả hai lỗi một lượt.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo dữ liệu OrderInput có danh sách dòng trống và có dòng hỏng.
2. **Xử lý.** Chạy từng Rule. Mỗi rule kiểm một điều rồi trả vi phạm nếu có.
3. **Kết quả.** Bộ kiểm gom các mã lỗi theo thứ tự. Đơn hợp lệ trả danh sách lỗi rỗng.

**Hiểu theo cách này.** Chia luật thành các đối tượng nhỏ giúp dùng lại cùng cách gọi, dù mỗi luật kiểm nội dung khác nhau.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Đơn rỗng và dòng hỏng"] --> B["Chạy từng rule"]
    B --> C["Gom đủ các mã lỗi"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Viết nhiều Rule độc lập và xác nhận kết quả lỗi giữ thứ tự đăng ký đã công bố.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Đơn vừa rỗng vừa có một dòng nhập hỏng. Ta muốn trả cả hai lý do. **Rule** là một phép kiểm riêng. **Bộ gom lỗi** gọi các rule, lấy mã vi phạm và quyết định trả hết hay dừng ở lỗi đầu.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ đưa OrderInput qua từng rule rồi gom mã. Rule thứ nhất thấy danh sách rỗng. Rule thứ hai thấy dòng hỏng. Với đầu vào tốt, cả hai không trả vi phạm và kết quả là danh sách rỗng.

### Khi áp dụng

Đa hình cho phép những rule khác nhau chạy qua cùng hàm. Giữ rule chỉ đọc dữ liệu và trả kết quả. Nếu rule tính tổng cần dữ liệu số đã đọc hợp lệ, tách kiểm cấu trúc để nó không chạy trên dữ liệu lỗi.

Một vài điều kiện ổn định có thể viết bằng if trực tiếp. Chia nhỏ thành các Rule có ích khi cần lắp theo use case, đổi từng quy tắc hoặc giải thích lỗi rõ. Giữ mã lỗi ổn định để giao diện ánh xạ thông báo.

### Tự kiểm lý thuyết

**Câu hỏi.** Gom hết lỗi có luôn tốt hơn dừng ở lỗi đầu không?

**Đáp án.** Không. Nếu bước sau cần dữ liệu đã qua bước trước, dừng hoặc chia giai đoạn để tránh lỗi dư và kết quả sai.

## Tình huống thực tế

Biểu mẫu nhập đơn có thể báo cùng lúc lỗi đơn trống và lỗi dòng dữ liệu để nhân viên sửa một lượt.

## Thực hành

Kiểm tra đơn trống và dòng hàng lỗi cùng lúc. Quy định rõ dừng ở lỗi đầu hay trả cả hai. [Bài tham khảo 47](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/47-polymorphic-validation)

## Lời giải Java từng bước

1. Dùng mỗi `Rule` để kiểm một điều kiện và trả mã lỗi có thể vắng mặt.
2. Kết hợp tất cả theo thứ tự đăng ký thay vì dừng ở lỗi đầu.
3. Kiểm tra một đơn trống đồng thời có dòng lỗi và một đơn hợp lệ.

[Mã Java](vi-du-java/Lesson047.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson047.java` từ thư mục gốc.

## Lỗi thường gặp

Đưa cả kiểm tra lẫn hiệu ứng phụ vào chuỗi luật làm thứ tự ảnh hưởng ngoài dự kiến. Giữ quy tắc chỉ trả mã lỗi và quyết định rõ gom hết hay dừng ở lỗi đầu.

---

[Bài trước · 46. Comparable và Comparator](46-comparable-va-comparator.md) · [Bài tiếp · 48. Lớp trừu tượng](../04-truu-tuong-va-lap-ghep/48-lop-truu-tuong.md)
