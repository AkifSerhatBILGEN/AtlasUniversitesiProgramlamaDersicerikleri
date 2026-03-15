public class Note {

    private String name;
    private int note;
    public Note(String name,int note)
    {
        this.name=name;
        this.note=note;
    }

public String GetName()
{
    return this.name;
}
public void SetNote(int note)
{
    this.note=note;
}
public int GetNote(){return this.note;}
}
