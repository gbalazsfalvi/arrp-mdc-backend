package hu.balazsfalvi.arrp.mdc.domain.inventory;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;

public interface InventoryDao {
	PagedData<InventoryDO> pageInventory(PagedRequest pageCriteria, PageInventorySearchDO searchCriteria);
}
