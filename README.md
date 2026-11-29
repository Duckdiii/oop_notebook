# OOP Notebook

Lộ trình lập trình hướng đối tượng bằng tiếng Việt với 100 bài học, từ cách tạo một đối tượng đến thiết kế ứng dụng doanh nghiệp. Ví dụ chính dùng Java 17 trở lên. Các nguồn tham khảo có thêm C++, Python và .NET.

| Phần | Bài | Kết quả thực hành |
| --- | ---: | --- |
| [Nền tảng](docs/oop/01-nen-tang.md) | 01–25 | Viết lớp có constructor, bất biến, phương thức và tập hợp an toàn. |
| [Thiết kế đối tượng](docs/oop/02-thiet-ke-doi-tuong.md) | 26–55 | Chọn composition, kế thừa, interface và đa hình theo hợp đồng. |
| [Refactoring và mẫu thiết kế](docs/oop/03-refactoring-va-patterns.md) | 56–80 | Giữ hành vi khi áp dụng SOLID và tách phụ thuộc để kiểm thử. |
| [OOP trong doanh nghiệp](docs/oop/04-oop-doanh-nghiep.md) | 81–100 | Mô hình hóa miền, nhận biết ranh giới nhất quán và xử lý yêu cầu lặp. |
| [Dự án đặt hàng](docs/oop/05-du-an-dat-hang.md) | Tổng hợp | Chạy ví dụ Java và mở rộng từ kho bộ nhớ sang adapter có lưu trữ. |

Mỗi bài giải thích một khái niệm, đưa ra bài thực hành với kết quả cần kiểm tra và dẫn tới ví dụ tại nguồn. Xem [thư mục tài liệu và giấy phép](docs/materials/README.md) để đọc giáo trình, bài báo và mã nguồn tham khảo.

## Chạy ví dụ tổng hợp

Từ thư mục gốc, chạy với JDK 17 trở lên.

```sh
java --source 17 docs/oop/examples/OrderWorkshop.java
```

Kết quả mong đợi là `OrderWorkshop: 16 checks passed`.
