package com.arenim.project.translator.springboot.service.files;

import com.arenim.project.translator.domain.adminsession.AdminSessionDO;
import com.arenim.project.translator.domain.files.FilesDao;
import com.arenim.project.translator.springboot.api.FilesApiDelegate;
import com.arenim.project.translator.springboot.model.*;
import com.arenim.project.translator.springboot.service.DiscordWebhook;
import com.arenim.project.translator.springboot.service.paging.PaginationCriteria;
import com.arenim.project.translator.springboot.service.rc.SuccessReponse;
import com.arenim.project.translator.springboot.service.rc.exception.AlreadyExistLanguageInProjectException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;

import java.awt.*;
import java.util.stream.Collectors;

public class FilesService implements FilesApiDelegate {
	private FilesDao filesDao;

	public FilesService(FilesDao filesDao) {
		this.filesDao = filesDao;
	}


	@Override
	public ResponseEntity<CreateFilesResponse> createFiles(CreateFilesRequest createFilesRequest) throws Exception {
		var request = FilesMapper.INSTANCE.map(createFilesRequest.getCreateFiles());
		filesDao.createFiles(request);
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
//		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
//		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
//		webhook.addEmbed(new DiscordWebhook.EmbedObject()
//			.setTitle("admin.example.com")
//			.setDescription("Update")
//			.setColor(Color.ORANGE)
//			.addField("Muvelet neve", "createFiles", true)
//			.addField("Admin", adminUsername, false)
//			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
//			//.addField("3rd Field", "No-Inline", false)
//			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
//			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
//			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
//			.setUrl("http://admin.example.com:4300"));
//		webhook.execute();
		var response = new CreateFilesResponse();
		response.setRc(0);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<DeleteFilesResponse> deleteFiles(DeleteFilesRequest request) throws Exception {
		filesDao.delete(request.getId());
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Update")
			.setColor(Color.ORANGE)
			.addField("Muvelet neve", "deleteFiles", true)
			.addField("Admin", adminUsername, false)
			.addField("Request", request.toString().replace("\n", "").replace("\r", ""), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com:4300"));
		webhook.execute();
		var response = new DeleteFilesResponse();
		response.setRc(0);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<ModifyFilesResponse> modifyFiles(ModifyFilesRequest modifyFilesRequest) throws Exception {
		var request = FilesMapper.INSTANCE.map(modifyFilesRequest.getCreateFiles());
		filesDao.modifyFiles(request);
		//////////-------------DISCORD-----------------///////////////
		var admin = (AdminSessionDO) SecurityContextHolder.getContext().getAuthentication().getDetails();
		var adminUsername = admin.getAdmin().getUsername();
		DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/REDACTED");
		webhook.setAvatarUrl("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png");
		webhook.addEmbed(new DiscordWebhook.EmbedObject()
			.setTitle("admin.example.com")
			.setDescription("Update")
			.setColor(Color.ORANGE)
			.addField("Muvelet neve", "modifyFiles", true)
			.addField("Admin", adminUsername, false)
			.addField("Akta modositva: ", request.getId().toString(), false)
			//.addField("3rd Field", "No-Inline", false)
			.setThumbnail("https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setFooter("Benton 2022", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setAuthor("ArAdmin log", "http://admin.example.com", "https://cdn.discordapp.com/attachments/847950052549984276/1045369244063367178/image.png")
			.setUrl("http://admin.example.com:4300"));
		webhook.execute();
		var response = new ModifyFilesResponse();
		response.setRc(0);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<PageFilesResponse> pageFiles(PageFilesRequest request) throws Exception {
		var searchCriteria = FilesMapper.INSTANCE.map(request.getSearch());
		var pageCriteria = PaginationCriteria.getPaginationCriteria(request.getPage());
		var pageData = filesDao.pageFiles(pageCriteria, searchCriteria);
		var data = pageData.getData().stream().map(FilesMapper.INSTANCE::map).collect(Collectors.toList());
		var response = SuccessReponse.newSuccessResponse(PageFilesResponse.class)
			.data(data)
			.totalCount(pageData.getTotalCount());
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<CheckCodeResponse> checkCode(CheckCodeRequest checkCodeRequest) throws Exception {
		Boolean isSecret = filesDao.isSecret(checkCodeRequest.getId());
		if (isSecret && checkCodeRequest.getCode() == null) {
			throw new AlreadyExistLanguageInProjectException("Fos"); // 605
		} else if (isSecret && checkCodeRequest.getCode() != null) {
			var isValid = filesDao.isCodeValid(checkCodeRequest.getId(), checkCodeRequest.getCode());
			if (isValid) {
				var response = new CheckCodeResponse();
				response.setRc(0);
				return ResponseEntity.ok(response);
			} else {
				throw new Exception("Fos");
			}
		}
		var response = new CheckCodeResponse();
		response.setRc(0);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<ModifySecretResponse> modifySecret(ModifySecretRequest modifySecretRequest) throws Exception {
		var isValid = filesDao.isCodeValid(modifySecretRequest.getId(), modifySecretRequest.getCode());
		if (isValid) {
			filesDao.modifyCode(modifySecretRequest.getId(), modifySecretRequest.getNewCode());
			var response = new ModifySecretResponse();
			response.setRc(0);
			return ResponseEntity.ok(response);
		} else {
			throw new Exception("Fos");
		}
	}
}
