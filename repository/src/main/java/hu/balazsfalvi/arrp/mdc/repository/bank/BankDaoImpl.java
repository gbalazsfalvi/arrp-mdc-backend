package hu.balazsfalvi.arrp.mdc.repository.bank;

import hu.balazsfalvi.arrp.mdc.domain.bank.BankDO;
import hu.balazsfalvi.arrp.mdc.domain.bank.BankDao;
import hu.balazsfalvi.arrp.mdc.domain.bank.PageBankSearchDO;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;

import java.util.List;

public class BankDaoImpl implements BankDao {

	private BankDaoMapper bankDaoMapper;

	public BankDaoImpl(BankDaoMapper bankDaoMapper) {
		this.bankDaoMapper = bankDaoMapper;
	}

	@Override
	public PagedData<BankDO> pageBanks(PagedRequest pagedRequest, PageBankSearchDO searchParams) {
		List<BankDO> list = bankDaoMapper.page(pagedRequest, searchParams);
		Long totalCount = bankDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}
}
