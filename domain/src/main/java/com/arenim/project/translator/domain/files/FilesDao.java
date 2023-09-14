package com.arenim.project.translator.domain.files;

import com.arenim.project.translator.domain.common.PagedData;
import com.arenim.project.translator.domain.common.PagedRequest;

public interface FilesDao {
	PagedData<FilesDO> pageFiles(PagedRequest pageCriteria, FilesDO searchCriteria);

	void createFiles(FilesDO request);

	void modifyFiles(FilesDO request);

	void delete(Long id);

	Boolean isSecret(Long id);

	Boolean isCodeValid(Long id, String code);

	void modifyCode(Long id, String newCode);
}
