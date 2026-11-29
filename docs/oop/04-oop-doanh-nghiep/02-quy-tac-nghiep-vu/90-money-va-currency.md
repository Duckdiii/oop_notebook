# 90. Money và currency

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Đơn vị tiền là một phần của giá trị. Dùng minor units hoặc BigDecimal với scale và rounding đã thống nhất.

## Mục tiêu học

Cộng Money cùng tiền tệ, từ chối đơn vị khác và kiểm cách làm tròn giảm giá tại ngưỡng nửa đơn vị nhỏ nhất.

## Lý thuyết

Money kết hợp số lượng và loại tiền. Một con số thường được lưu theo đơn vị nhỏ nhất, ví dụ cent của USD, hoặc dùng số thập phân với scale rõ ràng. Phép cộng cùng loại tiền giữ nguyên đơn vị và cần kiểm tràn.

Ví dụ `add` kiểm currency trước khi cộng. Tính 10% của 55 đơn vị nhỏ nhất cho 5,5 đơn vị, làm tròn `HALF_UP` thành 6. Nhờ công bố cách làm tròn, kết quả được tái tạo ở mọi tầng.

Quy đổi tiền tệ cần tỷ giá, mốc tỷ giá và quy tắc làm tròn riêng. Với thuế, giảm giá hoặc chia tiền theo nhiều dòng, quyết định làm tròn ở bước nào và cách phân bổ phần dư để tổng các dòng khớp tổng hóa đơn.

Đọc thêm. [Tài liệu BigDecimal của Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/math/BigDecimal.html)

## Tình huống thực tế

Cửa hàng nhận thanh toán quốc tế. Tổng VND và USD phải được báo riêng cho tới khi có phép quy đổi với tỷ giá rõ ràng.

## Thực hành

Kiểm tra cộng cùng đơn vị, từ chối cộng khác đơn vị và làm tròn nhất quán tại ngưỡng giảm giá. [Bài tham khảo 90](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/90-money-currency)

## Lời giải Java từng bước

1. Giữ số tiền nguyên theo đơn vị nhỏ nhất cùng mã tiền tệ.
2. Từ chối cộng khác đơn vị và dùng phép cộng kiểm tràn.
3. Làm tròn giảm giá khi đổi từ `BigDecimal` về đơn vị nhỏ nhất.

[Mã Java](vi-du-java/Lesson090.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/02-quy-tac-nghiep-vu/vi-du-java/Lesson090.java` từ thư mục gốc.

## Lỗi thường gặp

Xem cả hai số nguyên là cùng đơn vị sẽ cộng nhầm tiền. Giữ currency trong kiểu và làm tròn rõ tại bước chuyển về đơn vị nhỏ nhất.

---

[Bài trước · 89. State Pattern](89-state-pattern.md) · [Bài tiếp · 91. Idempotency](../03-nhat-quan-va-tich-hop/91-idempotency.md)
