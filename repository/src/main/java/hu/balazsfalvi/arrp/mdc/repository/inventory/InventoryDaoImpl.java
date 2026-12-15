package hu.balazsfalvi.arrp.mdc.repository.inventory;

import hu.balazsfalvi.arrp.mdc.domain.cars.CarsDO;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.mdc.domain.inventory.InventoryDO;
import hu.balazsfalvi.arrp.mdc.domain.inventory.InventoryDao;
import hu.balazsfalvi.arrp.mdc.domain.inventory.PageInventorySearchDO;

import java.util.List;

public class InventoryDaoImpl implements InventoryDao {

	private InventoryDaoMapper inventoryDaoMapper;

	public InventoryDaoImpl(InventoryDaoMapper inventoryDaoMapper) {
		this.inventoryDaoMapper = inventoryDaoMapper;
	}

	@Override
	public PagedData<InventoryDO> pageInventory(PagedRequest pagedRequest, PageInventorySearchDO searchParams) {
		List<InventoryDO> list = inventoryDaoMapper.page(pagedRequest, searchParams);
		Long totalCount = inventoryDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}
}
