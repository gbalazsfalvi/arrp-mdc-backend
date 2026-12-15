package hu.balazsfalvi.arrp.mdc.repository.intervention;

import hu.balazsfalvi.arrp.mdc.domain.cars.CarsDO;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.mdc.domain.intervention.CreateInterventionDO;
import hu.balazsfalvi.arrp.mdc.domain.intervention.InterventionDO;
import hu.balazsfalvi.arrp.mdc.domain.intervention.InterventionDao;
import hu.balazsfalvi.arrp.mdc.domain.intervention.PageInterventionsSearchDO;

import java.util.Collections;
import java.util.List;

public class InterventionDaoImpl implements InterventionDao {

	InterventionDaoMapper interventionDaoMapper;

	public InterventionDaoImpl(InterventionDaoMapper interventionDaoMapper) {
		this.interventionDaoMapper = interventionDaoMapper;
	}

	@Override
	public PagedData<InterventionDO> pageInterventions(PagedRequest pagedRequest, PageInterventionsSearchDO searchParams) {
		var ids = interventionDaoMapper.getIds(pagedRequest, searchParams);
		if (ids.isEmpty()) {
			return new PagedData<>(Collections.emptyList(), 0L);
		}
		List<InterventionDO> list = interventionDaoMapper.page(pagedRequest, ids);
		Long totalCount = interventionDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}

	@Override
	public void createIntervention(CreateInterventionDO request) {
		interventionDaoMapper.create(request);
	}

	@Override
	public void modifyIntervention(CreateInterventionDO request) {
		interventionDaoMapper.modify(request);
	}

	@Override
	public void delete(Long id) {
		interventionDaoMapper.delete(id);
	}
}
