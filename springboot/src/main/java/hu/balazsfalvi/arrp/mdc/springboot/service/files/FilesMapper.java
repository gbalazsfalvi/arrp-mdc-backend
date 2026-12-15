package hu.balazsfalvi.arrp.mdc.springboot.service.files;

import hu.balazsfalvi.arrp.mdc.domain.files.FilesDO;
import hu.balazsfalvi.arrp.mdc.springboot.model.FilesDTO;
import hu.balazsfalvi.arrp.mdc.springboot.model.PageFilesSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface FilesMapper {
	FilesMapper INSTANCE = Mappers.getMapper(FilesMapper.class);

	FilesDO map(FilesDTO filesDTO);

	FilesDTO map(FilesDO interventionDO);

	FilesDO map(PageFilesSearch search);
}
