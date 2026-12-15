package hu.balazsfalvi.arrp.mdc.repository.jobs;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.mdc.domain.jobs.JobsDO;
import hu.balazsfalvi.arrp.mdc.domain.jobs.PageJobsSearchDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface JobDaoMapper {
    List<JobsDO> page(@Param("page") PagedRequest pagedRequest,@Param("param") PageJobsSearchDO searchParams);

	Long count(@Param("param") PageJobsSearchDO searchParams);

	void edit(@Param("name") String name,@Param("label") String label);
}
