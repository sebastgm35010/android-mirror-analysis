package com.google.android.libraries.navigation.internal.aee;

import com.google.android.libraries.navigation.internal.adh.bm;

/* JADX INFO: loaded from: classes4.dex */
public enum f implements bm {
    NOT_SET(0),
    CPS_APP_PROCESS_GLOBAL_PROVIDER(1),
    NON_CPS_APP_PROCESS_GLOBAL_PROVIDER(2),
    LOGGER_OVERRIDE_PROVIDER(3),
    LOGGER_DEFERRING_PROVIDER(4),
    EVENT_OVERRIDE(5),
    EVENT_DEFERRING(6),
    LOG_SOURCE_MAPPED(7),
    SERVER_INFRASTRUCTURE(8),
    LOG_REQUEST_SETTER_WEB(9),
    PRIVACY_CONTEXT_RESOLVER(10);


    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f16100l;

    f(int i7) {
        this.f16100l = i7;
    }

    public static f b(int i7) {
        switch (i7) {
            case 0:
                return NOT_SET;
            case 1:
                return CPS_APP_PROCESS_GLOBAL_PROVIDER;
            case 2:
                return NON_CPS_APP_PROCESS_GLOBAL_PROVIDER;
            case 3:
                return LOGGER_OVERRIDE_PROVIDER;
            case 4:
                return LOGGER_DEFERRING_PROVIDER;
            case 5:
                return EVENT_OVERRIDE;
            case 6:
                return EVENT_DEFERRING;
            case 7:
                return LOG_SOURCE_MAPPED;
            case 8:
                return SERVER_INFRASTRUCTURE;
            case 9:
                return LOG_REQUEST_SETTER_WEB;
            case 10:
                return PRIVACY_CONTEXT_RESOLVER;
            default:
                return null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f16100l;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f16100l);
    }
}
