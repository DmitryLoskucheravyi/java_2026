package com.education.ztu;

import java.io.File;

/**
 * Спільні шляхи: усі файли лабораторної знаходяться в directory_for_files у корені проєкту.
 */
public final class Files {

    public static final File BASE_DIR = new File("directory_for_files");

    private Files() {
    }

    public static File file(String name) {
        if (!BASE_DIR.exists() && !BASE_DIR.mkdirs()) {
            throw new IllegalStateException("Не вдалося створити " + BASE_DIR.getAbsolutePath());
        }
        return new File(BASE_DIR, name);
    }
}
