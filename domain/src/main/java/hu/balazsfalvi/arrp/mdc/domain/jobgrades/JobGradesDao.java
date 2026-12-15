package hu.balazsfalvi.arrp.mdc.domain.jobgrades;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;

public interface JobGradesDao {
    PagedData<JobGradesDO> pageJobGrades(PagedRequest pageCriteria, PageJobGradesSearchDO searchCriteria);

	void editJobGrades(EditJobGradesRequestDO mappedRequest);
}
