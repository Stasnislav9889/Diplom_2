package random;

import dto.request.UserRequest;
import net.datafaker.Faker;

public final class RandomData {

    private static final Faker faker = new Faker();

    public static UserRequest getRandomUser() {
        return UserRequest.builder().name(faker.name().firstName())
                .password(faker.internet().password())
                .email(faker.internet().emailAddress()).build();
    }

    public static String getInvalidHash() {
        return faker.internet().password();
    }
}
