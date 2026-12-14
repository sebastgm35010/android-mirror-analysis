package com.google.android.libraries.navigation.internal.wp;

import android.content.SharedPreferences;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class aj implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("SharedPreferencesLoader.class")
    public static final Map f38818a = new ArrayMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f38819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SharedPreferences.OnSharedPreferenceChangeListener f38820c;

    static synchronized void b() {
        Map map = f38818a;
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            SharedPreferences sharedPreferences = ((aj) it.next()).f38819b;
            throw null;
        }
        map.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.wp.i
    @Nullable
    public final Object a(String str) {
        throw null;
    }
}
