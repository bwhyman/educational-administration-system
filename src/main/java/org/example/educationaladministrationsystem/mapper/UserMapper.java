package org.example.educationaladministrationsystem.mapper;

import com.mybatisflex.core.BaseMapper;
import com.mybatisflex.core.row.Db;
import org.apache.ibatis.annotations.Mapper;
import org.example.educationaladministrationsystem.entity.User;

import java.util.Objects;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    default String next() {
        var sql = "select lpad(nextval('account_seq')::text, 5, '0') as seq;";
        return Objects.requireNonNull(Db.selectOneBySql(sql),
                        "Generated sequence is empty.")
                .getString("seq");
    }
}
