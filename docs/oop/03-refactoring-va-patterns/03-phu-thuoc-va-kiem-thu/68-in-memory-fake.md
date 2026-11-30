# 68. In-memory fake

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Test nghiệp vụ muốn lưu nhanh trong bộ nhớ, còn chương trình thử trên tệp vẫn cần cùng hành vi.

## Ví dụ từng bước

1. **Bắt đầu.** Chạy cùng kịch bản tạo A, tạo trùng A, rồi cập nhật A trên hai kho.
2. **Xử lý.** Kho bộ nhớ và kho tệp đều tuân quy tắc tạo khác với cập nhật.
3. **Kết quả.** Cả hai cho đọc lại giá trị second. Mở lại kho tệp vẫn đọc được second.

**Hiểu theo cách này.** Fake là bản thay thế nhỏ chạy được. Kiểm thử hợp đồng giúp phát hiện khi fake và bản lưu thật trả kết quả khác nhau.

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
    T["Cùng ca kiểm tra hợp đồng"]
    T --> M["Kho bộ nhớ"]
    T --> F["Kho tệp"]
    M --> R["Cả hai đọc lại được second"]
    F --> R
    F --> O["Mở lại kho tệp vẫn đọc được second"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    R ~~~ MobileSpace
    O ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Chạy cùng kịch bản tạo, đọc, cập nhật và chống ghi trùng trên fake bộ nhớ và adapter tệp.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Kiểm thử hợp đồng là chạy cùng một bộ quy tắc với các bản cài đặt của một giao diện. Ví dụ repository trong bộ nhớ và repository tệp cùng phải từ chối tạo trùng và từ chối sửa mã chưa tồn tại. Nhờ vậy mã gọi có thể trông đợi cùng hành vi.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, cùng nhóm kiểm tra đi vào hai repository. Nhánh tệp còn được mở lại để kiểm tra bản ghi thứ hai vẫn đọc được sau khi đóng. Nhánh bộ nhớ minh họa hành vi trong vòng đời đối tượng đang dùng.

### Khi áp dụng

Fake là bản cài đơn giản nhưng có trạng thái và hành vi, như bộ nhớ. Stub trả lời được định sẵn. Mock thường kiểm tra một tương tác đã xảy ra. Chọn bản thay thế theo điều cần quan sát.

Bộ nhớ cho phản hồi nhanh. Các đặc điểm của tệp như mở lại, lỗi quyền hoặc ghi đồng thời cần kiểm tra với bộ lưu trữ tương ứng.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao một fake chạy qua bộ hợp đồng vẫn cần bài kiểm tra mở lại tệp?

**Đáp án.** Giữ dữ liệu qua lần mở lại là đặc điểm của adapter tệp. Fake bộ nhớ chỉ kiểm chứng phần hành vi mà nó thực hiện.

## Tình huống thực tế

Đội dự án muốn test nghiệp vụ nhanh bằng bộ nhớ và có một phép thử hợp đồng chứng minh cách lưu thật xử lý cùng quy tắc tạo mới.

## Thực hành

Dùng cùng kịch bản tạo trùng, tìm thiếu và cập nhật cho fake và adapter có lưu trữ. [Bài tham khảo 68](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/68-in-memory-fake)

## Lời giải Java từng bước

1. Định nghĩa hành vi tạo, sửa và đọc chung cho repository.
2. Cài fake bằng map và một adapter file đơn giản cho cùng hợp đồng.
3. Chạy cùng một contract test trên cả hai và kiểm tra dữ liệu vẫn đọc được khi mở lại file.

[Mã Java](vi-du-java/Lesson068.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson068.java` từ thư mục gốc.

## Lỗi thường gặp

Fake chỉ dùng put cho mọi thao tác có thể che lỗi cập nhật bản ghi thiếu hoặc tạo trùng. Chạy chung contract test và kiểm khả năng mở lại adapter tệp.

---

[Bài trước · 67. Clock injection](67-clock-injection.md) · [Bài tiếp · 69. Temporal coupling](69-temporal-coupling.md)
