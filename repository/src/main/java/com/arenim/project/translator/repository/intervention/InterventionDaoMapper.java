package com.arenim.project.translator.repository.intervention;

import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.intervention.CreateInterventionDO;
import com.arenim.project.translator.domain.intervention.InterventionDO;
import com.arenim.project.translator.domain.intervention.PageInterventionsSearchDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface InterventionDaoMapper {
	List<Long> getIds(@Param("page") PagedRequest pagedRequest, @Param("param") PageInterventionsSearchDO searchParams);

	List<InterventionDO> page(@Param("page") PagedRequest pagedRequest, @Param("ids") List<Long> ids);

	Long count(@Param("param") PageInterventionsSearchDO searchParams);

	void create(@Param("request") CreateInterventionDO request);

	void modify(@Param("request") CreateInterventionDO request);

	void delete(@Param("request") Long id);
}
