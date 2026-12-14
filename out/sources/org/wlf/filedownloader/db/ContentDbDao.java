package org.wlf.filedownloader.db;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface ContentDbDao extends DatabaseCallback {
    int delete(String str, String[] strArr);

    String getTableIdFieldName();

    String getTableName();

    long insert(ContentValues contentValues);

    @Nullable
    Cursor query(String[] strArr, String str, String[] strArr2, String str2);

    int update(ContentValues contentValues, String str, String[] strArr);
}
