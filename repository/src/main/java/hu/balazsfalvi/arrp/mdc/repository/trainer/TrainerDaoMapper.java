package hu.balazsfalvi.arrp.mdc.repository.trainer;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.mdc.domain.files.FilesDO;
import hu.balazsfalvi.arrp.mdc.domain.trainer.TrainerDO;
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
