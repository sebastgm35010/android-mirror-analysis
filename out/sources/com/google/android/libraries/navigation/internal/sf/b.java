package com.google.android.libraries.navigation.internal.sf;

import com.google.android.libraries.geo.navcore.guidance.impl.NavApiImpl;
import com.google.android.libraries.geo.navcore.jni.NavCppInstance;
import com.google.android.libraries.navigation.internal.ip.x;
import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f35338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f35339b;

    public b(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f35338a = aVar;
        this.f35339b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        bh bhVar = (bh) this.f35338a.a();
        bl blVarA = ((x) this.f35339b).a();
        final NavApiImpl navApiImpl = new NavApiImpl(blVarA);
        synchronized (navApiImpl) {
            navApiImpl.f5223a = com.google.android.libraries.navigation.internal.xw.a.a(bhVar).b(new aa() { // from class: com.google.android.libraries.geo.navcore.guidance.impl.ac
                @Override // com.google.android.libraries.navigation.internal.ya.aa
                public final Object a(Object obj) {
                    NavApiImpl.nativeInitClass();
                    return Long.valueOf(navApiImpl.nativeAllocateAndSubscribe(((NavCppInstance) obj).a()));
                }
            }, blVarA);
        }
        return navApiImpl;
    }
}
