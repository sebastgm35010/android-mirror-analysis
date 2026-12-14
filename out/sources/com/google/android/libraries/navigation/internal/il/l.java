package com.google.android.libraries.navigation.internal.il;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26522a;

    public l(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f26522a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Runnable a() {
        final com.google.android.libraries.navigation.internal.aei.a aVarC = com.google.android.libraries.navigation.internal.ael.e.c(this.f26522a);
        return new Runnable() { // from class: com.google.android.libraries.navigation.internal.il.e
            @Override // java.lang.Runnable
            public final void run() {
                ((com.google.android.libraries.navigation.internal.ik.a) aVarC.a()).a();
            }
        };
    }
}
