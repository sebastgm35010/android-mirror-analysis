package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.bu;

/* JADX INFO: loaded from: classes7.dex */
public enum Gender implements bu {
    MALE(0),
    FEMALE(1),
    UNKNOWN(2);

    private final int value;

    Gender(int i7) {
        this.value = i7;
    }

    public static Gender findByValue(int i7) {
        if (i7 == 0) {
            return MALE;
        }
        if (i7 == 1) {
            return FEMALE;
        }
        if (i7 != 2) {
            return null;
        }
        return UNKNOWN;
    }

    @Override // com.umeng.analytics.pro.bu
    public int getValue() {
        return this.value;
    }
}
