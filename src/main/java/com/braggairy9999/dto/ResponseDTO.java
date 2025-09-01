package com.braggairy9999.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class ResponseDTO {

	private Integer responseId;

	private Integer complaintId;

	private String responseText;

	private Date date;






}
