package hu.balazsfalvi.arrp.mdc.repository.duty;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.mdc.domain.duty.DutyDO;
import hu.balazsfalvi.arrp.mdc.domain.duty.DutyStatDO;
import hu.balazsfalvi.arrp.mdc.domain.duty.PageDutySearchDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface DutyDaoMapper {
    List<DutyDO> page(@Param("page") PagedRequest pagedRequest,@Param("param") PageDutySearchDO searchParams);

	Long count(@Param("param") PageDutySearchDO searchParams);

	List<DutyStatDO> getAll();

	void create(@Param("dutyDO") DutyDO dutyDO);
}
