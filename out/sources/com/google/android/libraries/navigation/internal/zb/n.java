package com.google.android.libraries.navigation.internal.zb;

import com.google.android.libraries.navigation.internal.yc.da;
import com.google.android.libraries.navigation.internal.yc.dm;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fu;
import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends dm implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f42251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient fu f42252b;

    public n(o oVar) {
        this.f42251a = oVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.libraries.navigation.internal.yc.db, com.google.android.libraries.navigation.internal.yc.dk
    /* JADX INFO: renamed from: b */
    public final Set aF() {
        fu fuVar = this.f42252b;
        if (fuVar != null) {
            return fuVar;
        }
        fu fuVarM = fu.m(da.c(l.f42246a.d(er.q(this.f42251a))).b(m.IGNORE_TYPE_VARIABLE_OR_WILDCARD).g());
        this.f42252b = fuVarM;
        return fuVarM;
    }

    public final Set h() {
        return fu.n(l.f42247b.d(this.f42251a.b()));
    }
}
