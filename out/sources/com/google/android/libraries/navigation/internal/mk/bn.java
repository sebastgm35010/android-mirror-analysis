package com.google.android.libraries.navigation.internal.mk;

import android.view.View;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes4.dex */
final class bn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ya.an f28784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ya.an f28785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ya.an f28786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class f28787d;

    public bn(Class cls) {
        this.f28787d = cls;
    }

    public static final View b(Constructor constructor, Object... objArr) {
        try {
            return (View) constructor.newInstance(objArr);
        } catch (ReflectiveOperationException e7) {
            throw new com.google.android.libraries.navigation.internal.ya.cb(e7);
        }
    }

    public final com.google.android.libraries.navigation.internal.ya.an a(Class[] clsArr) {
        try {
            return com.google.android.libraries.navigation.internal.ya.an.i(this.f28787d.getConstructor(clsArr));
        } catch (NoSuchMethodException unused) {
            return com.google.android.libraries.navigation.internal.ya.a.f39427a;
        }
    }
}
