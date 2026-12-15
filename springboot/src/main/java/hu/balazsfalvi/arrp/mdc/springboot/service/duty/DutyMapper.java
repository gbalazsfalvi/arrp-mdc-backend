package hu.balazsfalvi.arrp.mdc.springboot.service.duty;

import hu.balazsfalvi.arrp.mdc.domain.duty.DutyDO;
import hu.balazsfalvi.arrp.mdc.domain.duty.DutyStatDO;
import hu.balazsfalvi.arrp.mdc.domain.duty.PageDutySearchDO;
import hu.balazsfalvi.arrp.mdc.springboot.model.DutyDTO;
import hu.balazsfalvi.arrp.mdc.springboot.model.DutyStatDTO;
import hu.balazsfalvi.arrp.mdc.springboot.model.PageDutySearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DutyMapper {
	DutyMapper INSTANCE = Mappers.getMapper(DutyMapper.class);


	PageDutySearchDO map(PageDutySearch search);

	DutyDTO map(DutyDO dutyDO);
	DutyDO map(DutyDTO dutyDTO);
	DutyStatDO map(DutyStatDTO dutyStatDTO);
	DutyStatDTO map(DutyStatDO dutyStatDTO);
}
