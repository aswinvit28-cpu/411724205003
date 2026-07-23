abstract class Psvpce {
    abstract void takeAttendence();
}

class Student extends Psvpce {
    public void takeAttendence() {
        System.out.println("Take Attendence with Book");
    }
}

class Faculty extends Psvpce {
    public void takeAttendence() {
        System.out.println("Using Thumb");
    }
}

public class Abst {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.takeAttendence();
        Faculty f1 = new Faculty();
        f1.takeAttendence();
    }
}