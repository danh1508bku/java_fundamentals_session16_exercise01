import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ProductManager {
    // Sử dụng HashMap với id làm khóa (Key) như yêu cầu đề bài
    private static Map<Integer, Product> productMap = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {


        while (true) {
            System.out.println("\n--- Product Management System ---");
            System.out.println("1. Add Product");
            System.out.println("2. Edit Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Display Products");
            System.out.println("5. Filter Products (Price > 100)");
            System.out.println("6. Total Value of Products");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    updateProduct();
                    break;
                case 3:
                    deleteProduct();
                    break;
                case 4:
                    showProducts();
                    break;
                case 5:
                    filterProducts();
                    break;
                case 6:
                    calculateTotalValue();
                    break;
                case 0:
                    System.out.println("Exiting program. Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // Chức năng 3: Thêm sản phẩm
    private static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (productMap.containsKey(id)) {
            System.out.println("Product ID already exists!");
            return;
        }

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Product Price: ");
        double price = Double.parseDouble(scanner.nextLine());

        Product product = new Product(id, name, price);
        productMap.put(id, product);
        System.out.println("Product added successfully.");
    }

    // Chức năng 4: Sửa sản phẩm
    private static void updateProduct() {
        System.out.print("Enter Product ID to edit: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (productMap.containsKey(id)) {
            System.out.print("Enter new Product Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter new Product Price: ");
            double price = Double.parseDouble(scanner.nextLine());

            // Cập nhật lại thông tin đối tượng hiện tại
            Product product = productMap.get(id);
            product.setName(name);
            product.setPrice(price);
            System.out.println("Product updated successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }

    // Chức năng 5: Xóa sản phẩm
    private static void deleteProduct() {
        System.out.print("Enter Product ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (productMap.containsKey(id)) {
            productMap.remove(id);
            System.out.println("Product deleted successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }

    // Chức năng 6: Hiển thị sản phẩm
    private static void showProducts() {
        if (productMap.isEmpty()) {
            System.out.println("The product list is empty.");
            return;
        }
        // In ra toàn bộ danh sách sản phẩm bằng cách duyệt qua collection của HashMap values
        productMap.values().forEach(System.out::println);
    }

    // Chức năng 7: Lọc sản phẩm có price > 100 sử dụng Streams API
    private static void filterProducts() {
        System.out.println("Products with price greater than 100:");
        productMap.values().stream()
                .filter(p -> p.getPrice() > 100)
                .forEach(System.out::println);
    }

    // Chức năng 8: Tính tổng giá trị tất cả sản phẩm sử dụng Streams API
    private static void calculateTotalValue() {
        double totalValue = productMap.values().stream()
                .mapToDouble(Product::getPrice)
                .sum();
        System.out.println("Total value of products: " + totalValue);
    }
}