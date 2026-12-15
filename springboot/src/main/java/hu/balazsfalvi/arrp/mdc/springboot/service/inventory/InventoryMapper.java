package hu.balazsfalvi.arrp.mdc.springboot.service.inventory;

import hu.balazsfalvi.arrp.mdc.domain.inventory.InventoryDO;
import hu.balazsfalvi.arrp.mdc.domain.inventory.PageInventorySearchDO;
import hu.balazsfalvi.arrp.mdc.springboot.model.InventoryDTO;
import hu.balazsfalvi.arrp.mdc.springboot.model.PageInventorySearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface InventoryMapper {

	InventoryMapper INSTANCE = Mappers.getMapper(InventoryMapper.class);

	PageInventorySearchDO map(PageInventorySearch search);

	InventoryDTO map(InventoryDO inventoryDO);
}
