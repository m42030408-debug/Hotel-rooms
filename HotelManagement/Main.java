
public class Main {
    public static void main(String[] args) {

        Room r1 = new Room(101, 100);
        Room r2 = new VIPRoom(201, 200, 50);

        Room[] rooms = {r1, r2};

        for (Room r : rooms) {
            r.showInfo();
            System.out.println("2 nights: " + r.calcTotal(2));
        }

        System.out.println("With discount: " + r1.calcTotal(3, 20));

        Guest g = new Guest("Siam");
        g.book(r2, 2);
    }
}

