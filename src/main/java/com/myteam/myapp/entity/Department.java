package com.myteam.myapp.entity;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "departments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Department {

    @Id
    @Column(name = "department_id", nullable = false)
    private Integer departmentId;

  
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "logical_department_id")
    private Integer logicalDepartmentId;

   
    @Column(name = "merge_display_name", length = 100)
    private String mergeDisplayName;

    @Column(name = "merge_active_flg", nullable = false)
    private Boolean mergeActiveFlg = false;

    @Column(name = "level", nullable = false, length = 20)
    private String level;

   
    @Column(name = "parent_id", nullable = false)
    private Integer parentId;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
}