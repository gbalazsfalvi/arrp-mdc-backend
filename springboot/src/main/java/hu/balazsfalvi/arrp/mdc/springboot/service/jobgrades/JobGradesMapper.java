package hu.balazsfalvi.arrp.mdc.springboot.service.jobgrades;

import hu.balazsfalvi.arrp.mdc.domain.jobgrades.EditJobGradesRequestDO;
import hu.balazsfalvi.arrp.mdc.domain.jobgrades.JobGradesDO;
import hu.balazsfalvi.arrp.mdc.domain.jobgrades.PageJobGradesSearchDO;
import hu.balazsfalvi.arrp.mdc.springboot.model.EditJobGradesRequest;
import hu.balazsfalvi.arrp.mdc.springboot.model.JobGradesDTO;
import hu.balazsfalvi.arrp.mdc.springboot.model.PageJobGradesSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface JobGradesMapper {
	JobGradesMapper INSTANCE = Mappers.getMapper(JobGradesMapper.class);

	PageJobGradesSearchDO map(PageJobGradesSearch search);

	JobGradesDTO map(JobGradesDO jobsDO);

	EditJobGradesRequestDO map(EditJobGradesRequest request);
}
