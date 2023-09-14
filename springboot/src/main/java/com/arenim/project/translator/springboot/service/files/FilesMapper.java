package com.arenim.project.translator.springboot.service.files;

import com.arenim.project.translator.domain.files.FilesDO;
import com.arenim.project.translator.springboot.model.FilesDTO;
import com.arenim.project.translator.springboot.model.PageFilesSearch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface FilesMapper {
	FilesMapper INSTANCE = Mappers.getMapper(FilesMapper.class);

	FilesDO map(FilesDTO filesDTO);

	FilesDTO map(FilesDO interventionDO);

	FilesDO map(PageFilesSearch search);
}
