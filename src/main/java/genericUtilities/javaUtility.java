package genericUtilities;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class javaUtility {
 public int getRandomNumber() 
 { 
	 Random random=new Random();
	 int randomcount = random.nextInt(1000); 
	 return randomcount; 
	 } 
 public char randomAlphabets() 
 { 
	 char letter;
	 Random rand = new Random(); 
	 if (rand.nextBoolean()) 
	 { 
		 letter = (char) ('a' + rand.nextInt(26)); 
		 
	 } 
 else { 
	 letter = (char) ('A' + rand.nextInt(26));
	 } 
	 return letter; 
 } 

 public String getCurrentDate() 
 {
	 Date date=new Date(); 
	 SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
	 String currentDate = sim.format(date); 
	 return currentDate; } 
 public String togetRequiredDate(int days)
 { 
	 Date date=new Date();
 SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
 sim.format(date); Calendar cal = sim.getCalendar(); 
 cal.add(Calendar.DAY_OF_MONTH,days); 
 String daterequired = sim.format(cal.getTime());
 return daterequired; 
 }

}
