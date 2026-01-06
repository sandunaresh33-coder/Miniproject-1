package com.nit.util;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;


import java.io.File;
import java.io.FileOutputStream;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.nit.entity.CitizenPlan;
import com.nit.repo.CitizenPlanRepository;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class ExcelGenerator {
	@Autowired
	private CitizenPlanRepository planRepo;

public void generate(HttpServletResponse reponse,List<CitizenPlan> records,File file) throws Exception{
	//workbook is a interface/ HSSFWorkbook is class for implementation
			//new XSSFWorkbook();//xlsx
	Workbook workbook = new HSSFWorkbook();

	Sheet sheet = workbook.createSheet("plans-data");
	Row headerRow = sheet.createRow(0);  

			headerRow.createCell(0).setCellValue("ID");
			headerRow.createCell(1).setCellValue("Citizen Name");
			headerRow.createCell(2).setCellValue("Plan Name");
			headerRow.createCell(3).setCellValue("Plan Status");
			headerRow.createCell(4).setCellValue("Plan Start Date");
			headerRow.createCell(5).setCellValue("Plan End Date");
			headerRow.createCell(6).setCellValue("Benefit Amt");
			//List<CitizenPlan> records =planRepo.findAll();
			int dataRowIndex=1;
			for(CitizenPlan plan : records) {
				Row dateRow =sheet.createRow(dataRowIndex);
				dateRow.createCell(0).setCellValue(plan.getCitizenId());
				dateRow.createCell(1).setCellValue(plan.getCitizenName());
				dateRow.createCell(2).setCellValue(plan.getPlanName());
				dateRow.createCell(3).setCellValue(plan.getPlanStatus());
				if(null !=plan.getPlanStartDate()) {
				dateRow.createCell(4).setCellValue(plan.getPlanStartDate().toString());
				}else {
					dateRow.createCell(4).setCellValue("N/A");
				}
				if(null !=plan.getPlanEndDate()) {
				dateRow.createCell(5).setCellValue(plan.getPlanEndDate().toString());
				}else {
					dateRow.createCell(5).setCellValue("N/A");
				}
				if(null != plan.getBenefitAmt()) {
				dateRow.createCell(6).setCellValue(plan.getBenefitAmt().doubleValue());
				}else {
					dateRow.createCell(6).setCellValue("N/A");
				}
				dataRowIndex++;
			}
			FileOutputStream fos = new FileOutputStream(file);//new File("plans.xls")
			workbook.write(fos);
			fos.close();
	       
		ServletOutputStream outputStream=reponse.getOutputStream();
		workbook.write(outputStream);		
		workbook.close();
			

}
}
