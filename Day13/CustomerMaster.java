import java.util.*;

class Customer{
    private String name;
    private String email;

    public Customer(String name,String email){
        this.name=name;
        this.email=email.trim().toLowerCase();
    }
    public String getEmail() {
        return email;
    }

    @Override
    public boolean equals(Object obj) {
        if (this==obj)
            return true;
        if (!(obj instanceof Customer))
            return false;

        Customer other=(Customer) obj;
        return email.equals(other.email);
    }

    @Override
    public int hashCode(){
        return email.hashCode();
    }

    @Override
    public String toString(){
        return "Customer{name='"+name+"', email='"+email+"'}";
    }
}

record CustomerRecord(String name, String email){}

interface Notifier{

    void send(String message);

    default void showStatus(){
        System.out.println("Notification service is ready");
    }

    static void validateMessage(String message){
        if(message==null||message.isEmpty()){
            System.out.println("Invalid message");
        }
        else{
            System.out.println("Message is valid");
        }
    }
}

class EmailNotifier implements Notifier{
    public void send(String message){
        System.out.println("Email sent: "+message);
    }
}

class SmsNotifier implements Notifier{
    public void send(String message){
        System.out.println("SMS sent: "+message);
    }
}

interface VerifiedCustomer{}

@FunctionalInterface
interface CustomerCheck{
    boolean check(Customer customer);
}

public class CustomerMaster{

    public static void main(String[] args){

        System.out.println("TASK 1: CUSTOMER DUPLICATES");
        Customer c1=new Customer("Arun", "ARUN@gmail.com");
        Customer c2=new Customer("Arun Kumar", "arun@gmail.com");
        Customer c3=new Customer("Priya", "priya@gmail.com");

        HashSet<Customer> customers=new HashSet<>();

        customers.add(c1);
        customers.add(c2);
        customers.add(c3);

        System.out.println("Unique customers: "+customers.size());

        for (Customer c:customers){
            System.out.println(c);
        }

        System.out.println("\nTASK 2: RECORD");

        CustomerRecord r1=new CustomerRecord("Arun", "arun@gmail.com");

        CustomerRecord r2=new CustomerRecord("Arun", "arun@gmail.com");

        System.out.println(r1);
        System.out.println("Records equal: "+r1.equals(r2));
        System.out.println("Record hashCode: "+r1.hashCode());


        System.out.println("\nTASK 3: STRING API");

        String fullName="Arun Kumar";

        String cleaned=fullName.trim();
        String lower=cleaned.toLowerCase();

        String[] names=cleaned.split(" ");

        String phone="9876543210";
        String masked="XXXXXX" + phone.substring(6);

        System.out.println("Original: " + fullName);
        System.out.println("Cleaned: " + cleaned);
        System.out.println("Lowercase: " + lower);
        System.out.println("First name: " + names[0]);
        System.out.println("Last name: " + names[1]);
        System.out.println("Masked phone: " + masked);

        String str="Hello";
        str.concat(" World");

        System.out.println("After concat: "+str);

        str = str.concat(" World");
        System.out.println("After reassignment: "+str);

        String s1="Java";
        String s2="Java";
        String s3=new String("Java");

        System.out.println("s1==s2: "+(s1==s2));
        System.out.println("s1==s3: "+(s1==s3));
        System.out.println("s1.equals(s3): " + s1.equals(s3));

        StringBuilder sb=new StringBuilder("Hello");
        sb.append(" Java");
        System.out.println("StringBuilder: "+sb);

        StringBuffer buffer =new StringBuffer("Hello");
        buffer.append(" World");
        System.out.println("StringBuffer: " + buffer);

        System.out.println("\nTASK 4: NOTIFIER");

        Notifier email=new EmailNotifier();
        Notifier sms=new SmsNotifier();

        email.send("Welcome Arun");
        email.showStatus();

        sms.send("Your OTP is 1234");

        Notifier.validateMessage("Hello");
        System.out.println("\nTASK 5: MARKER AND FUNCTIONAL");

        CustomerCheck check=customer->customer.getEmail().endsWith("@gmail.com");

        System.out.println("Valid customer: "+check.check(c1));

    }
}
