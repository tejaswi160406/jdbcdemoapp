package jdbcDemoAp;

public class Student {
	int sid;
	 String sname;
	 String sdept;
	 
	 public Student(int id, String name, String dept)
	 {
	  this.sid = id;
	  this.sname = name;
	  this.sdept = dept;
	 }
	 public int getId() {
	  return sid;
	 }
	 public void setId(int id) {
	  this.sid = id;
	 }
	 public String getName() {
	  return sname;
	 }
	 public void setName(String name) {
	  this.sname = name;
	 }
	 public String getDept() {
	  return sdept;
	 }
	 public void setDept(String dept) {
	  this.sdept = dept;
	 }
	}

