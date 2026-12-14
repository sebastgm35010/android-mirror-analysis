package com.bytedance.shadowhook;

/* JADX INFO: loaded from: classes.dex */
public final class ShadowHookeer {
    private static final int ERRNO_INIT_EXCEPTION = 101;
    private static final int ERRNO_LOAD_LIBRARY_EXCEPTION = 100;
    private static final int ERRNO_OK = 0;
    private static final int ERRNO_PENDING = 1;
    private static final int ERRNO_UNINIT = 2;
    public static final String TAG = "ShadowHookeer";
    private static final boolean defaultDebuggable = false;
    private static final ILibLoader defaultLibLoader = null;
    private static final int defaultMode = Mode.SHARED.getValue();
    private static final boolean defaultRecordable = false;
    private static long initCostMs = -1;
    private static int initErrno = 2;
    private static boolean inited = false;
    private static final String libName = "shadow__hook";
    private static final int recordItemAll = 1023;
    private static final int recordItemBackupLen = 128;
    private static final int recordItemCallerLibName = 2;
    private static final int recordItemErrno = 256;
    private static final int recordItemLibName = 8;
    private static final int recordItemNewAddr = 64;
    private static final int recordItemOp = 4;
    private static final int recordItemStub = 512;
    private static final int recordItemSymAddr = 32;
    private static final int recordItemSymName = 16;
    private static final int recordItemTimestamp = 1;

    /* JADX INFO: renamed from: com.bytedance.shadowhook.ShadowHookeer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$bytedance$shadowhook$ShadowHookeer$RecordItem;

        static {
            int[] iArr = new int[RecordItem.values().length];
            $SwitchMap$com$bytedance$shadowhook$ShadowHookeer$RecordItem = iArr;
            try {
                iArr[RecordItem.TIMESTAMP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$bytedance$shadowhook$ShadowHookeer$RecordItem[RecordItem.CALLER_LIB_NAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$bytedance$shadowhook$ShadowHookeer$RecordItem[RecordItem.OP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$bytedance$shadowhook$ShadowHookeer$RecordItem[RecordItem.LIB_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$bytedance$shadowhook$ShadowHookeer$RecordItem[RecordItem.SYM_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$bytedance$shadowhook$ShadowHookeer$RecordItem[RecordItem.SYM_ADDR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$bytedance$shadowhook$ShadowHookeer$RecordItem[RecordItem.NEW_ADDR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$bytedance$shadowhook$ShadowHookeer$RecordItem[RecordItem.BACKUP_LEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$bytedance$shadowhook$ShadowHookeer$RecordItem[RecordItem.ERRNO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$bytedance$shadowhook$ShadowHookeer$RecordItem[RecordItem.STUB.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static class Config {
        private boolean debuggable;
        private ILibLoader libLoader;
        private int mode;
        private boolean recordable;

        public boolean getDebuggable() {
            return this.debuggable;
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

        public void setDebuggable(boolean z6) {
            this.debuggable = z6;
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
        private ILibLoader libLoader = ShadowHookeer.defaultLibLoader;
        private int mode = ShadowHookeer.defaultMode;
        private boolean debuggable = false;
        private boolean recordable = false;

        public Config build() {
            Config config = new Config();
            config.setLibLoader(this.libLoader);
            config.setMode(this.mode);
            config.setDebuggable(this.debuggable);
            config.setRecordable(this.recordable);
            return config;
        }

        public ConfigBuilder setDebuggable(boolean z6) {
            this.debuggable = z6;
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

    public interface ILibLoader {
        void loadLibrary(String str);
    }

    public enum Mode {
        SHARED(0),
        UNIQUE(1);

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
        SYM_ADDR,
        NEW_ADDR,
        BACKUP_LEN,
        ERRNO,
        STUB
    }

    public static String getArch() {
        return isInitedOk() ? nativeGetArch() : "unknown";
    }

    public static boolean getDebuggable() {
        if (isInitedOk()) {
            return nativeGetDebuggable();
        }
        return false;
    }

    public static long getInitCostMs() {
        return initCostMs;
    }

    public static int getInitErrno() {
        return initErrno;
    }

    public static Mode getMode() {
        if (!isInitedOk()) {
            return Mode.SHARED;
        }
        Mode mode = Mode.SHARED;
        return mode.getValue() == nativeGetMode() ? mode : Mode.UNIQUE;
    }

    public static boolean getRecordable() {
        if (isInitedOk()) {
            return nativeGetRecordable();
        }
        return false;
    }

    public static String getRecords(RecordItem... recordItemArr) {
        if (!isInitedOk()) {
            return null;
        }
        int i7 = 0;
        for (RecordItem recordItem : recordItemArr) {
            switch (AnonymousClass1.$SwitchMap$com$bytedance$shadowhook$ShadowHookeer$RecordItem[recordItem.ordinal()]) {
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
                case 9:
                    i7 |= 256;
                    break;
                case 10:
                    i7 |= 512;
                    break;
            }
        }
        if (i7 == 0) {
            i7 = 1023;
        }
        return nativeGetRecords(i7);
    }

    public static String getVersion() {
        return nativeGetVersion();
    }

    public static int init() {
        return init(null);
    }

    private static boolean isInitedOk() {
        if (inited) {
            return initErrno == 0;
        }
        if (!loadLibrary()) {
            return false;
        }
        try {
            int iNativeGetInitErrno = nativeGetInitErrno();
            if (iNativeGetInitErrno != 2) {
                initErrno = iNativeGetInitErrno;
                inited = true;
            }
            return iNativeGetInitErrno == 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean loadLibrary(Config config) {
        if (config != null) {
            try {
                if (config.getLibLoader() != null) {
                    config.getLibLoader().loadLibrary(libName);
                    return true;
                }
            } catch (Throwable unused) {
                return false;
            }
        }
        System.loadLibrary(libName);
        return true;
    }

    private static native String nativeGetArch();

    private static native boolean nativeGetDebuggable();

    private static native int nativeGetInitErrno();

    private static native int nativeGetMode();

    private static native boolean nativeGetRecordable();

    private static native String nativeGetRecords(int i7);

    private static native String nativeGetVersion();

    private static native int nativeInit(int i7, boolean z6);

    private static native void nativeSetDebuggable(boolean z6);

    private static native void nativeSetRecordable(boolean z6);

    private static native String nativeToErrmsg(int i7);

    public static void setDebuggable(boolean z6) {
        if (isInitedOk()) {
            nativeSetDebuggable(z6);
        }
    }

    public static void setRecordable(boolean z6) {
        if (isInitedOk()) {
            nativeSetRecordable(z6);
        }
    }

    public static String toErrmsg(int i7) {
        if (i7 == 0) {
            return "OK";
        }
        if (i7 == 1) {
            return "Pending task";
        }
        if (i7 == 2) {
            return "Not initialized";
        }
        if (i7 == 100) {
            return "Load libshadowhook.so failed";
        }
        if (i7 == 101) {
            return "Init exception";
        }
        return isInitedOk() ? nativeToErrmsg(i7) : "Unknown";
    }

    public static synchronized int init(Config config) {
        if (inited) {
            return initErrno;
        }
        inited = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (config == null) {
            config = new ConfigBuilder().build();
        }
        if (!loadLibrary(config)) {
            initErrno = 100;
            initCostMs = System.currentTimeMillis() - jCurrentTimeMillis;
            return initErrno;
        }
        try {
            initErrno = nativeInit(config.getMode(), config.getDebuggable());
        } catch (Throwable unused) {
            initErrno = 101;
        }
        if (config.getRecordable()) {
            try {
                nativeSetRecordable(config.getRecordable());
            } catch (Throwable unused2) {
                initErrno = 101;
            }
        }
        initCostMs = System.currentTimeMillis() - jCurrentTimeMillis;
        return initErrno;
    }

    private static boolean loadLibrary() {
        return loadLibrary(null);
    }
}
