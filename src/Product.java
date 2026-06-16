public class Product {
    private int id;
    private String name;
    private double price;

    // Constructor đầy đủ tham số
    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Các phương thức Getter và Setter để cập nhật thông tin khi sửa
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Ghi đè toString để hiển thị theo định dạng: ID: 2, Name: Khoai tây chiên, Price: 20000.0
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Price: " + price;
    }
}