package com.nit.request;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Data;
@Data
public class SearchRequest {
	private String planeName;
	private String planStatus;
	private String gender;
	//@DateTimeFormat(pattern="dd-mm-yyyy")
	private String startDate;//yyyy-mm-dd
	//@DateTimeFormat(pattern="dd-mm-yyyy")
	private String endDate;

}
