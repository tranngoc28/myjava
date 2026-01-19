-- V3__alter_departments.sql
-- マイグレーション: departments テーブルを更新
-- CREATE TABLE は使用せず、既存のテーブルに変更のみを加える

-- 1. 新しいカラムを追加
ALTER TABLE departments
    ADD COLUMN logical_department_id INT COMMENT '代表部署(論理的な部門ID)',
    ADD COLUMN merge_display_name VARCHAR(100) COMMENT '結合後の部署名',
    ADD COLUMN merge_active_flg BOOLEAN NOT NULL DEFAULT 0 COMMENT '結合状態';

-- 2. name カラムのコメントを変更
ALTER TABLE departments
    MODIFY COLUMN name VARCHAR(100) NOT NULL COMMENT '部署名(元の部署)';

-- 3. 注意: 既存のカラムや primary key は変更しない
