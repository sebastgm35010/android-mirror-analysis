package com.carbit.carbox.CBCore.y;

import com.carbit.carbox.CBCore.o0.IiL;

/* JADX INFO: loaded from: classes.dex */
public class ILL {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final int f905O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final int f906Ooo;

    static {
        f905O8oO888 = IiL.f520Ooo.m128Ooo() == null ? 8192 : IiL.f520Ooo.m128Ooo().intValue();
        f906Ooo = IiL.f519O8.m128Ooo() == null ? 67108864 : IiL.f519O8.m128Ooo().intValue();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m748O8oO888() {
        try {
            try {
                IiL.f522oO.m131O8oO888(new Object[0]);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } catch (Throwable unused) {
            IiL.f521o0o0.m127O8(Integer.valueOf(IiL.f521o0o0.m128Ooo().intValue() & (~(f905O8oO888 | f906Ooo))));
        }
    }
}
