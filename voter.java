public class voter {
    String id;
    String name;
    boolean hasVoted;

    public voter(String id, String name, boolean hasVoted) {
        this.id = id;
        this.name = name;
        this.hasVoted = hasVoted;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + hasVoted;
    }
}
