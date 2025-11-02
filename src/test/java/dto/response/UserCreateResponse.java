package dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import dto.request.UserRequest;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

@Value
@Builder
@Jacksonized
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserCreateResponse {

    Boolean success;
    String accessToken;
    String refreshToken;
    UserResponse user;
}
