package dto.response;

import java.util.List;

import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

@Value
@Builder
@Jacksonized
public class IngredientsResponse{
	List<DataItemResponse> data;
	Boolean success;
}