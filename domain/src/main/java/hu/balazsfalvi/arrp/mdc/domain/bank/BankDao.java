package hu.balazsfalvi.arrp.mdc.domain.bank;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;

public interface BankDao {
	PagedData<BankDO> pageBanks(PagedRequest pageCriteria, PageBankSearchDO searchCriteria);
}
