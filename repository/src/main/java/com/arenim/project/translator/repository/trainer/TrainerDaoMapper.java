package com.arenim.project.translator.repository.trainer;

import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.files.FilesDO;
import com.arenim.project.translator.domain.trainer.TrainerDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TrainerDaoMapper {
	void create(@Param("request") TrainerDO request);

	void delete(@Param("id") Long id);

	void modify(@Param("request") TrainerDO request);

	List<Long> getIds(@Param("page") PagedRequest pagedRequest, @Param("param") TrainerDO searchParams);

	List<TrainerDO> page(@Param("page")PagedRequest pagedRequest,@Param("ids") List<Long> ids);

	Long count(@Param("param") TrainerDO searchParams);
}
