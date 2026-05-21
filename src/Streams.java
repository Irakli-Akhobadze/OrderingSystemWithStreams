import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Streams {

	public static void main(String[] args) {
		List<Order> orders = List.of(
		new Order(1, "Gio", "Tech", 1000, Status.COMPLETED),
        new Order(2, "Gio", "Books", 100, Status.COMPLETED),
        new Order(3, "Nino", "Tech", 500, Status.COMPLETED),
        new Order(4, "Nino", "Food", 200, Status.PENDING)
        );
		
		Predicate<Order> isCompleted = order -> order.status == Status.COMPLETED;
		
		List<Order> completed = orders.stream()
		        .filter(o -> o.status == Status.COMPLETED)
		        .toList();

		
		List<String> users = completed.stream()
		        .map(Order::getCustomerName)
		        .distinct()
		        .toList();

		for (String name : users) {

		    List<Order> userOrders = completed.stream()
		            .filter(o -> o.getCustomerName().equals(name))
		            .toList();

		    long count = userOrders.size();

		    double total = userOrders.stream()
		            .mapToDouble(Order::getAmount)
		            .sum();

		    String topCategory = "UNKNOWN";
		    long max = 0;

		    for (Order o : userOrders) {

		        String cat = o.getCategory();

		        long c = userOrders.stream()
		                .filter(x -> x.getCategory().equals(cat))
		                .count();

		        if (c > max) {
		            max = c;
		            topCategory = cat;
		        }
		    }

		    System.out.println(name + " orders: " + count + " total: " + total + " topCategory: " + topCategory);
		
		}
	}
	
}
