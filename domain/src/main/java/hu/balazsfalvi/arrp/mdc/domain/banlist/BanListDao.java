package hu.balazsfalvi.arrp.mdc.domain.banlist;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;

public interface BanListDao {
	PagedData<BanListDO> pageBanList(PagedRequest pageCriteria, PageBanListSearchDO searchCriteria);

	void createBan(String id, String reason);

	void deleteBan(String id);
}
