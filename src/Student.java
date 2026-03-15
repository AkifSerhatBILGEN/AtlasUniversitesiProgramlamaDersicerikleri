import java.util.ArrayList;

public class Student {
    private String name;
    private int number;
    private ArrayList<Note> notes;
    public  Student(String name,int number)
    {
        this.name=name;
        this.number=number;
        notes=new ArrayList<>();
    }
    public void setStudent(String name,int number)
    {
        this.name=name;
        this.number=number;
    }
    public int GetStudentNumber()
    {
        return this.number;
    }
    public void AddNotes(Note note)
    {
        this.notes.add(note);
    }
    public void removeNote(String name)
    {
        for(Note n :this.notes)
        {
            if (n.GetName()==name)
            {
                this.notes.remove(n);
            }
        }
    }
    public void setNotes(String name,int note)
    {
        for(Note n :this.notes)
        {
            if (n.GetName()==name)
            {
                n.SetNote(note);
            }
        }
    }
    public void PrintStudent()
    {
        System.out.println("İlgili Öğrencinin adı : "+this.name);
        System.out.println("İlgili Öğrencinin Numarası : "+this.number);
        for(Note n:notes)
        {
            System.out.println(n.GetName()+" : "+n.GetNote());
        }
    }
}
