package hu.balazsfalvi.arrp.mdc.domain.cars;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;

import java.util.List;

public interface CarDao {
	PagedData<CarsDO> pageCars(PagedRequest pageCriteria, PageCarsSearchDO searchCriteria);

	void deleteCars(List<String> ids);

    void changePlate(String plate, String newPlate);
}
