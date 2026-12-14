package com.google.android.libraries.navigation.internal.mk;

import java.util.HashSet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class bc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f28770a;

    public bc(Function1 invalidate) {
        Intrinsics.j(invalidate, "invalidate");
        this.f28770a = invalidate;
        new HashSet();
    }
}
