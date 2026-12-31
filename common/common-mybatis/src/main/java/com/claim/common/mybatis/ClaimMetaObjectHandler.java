package com.claim.common.mybatis;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.claim.common.core.time.ClaimTimes;
import com.claim.common.security.AuthContextHolder;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ClaimMetaObjectHandler implements MetaObjectHandler {

    @Override
    public void insertFill(MetaObject metaObject) {
        LocalDateTime now = ClaimTimes.now().toLocalDateTime();
        String operator = AuthContextHolder.get().getOperatorId();
        strictInsertFill(metaObject, "createdAt", LocalDateTime.class, now);
        strictInsertFill(metaObject, "updatedAt", LocalDateTime.class, now);
        strictInsertFill(metaObject, "createdBy", String.class, operator);
        strictInsertFill(metaObject, "updatedBy", String.class, operator);
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        strictUpdateFill(metaObject, "updatedAt", LocalDateTime.class, ClaimTimes.now().toLocalDateTime());
        strictUpdateFill(metaObject, "updatedBy", String.class, AuthContextHolder.get().getOperatorId());
    }
}
