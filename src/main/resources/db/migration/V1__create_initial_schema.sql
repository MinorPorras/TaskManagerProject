CREATE TABLE categories(
                           id UUID PRIMARY KEY,
                           name varchar(20) NOT NULL,
                           created_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
                           updated_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
                           active boolean NOT NULL DEFAULT TRUE
);
CREATE UNIQUE INDEX uq_categories_active_name
    ON categories (name)
    WHERE active IS TRUE;

CREATE TABLE projects(
                         id UUID PRIMARY KEY,
                         name varchar(50) NOT NULL,
                         description varchar(300) NOT NULL,
                         created_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
                         updated_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
                         active boolean NOT NULL DEFAULT TRUE
);
CREATE UNIQUE INDEX uq_projects_active_name
    ON projects (name)
    WHERE active IS TRUE;

CREATE TABLE members(
                        id UUID PRIMARY KEY,
                        name varchar(30) NOT NULL,
                        last_name varchar(60) NOT NULL,
                        speciality varchar(50),
                        phone varchar(16),
                        created_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        updated_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        active boolean NOT NULL DEFAULT TRUE,

                        CONSTRAINT ck_members_phone_e164
                            CHECK (
                                phone IS NULL
                                    OR phone ~ '^\+[1-9][0-9]{0,14}$'
                                )
);

CREATE TABLE tasks(
                      id UUID PRIMARY KEY,
                      title varchar(50) NOT NULL,
                      description varchar(300),
                      project_id UUID NOT NULL,
                      category_id UUID,
                      member_id UUID,
                      status varchar(20) NOT NULL,
                      active boolean NOT NULL DEFAULT TRUE,
                      created_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
                      updated_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,

                      CONSTRAINT fk_project_id_task FOREIGN KEY (project_id) REFERENCES projects(id),
                      CONSTRAINT fk_category_id_task FOREIGN KEY (category_id) REFERENCES categories(id),
                      CONSTRAINT fk_member_id_task FOREIGN KEY (member_id) REFERENCES members(id),

                      CONSTRAINT ck_tasks_status
                          CHECK (status IN (
                                            'PENDING',
                                            'IN_PROGRESS',
                                            'COMPLETED',
                                            'CANCELLED'
                              ))
);
CREATE INDEX ix_tasks_title ON tasks(title);
CREATE INDEX ix_tasks_project_id ON tasks(project_id);
CREATE INDEX ix_tasks_category_id ON tasks(category_id);
CREATE INDEX ix_tasks_member_id ON tasks(member_id);

CREATE TABLE comments(
                         id UUID PRIMARY KEY,
                         text varchar(300) NOT NULL,
                         task_id UUID NOT NULL,
                         created_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
                         updated_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,

                         CONSTRAINT fk_task_id_comment FOREIGN KEY (task_id) REFERENCES tasks(id)
);
CREATE INDEX ix_comments_task_id ON comments (task_id);


