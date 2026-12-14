package com.bytedance.android.bytehook;

/* JADX INFO: loaded from: classes.dex */
public class ByteHook {
    private static final int ERRNO_INIT_EXCEPTION = 101;
    private static final int ERRNO_LOAD_LIBRARY_EXCEPTION = 100;
    private static final int ERRNO_OK = 0;
    private static final int ERRNO_UNINIT = 1;
    private static final boolean defaultDebug = false;
    private static final ILibLoader defaultLibLoader = null;
    private static final int defaultMode = Mode.AUTOMATIC.getValue();
    private static final boolean defaultRecordable = false;
    private static long initCostMs = -1;
    private static int initStatus = 1;
    private static boolean inited = false;
    private static final String libName = "byte_hook";
    private static final int recordItemAll = 255;
    private static final int recordItemCallerLibName = 2;
    private static final int recordItemErrno = 64;
    private static final int recordItemLibName = 8;
    private static final int recordItemNewAddr = 32;
    private static final int recordItemOp = 4;
    private static final int recordItemStub = 128;
    private static final int recordItemSymName = 16;
    private static final int recordItemTimestamp = 1;

    /* JADX INFO: renamed from: com.bytedance.android.bytehook.ByteHook$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$bytedance$android$bytehook$ByteHook$RecordItem;

        static {
            int[] iArr = new int[RecordItem.values().length];
            $SwitchMap$com$bytedance$android$bytehook$ByteHook$RecordItem = iArr;
            try {
                iArr[RecordItem.TIMESTAMP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$bytedance$android$bytehook$ByteHook$RecordItem[RecordItem.CALLER_LIB_NAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$bytedance$android$bytehook$ByteHook$RecordItem[RecordItem.OP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$bytedance$android$bytehook$ByteHook$RecordItem[RecordItem.LIB_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$bytedance$android$bytehook$ByteHook$RecordItem[RecordItem.SYM_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$bytedance$android$bytehook$ByteHook$RecordItem[RecordItem.NEW_ADDR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$bytedance$android$bytehook$ByteHook$RecordItem[RecordItem.ERRNO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$bytedance$android$bytehook$ByteHook$RecordItem[RecordItem.STUB.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static class Config {
        private boolean debug;
        private ILibLoader libLoader;
        private int mode;
        private boolean recordable;

        public boolean getDebug() {
            return this.debug;
        }

        public ILibLoader getLibLoader() {
            return this.libLoader;
        }

        public int getMode() {
            return this.mode;
        }

        public boolean getRecordable() {
            return this.recordable;
        }

        public void setDebug(boolean z6) {
            this.debug = z6;
        }

        public void setLibLoader(ILibLoader iLibLoader) {
            this.libLoader = iLibLoader;
        }

        public void setMode(int i7) {
            this.mode = i7;
        }

        public void setRecordable(boolean z6) {
            this.recordable = z6;
        }
    }

    public static class ConfigBuilder {
        private ILibLoader libLoader = ByteHook.defaultLibLoader;
        private int mode = ByteHook.defaultMode;
        private boolean debug = false;
        private boolean recordable = false;

        public Config build() {
            Config config = new Config();
            config.setLibLoader(this.libLoader);
            config.setMode(this.mode);
            config.setDebug(this.debug);
            config.setRecordable(this.recordable);
            return config;
        }

        public ConfigBuilder setDebug(boolean z6) {
            this.debug = z6;
            return this;
        }

        public ConfigBuilder setLibLoader(ILibLoader iLibLoader) {
            this.libLoader = iLibLoader;
            return this;
        }

        public ConfigBuilder setMode(Mode mode) {
            this.mode = mode.getValue();
            return this;
        }

        public ConfigBuilder setRecordable(boolean z6) {
            this.recordable = z6;
            return this;
        }
    }

    public enum Mode {
        AUTOMATIC(0),
        MANUAL(1);

        private final int value;

        Mode(int i7) {
            this.value = i7;
        }

        int getValue() {
            return this.value;
        }
    }

    public enum RecordItem {
        TIMESTAMP,
        CALLER_LIB_NAME,
        OP,
        LIB_NAME,
        SYM_NAME,
        NEW_ADDR,
        ERRNO,
        STUB
    }

    public static int addIgnore(String str) {
        int i7 = initStatus;
        return i7 == 0 ? nativeAddIgnore(str) : i7;
    }

    public static String getArch() {
        return initStatus == 0 ? nativeGetArch() : "unknown";
    }

    public static boolean getDebug() {
        if (initStatus == 0) {
            return nativeGetDebug();
        }
        return false;
    }

    public static long getInitCostMs() {
        return initCostMs;
    }

    public static int getInitErrno() {
        return initStatus;
    }

    public static Mode getMode() {
        if (initStatus != 0) {
            return Mode.AUTOMATIC;
        }
        Mode mode = Mode.AUTOMATIC;
        return mode.getValue() == nativeGetMode() ? mode : Mode.MANUAL;
    }

    public static boolean getRecordable() {
        if (initStatus == 0) {
            return nativeGetRecordable();
        }
        return false;
    }

    public static String getRecords(RecordItem... recordItemArr) {
        if (initStatus != 0) {
            return null;
        }
        int i7 = 0;
        for (RecordItem recordItem : recordItemArr) {
            switch (AnonymousClass1.$SwitchMap$com$bytedance$android$bytehook$ByteHook$RecordItem[recordItem.ordinal()]) {
                case 1:
                    i7 |= 1;
                    break;
                case 2:
                    i7 |= 2;
                    break;
                case 3:
                    i7 |= 4;
                    break;
                case 4:
                    i7 |= 8;
                    break;
                case 5:
                    i7 |= 16;
                    break;
                case 6:
                    i7 |= 32;
                    break;
                case 7:
                    i7 |= 64;
                    break;
                case 8:
                    i7 |= 128;
                    break;
            }
        }
        if (i7 == 0) {
            i7 = 255;
        }
        return nativeGetRecords(i7);
    }

    public static String getVersion() {
        return nativeGetVersion();
    }

    public static int init() {
        return init(null);
    }

    private static native int nativeAddIgnore(String str);

    private static native String nativeGetArch();

    private static native boolean nativeGetDebug();

    private static native int nativeGetMode();

    private static native boolean nativeGetRecordable();

    private static native String nativeGetRecords(int i7);

    private static native String nativeGetVersion();

    private static native int nativeInit(int i7, boolean z6);

    private static native void nativeSetDebug(boolean z6);

    private static native void nativeSetRecordable(boolean z6);

    public static void setDebug(boolean z6) {
        if (initStatus == 0) {
            nativeSetDebug(z6);
        }
    }

    public static void setRecordable(boolean z6) {
        if (initStatus == 0) {
            nativeSetRecordable(z6);
        }
    }

    public static synchronized int init(Config config) {
        if (inited) {
            return initStatus;
        }
        inited = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (config == null) {
            config = new ConfigBuilder().build();
        }
        try {
            if (config.getLibLoader() == null) {
                System.loadLibrary(libName);
            } else {
                config.getLibLoader().loadLibrary(libName);
            }
            try {
                initStatus = nativeInit(config.getMode(), config.getDebug());
            } catch (Throwable unused) {
                initStatus = 101;
            }
            if (config.getRecordable()) {
                try {
                    nativeSetRecordable(config.getRecordable());
                } catch (Throwable unused2) {
                    initStatus = 101;
                }
            }
            initCostMs = System.currentTimeMillis() - jCurrentTimeMillis;
            return initStatus;
        } catch (Throwable unused3) {
            initStatus = 100;
            initCostMs = System.currentTimeMillis() - jCurrentTimeMillis;
            return initStatus;
        }
    }
}
