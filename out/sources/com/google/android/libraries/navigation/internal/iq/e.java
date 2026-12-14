package com.google.android.libraries.navigation.internal.iq;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentResolver f26699a;

    public e(Context context) {
        this.f26699a = context.getContentResolver();
    }

    @SuppressLint({"Recycle"})
    public final Cursor a(Uri uri, String[] strArr, String[] strArr2) throws b, c {
        a aVar = new a(this, uri, strArr, strArr2);
        try {
            e eVar = aVar.f26694a;
            return eVar.f26699a.query(aVar.f26695b, aVar.f26696c, aVar.f26697d, aVar.f26698e, null);
        } catch (SQLiteException e7) {
            throw new c(e7);
        } catch (SecurityException e8) {
            e = e8;
            throw new b(e);
        } catch (InvocationTargetException e9) {
            e = e9;
            throw new b(e);
        }
    }
}
