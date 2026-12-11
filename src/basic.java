class  one extends Thread
{
    public void run()
    {
        for (int i =0;i<4;i++) {
            System.out.println("one task");
            try {
                Thread.sleep(7000);
            }
            catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
class  two extends Thread
{
    public void run()
    {
        for (int i =0;i<4;i++){
            System.out.println("two task");
            try {
                Thread.sleep(7000);
            }
            catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
public class basic {
    public static void main(String[] args) {
        Thread obj=new one();
        Thread oj1 =new two();
        obj.start();
        try {
            Thread.sleep(7000);
        }
        catch (Exception e) {
            System.out.println(e);
        }
        oj1.start();
        try {
            Thread.sleep(7000);
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
