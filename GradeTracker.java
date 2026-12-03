public class GradeTracker {
    public static void main(String[] args) {
        Student s1 = new Student("Hassan Israr", "101", new double[]{85.0, 90.0, 88.5});
        Student s2 = new Student("Ali Khan", "102", new double[]{78.0, 82.5, 80.0});
        Student s3 = new Student("Sara Ahmed", "103", new double[]{92.0, 95.0, 91.5});

        System.out.println(s1.name + " (" + s1.rollNumber + ") Average: " + s1.average());
        System.out.println(s2.name + " (" + s2.rollNumber + ") Average: " + s2.average());
        System.out.println(s3.name + " (" + s3.rollNumber + ") Average: " + s3.average());
    }
}
