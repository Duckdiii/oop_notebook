# 63. Decorator

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Decorator chuyển tiếp hợp đồng rồi bổ sung hành vi. Thứ tự ghép có thể đổi kết quả vì hai lớp thực hiện việc khác nhau.

## Mục tiêu học

Lắp decorator đo lượt gọi và cache theo hai thứ tự, rồi giải thích vì sao số đo lần lượt là 2 và 1.

## Lý thuyết

Decorator thực hiện cùng hợp đồng với đối tượng được bọc. Nó chuyển tiếp thao tác và bổ sung hành vi trước, sau hoặc xung quanh lời gọi. Có thể bọc nhiều lớp mà caller vẫn dùng cùng kiểu `Lookup`.

`measured(cached(source))` đếm mọi lời gọi đi vào cache. `cached(measured(source))` chỉ đếm khi cache phải hỏi nguồn. Vì hai lớp can thiệp ở vị trí khác nhau, phép đổi thứ tự thay nghĩa của số đo.

Cache trong ví dụ dùng dữ liệu bộ nhớ của một lần chạy. Cache thật cần chọn vòng đời, hành vi khi nguồn trả lỗi hoặc dữ liệu thay đổi, và cách xử lý nhiều luồng. Định nghĩa đại lượng cần đo trước khi lắp thứ tự.

### Cơ chế và hợp đồng

Decorator bảo toàn hợp đồng bề mặt của component. Nó có thể thêm log, đo, retry hoặc cache trước/sau lời gọi. Thứ tự bọc ảnh hưởng đến hành vi có thể quan sát được. Test riêng cả cách bọc và logic của nguồn để biết lỗi ở đâu.

### Đối chiếu thiết kế

Cache ngoài bộ đo thành phần sẽ che các cache hit khỏi bộ đo đó. Bộ đo ngoài cache đo mọi lời gọi, kể cả hit. Nếu decorator giữ tác dụng phụ, xem thêm các đường lỗi. Ví dụ cache có nên giữ lỗi từ nguồn hay thử gọi lại ở request sau phải được công bố.

### Tự kiểm lý thuyết

**Câu hỏi.** Ba lần truy cập cùng khóa và cache giữ kết quả thành công lần đầu. Bộ đo nằm bên trong cache đếm bao nhiêu?

**Đáp án.** Một lần. Hai lần sau được phục vụ từ cache mà không gọi lớp bên trong.

## Tình huống thực tế

Nhóm vận hành muốn phân biệt số lượt truy cập tổng với số lượt thật sự xuống kho dữ liệu để xem cache giúp được bao nhiêu.

## Sơ đồ minh họa

Đọc hai nhánh từ trên xuống. Với hai lượt tra cùng khóa, đo ở ngoài cache đếm cả hai lượt. Đo ở trong cache chỉ đếm lượt mà cache phải gọi nguồn.

```mermaid
flowchart TD
    A["Bên gọi tra cùng khóa hai lần"]
    A -->|Đo ở ngoài cache| B["measured đếm 2"]
    B --> C["cached"]
    C -->|Chỉ khi cache miss| D["source"]
    A -->|Đo ở trong cache| E["cached"]
    E -->|Chỉ khi cache miss| F["measured đếm 1"]
    F --> G["source"]
```

## Thực hành

Bọc lưu đệm và đo thời gian theo hai thứ tự. Kiểm tra lượt nào (cache hit hay cả cache miss) được đo trong mỗi cấu hình. [Bài tham khảo 63](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/63-decorator)

## Lời giải Java từng bước

1. Cài hai decorator tuân cùng hợp đồng: cache và đo số lượt gọi.
2. Lắp bộ đo ngoài cache rồi đảo thứ tự lắp.
3. Gọi cùng khóa hai lần và kiểm tra bộ đo lần lượt thấy hai lượt và một lượt.

[Mã Java](vi-du-java/Lesson063.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/02-mau-thiet-ke-mo-rong/vi-du-java/Lesson063.java` từ thư mục gốc.

## Lỗi thường gặp

Chọn thứ tự bọc theo thói quen có thể đếm sai đại lượng cần đo. Gọi lặp cùng khóa để xác định bộ đo đang ở trước hay sau cache.

---

[Bài trước · 62. Handler registry](62-handler-registry.md) · [Bài tiếp · 64. Null Object](64-null-object.md)
