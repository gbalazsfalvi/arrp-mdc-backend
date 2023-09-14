package com.arenim.project.translator.repository.files;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.files.FilesDO;
import com.arenim.project.translator.domain.files.FilesDao;

import java.util.Collections;
import java.util.List;

public class FilesDaoImpl implements FilesDao {
	private FilesDaoMapper filesDaoMapper;

	public FilesDaoImpl(FilesDaoMapper filesDaoMapper) {
		this.filesDaoMapper = filesDaoMapper;
	}

	@Override
	public PagedData<FilesDO> pageFiles(PagedRequest pagedRequest, FilesDO searchParams) {
		var ids = filesDaoMapper.getIds(pagedRequest, searchParams);
		if (ids.isEmpty()) {
			return new PagedData<>(Collections.emptyList(), 0L);
		}
		List<FilesDO> list = filesDaoMapper.page(pagedRequest, ids);
		Long totalCount = filesDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}

	@Override
	public void createFiles(FilesDO request) {
		filesDaoMapper.create(request);
	}

	@Override
	public void modifyFiles(FilesDO request) {
		if(!request.getSecret()){
			request.setSecretCode(null);
		}
		filesDaoMapper.modify(request);
	}

	@Override
	public void delete(Long id) {
		filesDaoMapper.delete(id);

	}

	@Override
	public Boolean isSecret(Long id) {
		return filesDaoMapper.isSecret(id);
	}

	@Override
	public Boolean isCodeValid(Long id, String code) {
		return filesDaoMapper.isCodeValid(id, code);
	}

	@Override
	public void modifyCode(Long id, String newCode) {
		filesDaoMapper.modifyCode(id, newCode);
	}
}
