package com.arenim.project.translator.springboot.service.trainer;

import com.arenim.project.translator.domain.trainer.TrainerDao;
import com.arenim.project.translator.springboot.api.TrainerApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.files.FilesMapper;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.NativeWebRequest;

import java.util.Optional;
import java.util.stream.Collectors;

public class TrainerService implements TrainerApiDelegate {

	private TrainerDao trainerDao;

	public TrainerService(TrainerDao trainerDao) {
		this.trainerDao = trainerDao;
	}

	@Override
	public ResponseEntity<CreateTrainersResponse> createTrainers(CreateTrainersRequest createTrainersRequest) throws Exception {
		var request = TrainerMapper.INSTANCE.map(createTrainersRequest.getCreateTrainers());
		trainerDao.createTrainers(request);
		var response = new CreateTrainersResponse();
		response.setRc(0);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<DeleteTrainersResponse> deleteTrainers(DeleteTrainersRequest request) throws Exception {
		trainerDao.delete(request.getId());
		var response = new DeleteTrainersResponse();
		response.setRc(0);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<ModifyTrainersResponse> modifyTrainers(ModifyTrainersRequest modifyTrainersRequest) throws Exception {
		var request = TrainerMapper.INSTANCE.map(modifyTrainersRequest.getCreateTrainers());
		trainerDao.modifyFiles(request);
		var response = new ModifyTrainersResponse();
		response.setRc(0);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<PageTrainersResponse> pageTrainers(PageTrainersRequest request) throws Exception {
		var searchCriteria = TrainerMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = trainerDao.pageTrainers(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(TrainerMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageTrainersResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}
}
