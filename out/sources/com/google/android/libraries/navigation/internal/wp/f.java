package com.google.android.libraries.navigation.internal.wp;

import android.net.Uri;
import androidx.collection.SimpleArrayMap;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SimpleArrayMap f38832a;

    public f(SimpleArrayMap simpleArrayMap) {
        this.f38832a = simpleArrayMap;
    }

    public final String a(Uri uri, String str, String str2) {
        SimpleArrayMap simpleArrayMap = uri != null ? (SimpleArrayMap) this.f38832a.get(uri.toString()) : null;
        if (simpleArrayMap == null) {
            return null;
        }
        if (str != null) {
            str2 = str.concat(str2);
        }
        return (String) simpleArrayMap.get(str2);
    }
}
