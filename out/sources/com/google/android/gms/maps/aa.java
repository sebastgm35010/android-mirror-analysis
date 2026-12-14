package com.google.android.gms.maps;

/* JADX INFO: loaded from: classes3.dex */
final class aa extends com.google.android.libraries.navigation.internal.lq.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GoogleMap.CancelableCallback f3308a;

    public aa(GoogleMap.CancelableCallback cancelableCallback) {
        this.f3308a = cancelableCallback;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.g
    public final void a() {
        this.f3308a.onCancel();
    }

    @Override // com.google.android.libraries.navigation.internal.lq.g
    public final void b() {
        this.f3308a.onFinish();
    }
}
