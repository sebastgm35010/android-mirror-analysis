package com.google.android.libraries.navigation.internal.fz;

import android.accounts.Account;
import net.easyconn.carman.mirror.MirrorGoogleCard;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f24606a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f24607b;

    static {
        d dVar = d.UNKNOWN;
        f24607b = true;
    }

    private f() {
        super("signedout@", MirrorGoogleCard.PACKAGE_NAME);
    }

    public final String a() {
        a aVar = i.f24614a;
        if (aVar == null) {
            return null;
        }
        new Account(this.f24613f, MirrorGoogleCard.PACKAGE_NAME);
        return (String) aVar.b();
    }

    @Override // com.google.android.libraries.navigation.internal.fz.h
    public final boolean b() {
        return f24607b;
    }
}
