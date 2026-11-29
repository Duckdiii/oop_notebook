# Refactoring, SOLID và mẫu thiết kế

Giữ nguyên hành vi quan sát được bằng test mô tả hệ thống hiện tại. Chọn một lý do thay đổi cụ thể, như thêm kênh gửi, rồi đo số nơi phải sửa hoặc số lần test phải gọi I/O. [Danh mục của Fowler](https://refactoring.com/catalog/), [bài giảng MIT](../../materials/02-mit-design-patterns.pdf) và [mã nguồn các pattern Java](../../materials/03-java-design-patterns-examples.zip) có ví dụ đọc kèm.

SOLID gồm Single Responsibility (một nhóm lý do thay đổi), Open/Closed (mở rộng tại điểm biến thiên đã biết), Liskov Substitution (giữ hợp đồng của kiểu cha), Interface Segregation (giao diện sát nhu cầu caller) và Dependency Inversion (quy tắc cấp cao phụ thuộc hợp đồng do nó cần). Composition phù hợp khi các vai trò thay đổi độc lập. Những lựa chọn này nên được kiểm bằng thay đổi cụ thể.

## Chủ đề

| Chủ đề | Bài |
| --- | ---: |
| [Trách nhiệm, gắn kết và hành vi](01-trach-nhiem-va-gan-ket/README.md) | 56–60 |
| [Các điểm mở rộng có kiểm soát](02-mau-thiet-ke-mo-rong/README.md) | 61–65 |
| [Phụ thuộc và kiểm thử](03-phu-thuoc-va-kiem-thu/README.md) | 66–70 |
| [Vòng đời và ranh giới](04-vong-doi-va-ranh-gioi/README.md) | 71–75 |
| [Lỗi ở biên và refactor ứng dụng](05-xu-ly-loi-va-refactoring/README.md) | 76–80 |

[Quay về lộ trình](../README.md)
