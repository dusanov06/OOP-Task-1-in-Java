public class Main {

    public static void main(String[] args) {
        Student student = new Student("Akmal", "Tashkent", "DAAD", 2026, 8672.44);
        Staff staff = new Staff("Dilmurod", "Surkhandarya", "high school", 800);

        System.out.println(student.toString());
        System.out.println(staff.toString());
        System.out.println("--------------------------");

        student.setFee(3453.86);
        staff.setSchool("TUIT university");
        System.out.println("Information updated");
        System.out.println(student.toString());
        System.out.println(staff.toString());
        System.out.println("---------------------------");


    }
}
