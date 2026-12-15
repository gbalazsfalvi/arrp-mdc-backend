package hu.balazsfalvi.arrp.mdc.domain.intervention;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;

public interface InterventionDao {
	PagedData<InterventionDO> pageInterventions(PagedRequest pageCriteria, PageInterventionsSearchDO searchCriteria);

	void createIntervention(CreateInterventionDO request);

	void modifyIntervention(CreateInterventionDO request);

	void delete(Long id);
}
