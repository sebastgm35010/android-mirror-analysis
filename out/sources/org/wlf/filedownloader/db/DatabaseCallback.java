package org.wlf.filedownloader.db;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes8.dex */
public interface DatabaseCallback {
    void onCreate(SQLiteDatabase sQLiteDatabase);

    void onUpgrade(SQLiteDatabase sQLiteDatabase, int i7, int i8);
}
