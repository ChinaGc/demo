package com.guocan.dao.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EntityListeners;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.PrePersist;
import javax.persistence.PreRemove;
import javax.persistence.PreUpdate;
import javax.persistence.Version;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import lombok.Getter;
import lombok.Setter;

/**
 * 
 * @ClassName: BaseEntity
 * @Description: JPA 基础实体
 * @author guocan
 * @date 2020年3月20日 下午2:27:04
 *
 */
@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public class BaseEntity implements java.io.Serializable{

    private static final long serialVersionUID = 3573395800392982816L;

    @Id
    @Column(length = 20)
    @GeneratedValue(strategy = GenerationType.IDENTITY) //使用MySQL主键自增
    //@GenericGenerator(name = "uuid", strategy = "com.jpa.id.JpaUUIDGenerator") 自定义主键生成策略
    protected Long id;

    @Version
    protected int version;//乐观锁

    @Column(name = "is_deleted")
    protected boolean deleted;

    @CreatedDate
    @Column(name = "create_time", nullable = false, updatable = false)
    protected Date createDateTime;

    @LastModifiedDate
    @Column(name = "update_time")
    protected Date updateDateTime;

    public void markDeleted() {
        this.deleted = true;
    }

    public void markUnDeleted() {
        this.deleted = false;
    }

    //持久化之前
    @PrePersist
    protected void onPrePersist() {

    }

    @PreUpdate
    protected void onPreUpdate() {

    }

    @PreRemove
    protected void onPreRemove() {

    }
}
