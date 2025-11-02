package dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

@Value
@Builder
@Jacksonized
public class DataItemResponse {

	Integer carbohydrates;
	String image;
	Integer proteins;
	Integer price;
    @JsonProperty("__v")
	Integer v;
	String name;
	Integer fat;
    @JsonProperty("_id")
	String id;
	Integer calories;
	String type;
    @JsonProperty("image_mobile")
	String imageMobile;
    @JsonProperty("image_large")
	String imageLarge;
}