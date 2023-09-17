package com.arenim.project.translator.springboot.service.trainer;

import com.arenim.project.translator.domain.trainer.TrainerDO;
import com.arenim.project.translator.springboot.model.PageTrainersSearch;
import com.arenim.project.translator.springboot.model.TrainersDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
@Mapper
public interface TrainerMapper {
	TrainerMapper INSTANCE = Mappers.getMapper(TrainerMapper.class);

	TrainerDO map(TrainersDTO filesDTO);

	TrainersDTO map(TrainerDO interventionDO);

	TrainerDO map(PageTrainersSearch search);
}
