public class Medicine {
    private int id;
    private String name;
    private String company;
    private double price;
    private int quantity;

    public Medicine(int id, String name, String company, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.company = company;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCompany() {
        return company;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Company: " + company +
                ", Price: " + price +
                ", Quantity: " + quantity;
    }
}