package Lab03;

public class userStory extends Ticket {

    private userStory[] dependencies;

    public userStory(
            int id,
            String name,
            int estimate,
            userStory[] dependencies
    ) {

        super(id, name, estimate);

        this.dependencies = dependencies;

    }

    @Override
    public void complete() {

        if (dependencies == null) {

            super.complete();

            return;

        }

        for (userStory story : dependencies) {

            if (!story.isCompleted()) {

                return;

            }

        }

        super.complete();

    }

    @Override
    public String toString() {

        return
                "UserStory{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", estimate=" + getEstimate() +
                ", completed=" + isCompleted() +
                '}';

    }

}