package com.google.android.libraries.navigation.internal.yz;

import com.google.api.client.util.escape.PercentEscaper;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.yd.a f42174a;

    static {
        new p(PercentEscaper.SAFECHARS_URLENCODER, false);
        new p("-._~!$'()*,;&=@:", false);
        f42174a = new p("-._~!$'()*,;@:/?", true);
        new p("-._~!$'()*,;@:/?", false);
        new p("-._~:/?#[]@!$&'()*+,;=%", false);
        new p("!()*-._~,/:", true);
    }
}
