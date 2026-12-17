import java.util.Scanner;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
class Product {
    int id;
    String name;
    double price;
    int stock;
    Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
    void display() {
        System.out.printf("%-10d %-15s Rs. %-10.2f %d%n",
                id, name, price, stock);
    }
}
abstract class Customer {
    int customerId;
    String name;
    Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }
    abstract double discountRate();
}
class RegularCustomer extends Customer {
    RegularCustomer(int customerId, String name) {
        super(customerId, name);
    }
    @Override
    double discountRate() {
        return 0.05;
    }
}
class PremiumCustomer extends Customer {
    PremiumCustomer(int customerId, String name) {
        super(customerId, name);
    }
    @Override
    double discountRate() {
        return 0.15;
    }
}
class Discount {
    double apply(double amount, double rate) {
        return amount * rate;
    }
    double apply(double amount, double rate, double couponRate) {
        double customerDiscount = apply(amount, rate);
        double remainingAmount = amount - customerDiscount;
        return apply(remainingAmount, couponRate);
    }
}
class Cart {
    Product[] products = new Product[3];
    int[] quantities = new int[3];
    int count = 0;
    void add(Product product, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        for (int i = 0; i < count; i++) {
            if (products[i].id == product.id) {
                if (quantities[i] + quantity > product.stock) {
                    throw new IllegalArgumentException(
                            "Total quantity exceeds available stock.");
                }
                quantities[i] += quantity;
                System.out.println("Product quantity updated.");
                return;
            }
        }
        if (quantity > product.stock) {
            throw new IllegalArgumentException(
                    "Requested quantity exceeds available stock.");
        }
        if (count >= 3) {
            throw new IllegalArgumentException(
                    "A bill can contain only three distinct products.");
        }
        products[count] = product;
        quantities[count] = quantity;
        count++;
        System.out.println("Product added successfully.");
    }
    void remove(int productId) {
        int index = -1;
        for (int i = 0; i < count; i++) {
            if (products[i].id == productId) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            throw new IllegalArgumentException(
                    "Product not found in cart.");
        }
        for (int i = index; i < count - 1; i++) {
            products[i] = products[i + 1];
            quantities[i] = quantities[i + 1];
        }
        products[count - 1] = null;
        quantities[count - 1] = 0;
        count--;
        System.out.println("Product removed successfully.");
    }
    double subtotal() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += products[i].price * quantities[i];
        }
        return total;
    }
    boolean isEmpty() {
        return count == 0;
    }
    void display() {
        if (isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }
        System.out.println("\n---------- CURRENT BILL ----------");
        System.out.printf("%-15s %-10s %-12s %-12s%n",
                "Product", "Quantity", "Unit Price", "Total");
        for (int i = 0; i < count; i++) {
            double total = products[i].price * quantities[i];
            System.out.printf("%-15s %-10d Rs. %-9.2f Rs. %.2f%n",
                    products[i].name,
                    quantities[i],
                    products[i].price,
                    total);
        }
        System.out.printf("Subtotal: Rs. %.2f%n", subtotal());
    }
    boolean validateStock() {
        for (int i = 0; i < count; i++) {
            if (quantities[i] <= 0 ||
                    quantities[i] > products[i].stock) {
                return false;
            }
        }
        return true;
    }
    void updateStock() {
        for (int i = 0; i < count; i++) {
            products[i].stock -= quantities[i];
        }
    }
}
interface Receipt {
    void generateReceipt();
}
abstract class Payment implements Receipt {
    double amount;
    String reference;
    Payment(double amount, String reference) {
        this.amount = amount;
        this.reference = reference;
    }
    abstract double calculateFee();
    abstract String paymentStatus();
    @Override
    public void generateReceipt() {
        System.out.println("Payment Reference: " + reference);
        System.out.println("Payment Status: " + paymentStatus());
    }
}
class UPIPayment extends Payment {
    UPIPayment(double amount, String reference) {
        super(amount, reference);
    }
    @Override
    double calculateFee() {
        return 0;
    }
    @Override
    String paymentStatus() {
        return "Simulated Successful";
    }
}
class CardPayment extends Payment {
    CardPayment(double amount, String reference) {
        super(amount, reference);
    }
    @Override
    double calculateFee() {
        return amount * 0.02;
    }
    @Override
    String paymentStatus() {
        return "Simulated Successful";
    }
}
class CashPayment extends Payment {
    CashPayment(double amount, String reference) {
        super(amount, reference);
    }
    @Override
    double calculateFee() {
        return 50;
    }
    @Override
    String paymentStatus() {
        return "Collection Pending";
    }
}
class Bill {
    int billId;
    Customer customer;
    Cart cart;
    boolean couponApplied = false;
    boolean closed = false;
    Discount discount = new Discount();
    Bill(int billId, Customer customer, Cart cart) {
        this.billId = billId;
        this.customer = customer;
        this.cart = cart;
    }
    void applyCoupon() {
        if (closed) {
            throw new IllegalArgumentException("Bill is already closed.");
        }
        if (couponApplied) {
            throw new IllegalArgumentException(
                    "Coupon has already been applied.");
        }
        if (cart.isEmpty()) {
            throw new IllegalArgumentException(
                    "Cannot apply coupon to an empty bill.");
        }
        couponApplied = true;
        System.out.println("Promotional coupon applied successfully.");
    }
    double getCustomerDiscount() {
        return discount.apply(cart.subtotal(), customer.discountRate());
    }
    double getCouponDiscount() {
        if (!couponApplied) {
            return 0;
        }
        return discount.apply(
                cart.subtotal(),
                customer.discountRate(),
                0.05);
    }
    double getDiscountedAmount() {
        return cart.subtotal()
                - getCustomerDiscount()
                - getCouponDiscount();
    }
    void displayBill() {
        cart.display();
        System.out.println("\n---------- BILL SUMMARY ----------");
        System.out.printf("Customer Discount (%.0f%%): Rs. %.2f%n",
                customer.discountRate() * 100,
                getCustomerDiscount());
        System.out.printf("Coupon Discount: Rs. %.2f%n",
                getCouponDiscount());
        System.out.printf("Discounted Amount: Rs. %.2f%n",
                getDiscountedAmount());
        System.out.println("----------------------------------");
    }
    void finalizeBill(Payment payment) {
        if (closed) {
            throw new IllegalArgumentException("Bill is already closed.");
        }
        if (cart.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty.");
        }
        if (!cart.validateStock()) {
            throw new IllegalArgumentException("Stock validation failed.");
        }
        double fee = payment.calculateFee();
        double finalAmount = getDiscountedAmount() + fee;
        cart.updateStock();
        closed = true;
        System.out.println("\n========== FINAL INVOICE ==========");
        System.out.println("Bill ID: " + billId);
        System.out.println("Customer: " + customer.name
                + " (" + customer.getClass().getSimpleName() + ")");
        for (int i = 0; i < cart.count; i++) {
            double itemTotal =
                    cart.products[i].price * cart.quantities[i];
            System.out.printf("%s  %d x %.2f = %.2f%n",
                    cart.products[i].name,
                    cart.quantities[i],
                    cart.products[i].price,
                    itemTotal);
        }
        System.out.printf("Subtotal: Rs. %.2f%n", cart.subtotal());
        System.out.printf("Customer Discount: Rs. %.2f%n",
                getCustomerDiscount());
        System.out.printf("Coupon Discount: Rs. %.2f%n",
                getCouponDiscount());
        System.out.printf("Discounted Amount: Rs. %.2f%n",
                getDiscountedAmount());
        if (payment instanceof UPIPayment) {
            System.out.println("UPI Fee: Rs. 0.00");
        } else if (payment instanceof CardPayment) {
            System.out.printf("Card Fee (2%%): Rs. %.2f%n", fee);
        } else {
            System.out.printf("COD Fee: Rs. %.2f%n", fee);
        }
        System.out.printf("Final Payable: Rs. %.2f%n", finalAmount);
        System.out.println("Payment: "
                + payment.getClass().getSimpleName());
        payment.generateReceipt();
        System.out.println("\nRemaining Stock:");
        for (int i = 0; i < cart.count; i++) {
            System.out.println(cart.products[i].name
                    + ": " + cart.products[i].stock);
        }
        System.out.println("Bill closed. Returning to main menu...");
        System.out.println("===================================");
    }
}
public class lab4m {
    static Scanner sc = new Scanner(System.in);
    static Product[] catalogue = new Product[0];
    static int nextBillId = 1001;
    static void loadProductsFromDatabase() throws Exception {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                     "SELECT id, name, price, stock FROM Product ORDER BY id")) {
            java.util.ArrayList<Product> items = new java.util.ArrayList<>();
            while (rs.next()) {
                items.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("stock")));
            }
            catalogue = items.toArray(new Product[0]);
            if (catalogue.length == 0) {
                throw new Exception("No products found in the Product table.");
            }
        }
    }
    static void saveCheckoutToDatabase(Bill bill, Payment payment) throws Exception {
        double subtotal = bill.cart.subtotal();
        double totalDiscount = bill.getCustomerDiscount()
                + bill.getCouponDiscount();
        double discountedAmount = bill.getDiscountedAmount();
        double fee = payment.calculateFee();
        double finalAmount = discountedAmount + fee;
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                String customerSql =
                        "INSERT INTO Customer (customer_id, name) VALUES (?, ?) "
                        + "ON DUPLICATE KEY UPDATE name = VALUES(name)";
                try (PreparedStatement ps = con.prepareStatement(customerSql)) {
                    ps.setInt(1, bill.customer.customerId);
                    ps.setString(2, bill.customer.name);
                    ps.executeUpdate();
                }
                String billSql = "INSERT INTO Bill "
                        + "(customer_id, total_amount, discount, final_amount) "
                        + "VALUES (?, ?, ?, ?)";
                try (PreparedStatement ps = con.prepareStatement(
                        billSql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setInt(1, bill.customer.customerId);
                    ps.setDouble(2, subtotal);
                    ps.setDouble(3, totalDiscount);
                    ps.setDouble(4, finalAmount);
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new Exception("Could not obtain generated bill ID.");
                        }
                        bill.billId = keys.getInt(1);
                    }
                }
                String itemSql = "INSERT INTO BillItem "
                        + "(bill_id, product_id, quantity, price, subtotal) "
                        + "VALUES (?, ?, ?, ?, ?)";
                String stockSql = "UPDATE Product SET stock = stock - ? "
                        + "WHERE id = ? AND stock >= ?";
                try (PreparedStatement itemPs = con.prepareStatement(itemSql);
                     PreparedStatement stockPs = con.prepareStatement(stockSql)) {
                    for (int i = 0; i < bill.cart.count; i++) {
                        Product product = bill.cart.products[i];
                        int quantity = bill.cart.quantities[i];
                        itemPs.setInt(1, bill.billId);
                        itemPs.setInt(2, product.id);
                        itemPs.setInt(3, quantity);
                        itemPs.setDouble(4, product.price);
                        itemPs.setDouble(5, product.price * quantity);
                        itemPs.executeUpdate();
                        stockPs.setInt(1, quantity);
                        stockPs.setInt(2, product.id);
                        stockPs.setInt(3, quantity);
                        if (stockPs.executeUpdate() != 1) {
                            throw new Exception(
                                    "Insufficient stock for " + product.name);
                        }
                    }
                }
                String method;
                if (payment instanceof UPIPayment) {
                    method = "UPI";
                } else if (payment instanceof CardPayment) {
                    method = "Card";
                } else {
                    method = "Cash";
                }
                String paymentSql = "INSERT INTO Payment "
                        + "(bill_id, payment_method, amount, payment_status) "
                        + "VALUES (?, ?, ?, ?)";
                try (PreparedStatement ps = con.prepareStatement(paymentSql)) {
                    ps.setInt(1, bill.billId);
                    ps.setString(2, method);
                    ps.setDouble(3, finalAmount);
                    ps.setString(4, payment.paymentStatus());
                    ps.executeUpdate();
                }
                con.commit();
            } catch (Exception e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }
    static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(
                        "Invalid input. Enter a valid integer.");
            }
        }
    }
    static void showProducts() {
        System.out.println("\n========== AVAILABLE PRODUCTS ==========");
        System.out.printf("%-10s %-15s %-15s %s%n",
                "ID", "Product", "Price", "Stock");
        for (Product p : catalogue) {
            p.display();
        }
    }
    static Product findProduct(int id) {
        for (Product p : catalogue) {
            if (p.id == id) {
                return p;
            }
        }
        return null;
    }
    static Bill createBill() {
        System.out.println("\n========== CREATE NEW BILL ==========");
        int customerId = readInt("Enter Customer ID: ");
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Customer name cannot be empty.");
            return null;
        }
        System.out.println("\nSelect Customer Category:");
        System.out.println("1. Regular");
        System.out.println("2. Premium");
        int category = readInt("Enter category: ");
        Customer customer;
        switch (category) {
            case 1:
                customer = new RegularCustomer(customerId, name);
                break;
            case 2:
                customer = new PremiumCustomer(customerId, name);
                break;
            default:
                System.out.println("Invalid customer category.");
                return null;
        }
        Cart cart = new Cart();
        Bill bill = new Bill(nextBillId++, customer, cart);
        System.out.println("Bill created successfully!");
        System.out.println("Bill ID: " + bill.billId);
        return bill;
    }
    static Payment selectPayment(double amount) {
        while (true) {
            System.out.println("\n========== PAYMENT MENU ==========");
            System.out.println("1. UPI");
            System.out.println("2. Credit Card");
            System.out.println("3. Cash on Delivery");
            System.out.println("4. Return to Bill Menu");
            int choice = readInt("Enter your choice: ");
            if (choice == 4) {
                return null;
            }
            if (choice < 1 || choice > 4) {
                System.out.println("Invalid payment choice.");
                continue;
            }
            System.out.print("Enter Payment Reference: ");
            String reference = sc.nextLine().trim();
            if (reference.isEmpty()) {
                System.out.println("Payment reference cannot be empty.");
                continue;
            }
            switch (choice) {
                case 1:
                    return new UPIPayment(amount, reference);
                case 2:
                    return new CardPayment(amount, reference);
                case 3:
                    return new CashPayment(amount, reference);
                default:
                    System.out.println("Invalid payment choice.");
            }
        }
    }
    static boolean checkout(Bill bill) {
        if (bill.cart.isEmpty()) {
            System.out.println("Cannot checkout an empty bill.");
            return false;
        }
        if (!bill.cart.validateStock()) {
            System.out.println("Stock validation failed.");
            return false;
        }
        bill.displayBill();
        double discountedAmount = bill.getDiscountedAmount();
        Payment payment = selectPayment(discountedAmount);
        if (payment == null) {
            System.out.println("Returning to Bill Menu.");
            return false;
        }
        double fee = payment.calculateFee();
        double finalAmount = discountedAmount + fee;
        System.out.println("\n========== PAYMENT SUMMARY ==========");
        System.out.printf("Discounted Amount: Rs. %.2f%n",
                discountedAmount);
        System.out.printf("Payment Fee: Rs. %.2f%n", fee);
        System.out.printf("Final Payable Amount: Rs. %.2f%n",
                finalAmount);
        System.out.print("Confirm Checkout (Y/N): ");
        String confirmation = sc.nextLine().trim();
        if (!confirmation.equalsIgnoreCase("Y")) {
            System.out.println(
                    "Checkout cancelled. Stock remains unchanged.");
            return false;
        }
        try {
            saveCheckoutToDatabase(bill, payment);
            bill.finalizeBill(payment);
            System.out.println("Bill, items, payment and stock saved in MySQL.");
            return true;
        } catch (Exception e) {
            System.out.println("Checkout failed: " + e.getMessage());
            return false;
        }
    }
    static void billMenu(Bill bill) {
        boolean running = true;
        while (running && !bill.closed) {
            System.out.println("\n========== BILL MANAGEMENT MENU ==========");
            System.out.println("1. View Available Products");
            System.out.println("2. Add Product to Bill");
            System.out.println("3. Remove Product from Bill");
            System.out.println("4. View Current Bill");
            System.out.println("5. Apply Promotional Coupon");
            System.out.println("6. Checkout and Make Payment");
            System.out.println("7. Cancel Bill");
            int choice = readInt("Enter your choice: ");
            try {
                switch (choice) {
                    case 1:
                        showProducts();
                        break;
                    case 2:
                        showProducts();
                        int productId = readInt("Enter Product ID: ");
                        Product product = findProduct(productId);
                        if (product == null) {
                            throw new IllegalArgumentException(
                                    "Invalid product ID.");
                        }
                        int quantity = readInt("Enter Quantity: ");
                        bill.cart.add(product, quantity);
                        break;
                    case 3:
                        bill.cart.display();
                        int removeId =
                                readInt("Enter Product ID to remove: ");
                        bill.cart.remove(removeId);
                        break;
                    case 4:
                        bill.displayBill();
                        break;
                    case 5:
                        bill.applyCoupon();
                        break;
                    case 6:
                        if (checkout(bill)) {
                            running = false;
                        }
                        break;
                    case 7:
                        System.out.println(
                                "Bill cancelled. Inventory unchanged.");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid menu choice.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
    public static void main(String[] args) {
        boolean running = true;
        try {
            loadProductsFromDatabase();
            System.out.println("MySQL Connected Successfully!");
            System.out.println("Products loaded from retaildb.");
        } catch (Exception e) {
            System.out.println("Database connection/loading failed: " + e.getMessage());
            return;
        }
        System.out.println("\n====================================");
        System.out.println("       RETAIL BILLING SYSTEM");
        System.out.println("====================================");
        while (running) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Create New Bill");
            System.out.println("2. Exit");
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1:
                    Bill bill = createBill();
                    if (bill != null) {
                        billMenu(bill);
                    }
                    break;
                case 2:
                    running = false;
                    System.out.println(
                            "Thank you for using Retail Billing System!");
                    break;
                default:
                    System.out.println("Invalid menu choice.");
            }
        }
        sc.close();
    }
}
