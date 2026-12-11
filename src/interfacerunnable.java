class theaters implements Runnable {
    String Theatername;
    String Theaterlocation;
    String Theatertype;
    theaters(String Theatername, String Theaterlocation, String Theatertype) {
        this.Theatername = Theatername;
        this.Theaterlocation = Theaterlocation;
        this.Theatertype = Theatertype;
    }
    public void run() {
        System.out.println("Name of Theatre: " + Theatername);
        System.out.println("Location of Theatre: " + Theaterlocation);
        System.out.println("Type of Theatre: " + Theatertype);
    }
}
class movies implements Runnable {
    String MovieName;
    String MovieType;
    double Movieduration;
    movies(String MovieName, String MovieType, double Movieduration) {
        this.MovieName = MovieName;
        this.MovieType = MovieType;
        this.Movieduration = Movieduration;
    }
    public void run() {
        System.out.println("Name of Movie: " + MovieName);
        System.out.println("Type of Movie: " + MovieType);
        System.out.println("Duration of Movie: " + Movieduration);
    }
}
class audience implements Runnable {
    String AudienceName;
    int Audienceage;
    audience(String AudienceName, int Audienceage) {
        this.AudienceName = AudienceName;
        this.Audienceage = Audienceage;
    }
    public void run() {
        System.out.println("Name of Audience: " + AudienceName);
        System.out.println("Age of Audience: " + Audienceage);
    }
}
class snacks implements Runnable {
    String SnacksName;
    int Snacksquantity;
    double Snacksprice;
    snacks(String SnacksName, int Snacksquantity, double Snacksprice) {
        this.SnacksName = SnacksName;
        this.Snacksquantity = Snacksquantity;
        this.Snacksprice = Snacksprice;
    }
    public void run() {
        System.out.println("Name of Snacks: " + SnacksName);
        System.out.println("Quantity of Snacks: " + Snacksquantity);
        System.out.println("Price of Snacks: " + Snacksprice);
    }
}
public class interfacerunnable {
    public static void main(String[] args) {
        theaters T = new theaters("GowriShankar Theatre", "Vijayapura", "PVR");
        movies M = new movies("Ulidavaru Kandanthe", "Cult", 2.34);
        audience A = new audience("Hamsa", 21);
        snacks S = new snacks("Ice Cream", 4, 200.0);
        Thread th1 = new Thread(T);
        Thread th2 = new Thread(M);
        Thread th3 = new Thread(A);
        Thread th4 = new Thread(S);
        th1.start();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        th2.start();
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        th3.start();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        th4.start();
        try {
            Thread.sleep(8000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

