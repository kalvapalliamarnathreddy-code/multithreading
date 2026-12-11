class company extends Thread {
    String companyName;
    String companyType;
    String companyPhone;
    String companyAddress;
    company(String companyName, String companyType, String companyPhone, String companyAddress) {
        this.companyName = companyName;
        this.companyType = companyType;
        this.companyPhone = companyPhone;
        this.companyAddress = companyAddress;
    }
    public void run() {
        System.out.println("Company Name: " + companyName);
        System.out.println("Company Type: " + companyType);
        System.out.println("Company Phone: " + companyPhone);
        System.out.println("Company Address: " + companyAddress);
    }
}
class job extends Thread {
    String jobName;
    String jobid;
    String experience;
    job(String jobName, String jobid, String experience) {
        this.jobName = jobName;
        this.jobid = jobid;
        this.experience = experience;
    }
    public void run() {
        System.out.println("Job Name: " + jobName);
        System.out.println("Job ID: " + jobid);
        System.out.println("Required Experience: " + experience);
    }
}
class applicants extends Thread {
    String name;
    String Qualification;
    String empexperience;
    applicants(String name, String Qualification, String empexperience) {
        this.name = name;
        this.Qualification = Qualification;
        this.empexperience = empexperience;
    }
    public void run() {
        System.out.println("Applicants Name: " + name);
        System.out.println("Applicants Qualification: " + Qualification);
        System.out.println("Applicants Emp Experience: " + empexperience);
    }
}
public class interfacethread {
    public static void main(String[] args) {
        company comp = new company("TATA", "IT Consultancy", "1234567890", "Bengaluru");
        job job = new job("Java Developer", "JAVA171717", "0-7");
        applicants appl = new applicants("HAMSA", "B.E", "0");
        comp.start();
        try {
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println(e);
        }
        job.start();
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println(e);
        }
        appl.start();
    }
}
