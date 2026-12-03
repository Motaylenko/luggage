# Кроки для виконання
1. Встановіть локально PostgreSQL, Maven та Java.
1. Створіть базу даних luggage.
1. Вкажіть правильне значення властивості `hibernate.connection.password` у файлі "src\main\resources\hibernate.cfg.xml".
1. Зберіть програму за допомогою команди: `mvn clean install`.
1. Запустіть програму за допомогою команди: `mvn exec:java -D"exec.mainClass=com.luggage.MainApp"`.
1. Якщо термінал відображає знаки питання "?" замість українських символів, зконфігуруйте термінал на відображення шрифту в форматі UTF-8 виконавши команду `chcp 65001`.

# Результати виконання програми
```
груд. 03, 2026 9:14:31 ДП org.hibernate.Version logVersion
INFO: HHH000412: Hibernate ORM core version 5.6.14.Final
груд. 03, 2026 9:14:32 ДП org.hibernate.boot.jaxb.internal.stax.LocalXmlResourceResolver resolveEntity
WARN: HHH90000012: Recognized obsolete hibernate namespace http://hibernate.sourceforge.net/hibernate-configuration. Use namespace http://www.hibernate.org/dtd/hibernate-configuration instead.  Support for obsolete DTD/XSD namespaces may be removed at any time.
груд. 03, 2026 9:14:32 ДП org.hibernate.annotations.common.reflection.java.JavaReflectionManager <clinit>
INFO: HCANN000001: Hibernate Commons Annotations {5.1.2.Final}
груд. 03, 2026 9:14:32 ДП org.hibernate.engine.jdbc.connections.internal.ConnectionProviderInitiator instantiateC3p0Provider
WARN: HHH000022: c3p0 properties were encountered, but the c3p0 provider class was not found on the classpath; these properties are going to be ignored.
груд. 03, 2026 9:14:32 ДП org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl configure
WARN: HHH10001002: Using Hibernate built-in connection pool (not for production use!)
груд. 03, 2026 9:14:32 ДП org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001005: using driver [org.postgresql.Driver] at URL [jdbc:postgresql://localhost:5432/luggage]
груд. 03, 2026 9:14:32 ДП org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001001: Connection properties: {password=****, user=postgres}
груд. 03, 2026 9:14:32 ДП org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCreator
INFO: HHH10001003: Autocommit mode: false
груд. 03, 2026 9:14:32 ДП org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl$PooledConnections <init>
INFO: HHH000115: Hibernate connection pool size: 20 (min=1)
груд. 03, 2026 9:14:32 ДП org.hibernate.dialect.Dialect <init>
INFO: HHH000400: Using dialect: org.hibernate.dialect.PostgreSQLDialect
Hibernate: 
    
    alter table item 
       drop constraint FKl5qgc8dwstgoi0i1ypnq38mjk
груд. 03, 2026 9:14:33 ДП org.hibernate.resource.transaction.backend.jdbc.internal.DdlTransactionIsolatorNonJtaImpl getIsolatedConnection
INFO: HHH10001501: Connection obtained from JdbcConnectionAccess [org.hibernate.engine.jdbc.env.internal.JdbcEnvironmentInitiator$ConnectionProviderJdbcConnectionAccess@27e86c9] for (non-JTA) DDL execution was not in auto-commit mode; the Connection 'local transaction' will be committed and the Connection will be set into auto-commit mode.
Hibernate: 
    
    alter table locker 
       drop constraint FKqkc9n8262cft0ma7rkxyv39wb
Hibernate: 
    
    alter table receipt 
       drop constraint FK6bqur0dhb19mgree0ayh43my1
Hibernate: 
    
    alter table storage 
       drop constraint FK7q4khrb4j3hs203y2eu5rigg
Hibernate: 
    
    alter table storage 
       drop constraint FKrawy13bklcxi2hssaj8gm8d7
Hibernate: 
    
    drop table if exists item cascade
Hibernate: 
    
    drop table if exists locker cascade
Hibernate: 
    
    drop table if exists passenger cascade
Hibernate: 
    
    drop table if exists receipt cascade
Hibernate: 
    
    drop table if exists section cascade
Hibernate: 
    
    drop table if exists storage cascade
Hibernate: 
    
    create table item (
       item_id int4 not null,
        item_description varchar(150) not null,
        storage_id int4 not null,
        primary key (item_id)
    )
груд. 03, 2026 9:14:33 ДП org.hibernate.resource.transaction.backend.jdbc.internal.DdlTransactionIsolatorNonJtaImpl getIsolatedConnection
INFO: HHH10001501: Connection obtained from JdbcConnectionAccess [org.hibernate.engine.jdbc.env.internal.JdbcEnvironmentInitiator$ConnectionProviderJdbcConnectionAccess@351fa5b1] for (non-JTA) DDL execution was not in auto-commit mode; the Connection 'local transaction' will be committed and the Connection will be set into auto-commit mode.
Hibernate: 
    
    create table locker (
       locker_id int4 not null,
        floor int4 not null,
        location varchar(100) not null,
        section_id int4 not null,
        primary key (locker_id)
    )
Hibernate: 
    
    create table passenger (
       passenger_id int4 not null,
        full_name varchar(100) not null,
        primary key (passenger_id)
    )
Hibernate: 
    
    create table receipt (
       receipt_id int4 not null,
        date_received date not null,
        passenger_id int4 not null,
        primary key (receipt_id)
    )
Hibernate: 
    
    create table section (
       section_id int4 not null,
        max_weight numeric(5, 2) not null,
        section_name varchar(50) not null,
        primary key (section_id)
    )
Hibernate: 
    
    create table storage (
       storage_id int4 not null,
        storage_hours int4 not null,
        locker_id int4 not null,
        receipt_id int4 not null,
        primary key (storage_id)
    )
Hibernate: 
    
    alter table item 
       add constraint UK7jtpn2wul691f708keboqhtxi unique (storage_id, item_description)
Hibernate: 
    
    alter table passenger 
       add constraint UK_50loe3aslo77898scmjxhf7qv unique (full_name)
Hibernate: 
    
    alter table section 
       add constraint UK_1axhayyo7y5n83ffqpem662r5 unique (section_name)
Hibernate: 
    
    alter table storage 
       add constraint UKgevqmul97b4citbmnq5u8q35w unique (receipt_id, locker_id)
Hibernate: 
    
    alter table item 
       add constraint FKl5qgc8dwstgoi0i1ypnq38mjk 
       foreign key (storage_id) 
       references storage
Hibernate: 
    
    alter table locker 
       add constraint FKqkc9n8262cft0ma7rkxyv39wb 
       foreign key (section_id) 
       references section
Hibernate: 
    
    alter table receipt 
       add constraint FK6bqur0dhb19mgree0ayh43my1 
       foreign key (passenger_id) 
       references passenger
Hibernate: 
    
    alter table storage 
       add constraint FK7q4khrb4j3hs203y2eu5rigg 
       foreign key (locker_id) 
       references locker
Hibernate: 
    
    alter table storage 
       add constraint FKrawy13bklcxi2hssaj8gm8d7 
       foreign key (receipt_id) 
       references receipt
Hibernate: 
    insert 
    into
        passenger
        (full_name, passenger_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        passenger
        (full_name, passenger_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        passenger
        (full_name, passenger_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        section
        (max_weight, section_name, section_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        section
        (max_weight, section_name, section_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        locker
        (floor, location, section_id, locker_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        locker
        (floor, location, section_id, locker_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        locker
        (floor, location, section_id, locker_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        locker
        (floor, location, section_id, locker_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        receipt
        (date_received, passenger_id, receipt_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        receipt
        (date_received, passenger_id, receipt_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        receipt
        (date_received, passenger_id, receipt_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        receipt
        (date_received, passenger_id, receipt_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        receipt
        (date_received, passenger_id, receipt_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        storage
        (locker_id, receipt_id, storage_hours, storage_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        storage
        (locker_id, receipt_id, storage_hours, storage_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        storage
        (locker_id, receipt_id, storage_hours, storage_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        storage
        (locker_id, receipt_id, storage_hours, storage_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        storage
        (locker_id, receipt_id, storage_hours, storage_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        storage
        (locker_id, receipt_id, storage_hours, storage_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        storage
        (locker_id, receipt_id, storage_hours, storage_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        storage
        (locker_id, receipt_id, storage_hours, storage_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        storage
        (locker_id, receipt_id, storage_hours, storage_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        storage
        (locker_id, receipt_id, storage_hours, storage_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        storage
        (locker_id, receipt_id, storage_hours, storage_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        storage
        (locker_id, receipt_id, storage_hours, storage_id) 
    values
        (?, ?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        item
        (item_description, storage_id, item_id) 
    values
        (?, ?, ?)
Дані успішно збережено!
Hibernate: 
    select
        receipt2_.receipt_id as col_0_0_,
        receipt2_.date_received as col_1_0_,
        passenger3_.full_name as col_2_0_,
        locker4_.locker_id as col_3_0_,
        section5_.section_name as col_4_0_,
        section5_.max_weight as col_5_0_,
        locker4_.floor as col_6_0_,
        locker4_.location as col_7_0_,
        storage1_.storage_hours as col_8_0_,
        item0_.item_description as col_9_0_ 
    from
        item item0_ 
    inner join
        storage storage1_ 
            on item0_.storage_id=storage1_.storage_id 
    inner join
        receipt receipt2_ 
            on storage1_.receipt_id=receipt2_.receipt_id 
    inner join
        passenger passenger3_ 
            on receipt2_.passenger_id=passenger3_.passenger_id 
    inner join
        locker locker4_ 
            on storage1_.locker_id=locker4_.locker_id 
    inner join
        section section5_ 
            on locker4_.section_id=section5_.section_id 
    order by
        receipt2_.receipt_id,
        locker4_.locker_id,
        item0_.item_id
Номер квитанції: 1501
Дата приймання: 2026-09-02
Пасажир: Лідія Коваль
Номер комірки: 11
Секція: Мала
Гранична маса, кг: 15.00
Поверх: 1
Розташування: Ліве крило
Годин зберігання: 3
Предмет багажу: Валіза синя
--------------------------------------------------
Номер квитанції: 1501
Дата приймання: 2026-09-02
Пасажир: Лідія Коваль
Номер комірки: 11
Секція: Мала
Гранична маса, кг: 15.00
Поверх: 1
Розташування: Ліве крило
Годин зберігання: 3
Предмет багажу: Парасоля чорна
--------------------------------------------------
Номер квитанції: 1501
Дата приймання: 2026-09-02
Пасажир: Лідія Коваль
Номер комірки: 12
Секція: Мала
Гранична маса, кг: 15.00
Поверх: 1
Розташування: Ліве крило
Годин зберігання: 5
Предмет багажу: Рюкзак зелений
--------------------------------------------------
Номер квитанції: 1501
Дата приймання: 2026-09-02
Пасажир: Лідія Коваль
Номер комірки: 32
Секція: Велика
Гранична маса, кг: 30.00
Поверх: 2
Розташування: Праве крило
Годин зберігання: 4
Предмет багажу: Рюкзак зелений
--------------------------------------------------
Номер квитанції: 1502
Дата приймання: 2026-09-03
Пасажир: Олег Білик
Номер комірки: 12
Секція: Мала
Гранична маса, кг: 15.00
Поверх: 1
Розташування: Ліве крило
Годин зберігання: 4
Предмет багажу: Сумка спортивна
--------------------------------------------------
Номер квитанції: 1502
Дата приймання: 2026-09-03
Пасажир: Олег Білик
Номер комірки: 12
Секція: Мала
Гранична маса, кг: 15.00
Поверх: 1
Розташування: Ліве крило
Годин зберігання: 4
Предмет багажу: Пакет білий
--------------------------------------------------
Номер квитанції: 1502
Дата приймання: 2026-09-03
Пасажир: Олег Білик
Номер комірки: 31
Секція: Велика
Гранична маса, кг: 30.00
Поверх: 2
Розташування: Праве крило
Годин зберігання: 6
Предмет багажу: Валіза сіра
--------------------------------------------------
Номер квитанції: 1503
Дата приймання: 2026-09-05
Пасажир: Іванна Ткач
Номер комірки: 11
Секція: Мала
Гранична маса, кг: 15.00
Поверх: 1
Розташування: Ліве крило
Годин зберігання: 2
Предмет багажу: Рюкзак червоний
--------------------------------------------------
Номер квитанції: 1503
Дата приймання: 2026-09-05
Пасажир: Іванна Ткач
Номер комірки: 11
Секція: Мала
Гранична маса, кг: 15.00
Поверх: 1
Розташування: Ліве крило
Годин зберігання: 2
Предмет багажу: Парасоля жовта
--------------------------------------------------
Номер квитанції: 1503
Дата приймання: 2026-09-05
Пасажир: Іванна Ткач
Номер комірки: 12
Секція: Мала
Гранична маса, кг: 15.00
Поверх: 1
Розташування: Ліве крило
Годин зберігання: 6
Предмет багажу: Сумка спортивна
--------------------------------------------------
Номер квитанції: 1503
Дата приймання: 2026-09-05
Пасажир: Іванна Ткач
Номер комірки: 12
Секція: Мала
Гранична маса, кг: 15.00
Поверх: 1
Розташування: Ліве крило
Годин зберігання: 6
Предмет багажу: Пакет білий
--------------------------------------------------
Номер квитанції: 1503
Дата приймання: 2026-09-05
Пасажир: Іванна Ткач
Номер комірки: 32
Секція: Велика
Гранична маса, кг: 30.00
Поверх: 2
Розташування: Праве крило
Годин зберігання: 8
Предмет багажу: Валіза велика
--------------------------------------------------
Номер квитанції: 1504
Дата приймання: 2026-09-07
Пасажир: Олег Білик
Номер комірки: 31
Секція: Велика
Гранична маса, кг: 30.00
Поверх: 2
Розташування: Праве крило
Годин зберігання: 5
Предмет багажу: Сумка чорна
--------------------------------------------------
Номер квитанції: 1504
Дата приймання: 2026-09-07
Пасажир: Олег Білик
Номер комірки: 31
Секція: Велика
Гранична маса, кг: 30.00
Поверх: 2
Розташування: Праве крило
Годин зберігання: 5
Предмет багажу: Пакет синій
--------------------------------------------------
Номер квитанції: 1504
Дата приймання: 2026-09-07
Пасажир: Олег Білик
Номер комірки: 32
Секція: Велика
Гранична маса, кг: 30.00
Поверх: 2
Розташування: Праве крило
Годин зберігання: 7
Предмет багажу: Рюкзак малий
--------------------------------------------------
Номер квитанції: 1505
Дата приймання: 2026-09-09
Пасажир: Лідія Коваль
Номер комірки: 11
Секція: Мала
Гранична маса, кг: 15.00
Поверх: 1
Розташування: Ліве крило
Годин зберігання: 4
Предмет багажу: Валіза біла
--------------------------------------------------
Номер квитанції: 1505
Дата приймання: 2026-09-09
Пасажир: Лідія Коваль
Номер комірки: 31
Секція: Велика
Гранична маса, кг: 30.00
Поверх: 2
Розташування: Праве крило
Годин зберігання: 6
Предмет багажу: Сумка дорожня
--------------------------------------------------
Номер квитанції: 1505
Дата приймання: 2026-09-09
Пасажир: Лідія Коваль
Номер комірки: 31
Секція: Велика
Гранична маса, кг: 30.00
Поверх: 2
Розташування: Праве крило
Годин зберігання: 6
Предмет багажу: Парасоля зелена
--------------------------------------------------
груд. 03, 2026 9:14:33 ДП org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl$PoolState stop
INFO: HHH10001008: Cleaning up connection pool [jdbc:postgresql://localhost:5432/luggage]
```
