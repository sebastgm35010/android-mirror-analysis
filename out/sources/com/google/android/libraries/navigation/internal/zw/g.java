package com.google.android.libraries.navigation.internal.zw;

import com.google.android.libraries.navigation.internal.adh.bm;
import org.apache.ftpserver.ftplet.FtpReply;

/* JADX INFO: loaded from: classes4.dex */
public enum g implements bm {
    RELATION_OVERLAPS(1),
    RELATION_CONTAINED_BY(17),
    RELATION_EQUAL_TO(com.umeng.commonsdk.stateless.b.f46918a),
    RELATION_POLITICAL_DEPRECATED(2),
    RELATION_CAPITAL_OF(3),
    RELATION_DISAMBIGUATED_BY(4),
    RELATION_NEIGHBOR_OF(65),
    RELATION_OPPOSITE_TO(1041),
    RELATION_NEXT_TO(1042),
    RELATION_RIGHT_OF(16673),
    RELATION_LEFT_OF(16674),
    RELATION_BEHIND(1043),
    RELATION_IN_FRONT_OF(1044),
    RELATION_SAME_BUILDING(66),
    RELATION_ABOVE(1057),
    RELATION_BELOW(1058),
    RELATION_NEAR(67),
    RELATION_ORGANIZATIONALLY_PART_OF(6),
    RELATION_DEPARTMENT_OF(97),
    RELATION_WORKS_AT(99),
    RELATION_INDEPENDENT_ESTABLISHMENT_IN(100),
    RELATION_ON_LEVEL(7),
    RELATION_OCCUPIES(8),
    RELATION_BUSINESS_LIFE_CYCLE(9),
    RELATION_BUSINESS_MOVED(145),
    RELATION_BUSINESS_REBRANDED(146),
    RELATION_MEMBER_OF_CHAIN(10),
    RELATION_AUTHORIZED_DEALER_FOR_CHAIN(161),
    RELATION_SUBSIDIARY_OF(11),
    RELATION_PRIMARILY_OCCUPIED_BY(12),
    RELATION_VARIATION(13),
    RELATION_HAS_VARIANT(209),
    RELATION_VARIANT_OF(210),
    RELATION_VARIANT_SIBLING(FtpReply.REPLY_211_SYSTEM_STATUS_REPLY),
    RELATION_CLIENT_DEFINED(15);

    private final int K;

    g(int i7) {
        this.K = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.K;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.K);
    }
}
