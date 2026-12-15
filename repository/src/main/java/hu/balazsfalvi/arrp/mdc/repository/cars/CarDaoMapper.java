package hu.balazsfalvi.arrp.mdc.repository.cars;

import hu.balazsfalvi.arrp.mdc.domain.cars.CarsDO;
import hu.balazsfalvi.arrp.mdc.domain.cars.PageCarsSearchDO;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CarDaoMapper {
	List<CarsDO> page(@Param("page") PagedRequest pagedRequest,@Param("ids") List<String> ids);

	Long count(@Param("param") PageCarsSearchDO searchParams);

	void delete(@Param("ids")  List<String> ids);

	void changePlate(@Param("plate")String plate,@Param("newPlate") String newPlate);

	List<String> getIds( @Param("page")PagedRequest pagedRequest,@Param("param") PageCarsSearchDO searchParams);
}
