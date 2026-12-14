package com.google.android.libraries.navigation.internal.ss;

import android.app.Service;
import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.st.e;
import com.google.android.libraries.navigation.internal.vd.g;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f36147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f36148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f36149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f36150d;

    public d(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4) {
        this.f36147a = aVar;
        this.f36148b = aVar2;
        this.f36149c = aVar3;
        this.f36150d = aVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final a a() {
        return new a(((com.google.android.libraries.navigation.internal.vd.f) this.f36147a).a(), ((e) this.f36148b).a(), (g) this.f36149c.a(), (Service) ((com.google.android.libraries.navigation.internal.ael.g) this.f36150d).f18183a);
    }
}
