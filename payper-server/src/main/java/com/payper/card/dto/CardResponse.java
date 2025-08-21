package com.payper.card.dto;

import java.util.List;

import com.payper.benefit.dto.BenefitResponse;
import com.payper.card.domain.Card;
import com.payper.card.domain.CardType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CardResponse {
	private Integer id;
	private String name;
	private CardType type;
	private String imageUrl;
	private String companyName;
	private List<BenefitResponse> benefitList;
	private String annualFee;
	private List<GradeResponse> gradeList;
	private String cardIssueUrl;

	public static CardResponse fromCard(Card card) {
		return CardResponse.builder()
				.id(card.getCardId())
				.name(card.getCardName())
				.type(card.getCardType())
				.imageUrl(card.getCardImageUrl())
				.companyName(card.getCompanyName())
				.benefitList()
				.annualFee(card.getAnnualFee())
				.gradeList(card.getGradeList())
				.cardIssueUrl(card.getCardIssueUrl())
				.build();
	}
}