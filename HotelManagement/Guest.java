
class Guest {
    private String name;
    private Room room;

    public Guest(String name) {
        this.name = name;
    }

    public void book(Room room, int nights) {
        this.room = room;

        System.out.println(name + " booked Room. Total = " +
                           room.calcTotal(nights));
    }
}
