CREATE TABLE user (
                      user_id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
                      forename VARCHAR(200),
                      surname VARCHAR(200),
                      email VARCHAR(200) NOT NULL UNIQUE,
                      password VARCHAR(200) NOT NULL
);

CREATE TABLE category (
                          category_id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
                          name VARCHAR(200) NOT NULL UNIQUE
);

CREATE TABLE entry (
                       entry_id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
                       check_in DATETIME NOT NULL,
                       duration INT,

                       user_id INT UNSIGNED NOT NULL,
                       category_id INT UNSIGNED NOT NULL,

                       CONSTRAINT fk_entry_user
                           FOREIGN KEY (user_id)
                               REFERENCES user(user_id)
                               ON DELETE CASCADE,

                       CONSTRAINT fk_entry_category
                           FOREIGN KEY (category_id)
                               REFERENCES category(category_id)
                               ON DELETE RESTRICT
);

CREATE TABLE tag (
                     tag_id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
                     name VARCHAR(200) NOT NULL UNIQUE
);

CREATE TABLE entry_tag (
                           entry_id INT UNSIGNED NOT NULL,
                           tag_id INT UNSIGNED NOT NULL,

                           PRIMARY KEY (entry_id, tag_id),

                           CONSTRAINT fk_entrytag_entry
                               FOREIGN KEY (entry_id)
                                   REFERENCES entry(entry_id)
                                   ON DELETE CASCADE,

                           CONSTRAINT fk_entrytag_tag
                               FOREIGN KEY (tag_id)
                                   REFERENCES tag(tag_id)
                                   ON DELETE CASCADE
);