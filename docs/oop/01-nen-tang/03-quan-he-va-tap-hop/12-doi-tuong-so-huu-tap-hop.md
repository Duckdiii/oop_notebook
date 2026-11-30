# 12. Đối tượng sở hữu tập hợp

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Lớp có hai chỗ. Một học viên bấm đăng ký hai lần.

## Ví dụ từng bước

1. **Bắt đầu.** Cho A đăng ký, rồi gửi lại A.
2. **Xử lý.** Dùng tập hợp mã để biết A đã có chỗ. Lần gửi lại không tăng sĩ số.
3. **Kết quả.** B lấy chỗ thứ hai. C gửi sau thì lớp đã đầy.

**Hiểu theo cách này.** Set là tập hợp không giữ các phần tử trùng theo quy tắc so sánh của chúng.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Lớp hai chỗ, A gửi lặp"] --> B["Kiểm mã trùng và sĩ số"]
    B --> C["Chỉ A và B có chỗ"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Dùng Set để đảm bảo mỗi mã chỉ có một chỗ và kiểm tra đăng ký ở giới hạn sĩ số.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Lớp còn hai chỗ để đăng ký. Một người bấm hai lần vẫn chỉ chiếm một chỗ. **Set** là kiểu tập hợp dùng để giữ các phần tử duy nhất. Ở đây phần tử là mã học viên.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ yêu cầu kiểm hai việc trong ô giữa. Trước hết kiểm mã đã có chưa. Nếu chưa có, kiểm số chỗ. A gửi hai lần chỉ được thêm một lần, B lấy chỗ thứ hai và C bị từ chối.

### Khi áp dụng

Nếu cần giữ thêm tên hoặc điểm, có thể dùng map từ mã học viên tới hồ sơ. Khi tính điểm trung bình, chương trình cần duyệt các điểm và quyết định lớp rỗng nên trả gì. Số 0 có thể bị hiểu nhầm là có học viên nhưng điểm trung bình bằng 0.

Khi dùng HashSet, tra mã thường nhanh vì dùng mã băm. Các quy tắc kiểm trùng và giữ chỗ phải thuộc cùng lần cập nhật nếu có nhiều yêu cầu đồng thời. Hai yêu cầu cùng nhìn còn một chỗ có thể cùng thêm nếu kiểm và ghi rời nhau.

### Tự kiểm lý thuyết

**Câu hỏi.** Một lớp hai chỗ nhận A, A, B, C. Cuối cùng có những ai?

**Đáp án.** A và B. Gửi lại A không lấy thêm chỗ và C đến lúc lớp đã đầy.

## Tình huống thực tế

Hệ thống lớp học từ chối mã đã có và giữ chỗ cuối cho người đăng ký hợp lệ đầu tiên.

## Thực hành

Thêm cùng mã hai lần. Kiểm tra số thành viên và thử thêm khi đủ chỗ. [Bài tham khảo 12](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/12-classroom)

## Lời giải Java từng bước

1. Dùng `Set` để giữ mã học viên duy nhất.
2. Kiểm tra trùng mã trước khi kiểm tra chỗ trống.
3. Thử nhập trùng rồi thêm mã mới khi lớp đã đầy.

[Mã Java](vi-du-java/Lesson012.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson012.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng List rồi lấy size mà không kiểm mã trùng sẽ tính thừa một chỗ. Đặt cả tính duy nhất và kiểm giới hạn trong thao tác đăng ký.

---

[Bài trước · 11. Composition và ủy quyền](11-composition-va-uy-quyen.md) · [Bài tiếp · 13. Static factory có tên](13-static-factory-co-ten.md)
