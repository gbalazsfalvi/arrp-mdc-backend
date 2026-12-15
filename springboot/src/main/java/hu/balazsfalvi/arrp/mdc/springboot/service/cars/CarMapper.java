package hu.balazsfalvi.arrp.mdc.springboot.service.cars;

import hu.balazsfalvi.arrp.mdc.domain.cars.CarsDO;
import hu.balazsfalvi.arrp.mdc.domain.cars.PageCarsSearchDO;
import hu.balazsfalvi.arrp.mdc.springboot.model.CarsDTO;
import hu.balazsfalvi.arrp.mdc.springboot.model.PageCarsSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CarMapper {
	CarMapper INSTANCE = Mappers.getMapper(CarMapper.class);

	PageCarsSearchDO map(PageCarsSearch search);

	CarsDTO map(CarsDO carsDO);

}
