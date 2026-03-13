public class User {
    String name, surname;
    int pin;
    private int IdNo;

    User(String name, String surname, int pin) {
        this.name = name;
        this.surname = surname;
        this.pin = pin;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPin() {
        return pin;
    }

    public void setIdNo(int idNo) {
        IdNo = idNo;
    }

   static String NewUser() {
        String User3 = "Morena";
        return  User3;
    }

    static int YearAccountOpened(){
        int Year = 2026;
        return Year;
    }

}


