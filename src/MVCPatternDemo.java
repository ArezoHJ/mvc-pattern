public class MVCPatternDemo {
    public static void main(String[] args) {
        Student model = retrieveStudentFromDatabase();
        StudentView view = new StudentView();
        StudentController controller = new StudentController(model, view);

        controller.updateView();

        controller.setStudentName("John");
        controller.setStudentRollNo("A102");

        System.out.println("\nStudent details after controller update:");
        controller.updateView();
        System.out.println("Name from controller getter: " + controller.getStudentName());
        System.out.println("Roll No from controller getter: " + controller.getStudentRollNo());
    }

    private static Student retrieveStudentFromDatabase() {
        Student student = new Student();
        student.setName("Robert");
        student.setRollNo("10");
        return student;
    }
}
