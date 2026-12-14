package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.internal.aco.hq;
import com.google.android.libraries.navigation.internal.aco.hs;

/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o[] f38632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.yc.ez f38633b;

    static {
        com.google.android.libraries.navigation.internal.zp.l lVar = com.google.android.libraries.navigation.internal.zp.l.DEPART;
        hq hqVar = hq.SIDE_UNSPECIFIED;
        o oVar = new o(lVar, hqVar, 1);
        com.google.android.libraries.navigation.internal.zp.l lVar2 = com.google.android.libraries.navigation.internal.zp.l.DESTINATION;
        hq hqVar2 = hq.SIDE_RIGHT;
        o oVar2 = new o(lVar2, hqVar2, 4);
        hq hqVar3 = hq.SIDE_LEFT;
        o oVar3 = new o(lVar2, hqVar3, 3);
        o oVar4 = new o(lVar2, hqVar, 2);
        com.google.android.libraries.navigation.internal.zp.l lVar3 = com.google.android.libraries.navigation.internal.zp.l.NAME_CHANGE;
        o oVar5 = new o(lVar3, hqVar, 5);
        hs hsVar = hs.TURN_NORMAL;
        s sVar = new s(hqVar3, hsVar, 6);
        s sVar2 = new s(hqVar2, hsVar, 7);
        hs hsVar2 = hs.TURN_SLIGHT;
        s sVar3 = new s(hqVar3, hsVar2, 10);
        s sVar4 = new s(hqVar2, hsVar2, 11);
        hs hsVar3 = hs.TURN_KEEP;
        s sVar5 = new s(hqVar3, hsVar3, 8);
        s sVar6 = new s(hqVar2, hsVar3, 9);
        hs hsVar4 = hs.TURN_SHARP;
        s sVar7 = new s(hqVar3, hsVar4, 12);
        s sVar8 = new s(hqVar2, hsVar4, 13);
        hs hsVar5 = hs.TURN_UTURN;
        s sVar9 = new s(hqVar2, hsVar5, 15);
        s sVar10 = new s(hqVar, hsVar5, 15);
        hs hsVar6 = hs.TURN_STRAIGHT;
        s sVar11 = new s(hqVar, hsVar6, 5);
        com.google.android.libraries.navigation.internal.zp.l lVar4 = com.google.android.libraries.navigation.internal.zp.l.TURN;
        o oVar6 = new o(lVar4, hqVar3, 6);
        o oVar7 = new o(lVar4, hqVar2, 7);
        q qVar = new q(hqVar3, hsVar, 22);
        q qVar2 = new q(hqVar2, hsVar, 23);
        q qVar3 = new q(hqVar3, hsVar2, 26);
        q qVar4 = new q(hqVar2, hsVar2, 27);
        q qVar5 = new q(hqVar3, hsVar3, 24);
        q qVar6 = new q(hqVar2, hsVar3, 25);
        q qVar7 = new q(hqVar3, hsVar4, 28);
        q qVar8 = new q(hqVar2, hsVar4, 29);
        q qVar9 = new q(hqVar2, hsVar5, 31);
        hs hsVar7 = hs.TURN_UNKNOWN;
        q qVar10 = new q(hqVar, hsVar7, 21);
        p pVar = new p(hqVar3, hsVar, 33);
        p pVar2 = new p(hqVar2, hsVar, 34);
        p pVar3 = new p(hqVar3, hsVar2, 37);
        p pVar4 = new p(hqVar2, hsVar2, 38);
        p pVar5 = new p(hqVar3, hsVar3, 35);
        p pVar6 = new p(hqVar2, hsVar3, 36);
        p pVar7 = new p(hqVar3, hsVar4, 39);
        p pVar8 = new p(hqVar2, hsVar4, 40);
        p pVar9 = new p(hqVar2, hsVar5, 42);
        p pVar10 = new p(hqVar, hsVar7, 32);
        com.google.android.libraries.navigation.internal.zp.l lVar5 = com.google.android.libraries.navigation.internal.zp.l.UTURN;
        o oVar8 = new o(lVar5, hqVar2, 15);
        o oVar9 = new o(lVar5, hqVar, 15);
        com.google.android.libraries.navigation.internal.zp.l lVar6 = com.google.android.libraries.navigation.internal.zp.l.FORK;
        o oVar10 = new o(lVar6, hqVar3, 19);
        o oVar11 = new o(lVar6, hqVar2, 20);
        com.google.android.libraries.navigation.internal.zp.l lVar7 = com.google.android.libraries.navigation.internal.zp.l.MERGE;
        f38632a = new o[]{oVar, oVar2, oVar3, oVar4, oVar5, sVar, sVar2, sVar3, sVar4, sVar5, sVar6, sVar7, sVar8, sVar9, sVar10, sVar11, oVar6, oVar7, qVar, qVar2, qVar3, qVar4, qVar5, qVar6, qVar7, qVar8, qVar9, qVar10, pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8, pVar9, pVar10, oVar8, oVar9, oVar10, oVar11, new o(lVar7, hqVar3, 17), new o(lVar7, hqVar2, 18), new o(lVar7, hqVar, 16), new o(com.google.android.libraries.navigation.internal.zp.l.STRAIGHT, hqVar, 5), new o(com.google.android.libraries.navigation.internal.zp.l.FERRY, hqVar, 63), new o(com.google.android.libraries.navigation.internal.zp.l.FERRY_TRAIN, hqVar, 64), new o(lVar3, hqVar, 65), new r(hqVar2, hsVar4, 58), new r(hqVar2, hsVar, 50), new r(hqVar2, hsVar2, 54), new r(hqVar, hsVar6, 46), new r(hqVar3, hsVar2, 52), new r(hqVar3, hsVar, 48), new r(hqVar3, hsVar4, 56), new r(hqVar, hsVar5, 60), new r(hqVar, hsVar7, 44), new r(com.google.android.libraries.navigation.internal.zp.l.ROUNDABOUT_ENTER, hqVar, hsVar7, 44), new r(com.google.android.libraries.navigation.internal.zp.l.ROUNDABOUT_EXIT, hqVar, hsVar7, 62)};
        com.google.android.libraries.navigation.internal.yc.ev evVar = new com.google.android.libraries.navigation.internal.yc.ev();
        evVar.e(15, 14);
        evVar.e(44, 43);
        evVar.e(46, 45);
        evVar.e(48, 47);
        evVar.e(50, 49);
        evVar.e(52, 51);
        evVar.e(54, 53);
        evVar.e(56, 55);
        evVar.e(58, 57);
        evVar.e(60, 59);
        evVar.e(62, 61);
        evVar.e(31, 30);
        evVar.e(42, 41);
        f38633b = evVar.d();
    }
}
