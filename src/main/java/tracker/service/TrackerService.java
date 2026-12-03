package tracker.service;

public class TrackerService {
    private User user;

    public User getUser() {return user;}
    public void setUser(User user) {
        this.user = user;
    }

    public void changeName(String name) {
        user.setName(name);
    }
    public void changeWeight(double weight) {
        user.setWeight(weight);
    }
}
