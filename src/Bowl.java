public class Bowl {
    int food;

    public Bowl(int food) {
        this.food = food;
    }
    public boolean decreasefood(int amount) {
        if (food >= amount) {
            food -= amount;
            return true;
        } else {
            return false;
        }
    }
    public void addfood(int amount) {
        if (amount >= 0) {
            food += amount;
        }
    }
}