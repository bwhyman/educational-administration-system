判断教学班的行政班课表冲突：
// 拿到行政班的所有教学班，
select * from course_group_clazz t1 where exists 
(select * from timetable t2 where t2.dayofweek=3 and ...)
t1.clazz_id=?