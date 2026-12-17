-- login
select * from userx t1 where account = '1';
-- 用户所有角色和部门
select t1.department_id, t1.perm_code from user_department_role t1 where t1.user_id=1;
--
