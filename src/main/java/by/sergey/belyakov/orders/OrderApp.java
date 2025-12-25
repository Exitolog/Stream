package by.sergey.belyakov.orders;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.List.of;
import static java.util.Map.Entry.comparingByValue;

/**
 * Hello world!
 *
 */
public class OrderApp
{
    public static void main( String[] args ) {

        List<Order> orders = List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0),
                new Order("Playstation", 1200.0),
                new Order("XBOX", 990.0),
                new Order("Playstation", 800.0),
                new Order("Dyson", 600.0));


//        Группируйте заказы по продуктам.
//        Для каждого продукта найдите общую стоимость всех заказов.
       orders.stream()
                .collect(Collectors.groupingBy(Order::getProduct, Collectors.summingDouble(Order::getCost)))
//        Отсортируйте продукты по убыванию общей стоимости
                .entrySet().stream().sorted(Map.Entry.<String, Double>comparingByValue().reversed())
//        Выберите три самых дорогих продукта.
                .limit(3)
//        Выведите результат: список трех самых дорогих продуктов и их общая стоимость.
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (a, b) -> a, LinkedHashMap::new))
                .entrySet().forEach(System.out::println);
    }
}
