package com.guocan.dao.entity.admin;




import javax.persistence.ConstraintMode;
import javax.persistence.FetchType;
import javax.persistence.ForeignKey;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.MappedSuperclass;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;

import com.guocan.dao.entity.BaseEntity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public class AdminBaseEntity extends BaseEntity{

    /**
    * @Fields serialVersionUID : 
    */
    private static final long serialVersionUID = -1224453757033881391L;
    
    @CreatedBy
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "create_by", foreignKey = @ForeignKey(ConstraintMode.NO_CONSTRAINT))//去外键约束
    protected AdminUser createBy;

    @LastModifiedBy
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "update_by",foreignKey = @ForeignKey(ConstraintMode.NO_CONSTRAINT))//去外键约束
    protected AdminUser updatedBy;
}
