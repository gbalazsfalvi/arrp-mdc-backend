package hu.balazsfalvi.arrp.mdc.repository.intervention;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.mdc.domain.intervention.CreateInterventionDO;
import hu.balazsfalvi.arrp.mdc.domain.intervention.InterventionDO;
import hu.balazsfalvi.arrp.mdc.domain.intervention.PageInterventionsSearchDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface InterventionDaoMapper {
	List<Long> getIds(@Param("page") PagedRequest pagedRequest, @Param("param") PageInterventionsSearchDO searchParams);

	List<InterventionDO> page(@Param("page") PagedRequest pagedRequest, @Param("ids") List<Long> ids);

	Long count(@Param("param") PageInterventionsSearchDO searchParams);

	void create(@Param("request") CreateInterventionDO request);

	void modify(@Param("request") CreateInterventionDO request);

	void delete(@Param("id") Long id);
}
