package com.arenim.project.translator.springboot.service.intervention;

import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.intervention.InterventionDao;
import com.arenim.project.translator.springboot.api.InterventionApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.DiscordWebhook;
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
//////////-------------DISCORD-----------------///////////////
//		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
//		var adminUsername = admin.getAdmin().getUsername();
//		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
//		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
//		webhook.addEmbed(new DiscordWebhook.EmbedObject()
//			.setTitle("admin.example.com")
//			.setDescription("Create")
//			.setColor(Color.GREEN)
//			.addField("Muvelet neve", "createIntervention", true)
//			.addField("Admin", adminUsername, false)
//			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
//			//.addField("3rd Field", "No-Inline", false)
//			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
//			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
//			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
//			.setUrl("http://admin.example.com:4300"));
//		webhook.execute();
		var response = new CreateInterventionResponse();
		response.setRc(0);

		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<DeleteInterventionResponse> deleteIntervention(DeleteInterventionRequest request) throws Exception {
		interventionDao.delete(request.getId());
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Delete")
			.setColor(Color.RED)
			.addField("Muvelet neve", "deleteIntervention", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com:4300"));
		webhook.execute();
		var response = new DeleteInterventionResponse();
		response.setRc(0);

		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<ModifyInterventionResponse> modifyIntervention(ModifyInterventionRequest modifyInterventionRequest) throws Exception {
		var request = InterventionMapper.INSTANCE.map(modifyInterventionRequest.getIntervention());
		interventionDao.modifyIntervention(request);
		//////////-------------DISCORD-----------------///////////////
//		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
//		var adminUsername = admin.getAdmin().getUsername();
//		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
//		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
//		webhook.addEmbed(new DiscordWebhook.EmbedObject()
//			.setTitle("admin.example.com")
//			.setDescription("Update")
//			.setColor(Color.ORANGE)
//			.addField("Muvelet neve", "modifyIntervention", true)
//			.addField("Admin", adminUsername, false)
//			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
//			//.addField("3rd Field", "No-Inline", false)
//			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
//			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
//			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
//			.setUrl("http://admin.example.com:4300"));
//		webhook.execute();
		var response = new ModifyInterventionResponse();
		response.setRc(0);

		return ResponseEntity.ok(response);
	}


}
