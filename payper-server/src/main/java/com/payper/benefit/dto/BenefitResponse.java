package com.payper.benefit.dto;

import java.util.List;

import com.payper.benefit.domain.Benefit;
import com.payper.category.dto.CategoryResponse;
import com.payper.category.dto.PartnerResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BenefitResponse {
	private Integer id;
	private String title;
	private String summary;
	private String description;
	private String iconUrl;

//	private LimitResponse limit;
	private List<BenefitGradeResponse> benefitGradeList;
	private List<CategoryResponse> categoryList;
	private Long minPayment;

	public static BenefitResponse fromBenefit(Benefit benefit) {
		return BenefitResponse.builder()
				.id(benefit.getBenefitId())
				.title(benefit.getBenefitTitle())
				.summary(benefit.getBenefitSummary())
				.description(benefit.getBenefitDescription())
				.iconUrl(benefit.getBenefitIconUrl())
				.
	}
}