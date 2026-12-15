package hu.balazsfalvi.arrp.mdc.domain.duty;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;

import java.util.List;

public interface DutyDao {
	PagedData<DutyDO> pageDuty(PagedRequest pageCriteria, PageDutySearchDO searchCriteria);

	List<DutyStatDO> getAllDuty();

	void create(DutyDO dutyDO);
}
