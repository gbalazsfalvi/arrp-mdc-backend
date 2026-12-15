package hu.balazsfalvi.arrp.mdc.domain.trainer;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.mdc.domain.files.FilesDO;

public interface TrainerDao {
	void createTrainers(TrainerDO request);

	void delete(Long id);

	void modifyFiles(TrainerDO request);

	PagedData<TrainerDO> pageTrainers(PagedRequest pageCriteria, TrainerDO searchCriteria);
}
