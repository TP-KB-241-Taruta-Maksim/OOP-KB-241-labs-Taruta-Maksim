package Lab03;
public class Main {
    public static void main(String[] args) {

        userStory story1 =
                new userStory(
                        1,
                        "Login system",
                        5,
                        null
                );
        story1.complete();
        userStory[] deps = {story1};
        userStory story2 =
                new userStory(
                        2,
                        "Registration",
                        8,
                        deps
                );
        story2.complete();
        Bug bug =
                Bug.createBug(
                        3,
                        "Fix password bug",
                        3,
                        story2
                );
        Sprint sprint = new Sprint(10);

        sprint.addUserStory(story1);

        sprint.addUserStory(story2);

        sprint.addBug(bug);

        System.out.println(story1);

        System.out.println(story2);

        System.out.println(bug);

        System.out.println(
                "Total estimate: "
                + sprint.getTotalEstimate()
        );
    }
}