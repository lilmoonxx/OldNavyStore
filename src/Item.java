public class Item {
	
	private int id;
	private String category;
	private String type;
	private String brand;
	private int quantity;
	private double price;
	
	
	public Item(int id, String category, String type, String brand, int quantity, double price) {
		
		this.id = id;
		this.category = category;
		this.type = type;
		this.brand = brand;
		this.quantity = quantity;
		this.price = price;
		
		
		
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getCategory() {
		return category;
	}


	public void setCategory(String category) {
		this.category = category;
	}


	public String getType() {
		return type;
	}


	public void setType(String type) {
		this.type = type;
	}


	public String getBrand() {
		return brand;
	}


	public void setBrand(String brand) {
		this.brand = brand;
	}


	public int getQuantity() {
		return quantity;
	}


	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}


	public double getPrice() {
		return price;
	}


	public void setPrice(double price) {
		this.price = price;
	}


	@Override
	public String toString() {
		return "ID: "+ id + ", Category=" + category + ", Type=" + type + ", Brand=" + brand + ", Quantity="
				+ quantity + ", Price=" + price + "\n";
	}
	
	

}