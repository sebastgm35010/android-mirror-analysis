package com.google.android.libraries.navigation.internal.hk;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends SQLiteOpenHelper {
    public b(Context context, String str, int i7) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i7);
    }

    public final SQLiteDatabase a() throws a {
        try {
            return super.getWritableDatabase();
        } catch (SQLiteException e7) {
            throw new a(e7);
        }
    }
}
