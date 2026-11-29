# Dự án thực hành đặt hàng

Một cửa hàng nhận danh sách sản phẩm, cố định giá tại lúc đặt, áp dụng giảm giá khi xác nhận và chỉ giao đơn đã xác nhận. Ví dụ dùng Java thuần để bạn kiểm thử quy tắc trước khi gắn HTTP hoặc cơ sở dữ liệu.

| Lệnh | Điều kiện | Kết quả |
| --- | --- | --- |
| Đặt | Có khóa yêu cầu và ít nhất một dòng hợp lệ | Tạo đơn nháp, phiên bản 0. Gửi lại cùng khóa và cùng danh sách trả snapshot ban đầu. |
| Xác nhận | Còn ở trạng thái nháp, phiên bản khớp và số giảm hợp lệ | Chốt tiền phải trả, tăng phiên bản và lưu sự kiện xác nhận cùng đơn. |
| Giao | Đã xác nhận và phiên bản khớp | Chuyển sang đã giao và tăng phiên bản. |

Mỗi dòng gồm SKU, số lượng dương và giá đơn vị không âm tính bằng đồng Việt Nam. Hợp đồng giữ thứ tự dòng khi so sánh yêu cầu gửi lại. Giá sau giảm nằm trong khoảng từ 0 đến tổng ban đầu. Lệnh bị từ chối phải giữ nguyên đơn và danh sách sự kiện.

```mermaid
stateDiagram-v2
    [*] --> Draft: place
    Draft --> Confirmed: confirm
    Confirmed --> Shipped: ship
```

## Đọc và chạy mã

Mở [OrderWorkshop.java](OrderWorkshop.java). Đọc `Line` và `Order` để thấy giá trị bất biến và chuyển trạng thái. Đọc `DiscountPolicy` để xem cách đổi công thức. Sau cùng, lần theo `OrderService.confirm` qua `OrderStore` tới adapter bộ nhớ, nơi ghi snapshot và sự kiện trong cùng một vùng khóa.

```sh
java --source 17 docs/oop/05-du-an-dat-hang/OrderWorkshop.java
```

Ví dụ đặt hai bàn phím giá 150.000 đồng mỗi chiếc. Khi xác nhận, giảm 10% cho kết quả 270.000 đồng. `Clock.fixed` giữ thời điểm tất định. Các self-check thử dữ liệu không hợp lệ, tiền vượt kiểu số, gửi lại yêu cầu, bỏ qua bước xác nhận, giảm vượt tổng và ghi với phiên bản cũ. Chương trình in `OrderWorkshop: 16 checks passed` sau khi các kiểm tra chạy xong.

## Mở rộng theo từng mức

1. **Nền tảng.** Thêm hai dòng khác nhau và tính tổng tay trước khi chạy. Thử chỉnh danh sách đầu vào sau khi tạo đơn rồi kiểm tra snapshot.
2. **Thiết kế đối tượng.** Tạo chính sách giảm theo ngưỡng và tiêm vào service. Viết test cho tổng ngay dưới ngưỡng, đúng ngưỡng và cách làm tròn khi tổng lẻ.
3. **Refactoring.** Thêm contract test chạy được với mọi `OrderStore`. Bao phủ yêu cầu lặp, xung đột phiên bản và việc ghi đúng một sự kiện. Đọc một luồng controller–model–lưu trữ trong [Spring Petclinic](../../materials/03-spring-petclinic.zip) trước khi viết adapter HTTP.
4. **Doanh nghiệp.** Viết adapter SQL theo bảng dưới. Dùng lại contract test rồi kiểm tra với hai kết nối cạnh tranh và một transaction bị rollback.

| Phần adapter SQL | Hành vi cần chứng minh |
| --- | --- |
| Khóa idempotency theo người dùng và loại lệnh | Ràng buộc duy nhất theo phạm vi và khóa. Lưu dấu vết payload và snapshot trả về trong cùng transaction tạo đơn. Hai lần gửi trùng chỉ tạo một đơn. |
| Ghi theo phiên bản | Cập nhật với điều kiện mã đơn và phiên bản cũ. Không có dòng nào được cập nhật nghĩa là xung đột hoặc đơn đã biến mất. |
| Bảng outbox | Ghi cùng transaction với đơn. Ép lỗi khi ghi outbox và kiểm tra thay đổi đơn cũng rollback. Worker gửi sau commit cùng mã sự kiện ổn định để phía nhận xử lý lặp. |
| Màn hình danh sách | Dùng truy vấn đọc riêng theo mã, trạng thái, số tiền và thời điểm. Kiểm tra một trang không cần tải từng aggregate. |

Adapter mẫu sống trong một tiến trình và dùng khóa để minh họa tính nhất quán. Khởi động lại sẽ mất dữ liệu. Adapter SQL, worker gửi sự kiện và kiểm thử qua nhiều tiến trình là phần thực hành mở rộng.

[OOP-Student, bài tổng hợp](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/55-capstone-order-system) · [OOP-Junior, bài refactoring](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/80-capstone-refactor) · [OOP-Competitive, bài tổng hợp](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/100-capstone-order-system)

[Quay về lộ trình](../README.md)
