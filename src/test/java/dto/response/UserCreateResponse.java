package dto.response;

import dto.request.User;
import lombok.*;
import lombok.extern.jackson.Jacksonized;


@Value
@Builder
@Jacksonized
public class UserCreateResponse {

    Boolean success;
    String accessToken;
    String refreshToken;
    User user;
}
