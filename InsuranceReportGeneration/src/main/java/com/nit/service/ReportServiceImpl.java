package com.nit.service;

import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;



import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;

import com.nit.entity.CitizenPlan;
import com.nit.repo.CitizenPlanRepository;
import com.nit.request.SearchRequest;
import com.nit.util.EmailUtils;
import com.nit.util.ExcelGenerator;
import com.nit.util.PdfGenerator;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
@Service
public class ReportServiceImpl implements ReportService {
	@Autowired
private CitizenPlanRepository planRepo;
	@Autowired
	private ExcelGenerator excelGenerator;
	@Autowired
	private PdfGenerator pdfGenerator;
	@Autowired
	private EmailUtils emailUtils;
	@Override
	public List<String> getPlaNames() {
		//List<String> planNames=planRepo.getPlanName();
		return planRepo.getPlanName();
	}

	@Override
	public List<String> getPlanStatuses() {
		return planRepo.getPlanStatus();
	}

	@Override
	public boolean exportExcel(HttpServletResponse response) throws Exception {
	
		File f= new File("Plans.xls");
		List<CitizenPlan> plans= planRepo.findAll();
		excelGenerator.generate(response, plans, f);
		String subject="Test mail subject";
		String body ="<h1> Test mail body</h1>";
		String to="sandunaresh33@gmail.com";
		
		emailUtils.sendEmail(subject, body, to,f);
		f.delete();
		
		return true;
	}

	@Override
	public boolean exportPdf(HttpServletResponse responce) throws Exception  {

		File f= new File("Plans.pdf");
		List<CitizenPlan> plans =planRepo.findAll();	
		pdfGenerator.generate(responce, plans,f);
		String subject="Test mail subject";
		String body ="<h1> Test mail body</h1>";
		String to="sandunaresh33@gmail.com";
		emailUtils.sendEmail(subject, body, to, f);
		f.delete();
	return true;
	}

	@Override
	public List<CitizenPlan> search(SearchRequest request) {
		CitizenPlan entity=new CitizenPlan();
		//BeanUtils.copyProperties(request, entity);//beacuse of empty exception generated
		//Example.of(entity);
		if(null!=request.getPlaneName() && !"".equals(request.getPlaneName())) {
			entity.setPlanName(request.getPlaneName());
			}
		if(null!=request.getPlanStatus() && !"".equals(request.getPlanStatus())) {
			entity.setPlanStatus(request.getPlanStatus());
			}
		if(null!=request.getGender() && !"".equals(request.getGender())) {
			 entity.setGender(request.getGender());
		}
		if(null!=request.getStartDate() && !"".equals(request.getStartDate())) {
			
			String startDate = request.getStartDate();
			DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy-MM-dd");
			//convert string to LocalDate
			LocalDate localDate =LocalDate.parse(startDate,formatter);
			
			entity.setPlanStartDate(localDate);
		}
if(null!=request.getEndDate() && !"".equals(request.getEndDate())) {
			
			String endDate = request.getEndDate();
			DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy-MM-dd");
			//convert string to LocalDate
			LocalDate localDate =LocalDate.parse(endDate,formatter);
			
			 entity.setPlanEndDate(localDate);
		}
		
		return planRepo.findAll(Example.of(entity));
	}

}
