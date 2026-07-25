import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LoaclDateTime;
import java.time.period;
import java.Time.format.Date.TimeFormatter;
impoortjava.util.Scanner;
class prg8{
public static void main(String args[]){

LocalDate da = LocalDate.now();
System.out.println("current date: "+da);
LocalTime curr = LocalDate.now();
System.out.prinltn("current time: "+curr);
Scanner sc = new scanner(System.in);
System.out.println("Enter DOB(DD-MM-YYYY HH:MM)");
DateTimeFormatter formatter = DateTimeFormatter.ofpattern("DD-MM-YYYY HH:MM");
LoaclDateTime dt = LoaclDateTime.parse(sc.nextLine(),formatter);
System.out.println("Date of Birth: "+dt);
period age = period.between(dt.toLocalDate.da);
System.out.println("Age: "+age.getYears()+"Years"+age.getMonths()+"Months"+age.getYears()+"Days");

}
}

