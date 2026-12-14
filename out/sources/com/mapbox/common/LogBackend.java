package com.mapbox.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class LogBackend implements LogWriterBackend {

    /* JADX INFO: renamed from: com.mapbox.common.LogBackend$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$mapbox$common$LoggingLevel;

        static {
            int[] iArr = new int[LoggingLevel.values().length];
            $SwitchMap$com$mapbox$common$LoggingLevel = iArr;
            try {
                iArr[LoggingLevel.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$mapbox$common$LoggingLevel[LoggingLevel.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$mapbox$common$LoggingLevel[LoggingLevel.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$mapbox$common$LoggingLevel[LoggingLevel.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.mapbox.common.LogWriterBackend
    public void writeLog(@NonNull LoggingLevel loggingLevel, @NonNull String str) {
        int i7 = AnonymousClass1.$SwitchMap$com$mapbox$common$LoggingLevel[loggingLevel.ordinal()];
        if (i7 == 1) {
            android.util.Log.d("Mapbox", str);
            return;
        }
        if (i7 == 2) {
            android.util.Log.i("Mapbox", str);
        } else if (i7 == 3) {
            android.util.Log.w("Mapbox", str);
        } else {
            if (i7 != 4) {
                return;
            }
            android.util.Log.e("Mapbox", str);
        }
    }
}
