## **Ex1**

1. Tên cửa hàng bị null
=> Trong Spring MVC, Data Binding hoạt động dựa vào thuộc tính name
của input HTML

**Nguyên Lý:**

Spring sẽ map:

```Text

    name="restaurantName" -> setRestaurantName(...)

```

Nếu HTML đang viết Sai Như
```HTML
    <input type="text" id="restaurantName">
```
- KHông có name -> Spring không đc bind được dữ liệu
- Kết quả: restaurantName = null

2.  Checkbox active bị sai logic

Vấn đề cốt lỗi của checkbox trong HTML

checkbox chỉ gửi đc dữ liệu khi
- Được tính vào -> gửi name = value
- Không tích -> không gửi gì cả

Các lỗi thưởng gặp

1. Không có value

```HTML

<input type="checkbox" name="active">

```

- Khí tích -> gửi "on"
- Spring không convert chuẩn -> lỗi logic

2. name không đúng với field

```HTML

<input type="checkbox" name="isActive">

```

trong JAVA
```java
    private boolean active;
```

=> Spring setIsActive() -> Không tồn tại


3. Không sử lý trường hợp unchecked

- Bỏ tích -> backend không nhận được gì
- Giá trị giữ nguyên hoặc sai



## Ex2

Code trên đang vi phạm Nguyên Tác DRY(don't Repeat YourSelf)

Vấn đề của code hiện tại

```java
@GetMapping("/add")
public String add(Model model){
    model.addAttribute("categories", categoryService.findAll());
    return "add";
}

@GetMapping("/edit")
public String edit(Model model){
    model.addAttribute("categories", categoryService.findAll());
    return "edit";
}

@GetMapping("/search")
public String search(Model model){
    model.addAttribute("categories", categoryService.findAll());
    return "search";
}
```

- Lặp lại 3 lần

- Rủi ro lơn
 nếu có nhiều trang cần Categories

* Hậu quả phải sửa nhiều chỗ khi logic thay đổi
* Dễ quên -> bug
* Code bẩn, khó maintain
* Leader Đăng Quốc toàn reject

```java
@Controller
public class DishController {

    // 🔥 CHỈ VIẾT 1 LẦN DUY NHẤT
    @ModelAttribute("categories")
    public List<String> getCategories() {
        return List.of(
                "Món chính",
                "Đồ uống",
                "Tráng miệng",
                "Topping"
        );
    }

    @GetMapping("/add")
    public String add() {
        return "add";
    }

    @GetMapping("/edit")
    public String edit() {
        return "edit";
    }

    @GetMapping("/search")
    public String search() {
        return "search";
    }
}
```

=> code cũ Lặp lại → vi phạm DRY → khó maintain
=> code mới @ModelAttribute → viết 1 lần → dùng mọi nơi



