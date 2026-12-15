package hu.balazsfalvi.arrp.mdc.repository.inventory;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.mdc.domain.inventory.InventoryDO;
import hu.balazsfalvi.arrp.mdc.domain.inventory.PageInventorySearchDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface InventoryDaoMapper {
	List<InventoryDO> page(@Param("page") PagedRequest pagedRequest,@Param("param") PageInventorySearchDO searchParams);

	Long count(@Param("param") PageInventorySearchDO searchParams);
}
