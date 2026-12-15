package hu.balazsfalvi.arrp.mdc.repository.jobs;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.mdc.domain.jobs.EditJobsRequestDO;
import hu.balazsfalvi.arrp.mdc.domain.jobs.JobDao;
import hu.balazsfalvi.arrp.mdc.domain.jobs.JobsDO;
import hu.balazsfalvi.arrp.mdc.domain.jobs.PageJobsSearchDO;

import java.util.List;

public class JobDaoImpl implements JobDao {

	private JobDaoMapper jobDaoMapper;

	public JobDaoImpl(JobDaoMapper jobDaoMapper) {
		this.jobDaoMapper = jobDaoMapper;
	}

	@Override
	public PagedData<JobsDO> pageJobs(PagedRequest pagedRequest, PageJobsSearchDO searchParams) {
		List<JobsDO> list = jobDaoMapper.page(pagedRequest, searchParams);
		Long totalCount = jobDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}

	@Override
	public void editJob(EditJobsRequestDO mappedRequest) {
		jobDaoMapper.edit(mappedRequest.getName(), mappedRequest.getLabel());
	}
}
