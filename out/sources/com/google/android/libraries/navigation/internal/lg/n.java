package com.google.android.libraries.navigation.internal.lg;

import android.os.IBinder;
import com.google.android.libraries.navigation.internal.kz.ba;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f28300a;

    public n(Object obj) {
        this.f28300a = obj;
    }

    public static Object a(l lVar) {
        if (lVar instanceof n) {
            return ((n) lVar).f28300a;
        }
        IBinder iBinderAsBinder = lVar.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i7 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i7++;
                field = field2;
            }
        }
        if (i7 != 1) {
            throw new IllegalArgumentException("Unexpected number of IObjectWrapper declared fields: " + declaredFields.length);
        }
        ba.j(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e7) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e7);
        } catch (NullPointerException e8) {
            throw new IllegalArgumentException("Binder object is null.", e8);
        }
    }
}
