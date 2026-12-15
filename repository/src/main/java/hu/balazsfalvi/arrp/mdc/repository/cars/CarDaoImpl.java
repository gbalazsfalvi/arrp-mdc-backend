package hu.balazsfalvi.arrp.mdc.repository.cars;

import hu.balazsfalvi.arrp.mdc.domain.cars.CarDao;
import hu.balazsfalvi.arrp.mdc.domain.cars.CarsDO;
import hu.balazsfalvi.arrp.mdc.domain.cars.PageCarsSearchDO;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;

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
