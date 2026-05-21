
public class Order {
	private int id;
	private String customerName;
	private String category;
	private double amount;
	Status status;
	
	public Order(int id, String customerName, String category, double amount, Status status) {
		this.id = id;
		this.customerName = customerName;
		this.category = category;
		this.amount = amount;
		this.status = status;
	}
	
	public int getId() {
		return id;
	}
	
	public String getCategory() {
		return category;
	}
	
	public String getCustomerName() {
		return customerName;
	}
	
	public double getAmount() {
		return amount;
	}
}
