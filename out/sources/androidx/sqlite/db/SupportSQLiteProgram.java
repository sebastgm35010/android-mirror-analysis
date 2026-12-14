package androidx.sqlite.db;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public interface SupportSQLiteProgram extends Closeable {
    void bindBlob(int i7, byte[] bArr);

    void bindDouble(int i7, double d7);

    void bindLong(int i7, long j7);

    void bindNull(int i7);

    void bindString(int i7, String str);

    void clearBindings();
}
