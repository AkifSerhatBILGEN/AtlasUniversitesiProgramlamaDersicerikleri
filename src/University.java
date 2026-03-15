import java.util.ArrayList;

public class University {
    private String name;
    private ArrayList<Faculty> facultyies;
public University()
{
    facultyies=new ArrayList<>();
}
    public void CreateUniversity(String universityName)
    {
        this.name=universityName;
    }
    public void AddFaculty(String faculty)
    {
        this.facultyies.add(new Faculty(faculty));
    }
    public void renameUniversity(String universityName)
    {
        this.name=universityName;
    }
    public void RemoveFaculty(Faculty faculty)
    {
        this.facultyies.remove(faculty);
    }
    public void PrintUniversity()
    {
        System.out.println("Üniversite Adı :"+this.name +"Üniversiteye Bağlı bölümler :");
        for(Faculty f:facultyies)
        {
            f.PrintFaculty();
        }
    }
    public ArrayList<Faculty> GetFacultyies()
    {
        return this.facultyies;
    }
}
