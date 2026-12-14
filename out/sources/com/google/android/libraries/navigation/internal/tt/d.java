package com.google.android.libraries.navigation.internal.tt;

import com.google.android.libraries.navigation.internal.hm.o;
import com.google.android.libraries.navigation.internal.hm.z;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f36884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f36885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f36888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final EnumMap f36889f = new EnumMap(b.class);

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f36890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c f36891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c f36892c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f36893d;

        public a(c cVar, c cVar2, c cVar3, c cVar4) {
            this.f36890a = cVar;
            this.f36891b = cVar2;
            this.f36892c = cVar3;
            this.f36893d = cVar4;
        }

        public final c a(boolean z6, boolean z7) {
            if (z6) {
                return z7 ? this.f36891b : this.f36893d;
            }
            return z7 ? this.f36890a : this.f36892c;
        }
    }

    public d(z zVar, o oVar, int i7, int i8, int i9) {
        this.f36884a = zVar;
        this.f36885b = oVar;
        this.f36886c = i8;
        this.f36887d = i9;
        this.f36888e = i7 / 110.0f;
    }
}
