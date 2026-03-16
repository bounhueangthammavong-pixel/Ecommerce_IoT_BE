package com.example.test.dto.response;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
/*@JsonInclude(JsonInclude.Include.NON_NULL)*/
public class ReviewOverall {
    Long productId;
    Long totalReviews;
    Double averageRating;
    JsonNode detail;

}
