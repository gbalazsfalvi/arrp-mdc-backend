package hu.balazsfalvi.arrp.mdc.springboot.service.intervention;

import hu.balazsfalvi.arrp.mdc.domain.cars.PageCarsSearchDO;
import hu.balazsfalvi.arrp.mdc.domain.intervention.CreateInterventionDO;
import hu.balazsfalvi.arrp.mdc.domain.intervention.InterventionDO;
import hu.balazsfalvi.arrp.mdc.domain.intervention.PageInterventionsSearchDO;
import hu.balazsfalvi.arrp.mdc.springboot.model.CreateInterventionDTO;
import hu.balazsfalvi.arrp.mdc.springboot.model.InterventionDTO;
import hu.balazsfalvi.arrp.mdc.springboot.model.PageCarsSearch;
import hu.balazsfalvi.arrp.mdc.springboot.model.PageInterventionsSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface InterventionMapper {
	InterventionMapper INSTANCE = Mappers.getMapper(InterventionMapper.class);

	CreateInterventionDO map(CreateInterventionDTO createInterventionDTO);

	InterventionDTO map(InterventionDO interventionDO);

	PageInterventionsSearchDO map(PageInterventionsSearch search);

}
