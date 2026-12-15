package hu.balazsfalvi.arrp.mdc.domain.language;

import java.util.List;

public interface LanguageDao {
	LanguageDO getByAlpha2(String alpha2);
	LanguageDO getByName(String name);
	LanguageDO getById(Long id);
	List<LanguageDO> getAll();
}
