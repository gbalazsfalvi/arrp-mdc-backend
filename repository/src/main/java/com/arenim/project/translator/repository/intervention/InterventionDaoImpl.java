package com.arenim.project.translator.repository.intervention;

import com.arenim.project.translator.domain.cars.CarsDO;
import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.intervention.CreateInterventionDO;
import com.arenim.project.translator.domain.intervention.InterventionDO;
import com.arenim.project.translator.domain.intervention.InterventionDao;
import com.arenim.project.translator.domain.intervention.PageInterventionsSearchDO;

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
