package hu.balazsfalvi.arrp.mdc.domain.files;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;

public interface FilesDao {
	PagedData<FilesDO> pageFiles(PagedRequest pageCriteria, FilesDO searchCriteria);

	void createFiles(FilesDO request);

	void modifyFiles(FilesDO request);

	void delete(Long id);

	Boolean isSecret(Long id);

	Boolean isCodeValid(Long id, String code);

	void modifyCode(Long id, String newCode);
}
