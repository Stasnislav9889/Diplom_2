package dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import dto.request.UserRequest;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.util.List;

@Value
@Builder
@Jacksonized
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderResponse {
    Integer number;
    @JsonProperty("_id")
    String id;
    UserResponse owner;
    String status;
    Integer price;
    List<DataItemResponse> ingredients;
}
