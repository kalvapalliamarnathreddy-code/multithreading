class customer extends Thread {
    String cname;
    String caddress;

    customer(String cname, String caddress) {
        this.cname = cname;
        this.caddress = caddress;
    }
    public void run() {
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println(cname + " your order is confirmed");
        System.out.println("Customer address: " + caddress);
    }
}
class order extends Thread {
    String orderID;
    String item;
    double price;
    order(String orderID, String item, double price) {
        this.orderID = orderID;
        this.item = item;
        this.price = price;
    }
    public void run() {
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("Your order ID is " + orderID);
        System.out.println("Your order is getting ready: " + item);
        System.out.println("Price of the order is " + price);
    }
}
class deliverypartner extends Thread {
    String named1;
    long phonenumber;
    deliverypartner(String named1, long phonenumber) {
        this.named1 = named1;
        this.phonenumber = phonenumber;
    }
    public void run() {
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("Name of delivery guy is " + named1);
        System.out.println("Contact number is " + phonenumber);
    }
}
public class swiggy {
    public static void main(String[] args) {
        customer obj = new customer("Hamsa", "Bengaluru");
        order obj1 = new order("1234567", "Bisibelebath", 120);
        deliverypartner obj2 = new deliverypartner("Ajay", 1234567890L);
        obj.start();
        obj1.start();
        obj2.start();
    }
}