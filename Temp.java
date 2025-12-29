package employeeApp;
import java.util.Comparator;
import java.util.PriorityQueue;
class Student12 implements Comparable<Student12>{
  String name;
  int marks;
  Student12(String name,int marks){
	  this.name=name;
	  this.marks=marks;
  }
	public int compareTo(Student12 o1) {
return this.marks-o1.marks;
	}
	public String toString() {
		return name+" : "+marks;
	}
}
public class Temp {
  public static void main(String[] args) {
   PriorityQueue<Student12> pq=new PriorityQueue<>(Comparator.reverseOrder());
   pq.add(new Student12("Umesh",12));
   pq.add(new Student12("Umesh",19));
   pq.add(new Student12("Umesh",2));
   pq.add(new Student12("Umesh",122));
   for (Student12 s:pq) {
	   System.out.println(s);
       }
     }
  }
  

