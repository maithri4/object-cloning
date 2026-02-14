public class DeepCopy  {
    public static void main(String[] args)throws Exception {
        Student student=new Student(101,"siri");
        Student student1=(Student) student.clone();
        student1.id=200;
        System.out.println(student);
    }
}
