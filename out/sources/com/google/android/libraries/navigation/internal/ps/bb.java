package com.google.android.libraries.navigation.internal.ps;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ace.jb;
import com.google.android.libraries.navigation.internal.adh.dg;

/* JADX INFO: loaded from: classes4.dex */
public final class bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final br f32497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f32498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cc f32499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ace.bm f32500d = null;

    private bb(br brVar, f fVar, cc ccVar) {
        this.f32497a = brVar;
        this.f32498b = fVar;
        this.f32499c = ccVar;
    }

    public static bb a(byte[] bArr) throws com.google.android.libraries.navigation.internal.adh.cc {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ParsedCommonStyleData.fromProto");
        try {
            com.google.android.libraries.navigation.internal.acf.a aVar = new com.google.android.libraries.navigation.internal.acf.a(com.google.android.libraries.navigation.internal.adh.ar.b());
            try {
                aVar.o(bArr, bArr.length);
                com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("ParsedCommonStyleData.fromProto - StyleTransforms");
                try {
                    br brVar = new br(aVar);
                    if (dVarB2 != null) {
                        Trace.endSection();
                    }
                    com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("ParsedCommonStyleData.fromProto - AnnotationAttributeMatcher");
                    try {
                        f fVar = new f(!aVar.f12489b.e(0) ? com.google.android.libraries.navigation.internal.ace.y.f12483a : (com.google.android.libraries.navigation.internal.ace.y) ((dg) com.google.android.libraries.navigation.internal.ace.y.f12483a.H(7)).j(aVar.f12531t, aVar.f12489b.b(0), aVar.f12489b.a(0), aVar.f12488a));
                        if (dVarB3 != null) {
                            Trace.endSection();
                        }
                        com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("ParsedCommonStyleData.fromProto - TransitionAnimationTable");
                        try {
                            cc ccVar = new cc(!aVar.f12489b.e(1) ? jb.f12373a : (jb) ((dg) jb.f12373a.H(7)).j(aVar.f12531t, aVar.f12489b.b(1), aVar.f12489b.a(1), aVar.f12488a));
                            if (dVarB4 != null) {
                                Trace.endSection();
                            }
                            bb bbVar = new bb(brVar, fVar, ccVar);
                            if (dVarB != null) {
                                Trace.endSection();
                            }
                            return bbVar;
                        } catch (Throwable th) {
                            if (dVarB4 != null) {
                                try {
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        if (dVarB3 != null) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    if (dVarB2 != null) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                    }
                    throw th5;
                }
            } catch (IndexOutOfBoundsException e7) {
                throw new com.google.android.libraries.navigation.internal.adh.cc("Error during lazy parsing " + e7.toString());
            }
        } catch (Throwable th7) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                }
            }
            throw th7;
        }
    }
}
