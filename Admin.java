import java.time.LocalDate;

public class Admin extends User{
    public Admin(){
        this("Unknown", LocalDate.now().getYear(), LocalDate.now().getMonthValue(),LocalDate.now().getDayOfMonth());
    }

    public Admin(String name, int year, int month, int date){
        super(name,year,month,date);
    }

    public int getAge(){
        return LocalDate.now().getYear() - this.dob.getYear();
    }

    /* NEW OVERRIDE */

    @Override
    public String getBirthdayGreeting(){
        if(isBirthday()){
            return super.getBirthdayGreeting() + " You are " + getAge() + " years old!";
        }
        else{
            return super.getBirthdayGreeting();
        }
    }



    @Override
    public String getInfo(){
        return super.getInfo() + " | User type: admin";
    }

    public String getInfo(boolean full){
        if(full){
            return this.getInfo() + " " + LocalDate.now();
        }
        else{
            return "Name: " + this.name;
        }
    }
}