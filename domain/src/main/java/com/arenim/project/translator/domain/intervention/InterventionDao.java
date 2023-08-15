package com.arenim.project.translator.domain.intervention;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

public interface InterventionDao {
	PagedData<InterventionDO> pageInterventions(PagedRequest pageCriteria, PageInterventionsSearchDO searchCriteria);

	void createIntervention(CreateInterventionDO request);

	void modifyIntervention(CreateInterventionDO request);

	void delete(Long id);
}
