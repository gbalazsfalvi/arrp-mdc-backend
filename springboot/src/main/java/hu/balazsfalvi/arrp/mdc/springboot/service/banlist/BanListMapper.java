package hu.balazsfalvi.arrp.mdc.springboot.service.banlist;

import hu.balazsfalvi.arrp.mdc.domain.banlist.BanListDO;
import hu.balazsfalvi.arrp.mdc.domain.banlist.PageBanListSearchDO;
import hu.balazsfalvi.arrp.mdc.springboot.model.BanListDTO;
import hu.balazsfalvi.arrp.mdc.springboot.model.PageBanListSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BanListMapper {
	BanListMapper INSTANCE = Mappers.getMapper(BanListMapper.class);

	PageBanListSearchDO map(PageBanListSearch search);

	BanListDTO map(BanListDO banListDO);
}
