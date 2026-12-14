package io.grpc.okhttp;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import io.grpc.okhttp.internal.framed.ErrorCode;
import io.grpc.okhttp.internal.framed.Header;
import io.grpc.okhttp.internal.framed.Settings;
import java.util.EnumMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.easyconn.carman.common.httpapi.HttpConstants;
import okio.f;
import okio.i;

/* JADX INFO: loaded from: classes7.dex */
class OkHttpFrameLogger {
    private static final int BUFFER_LENGTH_THRESHOLD = 64;
    private final Level level;
    private final Logger logger;

    enum Direction {
        INBOUND,
        OUTBOUND
    }

    private enum SettingParams {
        HEADER_TABLE_SIZE(1),
        ENABLE_PUSH(2),
        MAX_CONCURRENT_STREAMS(4),
        MAX_FRAME_SIZE(5),
        MAX_HEADER_LIST_SIZE(6),
        INITIAL_WINDOW_SIZE(7);

        private final int bit;

        SettingParams(int i7) {
            this.bit = i7;
        }

        public int getBit() {
            return this.bit;
        }
    }

    OkHttpFrameLogger(Level level, Class<?> cls) {
        this(level, Logger.getLogger(cls.getName()));
    }

    private boolean isEnabled() {
        return this.logger.isLoggable(this.level);
    }

    private static String toString(Settings settings) {
        EnumMap enumMap = new EnumMap(SettingParams.class);
        for (SettingParams settingParams : SettingParams.values()) {
            if (settings.isSet(settingParams.getBit())) {
                enumMap.put(settingParams, Integer.valueOf(settings.get(settingParams.getBit())));
            }
        }
        return enumMap.toString();
    }

    void logData(Direction direction, int i7, f fVar, int i8, boolean z6) {
        if (isEnabled()) {
            this.logger.log(this.level, direction + " DATA: streamId=" + i7 + " endStream=" + z6 + " length=" + i8 + " bytes=" + toString(fVar));
        }
    }

    void logGoAway(Direction direction, int i7, ErrorCode errorCode, i iVar) {
        if (isEnabled()) {
            this.logger.log(this.level, direction + " GO_AWAY: lastStreamId=" + i7 + " errorCode=" + errorCode + " length=" + iVar.Q() + " bytes=" + toString(new f().K(iVar)));
        }
    }

    void logHeaders(Direction direction, int i7, List<Header> list, boolean z6) {
        if (isEnabled()) {
            this.logger.log(this.level, direction + " HEADERS: streamId=" + i7 + " headers=" + list + " endStream=" + z6);
        }
    }

    void logPing(Direction direction, long j7) {
        if (isEnabled()) {
            this.logger.log(this.level, direction + " PING: ack=false bytes=" + j7);
        }
    }

    void logPingAck(Direction direction, long j7) {
        if (isEnabled()) {
            this.logger.log(this.level, direction + " PING: ack=true bytes=" + j7);
        }
    }

    public void logPriority(Direction direction, int i7, int i8, int i9, boolean z6) {
        if (isEnabled()) {
            this.logger.log(this.level, direction + " PRIORITY: streamId=" + i7 + " streamDependency=" + i8 + " weight=" + i9 + " exclusive=" + z6);
        }
    }

    void logPushPromise(Direction direction, int i7, int i8, List<Header> list) {
        if (isEnabled()) {
            this.logger.log(this.level, direction + " PUSH_PROMISE: streamId=" + i7 + " promisedStreamId=" + i8 + " headers=" + list);
        }
    }

    void logRstStream(Direction direction, int i7, ErrorCode errorCode) {
        if (isEnabled()) {
            this.logger.log(this.level, direction + " RST_STREAM: streamId=" + i7 + " errorCode=" + errorCode);
        }
    }

    void logSettings(Direction direction, Settings settings) {
        if (isEnabled()) {
            this.logger.log(this.level, direction + " SETTINGS: ack=false settings=" + toString(settings));
        }
    }

    void logSettingsAck(Direction direction) {
        if (isEnabled()) {
            this.logger.log(this.level, direction + " SETTINGS: ack=true");
        }
    }

    void logWindowsUpdate(Direction direction, int i7, long j7) {
        if (isEnabled()) {
            this.logger.log(this.level, direction + " WINDOW_UPDATE: streamId=" + i7 + " windowSizeIncrement=" + j7);
        }
    }

    @VisibleForTesting
    OkHttpFrameLogger(Level level, Logger logger) {
        this.level = (Level) Preconditions.checkNotNull(level, HttpConstants.LEVEL);
        this.logger = (Logger) Preconditions.checkNotNull(logger, "logger");
    }

    private static String toString(f fVar) {
        if (fVar.g0() <= 64) {
            return fVar.h0().B();
        }
        return fVar.i0((int) Math.min(fVar.g0(), 64L)).B() + "...";
    }
}
