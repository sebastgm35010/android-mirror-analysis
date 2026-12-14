package com.google.android.libraries.navigation.internal.fz;

import android.accounts.Account;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension({"SMAP\nGmmAccount.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GmmAccount.kt\ncom/google/android/apps/gmm/shared/account/GmmAccount\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,445:1\n1#2:446\n*E\n"})
public class h extends Account {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f24610c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @JvmField
    public static final f f24611d = f.f24606a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @JvmField
    public static final g f24612e = g.f24608a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f24613f;

    public h(String str, String str2) {
        super(str, str2);
        this.f24613f = str;
    }

    @JvmStatic
    public static final h c(Account account) {
        h hVar;
        h lVar;
        if (account != null) {
            if (account instanceof h) {
                hVar = (h) account;
            } else {
                d dVarA = e.a(account);
                d dVar = d.UNKNOWN;
                int iOrdinal = dVarA.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        String name = account.name;
                        Intrinsics.i(name, "name");
                        String type = account.type;
                        Intrinsics.i(type, "type");
                        lVar = new l(name, type);
                    } else if (iOrdinal == 2) {
                        String name2 = account.name;
                        Intrinsics.i(name2, "name");
                        lVar = new m(name2);
                    } else {
                        if (iOrdinal != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        hVar = f.f24606a;
                    }
                    hVar = lVar;
                } else {
                    hVar = g.f24608a;
                }
            }
            if (hVar != null) {
                return hVar;
            }
        }
        return f.f24606a;
    }

    public boolean aj() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public String d() {
        return this.f24613f;
    }

    public String e() {
        return null;
    }

    public boolean f() {
        return false;
    }

    public boolean g() {
        return false;
    }
}
