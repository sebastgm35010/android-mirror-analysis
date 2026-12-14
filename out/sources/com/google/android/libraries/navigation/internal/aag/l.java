package com.google.android.libraries.navigation.internal.aag;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7092a;

    public l(int i7) {
        this.f7092a = i7;
    }

    public abstract float a();

    public abstract float b();

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ScaleEvent{eventType=");
        int i7 = this.f7092a;
        if (i7 == 0) {
            sb.append("EVENT_TYPE_ON_SCALING");
        } else if (i7 == 1) {
            sb.append("EVENT_TYPE_ON_SCALE_BEGIN");
        } else if (i7 != 2) {
            sb.append("EVENT_TYPE_ON_TWO_FINGER_TAP");
        } else {
            sb.append("EVENT_TYPE_ON_SCALE_END");
        }
        sb.append('}');
        return sb.toString();
    }
}
