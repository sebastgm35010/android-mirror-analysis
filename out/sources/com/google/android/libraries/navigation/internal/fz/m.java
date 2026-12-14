package com.google.android.libraries.navigation.internal.fz;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.mirror.MirrorGoogleCard;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f24620a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String sessionId) {
        super("incognito@".concat(String.valueOf(StringsKt__StringsKt.u0(sessionId, "incognito@"))), MirrorGoogleCard.PACKAGE_NAME);
        Intrinsics.j(sessionId, "sessionId");
        d dVar = d.UNKNOWN;
        this.f24620a = true;
    }

    @Override // com.google.android.libraries.navigation.internal.fz.h
    public final boolean g() {
        return this.f24620a;
    }
}
