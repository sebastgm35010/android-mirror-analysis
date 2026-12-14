package com.google.android.libraries.navigation.internal.lm;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DecimalFormat f28337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DecimalFormat f28338b;

    static {
        Locale locale = Locale.ROOT;
        f28337a = new DecimalFormat(".000000", DecimalFormatSymbols.getInstance(locale));
        DecimalFormat decimalFormat = new DecimalFormat(".##", DecimalFormatSymbols.getInstance(locale));
        f28338b = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
    }
}
