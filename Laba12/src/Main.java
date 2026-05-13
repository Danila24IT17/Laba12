interface User {
    void login();

    void pass();
}

abstract class People implements User {
    String FIO;
    int age;
    String rang;

    People(String FIO, int age, String rang) {
        this.FIO = FIO;
        this.age = age;
        this.rang = rang;
    }

    @Override
    public abstract void login();

    @Override
    public abstract void pass();
}

class Teacher extends People {
    Teacher(String FIO, int age, String rang) {
        super(FIO, age, rang);
    }

    @Override
    public void login() {
        System.out.println("Teacher " + this.FIO + " logged in");
    }

    @Override
    public void pass() {
        System.out.println("Teacher " + this.FIO + " enter the correct password");
    }
}

class Student extends People {
    Student(String FIO, int age, String rang) {
        super(FIO, age, rang);
    }

    @Override
    public void login() {
        System.out.println("Student " + this.FIO + " logged in");
    }

    @Override
    public void pass() {
        System.out.println("Student " + this.FIO + " enter the correct password");
    }
}

public class Main {
    static void main(String[] args) {
        Teacher t = new Teacher("Блинов Павел Сергеевич", 32, "Зав. отделения");
        Teacher t1 = new Teacher("Усачёв Владимир Владмирович", 25, "Учитель математики");
        Student s = new Student("Аедреев Вкиктор Владимирович", 18, "Староста");
        Student s1 = new Student("Гордов Михаил Валерьевич", 17, "Зам. старосты");
        User uu = new Student("ПАВ", 34, "ИАА");
        t.login();
        t.pass();
        t1.login();
        t1.pass();
        s.login();
        s.pass();
        s1.login();
        s1.pass();
    }
}