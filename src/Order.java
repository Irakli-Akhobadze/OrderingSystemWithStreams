
public class Order {
	private int id;
	private String customerName;
	private String category;
	private double amount;
	private Status status;
	
	public Order(int id, String customerName, String category, double amount, Status status) {
		this.id = id;
		this.customerName = customerName;
		this.category = category;
		this.amount = amount;
		this.status = status;
	}
}
