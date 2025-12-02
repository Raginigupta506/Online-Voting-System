public class candidate {
    String id;
    String name;
    String party;

    public candidate(String id, String name, String party) {
        this.id = id;
        this.name = name;
        this.party = party;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + party;
    }
}