import java.time.LocalDate;

public class User{
    protected String name;   // #name: String
    protected LocalDate dob; // #dob LocalDate

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public LocalDate getDob() {
        return dob;
    }

    public void setDob(int year, int month, int date) {
        if(LocalDate.of(year,month,date).isAfter(LocalDate.now())){
            this.dob = LocalDate.now();
        }
        else{
            this.dob = LocalDate.of(year,month,date);
        }
    }

    public User(){
        this("Unknown",LocalDate.now().getYear(), LocalDate.now().getMonthValue(),LocalDate.now().getDayOfMonth());
    }

    public User(String name, int year, int month, int date){
        this.setName(name);
        this.setDob(year,month,date);
    }

    public boolean isBirthday(){
        return dob.getMonthValue() == LocalDate.now().getMonthValue() && dob.getDayOfMonth() == LocalDate.now().getDayOfMonth();
    }





    public String getBirthdayGreeting(){
        if(isBirthday()){
            return "Happy Birthday " + this.name + "!";
        }
        else{
            return "It is not " + this.name + "'s birthday today.";
        }
    }

    public String getInfo(){
        return "Name: " + this.name + ", DOB: " + this.dob;
    }
}