import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/*
 * UDHAYAMART
 * Java Swing Shopping MVP
 */
public class UDHAYAMart {

    // ================= USER CLASS =================

    static class User {
        String username;
        String password;
        String role;

        User(String username, String password, String role) {
            this.username = username;
            this.password = password;
            this.role = role;
        }
    }

    // ================= PRODUCT CLASS =================

    static class Product {
        int id;
        String name;
        String category;
        double price;
        int stock;
        double rating;

        Product(int id, String name, String category,
                double price, int stock, double rating) {
            this.id = id;
            this.name = name;
            this.category = category;
            this.price = price;
            this.stock = stock;
            this.rating = rating;
        }
    }

    // ================= CART ITEM =================

    static class CartItem {
        Product product;
        int quantity;

        CartItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }

        double getTotal() {
            return product.price * quantity;
        }
    }

    // ================= DATA =================

    static List<User> users = new ArrayList<>();
    static List<Product> products = new ArrayList<>();
    static List<CartItem> cart = new ArrayList<>();

    static int nextProductId = 7;

    // Current logged-in user
    static User currentUser;

    // ================= COLORS =================

    static Color NAVY = new Color(20, 35, 70);
    static Color BLUE = new Color(40, 100, 200);
    static Color LIGHT = new Color(245, 247, 250);
    static Color GREEN = new Color(30, 150, 80);
    static Color RED = new Color(200, 50, 50);

    // ================= MAIN =================

    public static void main(String[] args) {

        loadSampleData();

        SwingUtilities.invokeLater(() -> {
            showLoginPage();
        });
    }

    // ================= SAMPLE DATA =================

    static void loadSampleData() {

        users.add(new User("buyer", "1234", "Buyer"));
        users.add(new User("seller", "1234", "Seller"));

        products.add(new Product(
                1, "Laptop", "Electronics",
                55000, 10, 4.5));

        products.add(new Product(
                2, "Smartphone", "Electronics",
                22000, 15, 4.4));

        products.add(new Product(
                3, "Headphones", "Electronics",
                2500, 20, 4.2));

        products.add(new Product(
                4, "T-Shirt", "Fashion",
                800, 30, 4.0));

        products.add(new Product(
                5, "Running Shoes", "Fashion",
                1800, 25, 4.3));

        products.add(new Product(
                6, "Backpack", "Accessories",
                1200, 18, 4.1));
    }

    // ================= LOGIN PAGE =================

    static void showLoginPage() {

        JFrame frame = new JFrame("UDHAYAMART - Login");

        frame.setSize(450, 430);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(LIGHT);

        // ---------- HEADER ----------

        JPanel header = new JPanel();
        header.setBackground(NAVY);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("UDHAYAMART");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Online Shopping Platform");
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(Box.createVerticalStrut(20));
        header.add(title);
        header.add(Box.createVerticalStrut(5));
        header.add(subtitle);
        header.add(Box.createVerticalStrut(20));

        main.add(header, BorderLayout.NORTH);

        // ---------- FORM ----------

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel roleLabel = new JLabel("Account Type:");
        JComboBox<String> roleBox =
                new JComboBox<>(new String[]{"Buyer", "Seller"});

        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField(18);

        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField(18);

        JButton loginButton = new JButton("LOGIN");
        JButton clearButton = new JButton("CLEAR");
        JButton registerButton = new JButton("REGISTER");

        loginButton.setBackground(BLUE);
        loginButton.setForeground(Color.WHITE);

        // Role
        gbc.gridx = 0;
        gbc.gridy = 0;
        form.add(roleLabel, gbc);

        gbc.gridx = 1;
        form.add(roleBox, gbc);

        // Username
        gbc.gridx = 0;
        gbc.gridy = 1;
        form.add(usernameLabel, gbc);

        gbc.gridx = 1;
        form.add(usernameField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 2;
        form.add(passwordLabel, gbc);

        gbc.gridx = 1;
        form.add(passwordField, gbc);

        // Buttons
        gbc.gridx = 0;
        gbc.gridy = 3;
        form.add(loginButton, gbc);

        gbc.gridx = 1;
        form.add(clearButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        form.add(registerButton, gbc);

        main.add(form, BorderLayout.CENTER);

        // ---------- LOGIN ACTION ----------

        loginButton.addActionListener(e -> {

            String username = usernameField.getText();
            String password =
                    new String(passwordField.getPassword());

            String selectedRole =
                    roleBox.getSelectedItem().toString();

            User found = null;

            for (User user : users) {

                if (user.username.equals(username)
                        && user.password.equals(password)
                        && user.role.equals(selectedRole)) {

                    found = user;
                    break;
                }
            }

            if (found != null) {

                currentUser = found;

                frame.dispose();

                if (found.role.equals("Buyer")) {
                    showShoppingPage();
                } else {
                    showSellerDashboard();
                }

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Invalid username, password or account type!",
                        "Login Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // ---------- CLEAR ----------

        clearButton.addActionListener(e -> {

            usernameField.setText("");
            passwordField.setText("");
        });

        // ---------- REGISTER ----------

        registerButton.addActionListener(e -> {

            frame.dispose();
            showRegisterPage();
        });

        frame.add(main);
        frame.setVisible(true);
    }

    // ================= REGISTER PAGE =================

    static void showRegisterPage() {

        JFrame frame =
                new JFrame("UDHAYAMART - Registration");

        frame.setSize(450, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("CREATE ACCOUNT");
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JTextField username =
                new JTextField(18);

        JPasswordField password =
                new JPasswordField(18);

        JPasswordField confirmPassword =
                new JPasswordField(18);

        JComboBox<String> role =
                new JComboBox<>(
                        new String[]{"Buyer", "Seller"});

        JButton register =
                new JButton("CREATE ACCOUNT");

        JButton back =
                new JButton("BACK TO LOGIN");

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        panel.add(title, gbc);

        gbc.gridwidth = 1;

        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        panel.add(username, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        panel.add(password, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(new JLabel("Confirm Password:"), gbc);

        gbc.gridx = 1;
        panel.add(confirmPassword, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(new JLabel("Account Type:"), gbc);

        gbc.gridx = 1;
        panel.add(role, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(register, gbc);

        gbc.gridy++;
        panel.add(back, gbc);

        // REGISTER

        register.addActionListener(e -> {

            String name = username.getText();
            String pass =
                    new String(password.getPassword());

            String confirm =
                    new String(
                            confirmPassword.getPassword());

            String selectedRole =
                    role.getSelectedItem().toString();

            if (name.isEmpty() || pass.isEmpty()) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Please fill all fields!"
                );

                return;
            }

            if (!pass.equals(confirm)) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Passwords do not match!"
                );

                return;
            }

            for (User u : users) {

                if (u.username.equals(name)) {

                    JOptionPane.showMessageDialog(
                            frame,
                            "Username already exists!"
                    );

                    return;
                }
            }

            users.add(
                    new User(
                            name,
                            pass,
                            selectedRole
                    )
            );

            JOptionPane.showMessageDialog(
                    frame,
                    "Account created successfully!"
            );

            frame.dispose();

            showLoginPage();
        });

        // BACK

        back.addActionListener(e -> {

            frame.dispose();
            showLoginPage();
        });

        frame.add(panel);
        frame.setVisible(true);
    }

    // ================= SHOPPING PAGE =================

    static void showShoppingPage() {

        JFrame frame =
                new JFrame("UDHAYAMART - Shopping");

        frame.setSize(1100, 750);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel main =
                new JPanel(new BorderLayout());

        // ---------- HEADER ----------

        JPanel header =
                new JPanel(new BorderLayout());

        header.setBackground(NAVY);
        header.setBorder(
                new EmptyBorder(15, 20, 15, 20));

        JLabel logo =
                new JLabel("UDHAYAMART");

        logo.setForeground(Color.WHITE);
        logo.setFont(
                new Font("Arial",
                        Font.BOLD,
                        28));

        JPanel rightHeader =
                new JPanel(new FlowLayout());

        rightHeader.setOpaque(false);

        JLabel userLabel =
                new JLabel(
                        "Welcome, "
                                + currentUser.username);

        userLabel.setForeground(Color.WHITE);

        JButton cartButton =
                new JButton("🛒 CART");

        JButton logoutButton =
                new JButton("LOGOUT");

        rightHeader.add(userLabel);
        rightHeader.add(cartButton);
        rightHeader.add(logoutButton);

        header.add(logo, BorderLayout.WEST);
        header.add(rightHeader, BorderLayout.EAST);

        main.add(header, BorderLayout.NORTH);

        // ---------- SEARCH / FILTER ----------

        JPanel filterPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                10,
                                10));

        filterPanel.setBackground(Color.WHITE);

        JTextField searchField =
                new JTextField(20);

        JButton searchButton =
                new JButton("SEARCH");

        JComboBox<String> categoryBox =
                new JComboBox<>();

        categoryBox.addItem("All Categories");
        categoryBox.addItem("Electronics");
        categoryBox.addItem("Fashion");
        categoryBox.addItem("Accessories");

        JComboBox<String> priceBox =
                new JComboBox<>();

        priceBox.addItem("All Prices");
        priceBox.addItem("Below ₹1000");
        priceBox.addItem("₹1000 - ₹5000");
        priceBox.addItem("Above ₹5000");

        JComboBox<String> sortBox =
                new JComboBox<>();

        sortBox.addItem("Default");
        sortBox.addItem("Price: Low to High");
        sortBox.addItem("Price: High to Low");
        sortBox.addItem("Name: A-Z");

        filterPanel.add(
                new JLabel("Search:"));

        filterPanel.add(searchField);
        filterPanel.add(searchButton);

        filterPanel.add(
                new JLabel("Category:"));

        filterPanel.add(categoryBox);

        filterPanel.add(
                new JLabel("Price:"));

        filterPanel.add(priceBox);

        filterPanel.add(
                new JLabel("Sort:"));

        filterPanel.add(sortBox);

        main.add(
                filterPanel,
                BorderLayout.CENTER);

        // ---------- PRODUCT AREA ----------

        JPanel productPanel =
                new JPanel(
                        new GridLayout(
                                0,
                                3,
                                15,
                                15));

        productPanel.setBackground(LIGHT);

        productPanel.setBorder(
                new EmptyBorder(
                        20,
                        20,
                        20,
                        20));

        JScrollPane scrollPane =
                new JScrollPane(productPanel);

        main.add(
                scrollPane,
                BorderLayout.SOUTH);

        // Because BorderLayout CENTER is used by filter,
        // create a combined content panel.

        JPanel content =
                new JPanel(new BorderLayout());

        content.add(
                filterPanel,
                BorderLayout.NORTH);

        content.add(
                scrollPane,
                BorderLayout.CENTER);

        main.remove(filterPanel);
        main.remove(scrollPane);

        main.add(
                content,
                BorderLayout.CENTER);

        // ---------- PRODUCT DISPLAY ----------

        Runnable refreshProducts = () -> {

            productPanel.removeAll();

            String search =
                    searchField.getText()
                            .toLowerCase();

            String category =
                    categoryBox
                            .getSelectedItem()
                            .toString();

            String price =
                    priceBox
                            .getSelectedItem()
                            .toString();

            String sort =
                    sortBox
                            .getSelectedItem()
                            .toString();

            List<Product> filtered =
                    new ArrayList<>();

            for (Product p : products) {

                boolean matchesSearch =
                        p.name.toLowerCase()
                                .contains(search);

                boolean matchesCategory =
                        category.equals(
                                "All Categories")
                                || p.category.equals(
                                category);

                boolean matchesPrice = true;

                if (price.equals(
                        "Below ₹1000")) {

                    matchesPrice =
                            p.price < 1000;

                } else if (price.equals(
                        "₹1000 - ₹5000")) {

                    matchesPrice =
                            p.price >= 1000
                                    && p.price <= 5000;

                } else if (price.equals(
                        "Above ₹5000")) {

                    matchesPrice =
                            p.price > 5000;
                }

                if (matchesSearch
                        && matchesCategory
                        && matchesPrice) {

                    filtered.add(p);
                }
            }

            // SORT

            if (sort.equals(
                    "Price: Low to High")) {

                filtered.sort(
                        (a, b) ->
                                Double.compare(
                                        a.price,
                                        b.price));

            } else if (sort.equals(
                    "Price: High to Low")) {

                filtered.sort(
                        (a, b) ->
                                Double.compare(
                                        b.price,
                                        a.price));

            } else if (sort.equals(
                    "Name: A-Z")) {

                filtered.sort(
                        (a, b) ->
                                a.name.compareTo(
                                        b.name));
            }

            for (Product p : filtered) {

                productPanel.add(
                        createProductCard(
                                p,
                                frame));
            }

            productPanel.revalidate();
            productPanel.repaint();
        };

        searchButton.addActionListener(
                e -> refreshProducts.run());

        categoryBox.addActionListener(
                e -> refreshProducts.run());

        priceBox.addActionListener(
                e -> refreshProducts.run());

        sortBox.addActionListener(
                e -> refreshProducts.run());

        // ---------- CART ----------

        cartButton.addActionListener(
                e -> showCartPage(frame));

        // ---------- LOGOUT ----------

        logoutButton.addActionListener(
                e -> {

                    frame.dispose();

                    cart.clear();
                    currentUser = null;

                    showLoginPage();
                });

        refreshProducts.run();

        frame.add(main);
        frame.setVisible(true);
    }

    // ================= PRODUCT CARD =================

    static JPanel createProductCard(
            Product p,
            JFrame parent) {

        JPanel card =
                new JPanel();

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS));

        card.setBackground(Color.WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                Color.LIGHT_GRAY),
                        new EmptyBorder(
                                15,
                                15,
                                15,
                                15)));

        JLabel image =
                new JLabel("🛍️");

        image.setFont(
                new Font("Arial",
                        Font.PLAIN,
                        50));

        image.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        JLabel name =
                new JLabel(p.name);

        name.setFont(
                new Font("Arial",
                        Font.BOLD,
                        18));

        name.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        JLabel category =
                new JLabel(p.category);

        category.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        JLabel price =
                new JLabel(
                        "₹"
                                + String.format(
                                "%.2f",
                                p.price));

        price.setFont(
                new Font("Arial",
                        Font.BOLD,
                        20));

        price.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        JLabel rating =
                new JLabel(
                        "⭐ "
                                + p.rating
                                + "   |   Stock: "
                                + p.stock);

        rating.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        JButton addButton =
                new JButton(
                        "ADD TO CART");

        addButton.setBackground(GREEN);
        addButton.setForeground(Color.WHITE);

        addButton.setAlignmentX(
                Component.CENTER_ALIGNMENT);

        addButton.addActionListener(
                e -> {

                    if (p.stock <= 0) {

                        JOptionPane.showMessageDialog(
                                parent,
                                "Product is out of stock!");

                        return;
                    }

                    boolean exists = false;

                    for (CartItem item : cart) {

                        if (item.product.id == p.id) {

                            item.quantity++;
                            exists = true;
                            break;
                        }
                    }

                    if (!exists) {

                        cart.add(
                                new CartItem(p, 1));
                    }

                    JOptionPane.showMessageDialog(
                            parent,
                            p.name
                                    + " added to cart!");
                });

        card.add(image);
        card.add(Box.createVerticalStrut(5));
        card.add(name);
        card.add(Box.createVerticalStrut(5));
        card.add(category);
        card.add(Box.createVerticalStrut(5));
        card.add(price);
        card.add(Box.createVerticalStrut(5));
        card.add(rating);
        card.add(Box.createVerticalStrut(10));
        card.add(addButton);

        return card;
    }

    // ================= CART PAGE =================

    static void showCartPage(JFrame parent) {

        JFrame frame =
                new JFrame("UDHAYAMART - Cart");

        frame.setSize(700, 500);
        frame.setLocationRelativeTo(parent);

        JPanel main =
                new JPanel(new BorderLayout());

        JLabel title =
                new JLabel("YOUR SHOPPING CART");

        title.setFont(
                new Font("Arial",
                        Font.BOLD,
                        24));

        title.setBorder(
                new EmptyBorder(
                        15, 15, 15, 15));

        main.add(title, BorderLayout.NORTH);

        JPanel items =
                new JPanel();

        items.setLayout(
                new BoxLayout(
                        items,
                        BoxLayout.Y_AXIS));

        double total = 0;

        for (CartItem item : cart) {

            JPanel row =
                    new JPanel(
                            new FlowLayout(
                                    FlowLayout.LEFT));

            JLabel name =
                    new JLabel(
                            item.product.name
                                    + "   ₹"
                                    + item.product.price
                                    + "   Quantity: "
                                    + item.quantity);

            JButton remove =
                    new JButton("REMOVE");

            remove.setForeground(RED);

            remove.addActionListener(
                    e -> {

                        cart.remove(item);

                        frame.dispose();

                        showCartPage(parent);
                    });

            row.add(name);
            row.add(remove);

            items.add(row);

            total += item.getTotal();
        }

        JScrollPane scroll =
                new JScrollPane(items);

        main.add(
                scroll,
                BorderLayout.CENTER);

        JPanel bottom =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT));

        JLabel totalLabel =
                new JLabel(
                        "TOTAL: ₹"
                                + String.format(
                                "%.2f",
                                total));

        totalLabel.setFont(
                new Font("Arial",
                        Font.BOLD,
                        18));

        JButton checkout =
                new JButton("CHECKOUT");

        checkout.setBackground(GREEN);
        checkout.setForeground(Color.WHITE);

        checkout.addActionListener(
                e -> {

                    if (cart.isEmpty()) {

                        JOptionPane.showMessageDialog(
                                frame,
                                "Your cart is empty!");

                        return;
                    }

                    JOptionPane.showMessageDialog(
                            frame,
                            "Order placed successfully!\n"
                                    + "Thank you for shopping "
                                    + "with UDHAYAMART.");

                    cart.clear();

                    frame.dispose();
                });

        bottom.add(totalLabel);
        bottom.add(checkout);

        main.add(
                bottom,
                BorderLayout.SOUTH);

        frame.add(main);
        frame.setVisible(true);
    }

    // ================= SELLER DASHBOARD =================

    static void showSellerDashboard() {

        JFrame frame =
                new JFrame(
                        "UDHAYAMART - Seller Dashboard");

        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        frame.setLocationRelativeTo(null);

        JPanel main =
                new JPanel(
                        new BorderLayout());

        // HEADER

        JPanel header =
                new JPanel(
                        new BorderLayout());

        header.setBackground(NAVY);

        JLabel title =
                new JLabel(
                        "  UDHAYAMART SELLER DASHBOARD");

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font("Arial",
                        Font.BOLD,
                        24));

        JButton logout =
                new JButton("LOGOUT");

        header.add(
                title,
                BorderLayout.WEST);

        header.add(
                logout,
                BorderLayout.EAST);

        main.add(
                header,
                BorderLayout.NORTH);

        // BUTTONS

        JPanel controls =
                new JPanel(
                        new FlowLayout());

        JButton add =
                new JButton("ADD PRODUCT");

        JButton update =
                new JButton("UPDATE PRODUCT");

        JButton delete =
                new JButton("DELETE PRODUCT");

        controls.add(add);
        controls.add(update);
        controls.add(delete);

        main.add(
                controls,
                BorderLayout.SOUTH);

        // TABLE

        String[] columns = {
                "ID",
                "Name",
                "Category",
                "Price",
                "Stock",
                "Rating"
        };

        Object[][] data =
                new Object[products.size()][6];

        for (int i = 0;
             i < products.size();
             i++) {

            Product p = products.get(i);

            data[i][0] = p.id;
            data[i][1] = p.name;
            data[i][2] = p.category;
            data[i][3] = p.price;
            data[i][4] = p.stock;
            data[i][5] = p.rating;
        }

        JTable table =
                new JTable(data, columns);

        main.add(
                new JScrollPane(table),
                BorderLayout.CENTER);

        // ADD PRODUCT

        add.addActionListener(
                e -> addProductDialog(
                        frame,
                        table));

        // UPDATE PRODUCT

        update.addActionListener(
                e -> {

                    int row =
                            table.getSelectedRow();

                    if (row == -1) {

                        JOptionPane.showMessageDialog(
                                frame,
                                "Select a product first!");

                        return;
                    }

                    Product p =
                            products.get(row);

                    String newPrice =
                            JOptionPane.showInputDialog(
                                    frame,
                                    "Enter new price:",
                                    p.price);

                    if (newPrice != null) {

                        try {

                            p.price =
                                    Double.parseDouble(
                                            newPrice);

                            frame.dispose();

                            showSellerDashboard();

                        } catch (Exception ex) {

                            JOptionPane.showMessageDialog(
                                    frame,
                                    "Invalid price!");
                        }
                    }
                });

        // DELETE PRODUCT

        delete.addActionListener(
                e -> {

                    int row =
                            table.getSelectedRow();

                    if (row == -1) {

                        JOptionPane.showMessageDialog(
                                frame,
                                "Select a product first!");

                        return;
                    }

                    products.remove(row);

                    frame.dispose();

                    showSellerDashboard();
                });

        // LOGOUT

        logout.addActionListener(
                e -> {

                    frame.dispose();

                    currentUser = null;

                    showLoginPage();
                });

        frame.add(main);
        frame.setVisible(true);
    }

    // ================= ADD PRODUCT =================

    static void addProductDialog(
            JFrame parent,
            JTable table) {

        JTextField name =
                new JTextField();

        JTextField category =
                new JTextField();

        JTextField price =
                new JTextField();

        JTextField stock =
                new JTextField();

        JTextField rating =
                new JTextField();

        JPanel panel =
                new JPanel(
                        new GridLayout(
                                5,
                                2,
                                5,
                                5));

        panel.add(
                new JLabel("Product Name:"));

        panel.add(name);

        panel.add(
                new JLabel("Category:"));

        panel.add(category);

        panel.add(
                new JLabel("Price:"));

        panel.add(price);

        panel.add(
                new JLabel("Stock:"));

        panel.add(stock);

        panel.add(
                new JLabel("Rating:"));

        panel.add(rating);

        int result =
                JOptionPane.showConfirmDialog(
                        parent,
                        panel,
                        "Add Product",
                        JOptionPane.OK_CANCEL_OPTION);

        if (result ==
                JOptionPane.OK_OPTION) {

            try {

                products.add(
                        new Product(
                                nextProductId++,
                                name.getText(),
                                category.getText(),
                                Double.parseDouble(
                                        price.getText()),
                                Integer.parseInt(
                                        stock.getText()),
                                Double.parseDouble(
                                        rating.getText())));

                parent.dispose();

                showSellerDashboard();

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        parent,
                        "Please enter valid product details!");
            }
        }
    }
}