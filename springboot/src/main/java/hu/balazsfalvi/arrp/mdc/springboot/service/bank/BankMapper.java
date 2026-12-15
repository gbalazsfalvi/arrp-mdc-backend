package hu.balazsfalvi.arrp.mdc.springboot.service.bank;

import hu.balazsfalvi.arrp.mdc.domain.bank.BankDO;
import hu.balazsfalvi.arrp.mdc.domain.bank.PageBankSearchDO;
import hu.balazsfalvi.arrp.mdc.springboot.model.BankDTO;
import hu.balazsfalvi.arrp.mdc.springboot.model.PageBankSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BankMapper {
	BankMapper INSTANCE = Mappers.getMapper(BankMapper.class);

	PageBankSearchDO map(PageBankSearch search);

	BankDTO map(BankDO bankDO);
}
