package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;

/* JADX INFO: loaded from: classes4.dex */
public class am extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ah f29060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ap f29061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ap f29062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ ap f29063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ ap f29064e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am(Object[] objArr, ah ahVar, ap apVar, ap apVar2, ap apVar3, ap apVar4) {
        super(objArr);
        this.f29060a = ahVar;
        this.f29061b = apVar;
        this.f29062c = apVar2;
        this.f29063d = apVar3;
        this.f29064e = apVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ah
    public final Drawable a(Context context) {
        ap apVar = this.f29064e;
        ap apVar2 = this.f29063d;
        ap apVar3 = this.f29062c;
        return new InsetDrawable(this.f29060a.a(context), this.f29061b.d(context), apVar3.d(context), apVar2.d(context), apVar.d(context));
    }
}
