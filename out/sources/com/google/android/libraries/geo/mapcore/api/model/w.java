package com.google.android.libraries.geo.mapcore.api.model;

import net.easyconn.carman.ble.model.PacketCommand;

/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f3773a = {68, PacketCommand.COMMAND_EC_BTP_NOTIFY_AP_INFO, 65, 84};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float[] f3774b = new float[31];

    static {
        for (int i7 = 0; i7 <= 30; i7++) {
            f3774b[i7] = (float) (Math.pow(2.0d, 30 - i7) / 256.0d);
        }
    }

    public static float a(float f7) {
        return (float) (Math.pow(2.0d, 30.0f - f7) / 256.0d);
    }

    public static float b(float f7) {
        return a(f7) * 256.0f;
    }
}
