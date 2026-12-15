package hu.balazsfalvi.arrp.mdc.repository.duty;

import hu.balazsfalvi.arrp.mdc.domain.common.PagedData;
import hu.balazsfalvi.arrp.mdc.domain.common.PagedRequest;
import hu.balazsfalvi.arrp.mdc.domain.duty.DutyDO;
import hu.balazsfalvi.arrp.mdc.domain.duty.DutyDao;
import hu.balazsfalvi.arrp.mdc.domain.duty.DutyStatDO;
import hu.balazsfalvi.arrp.mdc.domain.duty.PageDutySearchDO;

import java.util.List;

public class DutyDaoImpl implements DutyDao {

	private DutyDaoMapper dutyDaoMapper;

	public DutyDaoImpl(DutyDaoMapper dutyDaoMapper) {
		this.dutyDaoMapper = dutyDaoMapper;
	}

	@Override
	public PagedData<DutyDO> pageDuty(PagedRequest pagedRequest, PageDutySearchDO searchParams) {
		List<DutyDO> list = dutyDaoMapper.page(pagedRequest, searchParams);
		Long totalCount = dutyDaoMapper.count(searchParams);
		return new PagedData<>(list, totalCount);
	}

	@Override
	public List<DutyStatDO> getAllDuty() {
		return dutyDaoMapper.getAll();
	}

	@Override
	public void create(DutyDO dutyDO) {
		dutyDaoMapper.create(dutyDO);
	}
}
