package com.carbit.carbox.CBCore.x;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes.dex */
public class iIlLiL {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final Regex f868O8oO888 = new Regex("^[a-zA-Z_][a-zA-Z0-9_]+(\\.[a-zA-Z_][a-zA-Z0-9_]+)+$");

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Class<?>[] m706O8oO888(Class<?> cls) {
        HashSet hashSet = new HashSet();
        m704O8oO888(cls, (HashSet<Class<?>>) hashSet);
        if (cls.isInterface()) {
            hashSet.add(cls);
        }
        Class<?>[] clsArr = new Class[hashSet.size()];
        hashSet.toArray(clsArr);
        return clsArr;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static void m707O8(Object[] objArr) {
        if (objArr == null) {
            return;
        }
        for (int i7 = 0; i7 < objArr.length; i7++) {
            Object obj = objArr[i7];
            if (obj instanceof Integer) {
                ((Integer) obj).intValue();
                objArr[i7] = Integer.valueOf(com.carbit.carboxcore.IL1Iii.m797o0o8());
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static <T> T m708Ooo(Object[] objArr, Class<T> cls) {
        int iM670O8oO888;
        if (objArr == null || (iM670O8oO888 = ILil.m670O8oO888(objArr, cls, 0)) == -1) {
            return null;
        }
        return (T) objArr[iM670O8oO888];
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static void m710o0o0(Object[] objArr) {
        int iM674Ooo = ILil.m674Ooo(objArr, String.class);
        if (iM674Ooo != -1) {
            String str = (String) objArr[iM674Ooo];
            if (f868O8oO888.d(str) && !str.startsWith("android.permission.") && !com.carbit.carboxcore.IL1Iii.Oo().equals(str) && com.carbit.carboxcore.IL1Iii.m801O8().m819O8(str, com.carbit.carbox.CBCore.a.IL1Iii.Oo())) {
                objArr[iM674Ooo] = com.carbit.carboxcore.IL1Iii.Oo();
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m704O8oO888(Class<?> cls, HashSet<Class<?>> hashSet) {
        Class<?>[] interfaces = cls.getInterfaces();
        if (interfaces.length != 0) {
            hashSet.addAll(Arrays.asList(interfaces));
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass == null || superclass == Object.class) {
            return;
        }
        Class<? super Object> superclass2 = cls.getSuperclass();
        Objects.requireNonNull(superclass2);
        m704O8oO888(superclass2, hashSet);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static String m709Ooo(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        for (int i7 = 0; i7 < objArr.length; i7++) {
            Object obj = objArr[i7];
            if (obj instanceof String) {
                String str = (String) obj;
                if (f868O8oO888.d(str) && !str.startsWith("android.permission.") && !com.carbit.carboxcore.IL1Iii.Oo().equals(str) && com.carbit.carboxcore.IL1Iii.m801O8().m819O8(str, com.carbit.carbox.CBCore.a.IL1Iii.Oo())) {
                    objArr[i7] = com.carbit.carboxcore.IL1Iii.Oo();
                    return str;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static <T> T m703O8oO888(Object[] objArr, Class<T> cls) {
        int iM669O8oO888;
        if (objArr == null || (iM669O8oO888 = ILil.m669O8oO888(objArr, (Class<?>) cls)) == -1) {
            return null;
        }
        return (T) objArr[iM669O8oO888];
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m705O8oO888(Object[] objArr) {
        if (objArr == null) {
            return;
        }
        for (int i7 = 0; i7 < objArr.length; i7++) {
            Object obj = objArr[i7];
            if (obj != null && (obj instanceof String)) {
                String str = (String) obj;
                if (f868O8oO888.d(str) && !str.startsWith("android.permission.") && !com.carbit.carboxcore.IL1Iii.Oo().equals(str) && com.carbit.carboxcore.IL1Iii.m801O8().m819O8(str, com.carbit.carbox.CBCore.a.IL1Iii.Oo())) {
                    objArr[i7] = com.carbit.carboxcore.IL1Iii.Oo();
                }
            }
        }
    }
}
