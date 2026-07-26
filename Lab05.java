import java.time.LocalDate;

void main(){
    User usr1 = new User();
    User usr2 = new User("Sylvester",1946,7,6);
    User bob = new User("Bob",2027,8,30); // Invalid Date of Birth
    User john = new User("John",1954,2,18); // Valid Date of Birth
    Admin nicolas = new Admin("Nicolas",1964,1,7);

    User james = new User("James",LocalDate.now().getYear()-1,LocalDate.now().getMonthValue(),LocalDate.now().getDayOfMonth());
    Admin bond = new Admin("Bond",LocalDate.now().getYear()-1,LocalDate.now().getMonthValue(),LocalDate.now().getDayOfMonth());

    System.out.println(usr1.getInfo());
    System.out.println(usr2.getInfo());
    System.out.println(bob.getInfo());
    System.out.println(john.getInfo());
    System.out.println(nicolas.getInfo());
    System.out.println(nicolas.getInfo(true));
    System.out.println(nicolas.getInfo(false));

    System.out.println(james.isBirthday());
    System.out.println(bond.isBirthday());

    System.out.println(james.getBirthdayGreeting()); // Today's Birthday
    System.out.println(bond.getBirthdayGreeting()); // Today's Birthday
    System.out.println(nicolas.getBirthdayGreeting()); // Not Today's Birthday
}