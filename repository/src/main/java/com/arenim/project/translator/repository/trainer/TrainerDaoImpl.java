package com.arenim.project.translator.repository.trainer;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.trainer.TrainerDO;
import com.arenim.project.translator.domain.trainer.TrainerDao;

import java.util.Collections;
import java.util.List;

public class TrainerDaoImpl implements TrainerDao {

	private TrainerDaoMapper trainerDaoMapper;

	public TrainerDaoImpl(TrainerDaoMapper trainerDaoMapper) {
		this.trainerDaoMapper = trainerDaoMapper;
	}

	@Override
	public void createTrainers(TrainerDO request) {
		trainerDaoMapper.create(request);
	}

	@Override
	public void delete(Long id) {
		trainerDaoMapper.delete(id);
	}

	@Override
	public void modifyFiles(TrainerDO request) {
		trainerDaoMapper.modify(request);
	}

	@Override
	public PagedData<TrainerDO> pageTrainers(PagedRequest pagedRequest, TrainerDO searchParams) {
		var ids = trainerDaoMapper.getIds(pagedRequest, searchParams);
		if (ids.isEmpty()) {
			return new PagedData<>(Collections.emptyList(), 0L);
		}
		List<TrainerDO> list = trainerDaoMapper.page(pagedRequest, ids);
		Long totalCount = trainerDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}
}
