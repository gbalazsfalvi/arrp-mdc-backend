package hu.balazsfalvi.arrp.mdc.repository.auth;

import hu.balazsfalvi.arrp.mdc.domain.admin.OwnedPermissionDO;
import hu.balazsfalvi.arrp.mdc.domain.adminsession.AdminSessionDO;
import hu.balazsfalvi.arrp.mdc.domain.language.LanguageDO;
import hu.balazsfalvi.arrp.mdc.repository.generator.UniqueIdExist;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface AdminSessionDaoMapper extends UniqueIdExist {
	void removeExpiredSessions();

	void insert(@Param("session") AdminSessionDO adminSessionDO);

	AdminSessionDO getSession(Map<String, Object> params);

	void deleteAdminSession(Long adminId);

	void update(@Param("session") AdminSessionDO session);


	List<LanguageDO> getLanguages(@Param("projectId") Long projectId);
}
