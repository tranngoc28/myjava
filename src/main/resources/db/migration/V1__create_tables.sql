-- Project Name : 社員満足度アンケートシステム
-- Date/Time    : 2026/01/06 14:22:09
-- Author       : ABC
-- RDBMS Type   : MySQL
-- Application  : A5:SQL Mk-2

/*
  << 注意！！ >>
  BackupToTempTable, RestoreFromTempTable疑似命令が付加されています。
  これにより、drop table, create table 後もデータが残ります。
  この機能は一時的に $$TableName のような一時テーブルを作成します。
  この機能は A5:SQL Mk-2でのみ有効であることに注意してください。
*/

-- カテゴリー(categories)
-- * RestoreFromTempTable
create table categories (
  category_id INT not null AUTO_INCREMENT comment 'カテゴリー番号'
  , survey_id INT not null comment 'アンケート番号'
  , name VARCHAR(255) not null comment 'カテゴリー名'
  , sort_order INT not null comment '順番'
  , constraint categories_PKC primary key (category_id)
) comment 'カテゴリー(categories)' ;


-- 部署（departments）
-- * RestoreFromTempTable
create table departments (
  department_id INT not null AUTO_INCREMENT comment '部署番号'
  , name VARCHAR(100) not null comment '部署名'
  , level VARCHAR(20) not null comment '階層'
  , parent_id INT not null comment '配属部署番号'
  , created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP comment '登録日'
  , constraint departments_PKC primary key (department_id)
) comment '部署（departments）' ;

-- パスワード設定URL（password_reset_tokens）
-- * RestoreFromTempTable
create table password_reset_tokens (
  id INT not null AUTO_INCREMENT comment 'URL番号'
  , user_id INT not null comment 'ユーザー番号'
  , token VARCHAR(255) not null comment 'トークン'
  , expired_at DATETIME not null comment '有効期限'
  , used_flg BOOLEAN default false not null comment '使用状況'
  , created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP comment '登録日'
  , constraint password_reset_tokens_PKC primary key (id)
) comment 'パスワード設定URL（password_reset_tokens）' ;

-- 回答選択(question_choices)
-- * RestoreFromTempTable
create table question_choices (
  choice_id INT not null AUTO_INCREMENT comment '回答番号'
  , question_id INT not null comment '質問番号'
  , label VARCHAR(255) not null comment '回答名'
  , score INT not null comment '点数'
  , deleted_flg BOOLEAN default false not null comment '削除'
  , sort_order INT not null comment '順番'
  , constraint question_choices_PKC primary key (choice_id)
) comment '回答選択(question_choices)' ;

-- 質問(questions)
-- * RestoreFromTempTable
create table questions (
  question_id INT not null AUTO_INCREMENT comment '質問番号'
  , survey_id INT not null comment 'アンケート番号'
  , category_id INT not null comment 'カテゴリー番号'
  , question_text TEXT not null comment '質問'
  , required_flg BOOLEAN default true not null comment '必須'
  , deleted_flg BOOLEAN default false not null comment '削除'
  , sort_order INT not null comment '順番'
  , constraint questions_PKC primary key (question_id)
) comment '質問(questions)' ;

-- 回答詳細記録(response_answers)
-- * RestoreFromTempTable
create table response_answers (
  response_answer_id INT not null AUTO_INCREMENT comment '番号'
  , choice_id INT comment '回答番号'
  , response_id INT not null comment '記録番号'
  , question_id INT not null comment '質問番号'
  , constraint response_answers_PKC primary key (response_answer_id)
) comment '回答詳細記録(response_answers)' ;

-- 回答記録(responses)
-- * RestoreFromTempTable
create table responses (
  response_id INT not null AUTO_INCREMENT comment '記録番号'
  , survey_id INT not null comment 'アンケート番号'
  , user_id INT not null comment 'ユーザー番号'
  , status VARCHAR(20) default 'draft' not null comment '状態'
  , submitted_at DATETIME comment '回答日'
  , constraint responses_PKC primary key (response_id)
) comment '回答記録(responses)' ;

-- アンケートユーザー連携(survey_users)
-- * RestoreFromTempTable
create table survey_users (
  survey_user_id INT not null AUTO_INCREMENT comment '番号'
  , survey_id INT not null comment 'アンケート番号'
  , user_id INT not null comment 'ユーザー番号'
  , survey_role VARCHAR(30) not null comment '権限:VIEWER, RESPONDENT'
  , mail_sent_flg  BOOLEAN default false not null comment 'メール送信'
  , mail_sent_at DATETIME comment '送信日'
  , confirmed_flg  BOOLEAN default false not null comment 'ユーザー確定'
  , created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP comment '登録日'
  , constraint survey_users_PKC primary key (survey_user_id)
) comment 'アンケートユーザー連携(survey_users)' ;

-- アンケート(surveys)
-- * RestoreFromTempTable
create table surveys (
  survey_id INT not null AUTO_INCREMENT comment 'アンケート番号'
  , title VARCHAR(255) comment 'アンケート名'
  , description TEXT comment '説明分'
  , respondent_start_at DATETIME comment '開始日'
  , respondent_end_at DATETIME comment '終了日'
  , status VARCHAR(30) not null comment '状態:DRAFT / FINALIZED / OPEN / CLOSED / AGGREGATED'
  , created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP comment '登録日'
  , constraint surveys_PKC primary key (survey_id)
) comment 'アンケート(surveys)' ;

-- ユーザー(users)
-- * RestoreFromTempTable
create table users (
  user_id INT not null AUTO_INCREMENT comment 'ユーザー番号　id'
  , username VARCHAR(100) not null comment 'ユーザー名　username'
  , email VARCHAR(255) not null comment 'メールアドレス　email'
  , password_hash VARCHAR(255) comment 'パスワード　password_hash'
  , role VARCHAR(50) not null comment 'role:SURPERADMIN / ADMIN /USER'
  , deleted_flg BOOLEAN default false not null comment '削除'
  , department_id INT comment '部署番号'
  , created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP comment '登録日　created_at'
  , constraint users_PKC primary key (user_id)
) comment 'ユーザー(users)' ;



-- categories → surveys
ALTER TABLE categories
  ADD CONSTRAINT fk_categories_survey
  FOREIGN KEY (survey_id)
  REFERENCES surveys(survey_id)
  ON DELETE CASCADE;

-- questions → surveys
ALTER TABLE questions
  ADD CONSTRAINT fk_questions_survey
  FOREIGN KEY (survey_id)
  REFERENCES surveys(survey_id)
  ON DELETE CASCADE;

-- question_choices → questions
ALTER TABLE question_choices
  ADD CONSTRAINT fk_question_choices_question
  FOREIGN KEY (question_id)
  REFERENCES questions(question_id)
  ON DELETE CASCADE;

-- survey_users → surveys
ALTER TABLE survey_users
  ADD CONSTRAINT fk_survey_users_survey
  FOREIGN KEY (survey_id)
  REFERENCES surveys(survey_id)
  ON DELETE CASCADE;
