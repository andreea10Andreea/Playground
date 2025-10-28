import java.util.Optional;

public class Main {
    public static void main(String[] args) {
//        Human human = new Human(null);

//        System.out.println(human.getName().orElse("Nu exista nume"));


//        try {
//            new RunnerClass(human);
//        } catch (IllegalArgumentException e) {
//            System.out.println("nu s-a gasit nume");
//        }

//        new RunnerClass2(human);

//        new RunnerClass3(human);

        Human human = new Human("Ionel");
        Child child = new Child(human);


        System.out.println("s-a terminat si main");
    }

}

class RunnerClass {
    RunnerClass(Human human) {
        String name = human.getName().orElseThrow(() -> new IllegalArgumentException());

        System.out.println(name);

        System.out.println("si de aici se continual flow-ul");
    }
}

class RunnerClass2 {
    RunnerClass2(Human human) {

        Optional<String> name = human.getName()
                .filter(name1 -> name1.length() > 3);

        System.out.println(name.orElse("numele nu e mai mic de 3 caractere sau null"));
    }
}

class RunnerClass3 {
    RunnerClass3(Human human) {

        System.out.println(human.getName()
                .map(n -> n.length())
                .orElse(0));
    }
}

class RunnerClass4 {
    RunnerClass4(Child child) {

    }
}

class Human {

    private final String name;

    Human(String name) {
        this.name = name;
    }

    public Optional<String> getName() {
        return Optional.ofNullable(name);
    }
}

class Child {
    private Human tata;

    Child(Human tata) {
        this.tata = tata;
    }

    public Optional<Human> getTata() {
        return Optional.ofNullable(tata);
    }
}