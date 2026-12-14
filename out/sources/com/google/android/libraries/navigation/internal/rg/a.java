package com.google.android.libraries.navigation.internal.rg;

import com.google.android.libraries.navigation.internal.bs.ab;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.bs.i;
import com.google.android.libraries.navigation.internal.di.w;
import j$.time.Duration;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bd f34040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bn f34041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34042c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34043d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34044e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34045f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34046g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34047h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ab f34048i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ab f34049j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f34050k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f34051l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public w f34052m;

    public a(bd bdVar) {
        i iVar = new i();
        Duration duration = b.f34053a;
        iVar.b(duration);
        this.f34048i = iVar.a();
        i iVar2 = new i();
        iVar2.b(duration);
        this.f34049j = iVar2.a();
        this.f34040a = bdVar;
    }

    public final String toString() {
        return new b(this).toString();
    }
}
