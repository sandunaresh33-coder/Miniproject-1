package com.nit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.nit.entity.CitizenPlan;
import com.nit.request.SearchRequest;
import com.nit.service.ReportService;

import jakarta.servlet.http.HttpServletResponse;
@Controller
public class ReportController {
	@Autowired
	private ReportService service;
	@GetMapping("/pdf")
	public void pdfExport(HttpServletResponse response,Model model) throws Exception {
		response.setContentType("application/pdf");
		response.addHeader("Content-Disposition", "attachment;filename=plans.pdf");
	   service.exportPdf(response);
		
	}
	@GetMapping("/excel")
	public void excelExport(HttpServletResponse response,Model model) throws Exception {
		response.setContentType("application/octet-stream");//vnd.ms-excel
		response.addHeader("content-Disposition", "attachment;filename=plans.xls");
		service.exportExcel(response);
		
	}
	@PostMapping("/search")
	public String handleSeach(@ModelAttribute("search") SearchRequest search, Model model) {
		//System.out.println(search);
		List<CitizenPlan> plans=service.search(search);
		model.addAttribute("plans",plans);
		
		model.addAttribute("search",search);//@ModelAttribute("search")//binding object back to the UI 
		init(model);
		return "index";
	}
/*
 * this method is used to load index page
 * @param model
 * @return String
 */
@GetMapping("/")
	public String indexPage(Model model) {
		//SearchRequest searchObj =new SearchRequest();
		model.addAttribute("search",new SearchRequest());
		init(model);
		return "index";
	}

private void init(Model model) {
	model.addAttribute("names",service.getPlaNames());
	model.addAttribute("status",service.getPlanStatuses());
}
}
