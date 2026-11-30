# 58. Cohesion

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một lớp vừa tính tiền vừa gửi thông báo. Nhìn trường mà mỗi phương thức dùng có thể thấy hai nhóm việc.

## Ví dụ từng bước

1. **Bắt đầu.** Một nhóm phương thức dùng giá và thuế. Nhóm khác dùng người nhận và kênh gửi.
2. **Xử lý.** Nối các phương thức có dữ liệu dùng chung. Phương thức dùng hai trường có thể nối tiếp các phương thức khác.
3. **Kết quả.** Ví dụ thu được hai nhóm. Ta có thể đọc từng nhóm để xem nên tách trách nhiệm thế nào.

**Hiểu theo cách này.** Gắn kết mô tả mức các phần trong một lớp phục vụ cùng mục đích. Số nhóm là dấu hiệu để xem xét.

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
    subgraph P["Nhóm tính tiền"]
        A["subtotal, tax"] ---|chung tax| B["tax, region"]
        B ---|chung region| C["region"]
    end
    subgraph N["Nhóm thông báo"]
        D["recipient"] ---|chung recipient| E["recipient, channel"]
    end
    C ~~~ D

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    E ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Lập bảng phương thức–trường và dùng kết nối bắc cầu để nhận ra các cụm trách nhiệm.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Cohesion là mức độ các phần bên trong một lớp cùng phục vụ một nhiệm vụ. Hình dung lớp vừa tính tiền từ tổng phụ, thuế và vùng, vừa gửi thông báo qua người nhận và kênh. Hai nhóm dữ liệu này cho thấy hai lý do thay đổi khác nhau.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Đọc sơ đồ như một bản đồ kết nối các phương thức qua dữ liệu chúng dùng. Hai phương thức dùng chung một trường có liên hệ. Nếu A nối B và B nối C thì ba phương thức thuộc cùng một cụm dù A và C chưa dùng chung trường trực tiếp.

### Khi áp dụng

Cụm tính tiền có thể giữ tổng phụ, thuế và vùng. Cụm gửi thông báo có thể giữ người nhận và kênh. Sau khi tách, nhìn tên lớp và các trường là có thể đoán nơi cần sửa khi đổi quy tắc thuế.

Bộ ghi log dùng chung có thể nối hai nhóm trên giấy dù nhiệm vụ của chúng khác nhau. Dùng kết nối giữa các trường làm gợi ý rồi đối chiếu với những thay đổi thường xảy ra trong nghiệp vụ.

### Tự kiểm lý thuyết

**Câu hỏi.** A dùng cùng trường với B, B dùng cùng trường với C. Có mấy cụm?

**Đáp án.** Có một cụm vì có đường đi từ A tới C qua B.

## Tình huống thực tế

Một lớp quản lý đơn chứa cả phí và thông tin gửi thông báo. Nhóm phát triển muốn biết phần nào có thể tách trước khi đổi chức năng.

## Thực hành

Vẽ nhóm thao tác tính giá và gửi thông báo. Giải thích một trường dùng chung thật sự có lý do gì. [Bài tham khảo 58](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/58-cohesion)

## Lời giải Java từng bước

1. Lập bảng trường mà mỗi phương thức sử dụng.
2. Nối phương thức nếu chúng chia sẻ một trường, kể cả nối bắc cầu.
3. Kiểm tra tính giá và gửi thông báo tách thành hai cụm.

[Mã Java](vi-du-java/Lesson058.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson058.java` từ thư mục gốc.

## Lỗi thường gặp

Đếm mỗi cặp phương thức chia sẻ trường như một cụm riêng sẽ bỏ qua nối bắc cầu. Tìm thành phần liên thông rồi dùng ngữ nghĩa miền để quyết định.

---

[Bài trước · 57. Extract Collaborator](57-extract-collaborator.md) · [Bài tiếp · 59. Command–Query Separation](59-commandquery-separation.md)
