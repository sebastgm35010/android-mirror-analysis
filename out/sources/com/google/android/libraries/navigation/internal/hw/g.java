package com.google.android.libraries.navigation.internal.hw;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Locale f26084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NumberFormat f26085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NumberFormat f26086c;

    public g(Locale locale) {
        this.f26084a = locale;
        DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance(locale);
        this.f26085b = new DecimalFormat("0.0", decimalFormatSymbols);
        this.f26086c = new DecimalFormat("#,###", decimalFormatSymbols);
    }
}
