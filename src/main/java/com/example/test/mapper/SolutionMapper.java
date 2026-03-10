package com.example.test.mapper;

import com.example.test.dto.request.SolutionRequest;
import com.example.test.dto.response.SolutionResponse;
import com.example.test.model.Solution;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SolutionMapper {

    Solution toSolution (SolutionRequest request);

    SolutionResponse toSolutionResponse (Solution solution);
}
