package com.carbit.carbox.CBCore.y;

import com.carbit.carbox.CBCore.f0.C0437il;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.y.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0449il {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Object m789O8oO888(List<?> list) {
        Object objM115O8oO888 = C0437il.f359o0o0.m115O8oO888(list);
        if (objM115O8oO888 != null) {
            return objM115O8oO888;
        }
        Object objM115O8oO889 = C0437il.f357O8.m115O8oO888(new Object[0]);
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            C0437il.f360oO.m121O8oO888(objM115O8oO889, it.next());
        }
        C0437il.f356O.m121O8oO888(objM115O8oO889, Boolean.TRUE);
        return objM115O8oO889;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m790O8oO888(Method method) {
        return method != null && method.getReturnType() == C0437il.f358Ooo;
    }
}
