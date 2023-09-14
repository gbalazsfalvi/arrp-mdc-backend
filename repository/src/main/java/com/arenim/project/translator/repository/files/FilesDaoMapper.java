package com.arenim.project.translator.repository.files;

import com.arenim.project.translator.domain.common.PagedRequest;
import com.arenim.project.translator.domain.files.FilesDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FilesDaoMapper {
	List<Long> getIds(@Param("page") PagedRequest pagedRequest, @Param("param") FilesDO searchParams);

	List<FilesDO> page(@Param("page") PagedRequest pagedRequest, @Param("ids") List<Long> ids);

	Long count(@Param("param") FilesDO searchParams);

	void create(@Param("request") FilesDO request);

	void modify(@Param("request") FilesDO request);

	void delete(@Param("id") Long id);

	Boolean isSecret(@Param("id") Long id);

	Boolean isCodeValid(@Param("id")  Long id,@Param("code")  String code);

	void modifyCode(@Param("id") Long id,@Param("code") String newCode);
}
