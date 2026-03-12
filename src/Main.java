import java.util.*;
import java.util.stream.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Product> list = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n========= PRODUCT MANAGEMENT SYSTEM =========");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Cập nhật số lượng theo ID");
            System.out.println("4. Xóa sản phẩm đã hết hàng");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:
                        addProduct();
                        break;

                    case 2:
                        displayProducts();
                        break;

                    case 3:
                        updateQuantity();
                        break;

                    case 4:
                        deleteOutOfStock();
                        break;

                    case 5:
                        System.out.println("Thoát chương trình");
                        break;

                    default:
                        System.out.println("Lựa chọn không hợp lệ");

                }

            } catch (InvalidProductException e) {
                System.out.println("Lỗi: " + e.getMessage());
            }

        } while (choice != 5);

    }
    public static void addProduct() throws InvalidProductException {

        System.out.print("Nhập ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        boolean exists = list.stream().anyMatch(p -> p.getId() == id);

        if (exists) {
            throw new InvalidProductException("ID đã tồn tại!");
        }

        System.out.print("Tên sản phẩm: ");
        String name = sc.nextLine();

        System.out.print("Giá: ");
        double price = sc.nextDouble();

        System.out.print("Số lượng: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        System.out.print("Danh mục: ");
        String category = sc.nextLine();

        Product p = new Product(id, name, price, quantity, category);
        list.add(p);

        System.out.println("Thêm sản phẩm thành công!");
    }
    public static void displayProducts() {

        if (list.isEmpty()) {
            System.out.println("Danh sách trống");
            return;
        }

        System.out.printf("%-5s %-15s %-10s %-10s %-10s\n",
                "ID", "NAME", "PRICE", "QUANTITY", "CATEGORY");

        list.forEach(Product::displayList);
    }
    public static void updateQuantity() throws InvalidProductException {

        System.out.print("Nhập ID cần cập nhật: ");
        int id = sc.nextInt();

        Optional<Product> product = list.stream()
                .filter(p -> p.getId() == id)
                .findFirst();

        if (product.isEmpty()) {
            throw new InvalidProductException("Không tìm thấy sản phẩm!");
        }

        System.out.print("Nhập số lượng mới: ");
        int newQuantity = sc.nextInt();

        product.get().setQuantity(newQuantity);

        System.out.println("Cập nhật thành công!");
    }

    public static void deleteOutOfStock() {

        list.removeIf(p -> p.getQuantity() == 0);

        System.out.println("Đã xóa các sản phẩm hết hàng");
    }
}