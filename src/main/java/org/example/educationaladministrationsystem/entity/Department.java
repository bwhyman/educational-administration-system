package org.example.educationaladministrationsystem.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.educationaladministrationsystem.component.SnowflakeGenerator;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("college")
public class Department {
    @Id(keyType = KeyType.Generator, value = SnowflakeGenerator.MINI_SNOWFLAKE)
    private Long id;
    private String name;
    private Long parentId;
    private String description;

    private LocalDateTime createTime;
    @Column(onUpdateValue = "current_timestamp")
    private LocalDateTime updateTime;
}
