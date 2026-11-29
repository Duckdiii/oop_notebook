# 15. Enum và chuyển trạng thái

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Enum giới hạn danh sách trạng thái. Hành động nghiệp vụ giới hạn đường chuyển giữa chúng.

## Mục tiêu học

Mô tả đường chuyển hợp lệ bằng enum và kiểm tra lệnh bị từ chối giữ trạng thái ban đầu.

## Lý thuyết

Enum xác định các giá trị trạng thái hữu hạn. Máy trạng thái bổ sung một luật khác là lệnh nào được phép đưa đối tượng từ trạng thái nguồn sang trạng thái đích. Một đích hợp lệ chưa đủ để chuyển từ mọi nguồn.

Bài khởi tạo đơn ở `DRAFT`. Các lệnh `confirm` và `cancel` yêu cầu bản nháp trước khi đổi thành `CONFIRMED` hay `CANCELLED`. Mỗi lệnh giữ nghĩa riêng và có chỗ để bổ sung kiểm tra nghiệp vụ.

Từ `CANCELLED`, lệnh xác nhận bị từ chối và giá trị vẫn là `CANCELLED`. Với mô hình nhiều trạng thái hơn, bảng trạng thái × lệnh giúp rà các đường bị bỏ sót, rồi dùng test để kiểm đường được phép và đường bị chặn.

### Cơ chế và hợp đồng

Có thể ghi bảng chuyển tối thiểu: nháp + xác nhận → đã xác nhận, nháp + hủy → đã hủy. Mọi kết hợp khác trong ví dụ bị chặn. Enum kiểm tập trạng thái, bảng chuyển kiểm tập đường hợp lệ nên hai lớp kiểm có mục đích riêng.

### Đối chiếu thiết kế

Một lệnh gọi lại sau khi mất phản hồi có thể được quy định là lỗi, hoặc trả kết quả cũ nếu yêu cầu idempotency. Không để quy tắc này phụ thuộc thứ tự enum. Nếu thêm hoàn tiền, cần nêu trạng thái nào được hoàn và các hiệu ứng nào được ghi cùng chuyển trạng thái.

| Trạng thái hiện tại | `confirm()` | `cancel()` |
| --- | --- | --- |
| `DRAFT` | Đổi sang `CONFIRMED` | Đổi sang `CANCELLED` |
| `CONFIRMED` | Từ chối | Từ chối |
| `CANCELLED` | Từ chối | Từ chối |

### Tự kiểm lý thuyết

**Câu hỏi.** Lưu chuỗi `CONFIRMED` hợp lệ có đủ chứng minh đường đi trước đó không?

**Đáp án.** Không. Hai mốc cuối giống nhau có thể đến từ đường hợp lệ hoặc ghi trực tiếp sai quy trình. Chuyển trạng thái phải đi qua hành động có kiểm tra.

## Tình huống thực tế

Nhân viên gọi xác nhận sau khi khách đã hủy đơn. Hệ thống phải giữ trạng thái hủy và dừng việc chuẩn bị hàng.

## Thực hành

Xác nhận đơn nháp thành công. Xác nhận đơn đã hủy bị từ chối và vẫn giữ trạng thái cũ. [Bài tham khảo 15](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/15-order-status)

## Lời giải Java từng bước

1. Khai báo enum chứa ba trạng thái của ví dụ.
2. Buộc xác nhận và hủy đi qua `requireDraft()` trước khi cập nhật.
3. Thử xác nhận đơn đã hủy và kiểm tra trạng thái vẫn là `CANCELLED`.

[Mã Java](vi-du-java/Lesson015.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson015.java` từ thư mục gốc.

## Lỗi thường gặp

Cung cấp setStatus cho mọi caller sẽ cho phép nhảy thẳng từ hủy sang xác nhận. Đặt điều kiện nguồn trong từng hành động nghiệp vụ.

---

[Bài trước · 14. Tổng hợp đối tượng con](14-tong-hop-doi-tuong-con.md) · [Bài tiếp · 16. Biểu diễn chuẩn](16-bieu-dien-chuan.md)
