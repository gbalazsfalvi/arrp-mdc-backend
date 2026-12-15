package hu.balazsfalvi.arrp.mdc.springboot.service.auth;


import hu.balazsfalvi.arrp.mdc.domain.admin.OwnedPermissionDO;
import hu.balazsfalvi.arrp.mdc.springboot.model.OwnedPermission;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthMapper {

	AuthMapper INSTANCE = Mappers.getMapper(AuthMapper.class);

	OwnedPermission map(OwnedPermissionDO ownedPermissionDO);

}
