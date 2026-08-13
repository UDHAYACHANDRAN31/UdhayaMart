import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class UDHAYAMart {

    static class User {
        String username, password, role;
        User(String u, String p, String r) {
            username = u; password = p; role = r;
        }
    }

    static class Product {
        int id, stock;
        String name, category;
        double price, rating;

        Product(int i, String n, String c, double p, int s, double r) {
            id = i; name = n; category = c;
            price = p; stock = s; rating = r;
        }
    }

    static class CartItem {
        Product product;
        int quantity;

        CartItem(Product p, int q) {
            product = p; quantity = q;
        }

        double total() {
            return product.price * quantity;
        }
    }

    static List<User> users = new ArrayList<>();
    static List<Product> products = new ArrayList<>();
    static List<CartItem> cart = new ArrayList<>();

    static User currentUser;
    static int nextId = 7;

    static Color NAVY = new Color(20, 35, 70);
    static Color BLUE = new Color(40, 100, 200);
    static Color LIGHT = new Color(245, 247, 250);
    static Color GREEN = new Color(30, 150, 80);
    static Color RED = new Color(200, 50, 50);

    public static void main(String[] args) {
        sampleData();
        SwingUtilities.invokeLater(UDHAYAMart::login);
    }

    static void sampleData() {
        users.add(new User("buyer", "1234", "Buyer"));
        users.add(new User("seller", "1234", "Seller"));

        products.add(new Product(1, "Laptop", "Electronics", 55000, 10, 4.5));
        products.add(new Product(2, "Smartphone", "Electronics", 22000, 15, 4.4));
        products.add(new Product(3, "Headphones", "Electronics", 2500, 20, 4.2));
        products.add(new Product(4, "T-Shirt", "Fashion", 800, 30, 4.0));
        products.add(new Product(5, "Running Shoes", "Fashion", 1800, 25, 4.3));
        products.add(new Product(6, "Backpack", "Accessories", 1200, 18, 4.1));
    }

    static JButton button(String text, Color color) {
        JButton b = new JButton(text);
        if (color != null) {
            b.setBackground(color);
            b.setForeground(Color.WHITE);
        }
        return b;
    }

    static JFrame frame(String title, int w, int h) {
        JFrame f = new JFrame(title);
        f.setSize(w, h);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        return f;
    }

    // ================= LOGIN =================

    static void login() {
        JFrame f = frame("UDHAYAMART - Login", 450, 430);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(LIGHT);

        JPanel head = new JPanel();
        head.setBackground(NAVY);
        head.setLayout(new BoxLayout(head, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("UDHAYAMART");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = new JLabel("Online Shopping Platform");
        sub.setForeground(Color.WHITE);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        head.add(Box.createVerticalStrut(20));
        head.add(title);
        head.add(Box.createVerticalStrut(5));
        head.add(sub);
        head.add(Box.createVerticalStrut(20));

        main.add(head, BorderLayout.NORTH);

        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8);
        g.fill = GridBagConstraints.HORIZONTAL;

        JComboBox<String> role =
                new JComboBox<>(new String[]{"Buyer", "Seller"});
        JTextField user = new JTextField(18);
        JPasswordField pass = new JPasswordField(18);

        JButton login = button("LOGIN", BLUE);
        JButton clear = button("CLEAR", null);
        JButton register = button("REGISTER", null);

        add(p, new JLabel("Account Type:"), role, g, 0);
        add(p, new JLabel("Username:"), user, g, 1);
        add(p, new JLabel("Password:"), pass, g, 2);

        g.gridx = 0; g.gridy = 3;
        p.add(login, g);
        g.gridx = 1;
        p.add(clear, g);

        g.gridx = 0; g.gridy = 4; g.gridwidth = 2;
        p.add(register, g);

        main.add(p, BorderLayout.CENTER);

        login.addActionListener(e -> {
            String u = user.getText();
            String pw = new String(pass.getPassword());
            String r = role.getSelectedItem().toString();

            for (User x : users) {
                if (x.username.equals(u) &&
                    x.password.equals(pw) &&
                    x.role.equals(r)) {

                    currentUser = x;
                    f.dispose();

                    if (r.equals("Buyer"))
                        shopping();
                    else
                        seller();

                    return;
                }
            }

            JOptionPane.showMessageDialog(
                    f, "Invalid username, password or account type!",
                    "Login Error", JOptionPane.ERROR_MESSAGE);
        });

        clear.addActionListener(e -> {
            user.setText("");
            pass.setText("");
        });

        register.addActionListener(e -> {
            f.dispose();
            register();
        });

        f.add(main);
        f.setVisible(true);
    }

    static void add(JPanel p, JComponent a, JComponent b,
                    GridBagConstraints g, int y) {
        g.gridx = 0;
        g.gridy = y;
        g.gridwidth = 1;
        p.add(a, g);
        g.gridx = 1;
        p.add(b, g);
    }

    // ================= REGISTER =================

    static void register() {
        JFrame f = frame("UDHAYAMART - Registration", 450, 400);

        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 10, 10, 10);
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("CREATE ACCOUNT");
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JTextField user = new JTextField(18);
        JPasswordField pass = new JPasswordField(18);
        JPasswordField confirm = new JPasswordField(18);

        JComboBox<String> role =
                new JComboBox<>(new String[]{"Buyer", "Seller"});

        JButton create = button("CREATE ACCOUNT", null);
        JButton back = button("BACK TO LOGIN", null);

        g.gridwidth = 2;
        g.gridx = 0;
        g.gridy = 0;
        p.add(title, g);

        add(p, new JLabel("Username:"), user, g, 1);
        add(p, new JLabel("Password:"), pass, g, 2);
        add(p, new JLabel("Confirm Password:"), confirm, g, 3);
        add(p, new JLabel("Account Type:"), role, g, 4);

        g.gridx = 0; g.gridy = 5;
        p.add(create, g);
        g.gridy = 6;
        p.add(back, g);

        create.addActionListener(e -> {
            String u = user.getText();
            String pw = new String(pass.getPassword());
            String cpw = new String(confirm.getPassword());
            String r = role.getSelectedItem().toString();

            if (u.isEmpty() || pw.isEmpty()) {
                JOptionPane.showMessageDialog(f, "Please fill all fields!");
                return;
            }

            if (!pw.equals(cpw)) {
                JOptionPane.showMessageDialog(f, "Passwords do not match!");
                return;
            }

            for (User x : users) {
                if (x.username.equals(u)) {
                    JOptionPane.showMessageDialog(
                            f, "Username already exists!");
                    return;
                }
            }

            users.add(new User(u, pw, r));
            JOptionPane.showMessageDialog(
                    f, "Account created successfully!");

            f.dispose();
            login();
        });

        back.addActionListener(e -> {
            f.dispose();
            login();
        });

        f.add(p);
        f.setVisible(true);
    }

    // ================= SHOPPING =================

    static void shopping() {
        JFrame f = frame("UDHAYAMART - Shopping", 1100, 750);

        JPanel main = new JPanel(new BorderLayout());

        JPanel head = new JPanel(new BorderLayout());
        head.setBackground(NAVY);

        JLabel logo = new JLabel("UDHAYAMART");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 28));

        JPanel right = new JPanel(new FlowLayout());
        right.setOpaque(false);

        JLabel welcome =
                new JLabel("Welcome, " + currentUser.username);
        welcome.setForeground(Color.WHITE);

        JButton cartBtn = button("🛒 CART", null);
        JButton logout = button("LOGOUT", null);

        right.add(welcome);
        right.add(cartBtn);
        right.add(logout);

        head.add(logo, BorderLayout.WEST);
        head.add(right, BorderLayout.EAST);

        main.add(head, BorderLayout.NORTH);

        JPanel filter = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JTextField search = new JTextField(20);
        JButton searchBtn = button("SEARCH", null);

        JComboBox<String> category =
                new JComboBox<>(new String[]{
                        "All Categories", "Electronics",
                        "Fashion", "Accessories"});

        JComboBox<String> price =
                new JComboBox<>(new String[]{
                        "All Prices", "Below ₹1000",
                        "₹1000 - ₹5000", "Above ₹5000"});

        JComboBox<String> sort =
                new JComboBox<>(new String[]{
                        "Default", "Price: Low to High",
                        "Price: High to Low", "Name: A-Z"});

        filter.add(new JLabel("Search:"));
        filter.add(search);
        filter.add(searchBtn);
        filter.add(new JLabel("Category:"));
        filter.add(category);
        filter.add(new JLabel("Price:"));
        filter.add(price);
        filter.add(new JLabel("Sort:"));
        filter.add(sort);

        JPanel productPanel = new JPanel(
                new GridLayout(0, 3, 15, 15));
        productPanel.setBackground(LIGHT);

        JScrollPane scroll = new JScrollPane(productPanel);

        JPanel content = new JPanel(new BorderLayout());
        content.add(filter, BorderLayout.NORTH);
        content.add(scroll, BorderLayout.CENTER);

        main.add(content, BorderLayout.CENTER);

        Runnable refresh = () -> {
            productPanel.removeAll();

            String s = search.getText().toLowerCase();
            String c = category.getSelectedItem().toString();
            String pr = price.getSelectedItem().toString();
            String so = sort.getSelectedItem().toString();

            List<Product> list = new ArrayList<>();

            for (Product p : products) {
                boolean ok = p.name.toLowerCase().contains(s);
                ok &= c.equals("All Categories") || p.category.equals(c);

                if (pr.equals("Below ₹1000"))
                    ok &= p.price < 1000;
                else if (pr.equals("₹1000 - ₹5000"))
                    ok &= p.price >= 1000 && p.price <= 5000;
                else if (pr.equals("Above ₹5000"))
                    ok &= p.price > 5000;

                if (ok) list.add(p);
            }

            if (so.equals("Price: Low to High"))
                list.sort((a, b) -> Double.compare(a.price, b.price));
            else if (so.equals("Price: High to Low"))
                list.sort((a, b) -> Double.compare(b.price, a.price));
            else if (so.equals("Name: A-Z"))
                list.sort((a, b) -> a.name.compareTo(b.name));

            for (Product p : list)
                productPanel.add(productCard(p, f));

            productPanel.revalidate();
            productPanel.repaint();
        };

        searchBtn.addActionListener(e -> refresh.run());
        category.addActionListener(e -> refresh.run());
        price.addActionListener(e -> refresh.run());
        sort.addActionListener(e -> refresh.run());

        cartBtn.addActionListener(e -> cartPage(f));

        logout.addActionListener(e -> {
            f.dispose();
            cart.clear();
            currentUser = null;
            login();
        });

        refresh.run();
        f.add(main);
        f.setVisible(true);
    }

    // ================= PRODUCT CARD =================

    static JPanel productCard(Product p, JFrame parent) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel image = new JLabel("🛍️");
        image.setFont(new Font("Arial", Font.PLAIN, 50));

        JLabel name = new JLabel(p.name);
        name.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel category = new JLabel(p.category);

        JLabel price = new JLabel(
                "₹" + String.format("%.2f", p.price));
        price.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel rating = new JLabel(
                "⭐ " + p.rating + "   |   Stock: " + p.stock);

        JButton add = button("ADD TO CART", GREEN);

        for (JComponent x : new JComponent[]{
                image, name, category, price, rating, add})
            x.setAlignmentX(Component.CENTER_ALIGNMENT);

        add.addActionListener(e -> {
            if (p.stock <= 0) {
                JOptionPane.showMessageDialog(
                        parent, "Product is out of stock!");
                return;
            }

            for (CartItem item : cart) {
                if (item.product.id == p.id) {
                    item.quantity++;
                    JOptionPane.showMessageDialog(
                            parent, p.name + " added to cart!");
                    return;
                }
            }

            cart.add(new CartItem(p, 1));
            JOptionPane.showMessageDialog(
                    parent, p.name + " added to cart!");
        });

        card.add(image);
        card.add(name);
        card.add(category);
        card.add(price);
        card.add(rating);
        card.add(Box.createVerticalStrut(10));
        card.add(add);

        return card;
    }

    // ================= CART =================

    static void cartPage(JFrame parent) {
        JFrame f = frame("UDHAYAMART - Cart", 700, 500);

        JPanel main = new JPanel(new BorderLayout());

        JLabel title = new JLabel("YOUR SHOPPING CART");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        main.add(title, BorderLayout.NORTH);

        JPanel items = new JPanel();
        items.setLayout(new BoxLayout(items, BoxLayout.Y_AXIS));

        double total = 0;

        for (CartItem item : cart) {
            JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));

            JLabel name = new JLabel(
                    item.product.name +
                    "   ₹" + item.product.price +
                    "   Quantity: " + item.quantity);

            JButton remove = button("REMOVE", null);
            remove.setForeground(RED);

            remove.addActionListener(e -> {
                cart.remove(item);
                f.dispose();
                cartPage(parent);
            });

            row.add(name);
            row.add(remove);
            items.add(row);

            total += item.total();
        }

        main.add(new JScrollPane(items), BorderLayout.CENTER);

        JPanel bottom = new JPanel(
                new FlowLayout(FlowLayout.RIGHT));

        JLabel totalLabel = new JLabel(
                "TOTAL: ₹" + String.format("%.2f", total));
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));

        JButton checkout = button("CHECKOUT", GREEN);

        checkout.addActionListener(e -> {
            if (cart.isEmpty()) {
                JOptionPane.showMessageDialog(
                        f, "Your cart is empty!");
                return;
            }

            JOptionPane.showMessageDialog(
                    f,
                    "Order placed successfully!\n" +
                    "Thank you for shopping with UDHAYAMART.");

            cart.clear();
            f.dispose();
        });

        bottom.add(totalLabel);
        bottom.add(checkout);
        main.add(bottom, BorderLayout.SOUTH);

        f.add(main);
        f.setVisible(true);
    }

    // ================= SELLER =================

    static void seller() {
        JFrame f = frame(
                "UDHAYAMART - Seller Dashboard", 900, 600);

        JPanel main = new JPanel(new BorderLayout());

        JPanel head = new JPanel(new BorderLayout());
        head.setBackground(NAVY);

        JLabel title = new JLabel(
                "  UDHAYAMART SELLER DASHBOARD");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JButton logout = button("LOGOUT", null);

        head.add(title, BorderLayout.WEST);
        head.add(logout, BorderLayout.EAST);

        main.add(head, BorderLayout.NORTH);

        JButton add = button("ADD PRODUCT", null);
        JButton update = button("UPDATE PRODUCT", null);
        JButton delete = button("DELETE PRODUCT", null);

        JPanel controls = new JPanel();
        controls.add(add);
        controls.add(update);
        controls.add(delete);

        main.add(controls, BorderLayout.SOUTH);

        String[] columns = {
                "ID", "Name", "Category",
                "Price", "Stock", "Rating"
        };

        Object[][] data = new Object[products.size()][6];

        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            data[i] = new Object[]{
                    p.id, p.name, p.category,
                    p.price, p.stock, p.rating
            };
        }

        JTable table = new JTable(data, columns);
        main.add(new JScrollPane(table), BorderLayout.CENTER);

        add.addActionListener(e -> addProduct(f));

        update.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(
                        f, "Select a product first!");
                return;
            }

            Product p = products.get(row);

            String value = JOptionPane.showInputDialog(
                    f, "Enter new price:", p.price);

            if (value != null) {
                try {
                    p.price = Double.parseDouble(value);
                    f.dispose();
                    seller();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                            f, "Invalid price!");
                }
            }
        });

        delete.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(
                        f, "Select a product first!");
                return;
            }

            products.remove(row);
            f.dispose();
            seller();
        });

        logout.addActionListener(e -> {
            f.dispose();
            currentUser = null;
            login();
        });

        f.add(main);
        f.setVisible(true);
    }

    // ================= ADD PRODUCT =================

    static void addProduct(JFrame parent) {
        JTextField name = new JTextField();
        JTextField category = new JTextField();
        JTextField price = new JTextField();
        JTextField stock = new JTextField();
        JTextField rating = new JTextField();

        JPanel p = new JPanel(new GridLayout(5, 2, 5, 5));

        p.add(new JLabel("Product Name:"));
        p.add(name);
        p.add(new JLabel("Category:"));
        p.add(category);
        p.add(new JLabel("Price:"));
        p.add(price);
        p.add(new JLabel("Stock:"));
        p.add(stock);
        p.add(new JLabel("Rating:"));
        p.add(rating);

        int result = JOptionPane.showConfirmDialog(
                parent, p, "Add Product",
                JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                products.add(new Product(
                        nextId++,
                        name.getText(),
                        category.getText(),
                        Double.parseDouble(price.getText()),
                        Integer.parseInt(stock.getText()),
                        Double.parseDouble(rating.getText())
                ));

                parent.dispose();
                seller();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        parent,
                        "Please enter valid product details!");
            }
        }
    }
}
/*import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
public class UDHAYAMart {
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
    static List<User> users = new ArrayList<>();
    static List<Product> products = new ArrayList<>();
    static List<CartItem> cart = new ArrayList<>();
    static int nextProductId = 7;
    static User currentUser;
    static Color NAVY = new Color(20, 35, 70);
    static Color BLUE = new Color(40, 100, 200);
    static Color LIGHT = new Color(245, 247, 250);
    static Color GREEN = new Color(30, 150, 80);
    static Color RED = new Color(200, 50, 50);
    public static void main(String[] args) {
        loadSampleData();
        SwingUtilities.invokeLater(() -> {
            showLoginPage();
        });
    }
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
    static void showLoginPage() {
        JFrame frame = new JFrame("UDHAYAMART - Login");
        frame.setSize(450, 430);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(LIGHT);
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
        gbc.gridx = 0;
        gbc.gridy = 0;
        form.add(roleLabel, gbc);
        gbc.gridx = 1;
        form.add(roleBox, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        form.add(usernameLabel, gbc);
        gbc.gridx = 1;
        form.add(usernameField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        form.add(passwordLabel, gbc);
        gbc.gridx = 1;
        form.add(passwordField, gbc);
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
        clearButton.addActionListener(e -> {
            usernameField.setText("");
            passwordField.setText("");
        });
        registerButton.addActionListener(e -> {
            frame.dispose();
            showRegisterPage();
        });
        frame.add(main);
        frame.setVisible(true);
    }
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
        back.addActionListener(e -> {
            frame.dispose();
            showLoginPage();
        });
        frame.add(panel);
        frame.setVisible(true);
    }
    static void showShoppingPage() {
        JFrame frame =
                new JFrame("UDHAYAMART - Shopping");
        frame.setSize(1100, 750);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        JPanel main =
                new JPanel(new BorderLayout());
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
        cartButton.addActionListener(
                e -> showCartPage(frame));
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
        add.addActionListener(
                e -> addProductDialog(
                        frame,
                        table));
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
        logout.addActionListener(
                e -> {
                    frame.dispose();
                    currentUser = null;
                    showLoginPage();
                });
        frame.add(main);
        frame.setVisible(true);
    }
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
}*/
