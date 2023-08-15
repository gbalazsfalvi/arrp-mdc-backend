package com.arenim.project.translator.repository.cars;

import com.arenim.project.translator.domain.cars.CarDao;
import com.arenim.project.translator.domain.cars.CarsDO;
import com.arenim.project.translator.domain.cars.PageCarsSearchDO;
import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

import java.util.Collections;
import java.util.List;

public class CarDaoImpl implements CarDao {

	private CarDaoMapper carDaoMapper;

	public CarDaoImpl(CarDaoMapper carDaoMapper) {
		this.carDaoMapper = carDaoMapper;
	}

	@Override
	public PagedData<CarsDO> pageCars(PagedRequest pagedRequest, PageCarsSearchDO searchParams) {
		var ids = carDaoMapper.getIds(pagedRequest, searchParams);
		if (ids.isEmpty()) {
			return new PagedData<>(Collections.emptyList(), 0L);
		}
		List<CarsDO> list = carDaoMapper.page(pagedRequest, ids);
		Long totalCount = carDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}

	@Override
	public void deleteCars(List<String> ids) {
		carDaoMapper.delete(ids);
	}

	@Override
	public void changePlate(String plate, String newPlate) {
		carDaoMapper.changePlate(plate, newPlate);
	}
}
