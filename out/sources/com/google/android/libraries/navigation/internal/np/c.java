package com.google.android.libraries.navigation.internal.np;

import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public br f29418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f29419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f29420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f29421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f29423f;

    @Override // com.google.android.libraries.navigation.internal.np.l
    public final l a(boolean z6) {
        this.f29423f = z6;
        this.f29421d = (byte) (this.f29421d | 2);
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.np.l
    public final m b() {
        br brVar;
        q qVar;
        String str;
        if (this.f29421d == 3 && (brVar = this.f29418a) != null && this.f29422e != 0 && (qVar = this.f29419b) != null && (str = this.f29420c) != null) {
            return new d(brVar, 1, qVar, this.f29423f, str);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f29418a == null) {
            sb.append(" useSurfaceView");
        }
        if (this.f29422e == 0) {
            sb.append(" mapRuntimeType");
        }
        if (this.f29419b == null) {
            sb.append(" mapPipesConfig");
        }
        if ((this.f29421d & 1) == 0) {
            sb.append(" usePlaceResolver");
        }
        if ((this.f29421d & 2) == 0) {
            sb.append(" forceHardwareAccelerated");
        }
        if (this.f29420c == null) {
            sb.append(" glMapThreadName");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
