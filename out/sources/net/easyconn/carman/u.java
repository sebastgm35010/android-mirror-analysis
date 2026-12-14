package net.easyconn.carman;

import com.google.protobuf.Internal;
import com.google.protobuf.ProtocolMessageEnum;

/* JADX INFO: loaded from: classes7.dex */
public enum u implements ProtocolMessageEnum {
    NONE(0),
    JEPG(1),
    H264(2),
    MP4(3);

    public static final int H264_VALUE = 2;
    public static final int JEPG_VALUE = 1;
    public static final int MP4_VALUE = 3;
    public static final int NONE_VALUE = 0;
    private final int value;
    private static final Internal.EnumLiteMap<u> internalValueMap = new Internal.EnumLiteMap() { // from class: net.easyconn.carman.u.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u findValueByNumber(int i7) {
            return u.a(i7);
        }
    };
    private static final u[] VALUES = values();

    u(int i7) {
        this.value = i7;
    }

    public static u a(int i7) {
        if (i7 == 0) {
            return NONE;
        }
        if (i7 == 1) {
            return JEPG;
        }
        if (i7 == 2) {
            return H264;
        }
        if (i7 != 3) {
            return null;
        }
        return MP4;
    }

    public static u b(int i7) {
        return a(i7);
    }

    public final int getNumber() {
        return this.value;
    }
}
