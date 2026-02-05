class Participant extends User {

    public Participant(String name, String email) {
        super(name, email);
    }

    @Override
    public String getRole() {
        return "Participant";
    }
}
