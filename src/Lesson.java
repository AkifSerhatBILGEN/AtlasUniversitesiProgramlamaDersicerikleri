import java.util.ArrayList;

public class Lesson {
    private String name;
    private ArrayList<Student> students;
public Lesson(String lessonName)
{
    this.name=lessonName;
}
    public Lesson()
    {

    }
    public void AddLesson(String name)
    {
        this.name=name;
    }
    public void AddStudent(Student student)
    {
        this.students.add(student);
    }
    public void RemoveStudent(int student)
    {
        for (Student s:students)
        {
          if(s.GetStudentNumber()==student)
              students.remove(s);

        }
        this.students.remove(student);
    }
    public void SetLessonName(String name)
    {
        this.name=name;
    }
    public String GetLessonName()
    {
        return this.name;
    }
    public ArrayList<Student> GetStudent(){return students;}
    public void PrintLesson()
    {
        System.out.println("Ders Adı : "+this.name);
        System.out.println("İlgili Fakulte altında yer alan Öğrenciler");
        for(Student s:students)
        {
            s.PrintStudent();
        }
    }
}
