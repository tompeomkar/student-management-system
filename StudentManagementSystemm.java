import java.util.Scanner;
import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;

class Student
{
	private int rollno;
	private String name;
	private double marks;
	private String course;
	
	public Student(int rn, String na, String cou, double ma)
	{
		this.rollno=rn;
		this.name=na;
		this.marks=ma;
		this.course=cou;
	}
	
	//getter
	public String getName()
	{
		return name;
	}
	
	public int getRollno()
	{
		return rollno;
	}
	
	public String getCourse()
	{
		return course;
	}
	
	public double getMarks()
	{
		return marks;
	}
	
	//setter
	
	public void setName(String name)
	{
		this.name=name;
	}
	
	public void setCourse(String course)
	{
		this.course=course;
	}
	
	public void setRollno(int rollno)
	{
		this.rollno=rollno;
	}
	
	public void setMarks(double marks)
	{
		this.marks=marks;
	}
	
	@Override
	public String toString()
	{
		return "Rollno:" + rollno + ", Name:" + name + ", Course:" + course + ", Marks:" + marks;
	}
	 
	@Override
	public boolean equals(Object obj)
	{
		if(this==obj)
			return true;
		
		if(!(obj instanceof Student))
			return false;
		
		Student st = (Student) obj;
		
		return this.rollno==st.rollno;
			
	}
	
	@Override
	public int hashCode()
	{
		return Integer.hashCode(rollno);
	}
	
}

class StudentManagementSystemm
{
	static List <Student> st = new LinkedList<>();
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		do
		{
			System.out.println("\n\n\n========================================");
			System.out.println("        STUDENT MANAGEMENT SYSTEM       ");
			System.out.println("========================================");
			
			System.out.println("\n1. Add Student");
			System.out.println("2. Add student At Position");
			System.out.println("3. Display All Students");
			System.out.println("4. Search Student");
			System.out.println("5. Update Student");
			System.out.println("6. Delete Student");
			System.out.println("7. Remove Student By Course");
			System.out.println("8. Display Number Of Students");
			System.out.println("9. Check Empty");
			System.out.println("10. Clear All Students");
			System.out.println("0. Exit");
			
			System.out.println("\nEnter your choice:");
			int choice = sc.nextInt();
			
			switch(choice)
			{
				case 1:
				{
					addStudent(sc);
					break;
				}
				
				case 2:
				{
					addStudentAtPosition(sc);
					break;
				}
				
				case 3:
				{
					display();
					break;
				}
				
				case 4:
				{
					if(!st.isEmpty())
					{
						searchStudent(sc);
					}
					else
					{
						System.out.println("\nList is empty..\n");
					}
					
					break;
				}
				
				case 5:
				{
					if(!st.isEmpty())
					{
						updateStudent(sc);
					}
					else
					{
						System.out.println("\nList is empty..\n");
					}
					
					break;
				}
				
				case 6:
				{
					if(!st.isEmpty())
					{
						removeStudent(sc);
					}
					else
					{
						System.out.println("\nList is empty..\n");
					}
					
					break;
				}
				
				case 7:
				{
					if(!st.isEmpty())
					{
						removeStudentByCourse(sc);
					}
					else
					{
						System.out.println("\nList is empty..\n");
					}
					
					break;
				}
				
				case 8:
				{
					if(!st.isEmpty())
					{
						System.out.println("\nTotal Students : " + st.size());
					}
					else
					{
						System.out.println("\nList is empty..\n");
					}
					
					break;
				}
				
				case 9:
				{
					System.out.println("\nIs Student List Empty : " + st.isEmpty());
					
					break;
				}
				
				case 10:
				{
					if(!st.isEmpty())
					{
						st.clear();
						System.out.println("\nAll Students removed successfully...");
					}
					else
					{
						System.out.println("\nList is empty..\n");
					}
					
					break;
				}
				
				case 0:
				{
					System.exit(1);
				}
				
				default:
				{
					System.out.println("\n\nInvalid choice\ntry again...\n\n");
				}
			}
		}
		while (true);
	}
	
	static void addStudent(Scanner sc)
	{
		System.out.println("\nEnter rollno:");
		int rollno = sc.nextInt();
		
		sc.nextLine();
		
		System.out.println("Enter name:");
		String name = sc.nextLine();
		
		System.out.println("Enter course:");
		String course = sc.nextLine();
		
		System.out.println("Enter marks:");
		double marks = sc.nextDouble();
		
		Student s = new Student(rollno,name,course,marks);
		
		boolean flag = false;
	
		for(Student stu : st)
		{
			if(stu.getName().equals(name) && stu.getRollno() == rollno)
			{
				flag = true;
				break;
			}
		}
		
		//check student copy
		if(flag)
		{
			System.out.println("\nCan't add,Already exist!!!");
		}
		else
		{
		    st.add(s);
			System.out.println("\nStudent added successfully...");	
		}
		
	}
	
	static void addStudentAtPosition(Scanner sc)
	{
		System.out.println("\nEnter position:");
		int p = sc.nextInt();
		
		System.out.println("\nEnter rollno:");
		int rollno = sc.nextInt();
		
		sc.nextLine();
		
		System.out.println("Enter name:");
		String name = sc.nextLine();
		
		System.out.println("Enter course:");
		String course = sc.nextLine();
		
		System.out.println("Enter marks:");
		double marks = sc.nextDouble();
		
		Student s = new Student(rollno,name,course,marks);
		
		boolean flag = false;
	
		for(Student stu : st)
		{
			if(stu.getName().equals(name) && stu.getRollno() == rollno)
			{
				flag = true;
				break;
			}
		}
		
		//check student copy
		if(flag)
		{
			System.out.println("\nCan't add,Already exist!!!");
		}
		else if(p >= 0 && p <= st.size())
		{
			st.add(p,s);
		
			System.out.println("\nStudent added on " + p + " position successfully...");
		}
		else
		{
			System.out.println("\nInvalid position...\n");
		}
		
		
	}
	
	static void display()
	{
		if(st.isEmpty())
		{
			System.out.println("\n\nThere is no any student in list...");
		}
		else
		{
			System.out.println("\n----- STUDENT LIST -----");
			
			for(Student s : st)
			{
				System.out.println(s);
			}
		}
	}
	
	static void searchStudent(Scanner sc)
	{
		System.out.println("\nEnter rollno : ");
		int rollno = sc.nextInt();
		
		Student serchStudent = new Student(rollno,"","",0);
		
		int index = st.indexOf(serchStudent);
		
		if(index != -1)
		{
			System.out.println("\nStudent found at index " + index);
			System.out.println(st.get(index));
		}
		else
		{
			System.out.println("\nStudent does not exist.\n");
		}
	}
	
	static void updateStudent(Scanner sc)
	{
		System.out.println("\nEnter rollno : ");
		int rollno = sc.nextInt();
		
		Student serchStudent = new Student(rollno,"","",0);
		
		int index = st.indexOf(serchStudent);
		
		if(index == -1)
		{
			System.out.println("\nStudent does not exist.\n");
			return;
		}
		
		Student oldStudentv= st.get(index);
		
		System.out.println("\nEnter new rollno:");
		rollno = sc.nextInt();
		
		sc.nextLine();
		
		System.out.println("Enter new name:");
		String name = sc.nextLine();
		
		System.out.println("Enter new course:");
		String course = sc.nextLine();
		
		System.out.println("Enter new marks:");
		double marks = sc.nextDouble();
		
		Student studentUpdate = new Student(rollno,name,course,marks);
		
		st.set(index,studentUpdate);
		
		System.out.println("\nStudent updated successfully...");
		
	}
	
	static void removeStudent(Scanner sc)
	{
		System.out.println("\nEnter rollno : ");
		int rollno = sc.nextInt();
		
		Student serchStudent = new Student(rollno,"","",0);
		
		boolean result = st.remove(serchStudent);
		
		if(result)
		{
			System.out.println("\n\nStudent deleted successfully...");
		}
		else
		{
			System.out.println("\n\nStudent does not exist.");
		}
		
	}
	
	static void removeStudentByCourse(Scanner sc)
	{
		sc.nextLine();
		
		System.out.println("\nEnter course : ");
		String cou = sc.nextLine();
		
		boolean result = st.removeIf(s->s.getCourse().equalsIgnoreCase(cou));
		
		if(result)
		{
			System.out.println("\n\nStudents removed successfully...");
		}
		else
		{
			System.out.println("\n\nStudents do not exist.");
		}
	}
	
	
	
}
