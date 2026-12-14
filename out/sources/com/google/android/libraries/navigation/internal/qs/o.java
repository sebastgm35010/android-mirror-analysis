package com.google.android.libraries.navigation.internal.qs;

import com.google.android.libraries.navigation.internal.nu.as;
import com.google.android.libraries.navigation.internal.nu.au;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final au f33853a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public as f33855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f33856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f33857e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33854b = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f33858f = new ArrayList();

    public o(int i7, au auVar) {
        this.f33856d = i7;
        this.f33853a = auVar;
    }

    final synchronized int a(i iVar) {
        int iB;
        this.f33858f.add(iVar);
        iB = b() - 1;
        as asVar = this.f33855c;
        if (asVar != null) {
            iVar.a(asVar);
        }
        return iB;
    }

    final synchronized int b() {
        return this.f33858f.size();
    }

    final synchronized p c() {
        as asVar;
        try {
            if (this.f33855c == null) {
                au auVar = this.f33853a;
                int i7 = this.f33856d;
                Locale locale = Locale.US;
                int i8 = this.f33857e;
                this.f33857e = i8 + 1;
                as asVarH = auVar.h(String.format(locale, "style_collection_%d_%d", Integer.valueOf(i7), Integer.valueOf(i8)));
                Iterator it = this.f33858f.iterator();
                while (it.hasNext()) {
                    ((i) it.next()).a(asVarH);
                }
                this.f33855c = asVarH;
            }
            this.f33854b++;
            asVar = this.f33855c;
            ar.q(asVar);
        } catch (Throwable th) {
            throw th;
        }
        return new p(asVar, this);
    }
}
