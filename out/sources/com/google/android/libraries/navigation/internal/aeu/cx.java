package com.google.android.libraries.navigation.internal.aeu;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class cx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Long f18725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Boolean f18726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Integer f18727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Integer f18728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final dz f18729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final aw f18730f;

    public cx(Map map, boolean z6, int i7, int i8) {
        dz dzVar;
        aw awVar;
        this.f18725a = br.d(map, "timeout");
        this.f18726b = br.a(map, "waitForReady");
        Integer numC = br.c(map, "maxResponseMessageBytes");
        this.f18727c = numC;
        if (numC != null) {
            com.google.android.libraries.navigation.internal.ya.ar.f(numC.intValue() >= 0, "maxInboundMessageSize %s exceeds bounds", numC);
        }
        Integer numC2 = br.c(map, "maxRequestMessageBytes");
        this.f18728d = numC2;
        if (numC2 != null) {
            com.google.android.libraries.navigation.internal.ya.ar.f(numC2.intValue() >= 0, "maxOutboundMessageSize %s exceeds bounds", numC2);
        }
        Map mapI = z6 ? br.i(map, "retryPolicy") : null;
        if (mapI == null) {
            dzVar = null;
        } else {
            Integer numC3 = br.c(mapI, "maxAttempts");
            com.google.android.libraries.navigation.internal.ya.ar.r(numC3, "maxAttempts cannot be empty");
            int iIntValue = numC3.intValue();
            com.google.android.libraries.navigation.internal.ya.ar.d(iIntValue >= 2, "maxAttempts must be greater than 1: %s", iIntValue);
            int iMin = Math.min(iIntValue, i7);
            Long lD = br.d(mapI, "initialBackoff");
            com.google.android.libraries.navigation.internal.ya.ar.r(lD, "initialBackoff cannot be empty");
            long jLongValue = lD.longValue();
            com.google.android.libraries.navigation.internal.ya.ar.e(jLongValue > 0, "initialBackoffNanos must be greater than 0: %s", jLongValue);
            Long lD2 = br.d(mapI, "maxBackoff");
            com.google.android.libraries.navigation.internal.ya.ar.r(lD2, "maxBackoff cannot be empty");
            long jLongValue2 = lD2.longValue();
            com.google.android.libraries.navigation.internal.ya.ar.e(jLongValue2 > 0, "maxBackoff must be greater than 0: %s", jLongValue2);
            Double dB = br.b(mapI, "backoffMultiplier");
            com.google.android.libraries.navigation.internal.ya.ar.r(dB, "backoffMultiplier cannot be empty");
            double dDoubleValue = dB.doubleValue();
            com.google.android.libraries.navigation.internal.ya.ar.f(dDoubleValue > 0.0d, "backoffMultiplier must be greater than 0: %s", dB);
            Long lD3 = br.d(mapI, "perAttemptRecvTimeout");
            com.google.android.libraries.navigation.internal.ya.ar.f(lD3 == null || lD3.longValue() >= 0, "perAttemptRecvTimeout cannot be negative: %s", lD3);
            Set setA = ej.a(mapI, "retryableStatusCodes");
            com.google.android.libraries.navigation.internal.ya.ca.b(setA != null, "%s is required in retry policy", "retryableStatusCodes");
            com.google.android.libraries.navigation.internal.ya.ca.b(!setA.contains(com.google.android.libraries.navigation.internal.aer.ci.OK), "%s must not contain OK", "retryableStatusCodes");
            com.google.android.libraries.navigation.internal.ya.ar.b((lD3 == null && setA.isEmpty()) ? false : true, "retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
            dzVar = new dz(iMin, jLongValue, jLongValue2, dDoubleValue, lD3, setA);
        }
        this.f18729e = dzVar;
        Map mapI2 = z6 ? br.i(map, "hedgingPolicy") : null;
        if (mapI2 == null) {
            awVar = null;
        } else {
            Integer numC4 = br.c(mapI2, "maxAttempts");
            com.google.android.libraries.navigation.internal.ya.ar.r(numC4, "maxAttempts cannot be empty");
            int iIntValue2 = numC4.intValue();
            com.google.android.libraries.navigation.internal.ya.ar.d(iIntValue2 >= 2, "maxAttempts must be greater than 1: %s", iIntValue2);
            int iMin2 = Math.min(iIntValue2, i8);
            Long lD4 = br.d(mapI2, "hedgingDelay");
            com.google.android.libraries.navigation.internal.ya.ar.r(lD4, "hedgingDelay cannot be empty");
            long jLongValue3 = lD4.longValue();
            com.google.android.libraries.navigation.internal.ya.ar.e(jLongValue3 >= 0, "hedgingDelay must not be negative: %s", jLongValue3);
            Set setA2 = ej.a(mapI2, "nonFatalStatusCodes");
            if (setA2 == null) {
                setA2 = Collections.unmodifiableSet(EnumSet.noneOf(com.google.android.libraries.navigation.internal.aer.ci.class));
            } else {
                com.google.android.libraries.navigation.internal.ya.ca.b(!setA2.contains(com.google.android.libraries.navigation.internal.aer.ci.OK), "%s must not contain OK", "nonFatalStatusCodes");
            }
            awVar = new aw(iMin2, jLongValue3, setA2);
        }
        this.f18730f = awVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cx)) {
            return false;
        }
        cx cxVar = (cx) obj;
        return com.google.android.libraries.navigation.internal.ya.am.a(this.f18725a, cxVar.f18725a) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18726b, cxVar.f18726b) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18727c, cxVar.f18727c) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18728d, cxVar.f18728d) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18729e, cxVar.f18729e) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18730f, cxVar.f18730f);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18725a, this.f18726b, this.f18727c, this.f18728d, this.f18729e, this.f18730f});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("timeoutNanos", this.f18725a);
        akVarB.g("waitForReady", this.f18726b);
        akVarB.g("maxInboundMessageSize", this.f18727c);
        akVarB.g("maxOutboundMessageSize", this.f18728d);
        akVarB.g("retryPolicy", this.f18729e);
        akVarB.g("hedgingPolicy", this.f18730f);
        return akVarB.toString();
    }
}
