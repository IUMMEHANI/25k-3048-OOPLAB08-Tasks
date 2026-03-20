package ABSTRACT_CLASSES;

interface User {
    void login();
}
class Student implements User {
    public void login() {
        System.out.println("Student logged in");
    }
}
class Instructor implements User {
    public void login() {
        System.out.println("Instructor logged in");
    }
    void uploadCourse() {
        System.out.println("Course uploaded by Instructor");
    }
}
class Main4 {
    public static void main(String[] args) {
        Student s = new Student();
        s.login();
        Instructor i = new Instructor();
        i.login();
        i.uploadCourse();
    }
}
