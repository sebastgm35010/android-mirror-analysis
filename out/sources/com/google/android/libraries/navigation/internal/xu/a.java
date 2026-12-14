package com.google.android.libraries.navigation.internal.xu;

import com.google.android.libraries.navigation.internal.xt.ar;
import com.google.android.libraries.navigation.internal.xt.au;
import com.google.android.libraries.navigation.internal.xt.j;
import e6.c;
import e6.q;
import e6.r;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends q.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q.b f39407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ar f39408b = new ar(j.c());

    public a(q.b bVar) {
        this.f39407a = bVar;
    }

    @Override // e6.q.b
    public final void onCanceled(q qVar, r rVar) {
        ar arVarA = ar.a(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        ar.b(this.f39408b);
        try {
            this.f39407a.onCanceled(qVar, rVar);
        } finally {
            ar.b(arVarA);
        }
    }

    @Override // e6.q.b
    public final void onFailed(q qVar, r rVar, c cVar) {
        ar arVarA = ar.a(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        ar.b(this.f39408b);
        try {
            this.f39407a.onFailed(qVar, rVar, cVar);
        } finally {
            ar.b(arVarA);
        }
    }

    @Override // e6.q.b
    public final void onReadCompleted(q qVar, r rVar, ByteBuffer byteBuffer) throws Exception {
        ar arVarA = ar.a(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        ar.b(this.f39408b);
        try {
            this.f39407a.onReadCompleted(qVar, rVar, byteBuffer);
        } finally {
            ar.b(arVarA);
        }
    }

    @Override // e6.q.b
    public final void onRedirectReceived(q qVar, r rVar, String str) throws Exception {
        ar arVarA = ar.a(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        ar.b(this.f39408b);
        try {
            this.f39407a.onRedirectReceived(qVar, rVar, str);
        } finally {
            ar.b(arVarA);
        }
    }

    @Override // e6.q.b
    public final void onResponseStarted(q qVar, r rVar) throws Exception {
        ar arVarA = ar.a(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        ar.b(this.f39408b);
        try {
            this.f39407a.onResponseStarted(qVar, rVar);
        } finally {
            ar.b(arVarA);
        }
    }

    @Override // e6.q.b
    public final void onSucceeded(q qVar, r rVar) {
        ar arVarA = ar.a(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        ar.b(this.f39408b);
        try {
            this.f39407a.onSucceeded(qVar, rVar);
        } finally {
            ar.b(arVarA);
        }
    }
}
