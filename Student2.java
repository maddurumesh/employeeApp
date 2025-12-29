package employeeApp;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Teacher{  
	 String stName;
		double marks;
		int stId;
		Teacher(String stName,double marks,int stId){
			this.stName=stName;
			this.marks=marks;
			this.stId=stId;
			
		}
		public String toString() {
			return "Student Name = : " + this.marks+ ":Student Marks = : "+ this.marks +":Student id = : " +this.stId;
					
		}
}

public class Student2 {
	
	public static void main(String[] args) {
		List l=new ArrayList();
		
	   Boolean  B = l.add( new  Teacher("Umesh",100,101));
	     l.add( new Teacher("Mahesh",34,102));
		 l.add (new Teacher("Ashok",26,103));
       Iterator itr=l.iterator();
       while(itr.hasNext()) {
    	  System.out.println(itr.next());
    	 
       }
       
	}

}
