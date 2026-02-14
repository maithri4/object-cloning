public class Student implements Cloneable {
    int id;
    String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
    @Override
    public Object clone () throws CloneNotSupportedException
    {
        return super.clone();
    }
    @Override
    public String toString()
    {
        return "[ id="+id+", name="+name+" ]";
    }
}
