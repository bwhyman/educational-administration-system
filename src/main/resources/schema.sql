/* 账号生成序列。自动归零循环
   账号生成逻辑。入学/入职年份+性别(1，2)+序列。
   2046200075
 */
create sequence if not exists account_seq
    start with 0 minvalue 0 maxvalue 99999 cycle increment by 1;

-- 自增，取值，转文本，5位不足左侧`0`补全
-- select lpad(nextval('account_seq')::text, 5, '0');

-- 基础数据
/* */
create table if not exists role
(
    id          bigint primary key,
    name        varchar not null,
    perm_code   varchar not null,
    create_time timestamp default current_timestamp,
    update_time timestamp default current_timestamp,

    unique (name),
    unique (perm_code)
);
create table if not exists userx
(
    id          bigint primary key,
    account     varchar  not null,
    password    varchar  not null,
    gender      smallint not null,
    name        varchar  not null,

    create_time timestamp default current_timestamp,
    update_time timestamp default current_timestamp,

    unique (account)
);

/* 抽象的部门，可以有子部门 */
create table if not exists department
(
    id          bigint primary key,
    name        varchar  not null,
    parent_id   bigint   null,
    type        smallint not null, -- 行政/教学等；
    description varchar  null,

    create_time timestamp default current_timestamp,
    update_time timestamp default current_timestamp
);
create index if not exists department_parent_id_type_idx
    on department (parent_id, type);

-- 用户对应部门对应角色的关系；直接存角色值
create table if not exists user_department_role
(
    id            bigint primary key,
    user_id       bigint  not null,
    department_id bigint  not null,
    perm_code     varchar not null,
    create_time   timestamp default current_timestamp,
    update_time   timestamp default current_timestamp,

    unique (user_id, department_id, perm_code)
);

/* 可以创建独立职称表 */
create table if not exists teacher
(
    id          bigint primary key,
    email       varchar null,

    create_time timestamp default current_timestamp,
    update_time timestamp default current_timestamp
);

create table if not exists teacher_department
(
    id            bigint primary key,
    user_id       bigint not null,
    department_id bigint not null,

    create_time   timestamp default current_timestamp,
    update_time   timestamp default current_timestamp
);
create index if not exists teacher_department_user_id_idx
    on teacher_department (user_id, department_id);
create index if not exists teacher_department_department_id_idx
    on teacher_department (department_id, user_id);

/* 行政班。分析实际功能后，确定索引 */
create table if not exists clazz
(
    id              bigint primary key,
    enrollment_year smallint not null check ( enrollment_year > 0 ),
    department_id   bigint   not null,
    number          smallint not null check ( number > 0 ),

    create_time     timestamp default current_timestamp,
    update_time     timestamp default current_timestamp
);
create index if not exists clazz_department_id_enrollment_year_idx
    on clazz (department_id, enrollment_year);


/* */
create table if not exists student
(
    id          bigint primary key,
    clazz_id    bigint  not null,
    address     varchar null,

    create_time timestamp default current_timestamp,
    update_time timestamp default current_timestamp
);
create index if not exists student_clazz_id_idx on student (clazz_id);

/* 可以建独立的课程类型表 */
create table if not exists course
(
    id            bigint primary key,
    department_id bigint        not null,
    name          varchar       not null,
    type          smallint      not null check ( type > 0 ),
    credit        numeric(4, 2) not null,                      -- 99.99
    period        smallint      not null check ( period > 0 ), -- 学时
    term          smallint      not null check ( term > 0 ),   -- 开课学期
    description   varchar       null,

    create_time   timestamp default current_timestamp,
    update_time   timestamp default current_timestamp
);
create index if not exists course_department_id_term_idx on course (department_id, term);

-- 以下，核心动态数据
/* 名称规范，2026-2027-1 */
create table if not exists semester
(
    id          bigint primary key,
    name        varchar  not null,
    end_week    smallint not null check ( end_week > 0 ),
    first_day   date     not null,

    create_time timestamp default current_timestamp,
    update_time timestamp default current_timestamp
);
/* */
create table if not exists semester_course
(
    id             bigint primary key,
    semester_id    bigint   not null,
    course_id      bigint   not null,
    start_week     smallint not null check ( start_week > 0 ),
    end_week       smallint not null check ( end_week > 0 ),
    max_enrollment smallint not null default -1, -- -1，无限制

    create_time    timestamp         default current_timestamp,
    update_time    timestamp         default current_timestamp,

    unique (semester_id, course_id)              -- 学期课的信息，应是唯一的
);

/* 教学班，专业下年级分班授课组。抽象的，与具体课程无关 */
/* 命名规范，软件工程2024[1,2] */
create table if not exists course_group
(
    id              bigint primary key,
    department_id   bigint   not null,
    enrollment_year smallint not null,
    name            varchar  not null,

    create_time     timestamp default current_timestamp,
    update_time     timestamp default current_timestamp,
    unique (name)
);
create index if not exists course_group_department_id_idx on course_group (department_id, enrollment_year);

/* 教学班，与行政班关系 */
create table if not exists course_group_clazz
(
    id              bigint primary key,
    course_group_id bigint not null,
    clazz_id        bigint not null,

    create_time     timestamp default current_timestamp,
    update_time     timestamp default current_timestamp
);

create index if not exists course_group_clazz_course_group_id_idx on course_group_clazz (course_group_id);
create index if not exists course_group_clazz_clazz_id_idx on course_group_clazz (clazz_id);

/* 学期课程，与教学班，与教师关系 */
create table if not exists semester_course_group_teacher
(
    id                 bigint primary key,
    semester_course_id bigint not null,
    course_group_id    bigint not null,
    teacher_id         bigint not null,

    create_time        timestamp default current_timestamp,
    update_time        timestamp default current_timestamp
);
create index if not exists semester_course_group_teacher_semester_course_id_idx
    on semester_course_group_teacher (semester_course_id, course_group_id, teacher_id);

------------------------- 课表相关
/* */
create table if not exists location
(
    id          bigint primary key,
    building    varchar  not null,
    number      varchar  not null,                                   -- `801`编号用于标识而非数学计算，应使用字符串
    capacity    smallint not null default -1 check ( capacity > 0 ), -- `-1`不可用

    create_time timestamp         default current_timestamp,
    update_time timestamp         default current_timestamp
);
-- 缺少学期，冲突条件要回表
create table if not exists timetable
(
    id              bigint primary key,
    semester_id     bigint   not null,
    location_id     bigint   not null,
    course_group_id bigint   not null,
    day_of_week     smallint not null,
    section         smallint not null, -- 节，`12``910`用数字便于比较排序等
    start_week      smallint not null,
    end_week        smallint not null,

    create_time     timestamp default current_timestamp,
    update_time     timestamp default current_timestamp
);
create index if not exists timetable_course_group_id_idx on timetable (course_group_id);
create index if not exists timetable_semester_id_idx on timetable (semester_id, location_id);
