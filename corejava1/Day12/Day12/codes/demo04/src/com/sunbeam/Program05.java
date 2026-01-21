package com.sunbeam;


enum Weekday{
	MONDAY(){ // class 
		public String toString() {
			return "Monday";
		}
	},
	TUESDAY(){
		public String toString() {
			return "Tuesday";
		}
	},
	WEDNESDAY(){
		public String toString() {
			return "Wednesday";
		}
	},
	THURSDAY(){
		public String toString() {
			return "Thursday";
		}
	},
	FRIDAY(){
		public String toString() {
			return "Friday";
		}
	},
}

public class Program05 {

	public static void main(String[] args) {
		for (Weekday day : Weekday.values()) {
			System.out.println(day.ordinal()+ " ---- "+day.name()+" --- "+day.toString());
		}

	}

}
