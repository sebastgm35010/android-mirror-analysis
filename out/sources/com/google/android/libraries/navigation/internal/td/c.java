package com.google.android.libraries.navigation.internal.td;

import net.easyconn.carman.utils.Protocol;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f36402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f36403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t f36404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t f36405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t f36406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t f36407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36408g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36409h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f36410i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f36411j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f36412k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f36413l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public short f36414m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f36415n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f36416o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f36417p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f36418q;

    @Override // com.google.android.libraries.navigation.internal.td.m
    public final float a() {
        if ((this.f36414m & NTLMConstants.TARGET_INFORMATION_SUBBLOCK_DOMAIN_TYPE) != 0) {
            return this.f36418q;
        }
        throw new IllegalStateException("Property \"minDistanceBetweenLaneIconsToIconHeightRatio\" has not been set");
    }

    @Override // com.google.android.libraries.navigation.internal.td.m
    public final n b() {
        t tVar;
        t tVar2;
        t tVar3;
        t tVar4;
        t tVar5;
        t tVar6;
        if (this.f36414m == 2047 && (tVar = this.f36402a) != null && (tVar2 = this.f36403b) != null && (tVar3 = this.f36404c) != null && (tVar4 = this.f36405d) != null && (tVar5 = this.f36406e) != null && (tVar6 = this.f36407f) != null) {
            return new d(tVar, tVar2, tVar3, tVar4, tVar5, tVar6, this.f36415n, this.f36416o, this.f36408g, this.f36409h, this.f36410i, this.f36411j, this.f36412k, this.f36417p, this.f36418q, this.f36413l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f36402a == null) {
            sb.append(" minStepInstructionContainerPadding");
        }
        if (this.f36403b == null) {
            sb.append(" stepInstructionContentContainerPadding");
        }
        if (this.f36404c == null) {
            sb.append(" buttonSheetPadding");
        }
        if (this.f36405d == null) {
            sb.append(" laneGuidanceListViewPadding");
        }
        if (this.f36406e == null) {
            sb.append(" longCueTextViewPadding");
        }
        if (this.f36407f == null) {
            sb.append(" nextStepInstructionViewPadding");
        }
        if ((this.f36414m & 1) == 0) {
            sb.append(" stepInstructionMinHeight");
        }
        if ((this.f36414m & 2) == 0) {
            sb.append(" nextStepIconHeight");
        }
        if ((this.f36414m & 4) == 0) {
            sb.append(" nextStepIconWidth");
        }
        if ((this.f36414m & 8) == 0) {
            sb.append(" multiLineManeuverIconWidth");
        }
        if ((this.f36414m & 16) == 0) {
            sb.append(" multiLineManeuverIconHeight");
        }
        if ((this.f36414m & 32) == 0) {
            sb.append(" singleLineManeuverIconWidth");
        }
        if ((this.f36414m & 64) == 0) {
            sb.append(" singleLineManeuverIconHeight");
        }
        if ((this.f36414m & Protocol.REQ_START_H264) == 0) {
            sb.append(" laneGuidanceIconHeight");
        }
        if ((this.f36414m & NTLMConstants.TARGET_INFORMATION_SUBBLOCK_SERVER_TYPE) == 0) {
            sb.append(" laneGuidanceDividerTickHeight");
        }
        if ((this.f36414m & NTLMConstants.TARGET_INFORMATION_SUBBLOCK_DOMAIN_TYPE) == 0) {
            sb.append(" minDistanceBetweenLaneIconsToIconHeightRatio");
        }
        if ((this.f36414m & 1024) == 0) {
            sb.append(" maxDistanceBetweenLaneIconsToIconHeightRatio");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.td.m
    public final void c(int i7) {
        this.f36417p = i7;
        this.f36414m = (short) (this.f36414m | NTLMConstants.TARGET_INFORMATION_SUBBLOCK_SERVER_TYPE);
    }

    @Override // com.google.android.libraries.navigation.internal.td.m
    public final void d(float f7) {
        this.f36418q = f7;
        this.f36414m = (short) (this.f36414m | NTLMConstants.TARGET_INFORMATION_SUBBLOCK_DOMAIN_TYPE);
    }

    @Override // com.google.android.libraries.navigation.internal.td.m
    public final void e(int i7) {
        this.f36415n = i7;
        this.f36414m = (short) (this.f36414m | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.td.m
    public final void f(int i7) {
        this.f36416o = i7;
        this.f36414m = (short) (this.f36414m | 4);
    }
}
