package com.arenim.project.translator.springboot.service.intervention;

import com.arenim.project.translator.domain.cars.PageCarsSearchDO;
import com.arenim.project.translator.domain.intervention.CreateInterventionDO;
import com.arenim.project.translator.domain.intervention.InterventionDO;
import com.arenim.project.translator.domain.intervention.PageInterventionsSearchDO;
import com.arenim.project.translator.springboot.model.CreateInterventionDTO;
import com.arenim.project.translator.springboot.model.InterventionDTO;
import com.arenim.project.translator.springboot.model.PageCarsSearch;
import com.arenim.project.translator.springboot.model.PageInterventionsSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface InterventionMapper {
	InterventionMapper INSTANCE = Mappers.getMapper(InterventionMapper.class);

	CreateInterventionDO map(CreateInterventionDTO createInterventionDTO);

	InterventionDTO map(InterventionDO interventionDO);

	PageInterventionsSearchDO map(PageInterventionsSearch search);

}
