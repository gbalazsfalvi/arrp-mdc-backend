package hu.balazsfalvi.arrp.mdc.springboot.service.trainer;

import hu.balazsfalvi.arrp.mdc.domain.trainer.TrainerDO;
import hu.balazsfalvi.arrp.mdc.springboot.model.PageTrainersSearch;
import hu.balazsfalvi.arrp.mdc.springboot.model.TrainersDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
@Mapper
public interface TrainerMapper {
	TrainerMapper INSTANCE = Mappers.getMapper(TrainerMapper.class);

	TrainerDO map(TrainersDTO filesDTO);

	TrainersDTO map(TrainerDO interventionDO);

	TrainerDO map(PageTrainersSearch search);
}
