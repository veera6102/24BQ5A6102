import java.util.*;

class Notification {
    String type;
    int age;

    Notification(String type, int age) {
        this.type = type;
        this.age = age;
    }
}

public class Main {

    static int score(Notification n) {

        if (n.type.equals("Placement"))
            return 100 - n.age;

        if (n.type.equals("Result"))
            return 50 - n.age;

        return 25 - n.age;
    }

    public static void main(String[] args) {

        List<Notification> list = new ArrayList<>();

        list.add(new Notification("Placement", 1));
        list.add(new Notification("Result", 2));
        list.add(new Notification("Event", 3));
        list.add(new Notification("Placement", 4));

        Collections.sort(list, (a, b) -> score(b) - score(a));

        System.out.println("Priority Notifications:");

        for (Notification n : list) {
            System.out.println(
                n.type + " Score = " + score(n)
            );
        }
    }
}