package com.google.android.libraries.navigation.internal.fo;

import android.content.Context;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f24421a = new EnumMap(c.class);

    public static synchronized void a(Context context) {
        Iterator it = f24421a.values().iterator();
        while (it.hasNext()) {
            ((e) it.next()).a(context);
        }
    }
}
