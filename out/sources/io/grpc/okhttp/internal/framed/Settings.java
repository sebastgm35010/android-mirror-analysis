package io.grpc.okhttp.internal.framed;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class Settings {
    static final int CLIENT_CERTIFICATE_VECTOR_SIZE = 8;
    static final int COUNT = 10;
    static final int CURRENT_CWND = 5;
    static final int DEFAULT_INITIAL_WINDOW_SIZE = 65536;
    static final int DOWNLOAD_BANDWIDTH = 2;
    static final int DOWNLOAD_RETRANS_RATE = 6;
    static final int ENABLE_PUSH = 2;
    static final int FLAG_CLEAR_PREVIOUSLY_PERSISTED_SETTINGS = 1;
    static final int FLOW_CONTROL_OPTIONS = 10;
    static final int FLOW_CONTROL_OPTIONS_DISABLED = 1;
    static final int HEADER_TABLE_SIZE = 1;
    public static final int INITIAL_WINDOW_SIZE = 7;
    public static final int MAX_CONCURRENT_STREAMS = 4;
    static final int MAX_FRAME_SIZE = 5;
    static final int MAX_HEADER_LIST_SIZE = 6;
    static final int PERSISTED = 2;
    static final int PERSIST_VALUE = 1;
    static final int ROUND_TRIP_TIME = 3;
    static final int UPLOAD_BANDWIDTH = 1;
    private int persistValue;
    private int persisted;
    private int set;
    private final int[] values = new int[10];

    void clear() {
        this.persisted = 0;
        this.persistValue = 0;
        this.set = 0;
        Arrays.fill(this.values, 0);
    }

    int flags(int i7) {
        int i8 = isPersisted(i7) ? 2 : 0;
        return persistValue(i7) ? i8 | 1 : i8;
    }

    public int get(int i7) {
        return this.values[i7];
    }

    int getClientCertificateVectorSize(int i7) {
        return (this.set & 256) != 0 ? this.values[8] : i7;
    }

    int getCurrentCwnd(int i7) {
        return (this.set & 32) != 0 ? this.values[5] : i7;
    }

    int getDownloadBandwidth(int i7) {
        return (this.set & 4) != 0 ? this.values[2] : i7;
    }

    int getDownloadRetransRate(int i7) {
        return (this.set & 64) != 0 ? this.values[6] : i7;
    }

    boolean getEnablePush(boolean z6) {
        if ((this.set & 4) != 0) {
            if (this.values[2] == 1) {
                return true;
            }
        } else if (z6) {
            return true;
        }
        return false;
    }

    int getHeaderTableSize() {
        if ((this.set & 2) != 0) {
            return this.values[1];
        }
        return -1;
    }

    int getInitialWindowSize(int i7) {
        return (this.set & 128) != 0 ? this.values[7] : i7;
    }

    int getMaxConcurrentStreams(int i7) {
        return (this.set & 16) != 0 ? this.values[4] : i7;
    }

    int getMaxFrameSize(int i7) {
        return (this.set & 32) != 0 ? this.values[5] : i7;
    }

    int getMaxHeaderListSize(int i7) {
        return (this.set & 64) != 0 ? this.values[6] : i7;
    }

    int getRoundTripTime(int i7) {
        return (this.set & 8) != 0 ? this.values[3] : i7;
    }

    int getUploadBandwidth(int i7) {
        return (this.set & 2) != 0 ? this.values[1] : i7;
    }

    boolean isFlowControlDisabled() {
        return (((this.set & 1024) != 0 ? this.values[10] : 0) & 1) != 0;
    }

    boolean isPersisted(int i7) {
        return ((1 << i7) & this.persisted) != 0;
    }

    public boolean isSet(int i7) {
        return ((1 << i7) & this.set) != 0;
    }

    void merge(Settings settings) {
        for (int i7 = 0; i7 < 10; i7++) {
            if (settings.isSet(i7)) {
                set(i7, settings.flags(i7), settings.get(i7));
            }
        }
    }

    boolean persistValue(int i7) {
        return ((1 << i7) & this.persistValue) != 0;
    }

    public Settings set(int i7, int i8, int i9) {
        int[] iArr = this.values;
        if (i7 >= iArr.length) {
            return this;
        }
        int i10 = 1 << i7;
        this.set |= i10;
        if ((i8 & 1) != 0) {
            this.persistValue |= i10;
        } else {
            this.persistValue &= ~i10;
        }
        if ((i8 & 2) != 0) {
            this.persisted |= i10;
        } else {
            this.persisted &= ~i10;
        }
        iArr[i7] = i9;
        return this;
    }

    int size() {
        return Integer.bitCount(this.set);
    }
}
