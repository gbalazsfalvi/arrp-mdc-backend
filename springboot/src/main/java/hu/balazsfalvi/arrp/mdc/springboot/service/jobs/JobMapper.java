package hu.balazsfalvi.arrp.mdc.springboot.service.jobs;

import hu.balazsfalvi.arrp.mdc.domain.jobs.EditJobsRequestDO;
import hu.balazsfalvi.arrp.mdc.domain.jobs.JobsDO;
import hu.balazsfalvi.arrp.mdc.domain.jobs.PageJobsSearchDO;
import hu.balazsfalvi.arrp.mdc.springboot.model.EditJobsRequest;
import hu.balazsfalvi.arrp.mdc.springboot.model.JobsDTO;
import hu.balazsfalvi.arrp.mdc.springboot.model.PageJobsSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface JobMapper {
	JobMapper INSTANCE = Mappers.getMapper(JobMapper.class);

	PageJobsSearchDO map(PageJobsSearch search);

	JobsDTO map(JobsDO jobsDO);

	EditJobsRequestDO map(EditJobsRequest request);
}
