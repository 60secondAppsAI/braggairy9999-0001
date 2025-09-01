package com.braggairy9999.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;



@Entity
@Table(name="resolutions")
@Getter @Setter @NoArgsConstructor
public class Resolution {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="resolution_id")
	private Integer resolutionId;
    
  	@Column(name="issue_id")
	private Integer issueId;
    
  	@Column(name="resolved_date")
	private Date resolvedDate;
    
  	@Column(name="comments")
	private String comments;
    
	




}
