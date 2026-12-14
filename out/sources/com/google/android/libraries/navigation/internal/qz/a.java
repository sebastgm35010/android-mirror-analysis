package com.google.android.libraries.navigation.internal.qz;

import com.google.android.libraries.geo.navcore.decoration.impl.DecorationApiImpl;
import com.google.android.libraries.geo.navcore.decoration.jni.DecorationCppInstance;
import com.google.android.libraries.navigation.internal.ael.f;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f33924a;

    public a(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f33924a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        DecorationCppInstance decorationCppInstance = (DecorationCppInstance) this.f33924a.a();
        DecorationApiImpl decorationApiImpl = new DecorationApiImpl();
        decorationApiImpl.f5205a = decorationApiImpl.nativeAllocateAndSubscribe(decorationCppInstance.f5222a);
        return decorationApiImpl;
    }
}
