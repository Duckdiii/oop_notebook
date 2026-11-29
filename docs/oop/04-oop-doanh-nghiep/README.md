# OOP trong ứng dụng doanh nghiệp

Bắt đầu từ ngôn ngữ nghiệp vụ và các bất biến cần giữ khi nhiều người cùng thao tác. Sau đó chọn cách lưu, cách đọc và cách trao đổi giữa ranh giới. Đọc [DDD Reference của Eric Evans](../../materials/04-eric-evans-ddd-reference.pdf), [danh mục mẫu doanh nghiệp của Fowler](https://martinfowler.com/eaaCatalog/index.html) và [ví dụ Java của jMolecules](../../materials/04-jmolecules-examples.zip).

Một hệ đặt hàng có thể bắt đầu bằng ứng dụng đơn khối theo module. Cùng một transaction có thể giữ thay đổi của một aggregate và bản ghi outbox. Khi đi qua ranh giới hệ thống, phải định nghĩa dữ liệu nào có thể đến trễ, đến lại hoặc xuất hiện sai thứ tự.

## Chủ đề

| Chủ đề | Bài |
| --- | ---: |
| [Mô hình miền và lưu thay đổi](01-mo-hinh-mien-va-luu-tru/README.md) | 81–85 |
| [Mô hình hóa quy tắc](02-quy-tac-nghiep-vu/README.md) | 86–90 |
| [Nhất quán và tích hợp](03-nhat-quan-va-tich-hop/README.md) | 91–97 |
| [Kiến trúc, kiểm thử và bài tổng hợp](04-kien-truc-va-kiem-thu/README.md) | 98–100 |

[Quay về lộ trình](../README.md)
