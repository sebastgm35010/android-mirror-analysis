package com.google.android.libraries.navigation.internal.sf;

import com.google.android.apps.gmm.jni.util.NativeHelper;
import com.google.android.libraries.navigation.internal.ip.x;
import com.google.android.libraries.navigation.internal.ya.aa;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f35340a;

    public c(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f35340a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        return com.google.android.libraries.navigation.internal.xw.a.a(NativeHelper.a(null)).b(new aa() { // from class: com.google.android.libraries.geo.navcore.jni.a
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                if (!NavCppInstance.nativeInitClass()) {
                    throw new IllegalStateException("Failed to initialize NavCppInstance");
                }
                NavCppInstance navCppInstance = new NavCppInstance();
                navCppInstance.f5336a = navCppInstance.nativeAllocate();
                return navCppInstance;
            }
        }, ((x) this.f35340a).a());
    }
}
