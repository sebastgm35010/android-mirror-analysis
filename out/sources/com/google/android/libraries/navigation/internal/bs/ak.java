package com.google.android.libraries.navigation.internal.bs;

/* JADX INFO: loaded from: classes4.dex */
enum ak {
    DISTANCE_FROM_START_METERS(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.bs.ai
        @Override // com.google.android.libraries.navigation.internal.ya.aa
        public final Object a(Object obj) {
            return Integer.valueOf(((ah) obj).f20912a);
        }
    }, true),
    ETA_SECONDS(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.bs.aj
        @Override // com.google.android.libraries.navigation.internal.ya.aa
        public final Object a(Object obj) {
            return Integer.valueOf(((ah) obj).f20913b);
        }
    }, false);


    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20918c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.aa f20919e;

    ak(com.google.android.libraries.navigation.internal.ya.aa aaVar, boolean z6) {
        this.f20919e = aaVar;
        this.f20918c = z6;
    }

    public final double a(ah ahVar) {
        return ((Integer) this.f20919e.a(ahVar)).intValue();
    }
}
