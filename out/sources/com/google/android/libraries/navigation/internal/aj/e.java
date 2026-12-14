package com.google.android.libraries.navigation.internal.aj;

import android.app.Application;
import android.content.Context;
import android.util.TypedValue;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import com.google.android.libraries.navigation.internal.em.f;
import com.google.android.libraries.navigation.internal.em.g;
import com.google.android.libraries.navigation.internal.mu.j;
import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ye.h;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static a a(@ColorRes int i7, @ColorRes int i8) {
        return new a(j.f(i7), j.f(i8));
    }

    public static b b(@DrawableRes int i7, @DrawableRes int i8) {
        return new b(j.g(i7), j.g(i8));
    }

    static Object c(c cVar, Context context) {
        return d(context) ? cVar.e() : cVar.d();
    }

    public static boolean d(Context context) {
        an anVarH;
        TypedValue typedValue = new TypedValue();
        int i7 = context.getTheme().resolveAttribute(com.google.android.libraries.navigation.internal.f.a.f24197a, typedValue, true) ? d.a()[typedValue.data] : 1;
        com.google.android.libraries.navigation.internal.em.b bVar = null;
        if (i7 == 0) {
            throw null;
        }
        int i8 = i7 - 1;
        if (i8 == 1) {
            return true;
        }
        if (i8 != 2) {
            WeakHashMap weakHashMap = com.google.android.libraries.navigation.internal.em.e.f24017a;
            WeakReference weakReference = (WeakReference) weakHashMap.get(context);
            com.google.android.libraries.navigation.internal.em.b bVar2 = weakReference != null ? (com.google.android.libraries.navigation.internal.em.b) weakReference.get() : null;
            if (bVar2 == null) {
                if (context instanceof Application) {
                    ((h) ((h) com.google.android.libraries.navigation.internal.ye.j.f40274b.h(com.google.android.libraries.navigation.internal.ye.an.MEDIUM)).F(417)).p("NightModeIndicator queried from the Application context instead of activity");
                } else {
                    bVar = (com.google.android.libraries.navigation.internal.em.b) com.google.android.libraries.navigation.internal.iw.a.a(f.class, context).b(new aa() { // from class: com.google.android.libraries.navigation.internal.em.c
                        @Override // com.google.android.libraries.navigation.internal.ya.aa
                        public final Object a(Object obj) {
                            return ((f) obj).a();
                        }
                    }).f();
                }
                if (bVar != null) {
                    weakHashMap.put(context, new WeakReference(bVar));
                }
                bVar2 = bVar;
            }
            if (bVar2 == null) {
                try {
                    anVarH = an.h(com.google.android.libraries.navigation.internal.iw.b.f26748a.a(g.class));
                } catch (ClassCastException unused) {
                    anVarH = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                }
                bVar2 = (com.google.android.libraries.navigation.internal.em.b) anVarH.b(new aa() { // from class: com.google.android.libraries.navigation.internal.em.d
                    @Override // com.google.android.libraries.navigation.internal.ya.aa
                    public final Object a(Object obj) {
                        return ((g) obj).c();
                    }
                }).f();
            }
            if (bVar2 != null && bVar2.c()) {
                return true;
            }
            com.google.android.libraries.navigation.internal.m.b.a(context);
        }
        return false;
    }
}
