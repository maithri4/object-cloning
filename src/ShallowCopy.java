public class ShallowCopy {
    public static void main(String[] args) {
        Student student=new Student(100,"ram");
        Student student1=student;
        student1.id=101;
        System.out.println(student);
    }
}
