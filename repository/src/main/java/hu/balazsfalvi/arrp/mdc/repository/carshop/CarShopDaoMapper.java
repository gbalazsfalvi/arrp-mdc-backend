package hu.balazsfalvi.arrp.mdc.repository.carshop;

import hu.balazsfalvi.arrp.mdc.domain.carshop.CarShopDO;
import hu.balazsfalvi.arrp.mdc.domain.carshop.PageCarShopSearchDO;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CarShopDaoMapper {
	List<CarShopDO> page(@Param("page") PagedRequest pagedRequest, @Param("param") PageCarShopSearchDO searchParams);

	Long count(@Param("param") PageCarShopSearchDO searchParams);

}
