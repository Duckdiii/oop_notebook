# 28. Defensive copy

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Giám thị đã nhận danh sách có An, nhưng điều phối viên đổi danh sách nguồn thành Binh.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo Roster từ danh sách có An.
2. **Xử lý.** Roster dùng List.copyOf để giữ bản chụp cấu trúc. Member ở bài cũng là giá trị bất biến.
3. **Kết quả.** Sửa danh sách nguồn vẫn không đổi roster. Thử xóa trực tiếp qua danh sách trả về cũng bị chặn.

**Hiểu theo cách này.** Defensive copy là sao tại ranh giới để người khác không sửa dữ liệu nội bộ qua tham chiếu cũ.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Danh sách nguồn có An"] --> B["Tạo roster rồi đổi nguồn"]
    B --> C["Roster vẫn có An"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Sao chép danh sách khi tạo roster và kiểm tra việc thay phần tử trong dữ liệu nguồn không làm đổi roster.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Bạn đưa danh sách chứa An cho giám thị, rồi sửa file nguồn thành Binh. **Defensive copy** là sao dữ liệu tại ranh giới để việc sửa bản nguồn không tự động sửa dữ liệu đã giao cho bên khác.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ đi từ danh sách An qua lúc tạo Roster, rồi cho thấy roster vẫn có An sau khi nguồn đổi. `List.copyOf` chụp cấu trúc danh sách và chặn caller sửa qua bản trả về.

### Khi áp dụng

Một trường `private final List` vẫn có thể giữ danh sách mutable. `final` chặn gán sang danh sách khác nhưng không chặn xóa phần tử. Cần nghĩ cả phía dữ liệu đi vào và phía kết quả đi ra.

Sao danh sách vẫn giữ cùng tham chiếu tới từng Member. Trong bài, Member chứa String và không sửa được nên phù hợp. Nếu Member có tên sửa được, phải sao riêng giá trị cần chụp hoặc dùng snapshot không thay đổi.

### Tự kiểm lý thuyết

**Câu hỏi.** Có nên sao toàn bộ dữ liệu con trong mọi lần gọi không?

**Đáp án.** Chỉ sao đủ để giữ hợp đồng. Nếu dữ liệu con đã bất biến, chia sẻ nó không làm bản chụp bị đổi.

Đọc thêm. [Tài liệu List.copyOf của Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/List.html#copyOf%28java.util.Collection%29)

## Tình huống thực tế

Hệ thống thi gửi danh sách thí sinh cho giám thị trước giờ thi trong khi nhóm điều phối vẫn chỉnh danh sách nguồn.

## Thực hành

Đưa danh sách đầu vào vào roster, sửa danh sách gốc và đối chiếu snapshot trước đó. [Bài tham khảo 28](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/28-defensive-copy)

## Lời giải Java từng bước

1. Sao chép cấu trúc danh sách tại biên.
2. Dùng `Member` bất biến để snapshot không chia sẻ phần tử mutable.
3. Sửa thành viên trong danh sách nguồn và thử ghi vào bản đã sao.

[Mã Java](vi-du-java/Lesson028.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson028.java` từ thư mục gốc.

## Lỗi thường gặp

Bản sao danh sách vẫn chia sẻ các phần tử nếu chúng mutable. Chọn Member bất biến, hoặc sao chép trạng thái của các phần tử tại biên.

---

[Bài trước · 27. Value object và kiểm tra đầu vào](27-value-object-va-kiem-tra-dau-vao.md) · [Bài tiếp · 29. Thuộc tính tính toán](29-thuoc-tinh-tinh-toan.md)
