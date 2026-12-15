package hu.balazsfalvi.arrp.mdc.repository.banlist;

import hu.balazsfalvi.arrp.mdc.domain.banlist.BanListDO;
import hu.balazsfalvi.arrp.mdc.domain.banlist.BanListDao;
import hu.balazsfalvi.arrp.mdc.domain.banlist.PageBanListSearchDO;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;

import java.util.List;

public class BanListDaoImpl implements BanListDao {

	private BanListDaoMapper banListDaoMapper;

	public BanListDaoImpl(BanListDaoMapper banListDaoMapper) {
		this.banListDaoMapper = banListDaoMapper;
	}

	@Override
	public PagedData<BanListDO> pageBanList(PagedRequest pagedRequest, PageBanListSearchDO searchParams) {
		List<BanListDO> list = banListDaoMapper.page(pagedRequest, searchParams);
		Long totalCount = banListDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}

	@Override
	public void createBan(String id, String reason) {
		banListDaoMapper.create(id, reason);
	}

	@Override
	public void deleteBan(String id) {
		banListDaoMapper.delete(id);
	}
}
