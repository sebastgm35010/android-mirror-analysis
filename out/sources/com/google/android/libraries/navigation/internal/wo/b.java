package com.google.android.libraries.navigation.internal.wo;

import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.ya.ah;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.yc.ht;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38794a;

    private b(String str) {
        this.f38794a = str;
    }

    public static b a(b bVar, b... bVarArr) {
        return new b(String.valueOf(bVar.f38794a).concat(String.valueOf(new ah("").f(ht.h(Arrays.asList(bVarArr), new aa() { // from class: com.google.android.libraries.navigation.internal.wo.a
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return ((b) obj).f38794a;
            }
        })))));
    }

    public static b b(Class cls) {
        return c(null, cls);
    }

    public static b c(@Nullable String str, Class cls) {
        if (aq.c(str)) {
            return new b(cls.getSimpleName());
        }
        return new b(String.valueOf(str).concat(cls.getSimpleName()));
    }

    public static b d(String str) {
        return new b(str);
    }

    public static b e(Enum r6) {
        return f(null, r6);
    }

    public static b f(@Nullable String str, Enum r6) {
        if (aq.c(str)) {
            return new b(r6.name());
        }
        return new b(String.valueOf(str).concat(String.valueOf(r6.name())));
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof b) {
            return this.f38794a.equals(((b) obj).f38794a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f38794a.hashCode();
    }

    public final String toString() {
        return this.f38794a;
    }
}
