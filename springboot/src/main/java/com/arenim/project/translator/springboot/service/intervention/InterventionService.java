package com.arenim.project.translator.springboot.service.intervention;

import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.intervention.InterventionDao;
import com.arenim.project.translator.springboot.api.InterventionApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.DiscordWebhook;
import com.arenim.project.translator.springboot.service.admin.AdminMapper;
import com.arenim.project.translator.springboot.service.jobs.JobMapper;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;

import java.awt.*;
import java.util.stream.Collectors;

public class InterventionService implements InterventionApiDelegate {

	private InterventionDao interventionDao;

	public InterventionService(InterventionDao interventionDao) {
		this.interventionDao = interventionDao;
	}

	@Override
	public ResponseEntity<PageInterventionResponse> pageInterventions(PageInterventionRequest request) {
		var searchCriteria = InterventionMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = interventionDao.pageInterventions(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(InterventionMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageInterventionResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<CreateInterventionResponse> createIntervention(CreateInterventionRequest createInterventionRequest) throws Exception {

		var request = InterventionMapper.INSTANCE.map(createInterventionRequest.getIntervention());
		interventionDao.createIntervention(request);

		var response = new CreateInterventionResponse();
		response.setRc(0);

		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<DeleteInterventionResponse> deleteIntervention(DeleteInterventionRequest request) throws Exception {
		interventionDao.delete(request.getId());

		var response = new DeleteInterventionResponse();
		response.setRc(0);

		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<ModifyInterventionResponse> modifyIntervention(ModifyInterventionRequest modifyInterventionRequest) throws Exception {
		var request = InterventionMapper.INSTANCE.map(modifyInterventionRequest.getIntervention());
		interventionDao.modifyIntervention(request);

		var response = new ModifyInterventionResponse();
		response.setRc(0);

		return ResponseEntity.ok(response);
	}


}
