package hu.balazsfalvi.arrp.mdc.domain.jobs;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;

public interface JobDao {
	PagedData<JobsDO> pageJobs(PagedRequest pageCriteria, PageJobsSearchDO searchCriteria);

	void editJob(EditJobsRequestDO mappedRequest);
}
