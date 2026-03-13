import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {


        User User1 = new User("Morena", "SpringBoot",2);
        User User2 = new User("C#",".Net",3);
        System.out.println(User2.name + User2.surname + User2.pin);

        if (User1.equals(User1)){
            System.out.println("Success");
        } else {
            System.out.println("Invalid Credentials");
        }
        String result;
        if(User2.equals(User2)){
            System.out.println( result = User2.name + User2.surname);
        }
        System.out.println("The Owner Is: " + User.NewUser());
        System.out.println("Year Account Opened: "+ User.YearAccountOpened());
        System.out.println("Date:  "  + LocalDateTime.now());


    }
}