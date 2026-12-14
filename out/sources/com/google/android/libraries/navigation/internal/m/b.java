package com.google.android.libraries.navigation.internal.m;

import android.app.Application;
import android.content.Context;
import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.ye.an;
import com.google.android.libraries.navigation.internal.ye.h;
import com.google.android.libraries.navigation.internal.ye.j;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final WeakHashMap f28663a = new WeakHashMap();

    public static com.google.android.libraries.navigation.internal.l.a a(Context context) {
        WeakHashMap weakHashMap = f28663a;
        WeakReference weakReference = (WeakReference) weakHashMap.get(context);
        com.google.android.libraries.navigation.internal.l.a aVar = null;
        com.google.android.libraries.navigation.internal.l.a aVar2 = weakReference != null ? (com.google.android.libraries.navigation.internal.l.a) weakReference.get() : null;
        if (aVar2 == null) {
            if (context instanceof Application) {
                ((h) ((h) j.f40274b.h(an.MEDIUM)).F(2)).p("DarkModeIndicator queried from the Application context instead of activity");
            } else {
                aVar = (com.google.android.libraries.navigation.internal.l.a) com.google.android.libraries.navigation.internal.iw.a.a(c.class, context).b(new aa() { // from class: com.google.android.libraries.navigation.internal.m.a
                    @Override // com.google.android.libraries.navigation.internal.ya.aa
                    public final Object a(Object obj) {
                        return ((c) obj).a();
                    }
                }).f();
            }
            if (aVar != null) {
                weakHashMap.put(context, new WeakReference(aVar));
            }
            aVar2 = aVar;
        }
        return aVar2 != null ? aVar2 : ((d) com.google.android.libraries.navigation.internal.iw.b.a(d.class)).bP();
    }
}
