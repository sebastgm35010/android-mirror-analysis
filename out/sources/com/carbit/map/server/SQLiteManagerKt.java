package com.carbit.map.server;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;
import java.util.Date;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"sqLiteDatabase", "Landroid/database/sqlite/SQLiteDatabase;", "Ljava/io/File;", "module_map_data_server_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class SQLiteManagerKt {
    @NotNull
    public static final SQLiteDatabase sqLiteDatabase(@NotNull File file) {
        Intrinsics.j(file, "<this>");
        SQLiteManager sQLiteManager = SQLiteManager.INSTANCE;
        HashMap<String, Long> openTimes = sQLiteManager.getOpenTimes();
        String absolutePath = file.getAbsolutePath();
        Intrinsics.i(absolutePath, "this.absolutePath");
        openTimes.put(absolutePath, Long.valueOf(new Date().getTime()));
        HashMap<String, SQLiteDatabase> sqLiteDatabases = sQLiteManager.getSqLiteDatabases();
        if (!sqLiteDatabases.containsKey(file.getAbsolutePath()) || sqLiteDatabases.get(file.getAbsolutePath()) == null) {
            Log.d(SQLiteManager.TAG, Intrinsics.s(file.getAbsolutePath(), " openDatabase"));
            SQLiteDatabase sqLiteDatabase = SQLiteDatabase.openDatabase(file.getAbsolutePath(), null, 1);
            String absolutePath2 = file.getAbsolutePath();
            Intrinsics.i(absolutePath2, "this.absolutePath");
            Intrinsics.i(sqLiteDatabase, "sqLiteDatabase");
            sqLiteDatabases.put(absolutePath2, sqLiteDatabase);
        } else {
            Log.d(SQLiteManager.TAG, Intrinsics.s(file.getAbsolutePath(), " is already open"));
        }
        SQLiteDatabase sQLiteDatabase = sqLiteDatabases.get(file.getAbsolutePath());
        Intrinsics.g(sQLiteDatabase);
        Intrinsics.i(sQLiteDatabase, "sqLiteDatabases[this.absolutePath]!!");
        return sQLiteDatabase;
    }
}
