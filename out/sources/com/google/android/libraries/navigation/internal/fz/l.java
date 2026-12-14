package com.google.android.libraries.navigation.internal.fz;

import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension({"SMAP\nGmmAccount.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GmmAccount.kt\ncom/google/android/apps/gmm/shared/account/GoogleAccount\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,445:1\n1#2:446\n*E\n"})
public final class l extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f24617a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f24618b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f24619g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String name, String type) {
        super(name, type);
        Intrinsics.j(name, "name");
        Intrinsics.j(type, "type");
        if (!Intrinsics.e("com.google", type)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        LazyKt__LazyJVMKt.b(new k(this));
        d dVar = d.UNKNOWN;
        this.f24618b = true;
        this.f24619g = name;
    }

    @Override // com.google.android.libraries.navigation.internal.fz.h
    public final String d() {
        throw new IllegalStateException("Must set accountIdProvider when using Gaia GmmAccounts");
    }

    @Override // com.google.android.libraries.navigation.internal.fz.h
    public final String e() {
        return this.f24619g;
    }

    @Override // com.google.android.libraries.navigation.internal.fz.h
    public final boolean f() {
        return this.f24618b;
    }
}
