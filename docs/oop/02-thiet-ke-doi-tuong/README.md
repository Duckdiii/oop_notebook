# Thiết kế đối tượng

Học cách bảo vệ bất biến, chọn composition hoặc kế thừa, dùng đa hình và đặt hợp đồng cho người gọi. Một lớp có lớp con vẫn cần xác định hành vi nào được cam kết. Đọc [Abstract Data Types của MIT](../../materials/02-mit-abstract-data-types.pdf) và [bài báo về behavioral subtyping](https://www.cs.cmu.edu/~svc/papers/view-publications-lw94.html).

Ví dụ, với `interface ShippingPolicy { long fee(long weightGrams); }`, caller chỉ cần biết đơn vị, giới hạn đầu vào và cách xử lý lỗi. Hai chính sách có thể tính bằng công thức khác nhau nhưng vẫn phải giữ những cam kết đó.

## Chủ đề

| Chủ đề | Bài |
| --- | ---: |
| [Đóng gói](01-dong-goi/README.md) | 26–32 |
| [Kế thừa và composition](02-ke-thua-va-composition/README.md) | 33–39 |
| [Đa hình và hợp đồng](03-da-hinh-va-hop-dong/README.md) | 40–47 |
| [Trừu tượng và lắp ghép](04-truu-tuong-va-lap-ghep/README.md) | 48–55 |

[Quay về lộ trình](../README.md)
