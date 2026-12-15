package hu.balazsfalvi.arrp.mdc.springboot.service.user;

import hu.balazsfalvi.arrp.mdc.domain.user.*;
import hu.balazsfalvi.arrp.mdc.springboot.model.*;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserMapper {

	UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

	PageUserSearchDO map(PageUserSearch search);
	UserDTO map(UserDO userDO);

	ModifyUserDO map(ModifyUserDTO dto);

	MoneyCountDTO map(MoneyCountDO moneyCountDO);

	TotalStatResponse map(TotalStatsDO totalStatsDO);
}
