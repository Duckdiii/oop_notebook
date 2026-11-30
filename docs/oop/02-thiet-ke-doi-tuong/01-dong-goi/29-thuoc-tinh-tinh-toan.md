# 29. Thuộc tính tính toán

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bảng công có ca sáng 90 phút và ca chiều 60 phút. Ca sáng bị nhập nhầm.

## Ví dụ từng bước

1. **Bắt đầu.** Ban đầu tổng là 150 phút.
2. **Xử lý.** Sửa số phút của ca sáng từ 90 thành 30. Khi đọc tổng, chương trình cộng lại các ca đang có.
3. **Kết quả.** Tổng mới là 30 + 60 = 90 phút.

**Hiểu theo cách này.** Thuộc tính tính toán lấy kết quả từ dữ liệu gốc. Ở đây ta cập nhật ca làm, không cập nhật một ô tổng riêng.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Hai ca 90 và 60 phút"] --> B["Sửa ca sáng còn 30"]
    B --> C["Tổng đọc lại là 90"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tính tổng phút từ dữ liệu ca và kiểm tra tổng tự phản ánh việc sửa một ca.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Bảng công có hai ca 90 và 60 phút, nên tổng 150 là kết quả tính từ hai ca. **Thuộc tính tính toán** là giá trị được suy ra từ dữ liệu gốc. Ở đây ca làm là dữ liệu gốc.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ sửa ca 90 thành 30 rồi đọc tổng mới. `totalMinutes()` cộng lại 30 và 60, cho 90. Không có một trường tổng riêng cần nhớ sửa thủ công.

### Khi áp dụng

Nếu tính khi đọc, mỗi lần cần đi qua n ca. Nếu đọc rất thường xuyên và tính tốn chi phí, có thể lưu tổng cập nhật sẵn. Khi đó thêm, sửa và xóa ca đều phải cập nhật tổng theo cùng quy tắc.

Khi thay 90 bằng 30, tổng lưu sẵn phải lấy 150 − 90 + 30, không cộng thêm 30 như thêm ca mới. Nếu dùng database, lưu ca và tổng trong cùng giao dịch nếu cả hai phải cùng đúng ngay lập tức.

### Tự kiểm lý thuyết

**Câu hỏi.** Có nên lưu tổng sẵn chỉ vì phép cộng dùng vòng lặp không?

**Đáp án.** Chưa chắc. Cân nhắc tần suất đọc và chi phí thật, rồi tính cả công sức giữ tổng đồng bộ với dữ liệu gốc.

## Tình huống thực tế

Bảng công cho phép điều chỉnh ca sáng trước khi chốt tháng. Tổng thời gian cần tính lại từ các bản ghi ca hiện tại.

## Thực hành

Lưu số phút từng ca. Sửa một ca và kiểm tra tổng được tính lại đúng. [Bài tham khảo 29](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/29-computed-property)

## Lời giải Java từng bước

1. Lưu thời lượng mỗi ca theo mã ca.
2. Tính tổng từ các giá trị hiện có khi đọc.
3. Sửa một ca và kiểm tra tổng phản ánh thay đổi.

[Mã Java](vi-du-java/Lesson029.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson029.java` từ thư mục gốc.

## Lỗi thường gặp

Vừa lưu tổng vừa sửa bản ghi ca làm hai giá trị dễ lệch khi bỏ sót một đường cập nhật. Tính từ nguồn hoặc đồng bộ trong cùng thao tác nếu cần lưu tổng.

---

[Bài trước · 28. Defensive copy](28-defensive-copy.md) · [Bài tiếp · 30. Bảo vệ dữ liệu nhạy cảm](30-bao-ve-du-lieu-nhay-cam.md)
