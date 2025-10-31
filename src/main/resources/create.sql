create table app_match_history (                                                                                                                                                                                                                                                                                           
        createdAt timestamp(6) with time zone,                                                                                                                                                                                                                                                                                 
        id uuid not null,
        userId uuid,
        betResult varchar(255) check ((betResult in ('WIN','LOSE'))),
        playerBet varchar(255) check ((playerBet in ('RED','BLACK'))),
        systemRoll varchar(255) check ((systemRoll in ('RED','BLACK'))),
        primary key (id)
    )

create table app_player (
        userId uuid not null,
        hashPass varchar(255),
        username varchar(255),
        primary key (userId)
    )

alter table if exists app_match_history                                                                                                                                                                                                                                                                                    
       add constraint FKqgkrx2leph4u9hgtdb7tgpof                                                                                                                                                                                                                                                                               
       foreign key (userId)
       references app_player