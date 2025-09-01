package com.braggairy9999.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class ResolutionDTO {

	private Integer resolutionId;

	private Integer issueId;

	private Date resolvedDate;

	private String comments;






}
