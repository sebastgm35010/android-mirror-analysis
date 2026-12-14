package com.google.android.libraries.navigation.internal.wk;

import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import com.google.android.libraries.navigation.internal.mu.ae;
import com.google.android.libraries.navigation.internal.mu.j;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumMap f38706a = new EnumMap(a.class);

    public b() {
        for (a aVar : a.values()) {
            this.f38706a.put(aVar, new EnumMap(c.class));
        }
        a aVar2 = a.PRIMARY;
        c cVar = c.DAY;
        int i7 = com.google.android.libraries.navigation.internal.w.a.f38138h;
        b(aVar2, cVar, i7);
        c cVar2 = c.NIGHT;
        b(aVar2, cVar2, i7);
        a aVar3 = a.SECONDARY;
        int i8 = com.google.android.libraries.navigation.internal.w.a.f38139i;
        b(aVar3, cVar, i8);
        b(aVar3, cVar2, i8);
    }

    public final void a(a aVar, c cVar, @ColorInt int i7) {
        ((EnumMap) this.f38706a.get(aVar)).put(cVar, new ae(i7));
    }

    public final void b(a aVar, c cVar, @ColorRes int i7) {
        ((EnumMap) this.f38706a.get(aVar)).put(cVar, j.f(i7));
    }
}
