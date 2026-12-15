package hu.balazsfalvi.arrp.mdc.domain.carshop;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;

public interface CarShopDao {
	PagedData<CarShopDO> pageCarShop(PagedRequest pageCriteria, PageCarShopSearchDO searchCriteria);
}
