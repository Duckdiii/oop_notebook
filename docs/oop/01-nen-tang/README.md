# Nền tảng OOP

Dùng Java 17 trở lên. Mỗi bài có một khái niệm, một bài thực hành và hành vi mong đợi. [Think Java](../../materials/01-think-java-2e.pdf) có các ví dụ nhỏ. [Javanotes](../../materials/01-javanotes-9-java-17.pdf) chương 5 giải thích đối tượng và lớp. Để đối chiếu với Python, đọc chương 15–18 của [Think Python](../../materials/01-think-python-2e.pdf).

Trong Java, gán `Counter b = a` cho hai biến cùng trỏ tới một đối tượng. Hai lần gọi `new Counter()` tạo hai đối tượng có trạng thái riêng.

```java
final class Counter {
    private int value;

    void increment() {
        value++;
    }

    int value() {
        return value;
    }
}
```

Tạo hai Counter, tăng một cái rồi đọc cả hai. Kết quả lần lượt là 1 và 0.

## Chủ đề

| Chủ đề | Bài |
| --- | ---: |
| [Lớp, đối tượng và phương thức](01-lop-va-doi-tuong/README.md) | 01–05 |
| [Bất biến và mô hình giá trị](02-bat-bien-va-gia-tri/README.md) | 06–10 |
| [Quan hệ và tập hợp](03-quan-he-va-tap-hop/README.md) | 11–20 |
| [Mô hình và cách khởi tạo](04-khoi-tao-doi-tuong/README.md) | 21–25 |

[Quay về lộ trình](../README.md)
