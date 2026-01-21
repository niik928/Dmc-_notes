import java.util.Calendar;

public class Program07 {

	public static void main(String[] args) {
		 int day,month,year; 
		 Calendar c = Calendar.getInstance();
		 day = c.get(Calendar.DATE); 
		 month = c.get(Calendar.MONTH) + 1; 
		 year = c.get(Calendar.YEAR); 
		 
		 System.out.println(day + " / " + month + " / " + year);

	}

}
