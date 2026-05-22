package Lab03;
public class Sprint {
    private Ticket[] tickets;
    private int capacity;
    private int size;

    public Sprint(int capacity) {

        this.capacity = capacity;

        tickets = new Ticket[capacity];

        size = 0;

    }
    public boolean addUserStory(userStory story) {

        if (size >= capacity) {

            return false;
        }
        tickets[size] = story;

        size++;

        return true;
    }
    public boolean addBug(Bug bug) {
        if (bug == null) {
            return false;
        }
        if (size >= capacity) {

            return false;
        }
        tickets[size] = bug;
        size++;
        return true;
    }
    public int getTotalEstimate() {
        int total = 0;
        for (int i = 0; i < size; i++) {

            total += tickets[i].getEstimate();

        }

        return total;

    }

}