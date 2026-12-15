package hu.balazsfalvi.arrp.mdc.springboot.service.carshop;

import hu.balazsfalvi.arrp.mdc.domain.carshop.CarShopDO;
import hu.balazsfalvi.arrp.mdc.domain.carshop.PageCarShopSearchDO;
import hu.balazsfalvi.arrp.mdc.springboot.model.CarShopDTO;
import hu.balazsfalvi.arrp.mdc.springboot.model.PageCarShopSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CarShopMapper {
	CarShopMapper INSTANCE = Mappers.getMapper(CarShopMapper.class);

	PageCarShopSearchDO map(PageCarShopSearch search);

	CarShopDTO map(CarShopDO carShopDO);
}
