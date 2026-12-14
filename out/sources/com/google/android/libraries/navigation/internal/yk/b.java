package com.google.android.libraries.navigation.internal.yk;

import com.google.android.libraries.navigation.internal.yg.l;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f40479c;

    public b(com.google.android.libraries.navigation.internal.yg.c cVar, int i7, a aVar) {
        super(cVar, i7);
        this.f40479c = aVar;
        StringBuilder sb = new StringBuilder("%");
        cVar.f(sb);
        sb.append(true != cVar.d() ? 't' : 'T');
        sb.append(aVar.G);
    }

    @Override // com.google.android.libraries.navigation.internal.yk.c
    public final void a(d dVar, Object obj) {
        a aVar = this.f40479c;
        if ((obj instanceof Date) || (obj instanceof Calendar) || (obj instanceof Long)) {
            com.google.android.libraries.navigation.internal.yg.c cVar = this.f40481b;
            StringBuilder sb = new StringBuilder("%");
            cVar.f(sb);
            sb.append(true != cVar.d() ? 't' : 'T');
            sb.append(aVar.G);
            ((com.google.android.libraries.navigation.internal.yg.a) dVar).f40306b.append(String.format(l.f40367a, sb.toString(), obj));
            return;
        }
        com.google.android.libraries.navigation.internal.yg.a.c(((com.google.android.libraries.navigation.internal.yg.a) dVar).f40306b, obj, "%t" + aVar.G);
    }
}
