package com.google.android.libraries.navigation.internal.fz;

import android.accounts.Account;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.easyconn.carman.mirror.MirrorGoogleCard;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension({"SMAP\nGmmAccount.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GmmAccount.kt\ncom/google/android/apps/gmm/shared/account/GmmAccount$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,445:1\n1#2:446\n*E\n"})
public final class e {
    public static final d a(Account account) {
        if (Intrinsics.e(account.type, "com.google")) {
            return d.GOOGLE;
        }
        if (!Intrinsics.e(account.type, MirrorGoogleCard.PACKAGE_NAME)) {
            throw new IllegalArgumentException("GmmAccount requires a known type. ".concat(""));
        }
        if (Intrinsics.e(account.name, ((Account) f.f24606a).name)) {
            return d.SIGNED_OUT;
        }
        String name = account.name;
        Intrinsics.i(name, "name");
        return kotlin.text.m.I(name, "incognito@", false, 2, null) ? d.INCOGNITO : d.UNKNOWN;
    }
}
