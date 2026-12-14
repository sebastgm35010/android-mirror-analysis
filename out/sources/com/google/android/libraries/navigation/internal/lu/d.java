package com.google.android.libraries.navigation.internal.lu;

import com.google.android.gms.common.Scopes;
import com.google.android.libraries.navigation.internal.kv.aa;
import com.google.android.libraries.navigation.internal.kv.j;
import com.google.android.libraries.navigation.internal.kv.k;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f28540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f28541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.kv.a f28542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.kv.a f28543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f28544e;

    static {
        j jVar = new j();
        f28540a = jVar;
        f28541b = new j();
        a aVar = new a();
        f28542c = aVar;
        f28543d = new b();
        new aa(Scopes.PROFILE);
        new aa("email");
        f28544e = new k("SignIn.API", aVar, jVar);
    }
}
