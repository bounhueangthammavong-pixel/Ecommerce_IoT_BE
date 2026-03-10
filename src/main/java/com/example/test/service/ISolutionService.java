package com.example.test.service;

import com.example.test.dto.request.SolutionRequest;
import com.example.test.dto.response.SolutionResponse;
import com.example.test.model.Solution;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface ISolutionService {

    public SolutionResponse createNewSolution(SolutionRequest request);

    public List<SolutionResponse> getListSolution(Authentication authentication);

    public SolutionResponse getSolutionById(Integer id);

    public SolutionResponse getSolutionBySlug(String slug);

    public List<Solution> getListSolutionForCustomer();

    public boolean checkRoleAdmin(Authentication authentication);

    public SolutionResponse update(SolutionRequest request, Integer id);
}
