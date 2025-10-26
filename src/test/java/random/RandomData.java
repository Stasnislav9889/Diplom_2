package random;

import dto.request.User;
import net.datafaker.Faker;

public final class RandomData {

   private static final Faker faker = new Faker();;

   public static User getRandomUser(){
       return User.builder().name(faker.name().firstName())
               .password(faker.internet().password())
               .email(faker.internet().emailAddress()).build();
   }
}
