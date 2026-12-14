package com.google.android.libraries.navigation.internal.lz;

import android.content.ContentResolver;
import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f28647a;

    static {
        Uri uri = d.f28648a;
        f28647a = f.a();
    }

    public static int a(ContentResolver contentResolver) {
        Object obj;
        int i7;
        Integer numValueOf;
        e eVar = f28647a;
        m.d(contentResolver);
        synchronized (eVar) {
            ((m) eVar).b(contentResolver);
            obj = ((m) eVar).f28656d;
            i7 = -1;
            numValueOf = (Integer) m.e(((m) eVar).f28654b, "location:proks_config", -1);
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        String strA = ((m) eVar).a(contentResolver, "location:proks_config");
        if (strA != null) {
            try {
                int i8 = Integer.parseInt(strA);
                numValueOf = Integer.valueOf(i8);
                i7 = i8;
            } catch (NumberFormatException unused) {
            }
        }
        synchronized (eVar) {
            ((m) eVar).c(obj, ((m) eVar).f28654b, "location:proks_config", numValueOf);
        }
        return i7;
    }

    public static long b(ContentResolver contentResolver) {
        Object obj;
        long j7;
        Long lValueOf;
        e eVar = f28647a;
        m.d(contentResolver);
        synchronized (eVar) {
            ((m) eVar).b(contentResolver);
            obj = ((m) eVar).f28656d;
            j7 = 0;
            lValueOf = (Long) m.e(((m) eVar).f28655c, "android_id", 0L);
        }
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        String strA = ((m) eVar).a(contentResolver, "android_id");
        if (strA != null) {
            try {
                long j8 = Long.parseLong(strA);
                lValueOf = Long.valueOf(j8);
                j7 = j8;
            } catch (NumberFormatException unused) {
            }
        }
        synchronized (eVar) {
            ((m) eVar).c(obj, ((m) eVar).f28655c, "android_id", lValueOf);
        }
        return j7;
    }
}
