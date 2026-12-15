-- 查询学期下教师所有教学班
explain
select * from semester_course t1 join semester_course_group_teacher t2
on t1.id=t2.semester_course_id
where t1.semester_id=1 and t2.teacher_id=1;

-- 查询指定学期，教师所有教学班，教学班与课表的冲突
explain
select 1 from semester_course t1 join semester_course_group_teacher t2
on t1.id=t2.semester_course_id
where t1.semester_id=1 and t2.teacher_id=1 and
exists(select 1 from timetable t3 where t3.semester_id=1 and t3.course_group_id=t2.course_group_id and t3.day_of_week=3);

-- 查询指定行政班的，所有教学班
explain
select * from course_group t1 join course_group_clazz t2
on t1.id=t2.course_group_id
where t2.clazz_id=1;

-- 查询指指定行政班的所有教学班，与指定学期课表的冲突
explain
select 1 from course_group t1 join course_group_clazz t2
on t1.id=t2.course_group_id
where t2.clazz_id=1 and
exists(select 1 from timetable t3 where t3.semester_id=1 and t3.course_group_id=t2.course_group_id and day_of_week=3);

-- 查询指定学期，指定教室，时间容量等课表冲突
explain
select * from location t1 join timetable t2
on t1.id=t2.location_id
where t2.semester_id=1 and t2.location_id=1 and t2.day_of_week=3;
