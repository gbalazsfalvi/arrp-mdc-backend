package com.arenim.project.translator.springboot.service.trainer;

import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.trainer.TrainerDao;
import com.arenim.project.translator.springboot.api.TrainerApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.DiscordWebhook;
import com.arenim.project.translator.springboot.service.files.FilesMapper;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.context.request.NativeWebRequest;

import java.awt.*;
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
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
//		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
//		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
//		webhook.addEmbed(new DiscordWebhook.EmbedObject()
//			.setTitle("admin.example.com")
//			.setDescription("Create")
//			.setColor(Color.green)
//			.addField("Muvelet neve", "createTrainers", true)
//			.addField("Admin", adminUsername, false)
//			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
//			//.addField("3rd Field", "No-Inline", false)
//			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
//			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
//			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
//			.setUrl("http://admin.example.com:4300"));
//		webhook.execute();
		var response = new CreateTrainersResponse();
		response.setRc(0);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<DeleteTrainersResponse> deleteTrainers(DeleteTrainersRequest request) throws Exception {
		trainerDao.delete(request.getId());
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Delete")
			.setColor(Color.RED)
			.addField("Muvelet neve", "deleteTrainers", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com:4300"));
		webhook.execute();
		var response = new DeleteTrainersResponse();
		response.setRc(0);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<ModifyTrainersResponse> modifyTrainers(ModifyTrainersRequest modifyTrainersRequest) throws Exception {
		var request = TrainerMapper.INSTANCE.map(modifyTrainersRequest.getCreateTrainers());
		trainerDao.modifyFiles(request);
		//////////-------------DISCORD-----------------///////////////
//		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
//		var adminUsername = admin.getAdmin().getUsername();
//		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
//		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
//		webhook.addEmbed(new DiscordWebhook.EmbedObject()
//			.setTitle("admin.example.com")
//			.setDescription("Update")
//			.setColor(Color.ORANGE)
//			.addField("Muvelet neve", "modifyTrainers", true)
//			.addField("Admin", adminUsername, false)
//			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
//			//.addField("3rd Field", "No-Inline", false)
//			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
//			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
//			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
//			.setUrl("http://admin.example.com:4300"));
//		webhook.execute();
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
