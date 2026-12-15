package hu.balazsfalvi.arrp.mdc.springboot.service.paging;


import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.mdc.springboot.model.PageData;

public class PaginationCriteria {

	public static PagedRequest getPaginationCriteria(PageData data) {
		return new PagedRequest(
			data.getPageNumber(),
			data.getPageSize(),
			data.getSortOrder().getOrderBy(),
			data.getSortOrder().getDirection().getValue()
		);
	}
}
