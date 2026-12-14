package com.carbit.base.utils;

import com.umeng.analytics.pro.bc;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u001a\u001c\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t\u001a\u001c\u0010\u0005\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t\u001a\n\u0010\u000b\u001a\u00020\u0006*\u00020\f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"GBT", "", "KBT", "MBT", "TBT", "digits", "", "", bc.aI, "", "roundingMode", "fileSize", "", "mapbase_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class NumberUtilsKt {
    private static final float GBT = 1.0737418E9f;
    private static final float KBT = 1024.0f;
    private static final float MBT = 1048576.0f;
    private static final float TBT = 1.0995116E12f;

    @NotNull
    public static final String digits(double d7, int i7, int i8) {
        String string = new BigDecimal(d7).setScale(i7, i8).toString();
        Intrinsics.i(string, "BigDecimal(this).setScal… roundingMode).toString()");
        return string;
    }

    public static /* synthetic */ String digits$default(double d7, int i7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i8 = 4;
        }
        return digits(d7, i7, i8);
    }

    @NotNull
    public static final String fileSize(long j7) {
        Pair pair;
        float f7 = j7;
        if (f7 > TBT) {
            pair = new Pair(Float.valueOf(f7 / TBT), "TB");
        } else if (f7 > GBT) {
            pair = new Pair(Float.valueOf(f7 / GBT), "GB");
        } else if (f7 > MBT) {
            pair = new Pair(Float.valueOf(f7 / MBT), "MB");
        } else {
            pair = f7 > KBT ? new Pair(Float.valueOf(f7 / KBT), "KB") : new Pair(Float.valueOf(f7 / 1.0f), "B");
        }
        return digits$default(((Number) pair.h()).floatValue(), 2, 0, 2, (Object) null) + ((String) pair.i());
    }

    public static final float digits(float f7, int i7, int i8) {
        return new BigDecimal(f7).setScale(i7, i8).floatValue();
    }

    public static /* synthetic */ float digits$default(float f7, int i7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i8 = 4;
        }
        return digits(f7, i7, i8);
    }
}
