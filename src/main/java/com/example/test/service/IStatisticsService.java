package com.example.test.service;

import com.example.test.dto.response.StatisticResponse;

import java.util.Date;
import java.util.List;

public interface IStatisticsService {

    public List<Object[]> countOrder(Date from, Date to);

    public long countCustomer();

    public List<Object[]> getTopOrderedProduct(long from, long to);

    public StatisticResponse buildStatisticResponse(long from, long to);
}
