class  one1 implements Runnable
{
    public void run()
    {
        for (int i =0;i<4;i++) {
            System.out.println("one task");
            try {
                Thread.sleep(3000);
            }
            catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
class  two2 implements Runnable
{
    public void run()
    {
        for (int i =0;i<4;i++){
            System.out.println("two task");
            try {
                Thread.sleep(3000);
            }
            catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
public class useinterface {
    public static void main(String[] args) {
        one1 obj=new one1();
        two2 oj1 =new two2();
        Thread t1 = new Thread(obj);
        Thread t2 = new Thread(oj1);
        t1.start();
        t2.start();
        try {
            Thread.sleep(3000);
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
