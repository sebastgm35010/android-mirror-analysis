package com.google.android.libraries.navigation.internal.rl;

/* JADX INFO: loaded from: classes4.dex */
final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f34117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f34118b;

    @Override // com.google.android.libraries.navigation.internal.rl.c
    public final d a() {
        if (this.f34118b == 1) {
            return new b(this.f34117a);
        }
        throw new IllegalStateException("Missing required properties: hideDestinationPins");
    }

    @Override // com.google.android.libraries.navigation.internal.rl.c
    public final void b(boolean z6) {
        this.f34117a = z6;
        this.f34118b = (byte) 1;
    }
}
