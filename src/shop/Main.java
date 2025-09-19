package shop;

import shop.model.*;
import shop.service.*;
import shop.service.impl.*;
import shop.repository.*;
import shop.exception.*;

import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static ProductService productService;
    private static OrderService orderService;
    private static UserService userService;
    private static User currentUser;
    private static Map<String, Integer> shoppingCart = new HashMap<>();

    public static void main(String[] args) {
        initializeServices();
        showMainMenu();
    }

    private static void initializeServices() {
        // Инициализация репозиториев и сервисов
        ProductRepository productRepository = new InMemoryProductRepository();
        OrderRepository orderRepository = new InMemoryOrderRepository();
        UserRepository userRepository = new InMemoryUserRepository();

        productService = new ProductServiceImpl(productRepository);
        orderService = new OrderServiceImpl(orderRepository, productService);
        userService = new UserServiceImpl(userRepository);

        // Заполнение тестовыми данными
        initializeTestData(productRepository);
    }

    private static void initializeTestData(ProductRepository productRepository) {
        Product[] testProducts = {
                new Product("1", "iPhone 13", "Смартфон Apple", 79999, "Apple", Category.ELECTRONICS, 10),
                new Product("2", "MacBook Pro", "Ноутбук Apple", 149999, "Apple", Category.ELECTRONICS, 5),
                new Product("3", "Java: Полное руководство", "Книга по Java", 2500, "O'Reilly", Category.BOOKS, 20),
                new Product("4", "Футболка", "Хлопковая футболка", 1500, "Nike", Category.CLOTHING, 30),
                new Product("5", "Кофе", "Арабика 1кг", 1200, "Lavazza", Category.FOOD, 50),
                new Product("6", "Футбольный мяч", "Мяч для футбола", 3000, "Adidas", Category.SPORTS, 15)
        };

        for (Product product : testProducts) {
            productRepository.save(product);
        }
    }

    private static void showMainMenu() {
        while (true) {
            System.out.println("\n=== МАГАЗИН ===");
            System.out.println("1. Войти/Зарегистрироваться");
            System.out.println("2. Просмотреть товары");
            System.out.println("3. Поиск товаров");
            System.out.println("4. Фильтровать товары");
            System.out.println("5. Корзина (" + getCartItemCount() + " товаров)");
            System.out.println("6. Мои заказы");
            System.out.println("7. Выход");

            if (currentUser != null) {
                System.out.println("Текущий пользователь: " + currentUser.getUsername());
            }

            System.out.print("Выберите опцию: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1 -> loginOrRegister();
                    case 2 -> browseProducts();
                    case 3 -> searchProducts();
                    case 4 -> filterProducts();
                    case 5 -> showShoppingCart();
                    case 6 -> showUserOrders();
                    case 7 -> {
                        System.out.println("До свидания!");
                        return;
                    }
                    default -> System.out.println("Неверный выбор!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Пожалуйста, введите число!");
                scanner.nextLine(); // clear invalid input
            }
        }
    }

    private static int getCartItemCount() {
        return shoppingCart.values().stream().mapToInt(Integer::intValue).sum();
    }

    private static void loginOrRegister() {
        System.out.print("Введите имя пользователя: ");
        String username = scanner.nextLine();

        if (username.trim().isEmpty()) {
            System.out.println("Имя пользователя не может быть пустым!");
            return;
        }

        Optional<User> existingUser = userService.getUserByUsername(username);

        if (existingUser.isPresent()) {
            currentUser = existingUser.get();
            System.out.println("Добро пожаловать назад, " + currentUser.getUsername() + "!");
        } else {
            System.out.print("Введите email: ");
            String email = scanner.nextLine();

            if (email.trim().isEmpty() || !email.contains("@")) {
                System.out.println("Неверный формат email!");
                return;
            }

            currentUser = userService.registerUser(username, email);
            System.out.println("Регистрация успешна! Добро пожаловать, " + currentUser.getUsername() + "!");
        }
    }

    private static void browseProducts() {
        if (!checkUserLoggedIn()) return;

        List<Product> products = productService.getAllProducts();
        displayProducts(products);

        System.out.println("\n1. Добавить в корзину");
        System.out.println("2. Назад");
        System.out.print("Выберите опцию: ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addToCart(products);
                case 2 -> {}
                default -> System.out.println("Неверный выбор!");
            }
        } catch (InputMismatchException e) {
            System.out.println("Пожалуйста, введите число!");
            scanner.nextLine();
        }
    }

    private static void searchProducts() {
        if (!checkUserLoggedIn()) return;

        System.out.print("Введите ключевое слово для поиска: ");
        String keyword = scanner.nextLine();

        if (keyword.trim().isEmpty()) {
            System.out.println("Ключевое слово не может быть пустым!");
            return;
        }

        List<Product> foundProducts = productService.searchProducts(keyword);

        if (foundProducts.isEmpty()) {
            System.out.println("Товары не найдены!");
        } else {
            displayProducts(foundProducts);
            System.out.println("\n1. Добавить в корзину");
            System.out.println("2. Назад");
            System.out.print("Выберите опцию: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 1) {
                    addToCart(foundProducts);
                }
            } catch (InputMismatchException e) {
                System.out.println("Пожалуйста, введите число!");
                scanner.nextLine();
            }
        }
    }

    private static void filterProducts() {
        if (!checkUserLoggedIn()) return;

        System.out.println("\n=== ФИЛЬТРЫ ===");
        System.out.println("1. По категории");
        System.out.println("2. По цене");
        System.out.println("3. По производителю");
        System.out.println("4. Назад");
        System.out.print("Выберите опцию: ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> filterByCategory();
                case 2 -> filterByPrice();
                case 3 -> filterByManufacturer();
                case 4 -> {}
                default -> System.out.println("Неверный выбор!");
            }
        } catch (InputMismatchException e) {
            System.out.println("Пожалуйста, введите число!");
            scanner.nextLine();
        }
    }

    private static void filterByCategory() {
        System.out.println("\nДоступные категории:");
        for (Category category : Category.values()) {
            System.out.println("- " + category.getDisplayName());
        }

        System.out.print("Введите название категории: ");
        String category = scanner.nextLine();

        List<Product> filteredProducts = productService.filterByCategory(category.toUpperCase());

        if (filteredProducts.isEmpty()) {
            System.out.println("Товары в категории не найдены!");
        } else {
            displayProducts(filteredProducts);
            offerAddToCart(filteredProducts);
        }
    }

    private static void filterByPrice() {
        try {
            System.out.print("Введите минимальную цену: ");
            double minPrice = scanner.nextDouble();
            System.out.print("Введите максимальную цену: ");
            double maxPrice = scanner.nextDouble();
            scanner.nextLine();

            List<Product> filteredProducts = productService.filterByPrice(minPrice, maxPrice);

            if (filteredProducts.isEmpty()) {
                System.out.println("Товары в указанном диапазоне цен не найдены!");
            } else {
                displayProducts(filteredProducts);
                offerAddToCart(filteredProducts);
            }
        } catch (InputMismatchException e) {
            System.out.println("Пожалуйста, введите корректные числа!");
            scanner.nextLine();
        }
    }

    private static void filterByManufacturer() {
        System.out.print("Введите название производителя: ");
        String manufacturer = scanner.nextLine();

        List<Product> filteredProducts = productService.filterByManufacturer(manufacturer);

        if (filteredProducts.isEmpty()) {
            System.out.println("Товары производителя не найдены!");
        } else {
            displayProducts(filteredProducts);
            offerAddToCart(filteredProducts);
        }
    }

    private static void offerAddToCart(List<Product> products) {
        System.out.println("\n1. Добавить в корзину");
        System.out.println("2. Назад");
        System.out.print("Выберите опцию: ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                addToCart(products);
            }
        } catch (InputMismatchException e) {
            System.out.println("Пожалуйста, введите число!");
            scanner.nextLine();
        }
    }

    private static void addToCart(List<Product> products) {
        try {
            System.out.print("Введите номер товара: ");
            int productIndex = scanner.nextInt() - 1;
            scanner.nextLine();

            if (productIndex < 0 || productIndex >= products.size()) {
                System.out.println("Неверный номер товара!");
                return;
            }

            Product selectedProduct = products.get(productIndex);

            System.out.print("Введите количество: ");
            int quantity = scanner.nextInt();
            scanner.nextLine();

            if (quantity <= 0) {
                System.out.println("Количество должно быть положительным!");
                return;
            }

            if (selectedProduct.getStock() < quantity) {
                System.out.println("Недостаточно товара на складе! Доступно: " + selectedProduct.getStock());
                return;
            }

            // Добавляем в корзину
            shoppingCart.put(selectedProduct.getId(),
                    shoppingCart.getOrDefault(selectedProduct.getId(), 0) + quantity);

            System.out.println("Товар добавлен в корзину!");

        } catch (InputMismatchException e) {
            System.out.println("Пожалуйста, введите корректные числа!");
            scanner.nextLine();
        }
    }

    private static void showShoppingCart() {
        if (!checkUserLoggedIn()) return;

        if (shoppingCart.isEmpty()) {
            System.out.println("Корзина пуста!");
            return;
        }

        System.out.println("\n=== КОРЗИНА ===");
        double total = 0;
        int itemNumber = 1;

        for (Map.Entry<String, Integer> entry : shoppingCart.entrySet()) {
            try {
                Product product = productService.getProductById(entry.getKey());
                double itemTotal = product.getPrice() * entry.getValue();
                total += itemTotal;

                System.out.printf("%d. %s x%d - %.2f руб. (%.2f руб. за шт.)%n",
                        itemNumber++,
                        product.getName(),
                        entry.getValue(),
                        itemTotal,
                        product.getPrice());
            } catch (ProductNotFoundException e) {
                System.out.println("Товар не найден: " + entry.getKey());
            }
        }

        System.out.printf("Итого: %.2f руб.%n", total);

        System.out.println("\n1. Оформить заказ");
        System.out.println("2. Удалить товар");
        System.out.println("3. Очистить корзину");
        System.out.println("4. Назад");
        System.out.print("Выберите опцию: ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> placeOrder();
                case 2 -> removeFromCart();
                case 3 -> clearCart();
                case 4 -> {}
                default -> System.out.println("Неверный выбор!");
            }
        } catch (InputMismatchException e) {
            System.out.println("Пожалуйста, введите число!");
            scanner.nextLine();
        }
    }

    private static void placeOrder() {
        try {
            Order order = orderService.createOrder(currentUser.getId(), shoppingCart);
            userService.addToOrderHistory(currentUser.getId(), order.getId());

            System.out.println("Заказ оформлен успешно!");
            System.out.println("Номер заказа: " + order.getId());
            System.out.printf("Сумма заказа: %.2f руб.%n", order.getTotalAmount());
            System.out.println("Статус: " + order.getStatus().getDisplayName());

            shoppingCart.clear();

        } catch (InsufficientStockException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Произошла ошибка при оформлении заказа: " + e.getMessage());
        }
    }

    private static void removeFromCart() {
        System.out.print("Введите номер товара для удаления: ");
        try {
            int itemNumber = scanner.nextInt() - 1;
            scanner.nextLine();

            if (itemNumber < 0 || itemNumber >= shoppingCart.size()) {
                System.out.println("Неверный номер товара!");
                return;
            }

            // Получаем ID товара по порядковому номеру
            String productId = new ArrayList<>(shoppingCart.keySet()).get(itemNumber);
            shoppingCart.remove(productId);
            System.out.println("Товар удален из корзины!");

        } catch (InputMismatchException e) {
            System.out.println("Пожалуйста, введите число!");
            scanner.nextLine();
        }
    }

    private static void clearCart() {
        shoppingCart.clear();
        System.out.println("Корзина очищена!");
    }

    private static void showUserOrders() {
        if (!checkUserLoggedIn()) return;

        List<Order> orders = orderService.getUserOrders(currentUser.getId());

        if (orders.isEmpty()) {
            System.out.println("У вас нет заказов!");
            return;
        }

        System.out.println("\n=== МОИ ЗАКАЗЫ ===");
        for (int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            System.out.printf("%d. Заказ #%s - %.2f руб. - %s%n",
                    i + 1,
                    order.getId(),
                    order.getTotalAmount(),
                    order.getStatus().getDisplayName());
        }

        System.out.println("\n1. Просмотреть детали заказа");
        System.out.println("2. Повторить заказ");
        System.out.println("3. Вернуть заказ");
        System.out.println("4. Назад");
        System.out.print("Выберите опцию: ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> showOrderDetails(orders);
                case 2 -> repeatOrder(orders);
                case 3 -> returnOrder(orders);
                case 4 -> {}
                default -> System.out.println("Неверный выбор!");
            }
        } catch (InputMismatchException e) {
            System.out.println("Пожалуйста, введите число!");
            scanner.nextLine();
        }
    }

    private static void showOrderDetails(List<Order> orders) {
        System.out.print("Введите номер заказа: ");
        try {
            int orderIndex = scanner.nextInt() - 1;
            scanner.nextLine();

            if (orderIndex < 0 || orderIndex >= orders.size()) {
                System.out.println("Неверный номер заказа!");
                return;
            }

            Order order = orders.get(orderIndex);
            System.out.println("\n=== ДЕТАЛИ ЗАКАЗА ===");
            System.out.println("Номер: " + order.getId());
            System.out.println("Дата: " + order.getOrderDate());
            System.out.println("Статус: " + order.getStatus().getDisplayName());
            System.out.println("Сумма: " + order.getTotalAmount() + " руб.");

            if (!order.getTrackingNumber().isEmpty()) {
                System.out.println("Трек-номер: " + order.getTrackingNumber());
            }

            System.out.println("\nТовары:");
            for (Map.Entry<String, Integer> entry : order.getProducts().entrySet()) {
                try {
                    Product product = productService.getProductById(entry.getKey());
                    System.out.printf("- %s x%d - %.2f руб.%n",
                            product.getName(),
                            entry.getValue(),
                            product.getPrice() * entry.getValue());
                } catch (ProductNotFoundException e) {
                    System.out.println("- Товар не найден: " + entry.getKey());
                }
            }

        } catch (InputMismatchException e) {
            System.out.println("Пожалуйста, введите число!");
            scanner.nextLine();
        }
    }

    private static void repeatOrder(List<Order> orders) {
        System.out.print("Введите номер заказа для повторения: ");
        try {
            int orderIndex = scanner.nextInt() - 1;
            scanner.nextLine();

            if (orderIndex < 0 || orderIndex >= orders.size()) {
                System.out.println("Неверный номер заказа!");
                return;
            }

            Order order = orders.get(orderIndex);
            orderService.repeatOrder(order.getId());
            System.out.println("Заказ повторен успешно!");

        } catch (InputMismatchException e) {
            System.out.println("Пожалуйста, введите число!");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Ошибка при повторении заказа: " + e.getMessage());
        }
    }

    private static void returnOrder(List<Order> orders) {
        System.out.print("Введите номер заказа для возврата: ");
        try {
            int orderIndex = scanner.nextInt() - 1;
            scanner.nextLine();

            if (orderIndex < 0 || orderIndex >= orders.size()) {
                System.out.println("Неверный номер заказа!");
                return;
            }

            Order order = orders.get(orderIndex);

            if (order.getStatus() == OrderStatus.DELIVERED) {
                orderService.returnOrder(order.getId());
                System.out.println("Заказ возвращен успешно!");
            } else {
                System.out.println("Возврат возможен только для доставленных заказов!");
            }

        } catch (InputMismatchException e) {
            System.out.println("Пожалуйста, введите число!");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Ошибка при возврате заказа: " + e.getMessage());
        }
    }

    private static void displayProducts(List<Product> products) {
        System.out.println("\n=== ТОВАРЫ ===");
        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            System.out.printf("%d. %s%n", i + 1, product);
        }
    }

    private static boolean checkUserLoggedIn() {
        if (currentUser == null) {
            System.out.println("Пожалуйста, сначала войдите в систему!");
            return false;
        }
        return true;
    }
}