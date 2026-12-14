package com.google.android.libraries.navigation.internal.aer;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public enum ci {
    OK(0),
    CANCELLED(1),
    UNKNOWN(2),
    INVALID_ARGUMENT(3),
    DEADLINE_EXCEEDED(4),
    NOT_FOUND(5),
    ALREADY_EXISTS(6),
    PERMISSION_DENIED(7),
    RESOURCE_EXHAUSTED(8),
    FAILED_PRECONDITION(9),
    ABORTED(10),
    OUT_OF_RANGE(11),
    UNIMPLEMENTED(12),
    INTERNAL(13),
    UNAVAILABLE(14),
    DATA_LOSS(15),
    UNAUTHENTICATED(16);


    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f18427r;

    ci(int i7) {
        this.f18427r = i7;
        Charset charset = com.google.android.libraries.navigation.internal.ya.t.f39544a;
    }

    public final cl a() {
        return (cl) cl.f18428a.get(this.f18427r);
    }
}
