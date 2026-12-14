package com.google.android.libraries.navigation.internal.bs;

import j$.time.Duration;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Duration f21113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Duration f21114b;

    @Override // com.google.android.libraries.navigation.internal.bs.aa
    public final ab a() {
        Duration duration = this.f21114b;
        if (duration != null) {
            return new j(duration, this.f21113a);
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.libraries.navigation.internal.bs.aa
    public final void b(Duration duration) {
        Objects.requireNonNull(duration);
        this.f21114b = duration;
    }
}
