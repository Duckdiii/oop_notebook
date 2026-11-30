# 87. Specification

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Dùng điều kiện có tên để kết hợp và giải thích kết quả. Nếu có phiên bản truy vấn, cần kiểm tra nhất quán với quy tắc miền.

## Mục tiêu học

Đặt tên từng điều kiện đủ ưu đãi, trả được lý do trượt và kiểm hai cách lọc cho cùng nhóm khách hợp lệ.

## Lý thuyết

Specification biểu diễn một tiêu chí có thể kiểm trên ứng viên, ví dụ mức tiền tối thiểu. Đặt tên hoặc mã cho điều kiện giúp tái sử dụng và giải thích kết quả. Có thể kết hợp các điều kiện bằng AND, OR hoặc NOT khi ngữ nghĩa rõ ràng.

Ví dụ `Eligibility` gom nhiều predicate. Một đường kiểm có đạt tất cả điều kiện không, đường kia trả mã của điều kiện không đạt. Hai câu hỏi dựa trên cùng bộ rule, giảm khả năng bộ lọc và lời giải thích nói khác nhau.

Nếu đẩy truy vấn xuống SQL, predicate Java thường cần một biểu diễn hoặc mapper khác. Dùng fixture với null, biên số tiền và tổ hợp điều kiện để kiểm hai triển khai cùng nghĩa. Đo hiệu năng trước khi lọc toàn bộ bản ghi ở bộ nhớ.

### Cơ chế và hợp đồng

Specification có thể biểu diễn quy tắc có tên, kết hợp bằng phép logic và giải thích vì sao ứng viên trượt. Kiểm `đủ mức AND đúng vùng` khác với `đủ mức OR đúng vùng`. Nếu trả lỗi đầy đủ, bản giải thích phải theo đúng cách kết hợp, nhất là nhánh OR chỉ cần một điều kiện đạt.

### Đối chiếu thiết kế

Khi dùng cùng luật ở màn hình, job và truy vấn, giữ một mô hình biểu diễn hoặc đối chiếu các bản cài đặt. SQL dùng logic ba giá trị với null, còn predicate Java thường chỉ trả boolean. Dùng fixture ở đúng mốc và với dữ liệu thiếu để xác nhận hai bên chọn cùng tập.

### Tự kiểm lý thuyết

**Câu hỏi.** Mức tối thiểu là 100 và rule dùng `>=`. Fixture nào phân biệt việc một nơi viết nhầm `>`?

**Đáp án.** Bản ghi đúng 100 và thỏa các điều kiện còn lại. Nó phải được chọn ở mọi lối lọc.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Nhóm bán hàng lọc đơn đủ ưu đãi theo mức tiền và vùng giao. Tổng đài cũng cần biết điều kiện nào khiến một đơn bị loại.

## Sơ đồ minh họa

Cả phép kiểm đạt và danh sách lý do đều dùng chung tập `Rule`. Với ví dụ kết hợp AND, chỉ cần có một quy tắc sai là ứng viên không đủ điều kiện.

```mermaid
flowchart TD
    A["Applicant"] --> E["Eligibility"]
    R["Danh sách Rule có mã"] --> E
    E -->|isSatisfiedBy| B["Mọi rule đều đạt?"]
    E -->|violations| V["Lấy mã của các rule không đạt"]
```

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
