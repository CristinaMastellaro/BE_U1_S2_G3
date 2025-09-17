import com.github.javafaker.Faker;
import entities.Categories;
import entities.Customer;
import entities.Order;
import entities.Product;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static entities.Categories.BABY;

public class Main {
    public static void main(String[] args) {
        Faker randomNames = new Faker();
        Random r = new Random();
        List<Product> products = createListProduct(10);
        System.out.println("Prodotti: " + products);

        // Es 1
        System.out.println("\nQuesti sono i tuoi prodotti appartenenti alla categoria libri e che costano più di 100€: " + es1(products));

        // Es 2
        /*List<Order> orders = createOrders(10);
        System.out.println("\nEcco gli ordini prendendo solo quelli della categoria Baby: " + es2(orders));*/

        // Es 3
        /*List<Product> allProducts = createListProduct(30);
        List<Product> boysProducts = allProducts.stream().filter(product -> product.getCategory() == Categories.BOYS).toList();
        System.out.println("\nProdotti filtrati per avere solo quelli da ragazzo: " + boysProducts);
        boysProducts = boysProducts.stream().map(product ->     {
                    product.setPrice(product.getPrice() - product.getPrice() * 0.1);
                    return product;
                }
        ).toList();
        System.out.println("\nAbbiamo applicato uno sconto ai prodotti per ragazzi: " + boysProducts);*/

        // Es 4
        List<Order> totalOrders = createOrders(300);
        List<Order> myOrder = new ArrayList<>();
        myOrder.add(
                new Order(LocalDate.of(2021, 3, 1), createListProduct(5), new Customer("Gino", 2))
        );

        List<Order> filtredOrders = totalOrders.stream().filter(order -> order.getCustomer().getTier() == 2 && order.getOrderDate().isBefore(LocalDate.of(2021, 4, 1)) && order.getOrderDate().isAfter(LocalDate.of(2021, 2, 1))).toList();

        List<Product> onlyProducts = new ArrayList<>();
        filtredOrders.forEach(order ->
                onlyProducts.addAll(order.getProducts())
        );
        System.out.println("\nLista di prodotti che rispettano i criteri sui loro acquirenti: " + onlyProducts);

    }

    public static List<Product> createListProduct(int numProducts) {
        Faker randomNames = new Faker();
        Random r = new Random();

        List<Product> products = new ArrayList<>();
        for (int i = 0; i < numProducts; i++) {
            if (i % 3 == 0)
                products.add(new Product(randomNames.book().title(), Categories.BOOKS, Math.floor(r.nextDouble(1, 300) * 100) / 100));
            else if (i % 4 == 0)
                products.add(new Product(randomNames.dragonBall().character(), Categories.BOYS, Math.floor(r.nextDouble(1, 2000) * 100) / 100));
            else if (i % 5 == 0)
                products.add(new Product(randomNames.dog().name(), BABY, Math.floor(r.nextDouble(1, 1500) * 100) / 100));
            else
                products.add(new Product(randomNames.funnyName().name(), Categories.BEAUTY, Math.floor(r.nextDouble(1, 250) * 100) / 100));
        }
        return products;
    }

    public static List<Order> createOrders(int numOrderes) {
        Faker randomNames = new Faker();
        Random r = new Random();
        List<Order> orders = new ArrayList<>();
        for (int i = 0; i < numOrderes; i++) {
            LocalDate date = LocalDate.now().minusDays(r.nextInt(1400, 2000));
            orders.add(
                    new Order(date, createListProduct(10), new Customer(randomNames.artist().name(), r.nextInt(1, 5))));
        }
        return orders;
    }

    public static List<Product> es1(List<Product> list) {
        return list.stream().filter(product -> product.getCategory() == Categories.BOOKS && product.getPrice() > 100).toList();
    }

    public static List<Order> es2(List<Order> list) {
        List<Order> ordersWithOnlyBabies = new ArrayList<>();
        for (Order order : list) {
            List<Product> products = order.getProducts();
            List<Product> filteredProducts = products.stream().filter(product -> product.getCategory() == Categories.BABY).toList();
            order.setProducts(filteredProducts);
            ordersWithOnlyBabies.add(order);
        }
        return ordersWithOnlyBabies;
    }
}
