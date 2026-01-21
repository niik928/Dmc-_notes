
import java.util.Calendar;

class Date {
	private int day; // default 0 
	private int month;//default 0
	private int year;//default 0

	// this = dt1
	public Date() {
		System.out.println("Parameter less ctor called ");
		Calendar c = Calendar.getInstance();
		this.day = c.get(Calendar.DATE);
		this.month = c.get(Calendar.MONTH) + 1;
		this.year = c.get(Calendar.YEAR);
	}
	
	//this = birthdate
	public Date(int day , int month , int year) {
		System.out.println("Parameterized ctor called ");
		this.day = day; 
		this.month = month; 
		this.year = year; 
	}
	
	//this = birthdate
	public void printRecord() { // Instance method
		System.out.println(day + " / " + month + " / " + year);
	}

}

public class Program06 {

	public static void main(String[] args) {

		Date dt1 = new Date();
		dt1.printRecord();//dt1.printRecord(dt1);
		
		Date birthdate = new Date(1,1,2000);  
		birthdate.printRecord();//Message passing  / birthdate.printRecord(birthdate);
		  
		Date dt3 = new Date(); 
		dt3.printRecord(); //Message passing 
	}

}


/*

				Date dt1 = new Date( ); 
				Date dt2 = new Date( ); 
				Date dt3 = new Date( ); 


*/ 
