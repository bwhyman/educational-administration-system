select * from userx t1 join user_role t2 on t1.id=t2.user_id
where t1.account=1;

explain
select * from department t1 where t1.parent_id is null and t1.type=1;