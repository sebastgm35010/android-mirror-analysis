package com.google.android.libraries.navigation.internal.aeu;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.exoplayer2.C;
import com.mapbox.common.HttpHeaders;
import io.grpc.internal.GrpcUtil;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.aer.cd f18550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final en f18551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final en f18552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ya.br f18553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f18554e;

    static {
        Logger.getLogger(av.class.getName());
        f18554e = Collections.unmodifiableSet(EnumSet.of(com.google.android.libraries.navigation.internal.aer.ci.OK, com.google.android.libraries.navigation.internal.aer.ci.INVALID_ARGUMENT, com.google.android.libraries.navigation.internal.aer.ci.NOT_FOUND, com.google.android.libraries.navigation.internal.aer.ci.ALREADY_EXISTS, com.google.android.libraries.navigation.internal.aer.ci.FAILED_PRECONDITION, com.google.android.libraries.navigation.internal.aer.ci.ABORTED, com.google.android.libraries.navigation.internal.aer.ci.OUT_OF_RANGE, com.google.android.libraries.navigation.internal.aer.ci.DATA_LOSS));
        Charset.forName(C.ASCII_NAME);
        com.google.android.libraries.navigation.internal.aer.bl.a(GrpcUtil.TIMEOUT, new au());
        com.google.android.libraries.navigation.internal.aer.bj bjVar = com.google.android.libraries.navigation.internal.aer.bo.f18370b;
        com.google.android.libraries.navigation.internal.aer.bl.a(GrpcUtil.MESSAGE_ENCODING, bjVar);
        com.google.android.libraries.navigation.internal.aer.ak.a(GrpcUtil.MESSAGE_ACCEPT_ENCODING, new at());
        com.google.android.libraries.navigation.internal.aer.bl.a("content-encoding", bjVar);
        com.google.android.libraries.navigation.internal.aer.ak.a(GrpcUtil.CONTENT_ACCEPT_ENCODING, new at());
        com.google.android.libraries.navigation.internal.aer.bl.a(HttpHeaders.CONTENT_LENGTH, bjVar);
        com.google.android.libraries.navigation.internal.aer.bl.a(HttpHeaders.CONTENT_TYPE, bjVar);
        com.google.android.libraries.navigation.internal.aer.bl.a("te", bjVar);
        com.google.android.libraries.navigation.internal.aer.bl.a(HttpHeaders.USER_AGENT, bjVar);
        com.google.android.libraries.navigation.internal.ya.bj.b(',').f();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        timeUnit.toNanos(20L);
        TimeUnit.HOURS.toNanos(2L);
        timeUnit.toNanos(20L);
        f18550a = new dt();
        f18551b = new aq();
        f18552c = new ar();
        f18553d = new as();
    }

    private av() {
    }

    public static String a(String str, int i7) {
        try {
            return new URI(null, null, str, i7, null, null, null).getAuthority();
        } catch (URISyntaxException e7) {
            throw new IllegalArgumentException("Invalid host or port: " + str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + i7, e7);
        }
    }

    public static boolean b(String str, boolean z6) {
        String strTrim = System.getenv(str);
        if (strTrim == null) {
            strTrim = System.getProperty(str);
        }
        if (strTrim != null) {
            strTrim = strTrim.trim();
        }
        if (z6) {
            return com.google.android.libraries.navigation.internal.ya.aq.c(strTrim) || Boolean.parseBoolean(strTrim);
        }
        return !com.google.android.libraries.navigation.internal.ya.aq.c(strTrim) && Boolean.parseBoolean(strTrim);
    }

    public static ThreadFactory c(String str) {
        com.google.android.libraries.navigation.internal.ze.ca caVar = new com.google.android.libraries.navigation.internal.ze.ca();
        caVar.b();
        caVar.f42353a = str;
        return com.google.android.libraries.navigation.internal.ze.ca.a(caVar);
    }
}
