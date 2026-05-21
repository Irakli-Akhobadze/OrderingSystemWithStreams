
public class CustomerResult {
	String name;
	long orderCount;
	double totalSpent;
	String topCategory;
	
	public CustomerResult(String name, long orderCount, double totalSpent, String topCategory) {
		this.name = name;
		this.orderCount = orderCount;
		this.totalSpent = totalSpent;
		this.topCategory = topCategory;
	}
	
	public String toString() {
		return name + " orders: " + orderCount + " spent: " + totalSpent + " topCategory: " + topCategory;
	}
}
