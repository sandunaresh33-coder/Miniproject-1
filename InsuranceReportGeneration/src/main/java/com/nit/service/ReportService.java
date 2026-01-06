package com.nit.service;

import java.util.List;

import com.nit.entity.CitizenPlan;
import com.nit.request.SearchRequest;

import jakarta.servlet.http.HttpServletResponse;

public interface ReportService {
public List<String> getPlaNames();
public List<String> getPlanStatuses();
public List<CitizenPlan> search(SearchRequest request);
public boolean exportExcel(HttpServletResponse responce) throws Exception;
public boolean exportPdf(HttpServletResponse responce) throws Exception;
}
