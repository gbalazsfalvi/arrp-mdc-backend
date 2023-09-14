package com.arenim.project.translator.domain.trainer;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.files.FilesDO;

public interface TrainerDao {
	void createTrainers(TrainerDO request);

	void delete(Long id);

	void modifyFiles(TrainerDO request);

	PagedData<TrainerDO> pageTrainers(PagedRequest pageCriteria, TrainerDO searchCriteria);
}
