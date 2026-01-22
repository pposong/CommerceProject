package commerceProject;

public enum Grade {

    BRONZE("브론즈"),
    SILVER("실버"),
    GOLD("골드"),
    PLATINUM("플래티넘");

    String name;

    Grade(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}