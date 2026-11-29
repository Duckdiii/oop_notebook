# OOP Notebook

Lộ trình lập trình hướng đối tượng bằng tiếng Việt với 100 bài học, từ cách tạo một đối tượng đến thiết kế ứng dụng doanh nghiệp. Ví dụ chính dùng Java 17 trở lên. Các nguồn tham khảo có thêm C++, Python và .NET. [Xem mục lục đầy đủ theo chủ đề](docs/oop/README.md).

| Phần | Bài | Kết quả thực hành |
| --- | ---: | --- |
| [Nền tảng](docs/oop/01-nen-tang/README.md) | 01–25 | Viết lớp có constructor, bất biến, phương thức và tập hợp an toàn. |
| [Thiết kế đối tượng](docs/oop/02-thiet-ke-doi-tuong/README.md) | 26–55 | Chọn composition, kế thừa, interface và đa hình theo hợp đồng. |
| [Refactoring và mẫu thiết kế](docs/oop/03-refactoring-va-patterns/README.md) | 56–80 | Giữ hành vi khi áp dụng SOLID và tách phụ thuộc để kiểm thử. |
| [OOP trong doanh nghiệp](docs/oop/04-oop-doanh-nghiep/README.md) | 81–100 | Mô hình hóa miền, nhận biết ranh giới nhất quán và xử lý yêu cầu lặp. |
| [Dự án đặt hàng](docs/oop/05-du-an-dat-hang/README.md) | Tổng hợp | Chạy ví dụ Java và mở rộng từ kho bộ nhớ sang adapter có lưu trữ. |

Mỗi bài có mục tiêu học, lý thuyết kèm đối chiếu thiết kế và câu hỏi tự kiểm, tình huống thực tế, lỗi thường gặp và bài thực hành có lời giải Java từng bước. Xem [thư mục tài liệu và giấy phép](docs/materials/README.md) để đọc thêm.

## Chạy ví dụ Java

Từ thư mục gốc, chạy từng bài bằng JDK 17 trở lên. Ví dụ bài 01 in `Lesson 001: OK` sau khi các kiểm tra chạy xong.

```sh
java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson001.java
```

Chạy cả 100 bài trong PowerShell.

```powershell
$sources = (Get-ChildItem docs/oop -Recurse -File -Filter '*.java').FullName
$output = Join-Path ([IO.Path]::GetTempPath()) ('oop-lessons-' + [guid]::NewGuid())
New-Item -ItemType Directory -Path $output | Out-Null
javac -encoding UTF-8 --release 17 -d $output $sources
if ($LASTEXITCODE -eq 0) { java -cp $output RunLessons }
```

Trên Bash hoặc Zsh, dùng lệnh sau.

```sh
output=$(mktemp -d)
find docs/oop -type f -name "*.java" > "$output/sources.txt"
javac -encoding UTF-8 --release 17 -d "$output" @"$output/sources.txt" &&
  java -cp "$output" RunLessons
```

Kết quả mong đợi là `100 Java lessons passed`. Các bài về doanh nghiệp dùng bộ nhớ hoặc adapter giả lập để kiểm tra quy tắc bằng Java thuần. Riêng bài 68 kiểm tra thêm một adapter tệp tạm.

## Chạy ví dụ tổng hợp

Từ thư mục gốc, chạy với JDK 17 trở lên.

```sh
java --source 17 docs/oop/05-du-an-dat-hang/OrderWorkshop.java
```

Kết quả mong đợi là `OrderWorkshop: 16 checks passed`.
