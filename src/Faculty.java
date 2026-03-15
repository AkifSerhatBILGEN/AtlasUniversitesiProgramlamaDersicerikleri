import java.util.ArrayList;

public class Faculty {
    private String name;
    private ArrayList<Lesson> lessons;

public Faculty(){
    lessons=new ArrayList<>();
}
public Faculty(String name)
{
    this.name=name;
}
public String GetName()
{
    return this.name;
}
public ArrayList<Lesson> GetLessons(){return this.lessons;}
    public void AddFaculty(String name)
    {
        this.name=name;
    }
    public void AddLesson(Lesson lesson)
    {
        this.lessons.add(lesson);
    }
    public void RemoveLesson(String lesson)
    {
        for (Lesson l:lessons){
            if(l.GetLessonName()==lesson)
                this.lessons.remove(l);
        }
    }
    public void SetLessons (String LessonName,String newLessonName){
    for (Lesson l:lessons)
    {
        if(l.GetLessonName()==LessonName)
        {
            l.SetLessonName(newLessonName);
        }
    }
}
public void PrintFaculty()
{
    System.out.println("Fakülte Adı : "+this.name);
    System.out.println("İlgili Fakulte altında yer alan Dersler");
    for(Lesson l:lessons)
    {
        l.PrintLesson();
    }
}
}
