# 87. Specification

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Nhân viên hỏi vì sao một đơn không được ưu đãi: thiếu tiền, sai vùng hay cả hai?

## Ví dụ từng bước

1. **Bắt đầu.** Đưa hồ sơ chưa đủ mức tiền và sai vùng vào Eligibility.
2. **Xử lý.** Chạy hai điều kiện có tên. Mỗi điều kiện không đạt góp một mã vào danh sách.
3. **Kết quả.** Nhận MINIMUM và REGION. Lối lọc đủ điều kiện dùng chung các quy tắc đó.

**Hiểu theo cách này.** Specification gom điều kiện nghiệp vụ thành phép kiểm có thể đặt tên, kết hợp và giải thích.

## Sơ đồ minh họa

Cả phép kiểm đạt và danh sách lý do đều dùng chung tập `Rule`. Với ví dụ kết hợp AND, chỉ cần có một quy tắc sai là ứng viên không đủ điều kiện.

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
    A["Applicant"] --> E["Eligibility"]
    R["Danh sách Rule có mã"] --> E
    E -->|isSatisfiedBy| B["Mọi rule đều đạt?"]
    E -->|violations| V["Lấy mã của các rule không đạt"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    B ~~~ MobileSpace
    V ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Đặt tên từng điều kiện đủ ưu đãi, trả được lý do trượt và kiểm hai cách lọc cho cùng nhóm khách hợp lệ.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Specification là một điều kiện nghiệp vụ có tên và có thể tái sử dụng. Quy tắc `MINIMUM` kiểm tra ngưỡng tối thiểu. `REGION` kiểm tra khu vực. Chúng trả lời một ứng viên có thỏa từng tiêu chí hay không.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, cùng điều kiện đi vào luồng lọc và đường giải thích lý do. Với hai quy tắc ghép bằng AND, ứng viên thiếu điều kiện khu vực bị loại và nhận lý do `REGION`. Tên lý do chỉ tới đúng phép kiểm tra đã thất bại.

### Khi áp dụng

AND yêu cầu mọi điều kiện đúng. OR yêu cầu ít nhất một điều kiện đúng. Khi giải thích kết quả của OR, chỉ báo lý do từ chối khi cả nhóm thất bại, dù một nhánh đơn lẻ có thể sai trong lần đạt.

Nếu chuyển điều kiện từ Java sang SQL, đối chiếu các trường hợp rỗng, biên và quy tắc so chữ. SQL có trạng thái chưa biết khi so với `NULL`, nên hai bộ lọc cần được thử cùng dữ liệu.

### Tự kiểm lý thuyết

**Câu hỏi.** Lọc và giải thích lý do dùng cùng specification có ích gì?

**Đáp án.** Cả hai đánh giá cùng quy tắc. Khi đổi ngưỡng hay vùng, kết quả và lý do được cập nhật cùng nhau.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Nhóm bán hàng lọc đơn đủ ưu đãi theo mức tiền và vùng giao. Tổng đài cũng cần biết điều kiện nào khiến một đơn bị loại.

## Thực hành

Xây điều kiện đủ mức và đúng vùng. Trả danh sách điều kiện trượt rồi so với bộ lọc dữ liệu. [Bài tham khảo 87](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/87-specification)

## Lời giải Java từng bước

1. Biểu diễn mỗi điều kiện bằng predicate có mã.
2. Dùng `violations()` để giải thích và dựng predicate tổng hợp cho bộ lọc.
3. So kết quả lọc với kết quả kiểm từng đối tượng.

[Mã Java](vi-du-java/Lesson087.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/02-quy-tac-nghiep-vu/vi-du-java/Lesson087.java` từ thư mục gốc.

## Lỗi thường gặp

Viết riêng predicate, danh sách lý do và điều kiện truy vấn dễ làm chúng lệch nhau. Dùng chung quy tắc trong Java và thêm test đối chiếu nếu chuyển một phần sang SQL.

---

[Bài trước · 86. Domain service](86-domain-service.md) · [Bài tiếp · 88. Policy object](88-policy-object.md)
