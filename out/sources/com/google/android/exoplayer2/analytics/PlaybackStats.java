package com.google.android.exoplayer2.analytics;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class PlaybackStats {
    public static final PlaybackStats EMPTY = merge(new PlaybackStats[0]);
    public static final int PLAYBACK_STATE_ABANDONED = 15;
    public static final int PLAYBACK_STATE_BUFFERING = 6;
    static final int PLAYBACK_STATE_COUNT = 16;
    public static final int PLAYBACK_STATE_ENDED = 11;
    public static final int PLAYBACK_STATE_FAILED = 13;
    public static final int PLAYBACK_STATE_INTERRUPTED_BY_AD = 14;
    public static final int PLAYBACK_STATE_JOINING_BACKGROUND = 1;
    public static final int PLAYBACK_STATE_JOINING_FOREGROUND = 2;
    public static final int PLAYBACK_STATE_NOT_STARTED = 0;
    public static final int PLAYBACK_STATE_PAUSED = 4;
    public static final int PLAYBACK_STATE_PAUSED_BUFFERING = 7;
    public static final int PLAYBACK_STATE_PLAYING = 3;
    public static final int PLAYBACK_STATE_SEEKING = 5;
    public static final int PLAYBACK_STATE_STOPPED = 12;
    public static final int PLAYBACK_STATE_SUPPRESSED = 9;
    public static final int PLAYBACK_STATE_SUPPRESSED_BUFFERING = 10;
    public final int abandonedBeforeReadyCount;
    public final int adPlaybackCount;
    public final List<EventTimeAndFormat> audioFormatHistory;
    public final int backgroundJoiningCount;
    public final int endedCount;
    public final int fatalErrorCount;
    public final List<EventTimeAndException> fatalErrorHistory;
    public final int fatalErrorPlaybackCount;
    public final long firstReportedTimeMs;
    public final int foregroundPlaybackCount;
    public final int initialAudioFormatBitrateCount;
    public final int initialVideoFormatBitrateCount;
    public final int initialVideoFormatHeightCount;
    public final long maxRebufferTimeMs;
    public final List<long[]> mediaTimeHistory;
    public final int nonFatalErrorCount;
    public final List<EventTimeAndException> nonFatalErrorHistory;
    public final int playbackCount;
    private final long[] playbackStateDurationsMs;
    public final List<EventTimeAndPlaybackState> playbackStateHistory;
    public final long totalAudioFormatBitrateTimeProduct;
    public final long totalAudioFormatTimeMs;
    public final long totalAudioUnderruns;
    public final long totalBandwidthBytes;
    public final long totalBandwidthTimeMs;
    public final long totalDroppedFrames;
    public final long totalInitialAudioFormatBitrate;
    public final long totalInitialVideoFormatBitrate;
    public final int totalInitialVideoFormatHeight;
    public final int totalPauseBufferCount;
    public final int totalPauseCount;
    public final int totalRebufferCount;
    public final int totalSeekCount;
    public final long totalValidJoinTimeMs;
    public final long totalVideoFormatBitrateTimeMs;
    public final long totalVideoFormatBitrateTimeProduct;
    public final long totalVideoFormatHeightTimeMs;
    public final long totalVideoFormatHeightTimeProduct;
    public final int validJoinTimeCount;
    public final List<EventTimeAndFormat> videoFormatHistory;

    public static final class EventTimeAndException {
        public final AnalyticsListener.EventTime eventTime;
        public final Exception exception;

        public EventTimeAndException(AnalyticsListener.EventTime eventTime, Exception exc) {
            this.eventTime = eventTime;
            this.exception = exc;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || EventTimeAndException.class != obj.getClass()) {
                return false;
            }
            EventTimeAndException eventTimeAndException = (EventTimeAndException) obj;
            if (this.eventTime.equals(eventTimeAndException.eventTime)) {
                return this.exception.equals(eventTimeAndException.exception);
            }
            return false;
        }

        public int hashCode() {
            return (this.eventTime.hashCode() * 31) + this.exception.hashCode();
        }
    }

    public static final class EventTimeAndFormat {
        public final AnalyticsListener.EventTime eventTime;

        @Nullable
        public final Format format;

        public EventTimeAndFormat(AnalyticsListener.EventTime eventTime, @Nullable Format format) {
            this.eventTime = eventTime;
            this.format = format;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || EventTimeAndFormat.class != obj.getClass()) {
                return false;
            }
            EventTimeAndFormat eventTimeAndFormat = (EventTimeAndFormat) obj;
            if (!this.eventTime.equals(eventTimeAndFormat.eventTime)) {
                return false;
            }
            Format format = this.format;
            Format format2 = eventTimeAndFormat.format;
            if (format != null) {
                return format.equals(format2);
            }
            return format2 == null;
        }

        public int hashCode() {
            int iHashCode = this.eventTime.hashCode() * 31;
            Format format = this.format;
            return iHashCode + (format != null ? format.hashCode() : 0);
        }
    }

    public static final class EventTimeAndPlaybackState {
        public final AnalyticsListener.EventTime eventTime;
        public final int playbackState;

        public EventTimeAndPlaybackState(AnalyticsListener.EventTime eventTime, int i7) {
            this.eventTime = eventTime;
            this.playbackState = i7;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || EventTimeAndPlaybackState.class != obj.getClass()) {
                return false;
            }
            EventTimeAndPlaybackState eventTimeAndPlaybackState = (EventTimeAndPlaybackState) obj;
            if (this.playbackState != eventTimeAndPlaybackState.playbackState) {
                return false;
            }
            return this.eventTime.equals(eventTimeAndPlaybackState.eventTime);
        }

        public int hashCode() {
            return (this.eventTime.hashCode() * 31) + this.playbackState;
        }
    }

    PlaybackStats(int i7, long[] jArr, List<EventTimeAndPlaybackState> list, List<long[]> list2, long j7, int i8, int i9, int i10, int i11, long j8, int i12, int i13, int i14, int i15, int i16, long j9, int i17, List<EventTimeAndFormat> list3, List<EventTimeAndFormat> list4, long j10, long j11, long j12, long j13, long j14, long j15, int i18, int i19, int i20, long j16, int i21, long j17, long j18, long j19, long j20, long j21, int i22, int i23, int i24, List<EventTimeAndException> list5, List<EventTimeAndException> list6) {
        this.playbackCount = i7;
        this.playbackStateDurationsMs = jArr;
        this.playbackStateHistory = Collections.unmodifiableList(list);
        this.mediaTimeHistory = Collections.unmodifiableList(list2);
        this.firstReportedTimeMs = j7;
        this.foregroundPlaybackCount = i8;
        this.abandonedBeforeReadyCount = i9;
        this.endedCount = i10;
        this.backgroundJoiningCount = i11;
        this.totalValidJoinTimeMs = j8;
        this.validJoinTimeCount = i12;
        this.totalPauseCount = i13;
        this.totalPauseBufferCount = i14;
        this.totalSeekCount = i15;
        this.totalRebufferCount = i16;
        this.maxRebufferTimeMs = j9;
        this.adPlaybackCount = i17;
        this.videoFormatHistory = Collections.unmodifiableList(list3);
        this.audioFormatHistory = Collections.unmodifiableList(list4);
        this.totalVideoFormatHeightTimeMs = j10;
        this.totalVideoFormatHeightTimeProduct = j11;
        this.totalVideoFormatBitrateTimeMs = j12;
        this.totalVideoFormatBitrateTimeProduct = j13;
        this.totalAudioFormatTimeMs = j14;
        this.totalAudioFormatBitrateTimeProduct = j15;
        this.initialVideoFormatHeightCount = i18;
        this.initialVideoFormatBitrateCount = i19;
        this.totalInitialVideoFormatHeight = i20;
        this.totalInitialVideoFormatBitrate = j16;
        this.initialAudioFormatBitrateCount = i21;
        this.totalInitialAudioFormatBitrate = j17;
        this.totalBandwidthTimeMs = j18;
        this.totalBandwidthBytes = j19;
        this.totalDroppedFrames = j20;
        this.totalAudioUnderruns = j21;
        this.fatalErrorPlaybackCount = i22;
        this.fatalErrorCount = i23;
        this.nonFatalErrorCount = i24;
        this.fatalErrorHistory = Collections.unmodifiableList(list5);
        this.nonFatalErrorHistory = Collections.unmodifiableList(list6);
    }

    public static PlaybackStats merge(PlaybackStats... playbackStatsArr) {
        int i7;
        int i8 = 16;
        long[] jArr = new long[16];
        int length = playbackStatsArr.length;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = -1;
        long jMax = C.TIME_UNSET;
        long jMin = C.TIME_UNSET;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        long j17 = C.TIME_UNSET;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        long j18 = -1;
        int i24 = 0;
        long j19 = -1;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        while (i9 < length) {
            PlaybackStats playbackStats = playbackStatsArr[i9];
            i10 += playbackStats.playbackCount;
            for (int i28 = 0; i28 < i8; i28++) {
                jArr[i28] = jArr[i28] + playbackStats.playbackStateDurationsMs[i28];
            }
            if (jMin == C.TIME_UNSET) {
                jMin = playbackStats.firstReportedTimeMs;
                i7 = length;
            } else {
                i7 = length;
                long j20 = playbackStats.firstReportedTimeMs;
                if (j20 != C.TIME_UNSET) {
                    jMin = Math.min(jMin, j20);
                }
            }
            i12 += playbackStats.foregroundPlaybackCount;
            i13 += playbackStats.abandonedBeforeReadyCount;
            i14 += playbackStats.endedCount;
            i15 += playbackStats.backgroundJoiningCount;
            if (j17 == C.TIME_UNSET) {
                j17 = playbackStats.totalValidJoinTimeMs;
            } else {
                long j21 = playbackStats.totalValidJoinTimeMs;
                if (j21 != C.TIME_UNSET) {
                    j17 += j21;
                }
            }
            i16 += playbackStats.validJoinTimeCount;
            i17 += playbackStats.totalPauseCount;
            i18 += playbackStats.totalPauseBufferCount;
            i19 += playbackStats.totalSeekCount;
            i20 += playbackStats.totalRebufferCount;
            if (jMax == C.TIME_UNSET) {
                jMax = playbackStats.maxRebufferTimeMs;
            } else {
                long j22 = playbackStats.maxRebufferTimeMs;
                if (j22 != C.TIME_UNSET) {
                    jMax = Math.max(jMax, j22);
                }
            }
            i21 += playbackStats.adPlaybackCount;
            j7 += playbackStats.totalVideoFormatHeightTimeMs;
            j8 += playbackStats.totalVideoFormatHeightTimeProduct;
            j9 += playbackStats.totalVideoFormatBitrateTimeMs;
            j10 += playbackStats.totalVideoFormatBitrateTimeProduct;
            j11 += playbackStats.totalAudioFormatTimeMs;
            j12 += playbackStats.totalAudioFormatBitrateTimeProduct;
            i22 += playbackStats.initialVideoFormatHeightCount;
            i23 += playbackStats.initialVideoFormatBitrateCount;
            if (i11 == -1) {
                i11 = playbackStats.totalInitialVideoFormatHeight;
            } else {
                int i29 = playbackStats.totalInitialVideoFormatHeight;
                if (i29 != -1) {
                    i11 += i29;
                }
            }
            if (j18 == -1) {
                j18 = playbackStats.totalInitialVideoFormatBitrate;
            } else {
                long j23 = playbackStats.totalInitialVideoFormatBitrate;
                if (j23 != -1) {
                    j18 += j23;
                }
            }
            i24 += playbackStats.initialAudioFormatBitrateCount;
            if (j19 == -1) {
                j19 = playbackStats.totalInitialAudioFormatBitrate;
            } else {
                long j24 = playbackStats.totalInitialAudioFormatBitrate;
                if (j24 != -1) {
                    j19 += j24;
                }
            }
            j13 += playbackStats.totalBandwidthTimeMs;
            j14 += playbackStats.totalBandwidthBytes;
            j15 += playbackStats.totalDroppedFrames;
            j16 += playbackStats.totalAudioUnderruns;
            i25 += playbackStats.fatalErrorPlaybackCount;
            i26 += playbackStats.fatalErrorCount;
            i27 += playbackStats.nonFatalErrorCount;
            i9++;
            length = i7;
            i8 = 16;
        }
        return new PlaybackStats(i10, jArr, Collections.emptyList(), Collections.emptyList(), jMin, i12, i13, i14, i15, j17, i16, i17, i18, i19, i20, jMax, i21, Collections.emptyList(), Collections.emptyList(), j7, j8, j9, j10, j11, j12, i22, i23, i11, j18, i24, j19, j13, j14, j15, j16, i25, i26, i27, Collections.emptyList(), Collections.emptyList());
    }

    public float getAbandonedBeforeReadyRatio() {
        int i7 = this.abandonedBeforeReadyCount;
        int i8 = this.playbackCount;
        int i9 = this.foregroundPlaybackCount;
        int i10 = i7 - (i8 - i9);
        if (i9 == 0) {
            return 0.0f;
        }
        return i10 / i9;
    }

    public float getAudioUnderrunRate() {
        long totalPlayTimeMs = getTotalPlayTimeMs();
        if (totalPlayTimeMs == 0) {
            return 0.0f;
        }
        return (this.totalAudioUnderruns * 1000.0f) / totalPlayTimeMs;
    }

    public float getDroppedFramesRate() {
        long totalPlayTimeMs = getTotalPlayTimeMs();
        if (totalPlayTimeMs == 0) {
            return 0.0f;
        }
        return (this.totalDroppedFrames * 1000.0f) / totalPlayTimeMs;
    }

    public float getEndedRatio() {
        int i7 = this.foregroundPlaybackCount;
        if (i7 == 0) {
            return 0.0f;
        }
        return this.endedCount / i7;
    }

    public float getFatalErrorRate() {
        long totalPlayTimeMs = getTotalPlayTimeMs();
        if (totalPlayTimeMs == 0) {
            return 0.0f;
        }
        return (this.fatalErrorCount * 1000.0f) / totalPlayTimeMs;
    }

    public float getFatalErrorRatio() {
        int i7 = this.foregroundPlaybackCount;
        if (i7 == 0) {
            return 0.0f;
        }
        return this.fatalErrorPlaybackCount / i7;
    }

    public float getJoinTimeRatio() {
        long totalPlayAndWaitTimeMs = getTotalPlayAndWaitTimeMs();
        if (totalPlayAndWaitTimeMs == 0) {
            return 0.0f;
        }
        return getTotalJoinTimeMs() / totalPlayAndWaitTimeMs;
    }

    public int getMeanAudioFormatBitrate() {
        long j7 = this.totalAudioFormatTimeMs;
        if (j7 == 0) {
            return -1;
        }
        return (int) (this.totalAudioFormatBitrateTimeProduct / j7);
    }

    public int getMeanBandwidth() {
        long j7 = this.totalBandwidthTimeMs;
        if (j7 == 0) {
            return -1;
        }
        return (int) ((this.totalBandwidthBytes * 8000) / j7);
    }

    public long getMeanElapsedTimeMs() {
        return this.playbackCount == 0 ? C.TIME_UNSET : getTotalElapsedTimeMs() / ((long) this.playbackCount);
    }

    public int getMeanInitialAudioFormatBitrate() {
        int i7 = this.initialAudioFormatBitrateCount;
        if (i7 == 0) {
            return -1;
        }
        return (int) (this.totalInitialAudioFormatBitrate / ((long) i7));
    }

    public int getMeanInitialVideoFormatBitrate() {
        int i7 = this.initialVideoFormatBitrateCount;
        if (i7 == 0) {
            return -1;
        }
        return (int) (this.totalInitialVideoFormatBitrate / ((long) i7));
    }

    public int getMeanInitialVideoFormatHeight() {
        int i7 = this.initialVideoFormatHeightCount;
        if (i7 == 0) {
            return -1;
        }
        return this.totalInitialVideoFormatHeight / i7;
    }

    public long getMeanJoinTimeMs() {
        int i7 = this.validJoinTimeCount;
        return i7 == 0 ? C.TIME_UNSET : this.totalValidJoinTimeMs / ((long) i7);
    }

    public float getMeanNonFatalErrorCount() {
        int i7 = this.foregroundPlaybackCount;
        if (i7 == 0) {
            return 0.0f;
        }
        return this.nonFatalErrorCount / i7;
    }

    public float getMeanPauseBufferCount() {
        int i7 = this.foregroundPlaybackCount;
        if (i7 == 0) {
            return 0.0f;
        }
        return this.totalPauseBufferCount / i7;
    }

    public float getMeanPauseCount() {
        int i7 = this.foregroundPlaybackCount;
        if (i7 == 0) {
            return 0.0f;
        }
        return this.totalPauseCount / i7;
    }

    public long getMeanPausedTimeMs() {
        return this.foregroundPlaybackCount == 0 ? C.TIME_UNSET : getTotalPausedTimeMs() / ((long) this.foregroundPlaybackCount);
    }

    public long getMeanPlayAndWaitTimeMs() {
        return this.foregroundPlaybackCount == 0 ? C.TIME_UNSET : getTotalPlayAndWaitTimeMs() / ((long) this.foregroundPlaybackCount);
    }

    public long getMeanPlayTimeMs() {
        return this.foregroundPlaybackCount == 0 ? C.TIME_UNSET : getTotalPlayTimeMs() / ((long) this.foregroundPlaybackCount);
    }

    public float getMeanRebufferCount() {
        int i7 = this.foregroundPlaybackCount;
        if (i7 == 0) {
            return 0.0f;
        }
        return this.totalRebufferCount / i7;
    }

    public long getMeanRebufferTimeMs() {
        return this.foregroundPlaybackCount == 0 ? C.TIME_UNSET : getTotalRebufferTimeMs() / ((long) this.foregroundPlaybackCount);
    }

    public float getMeanSeekCount() {
        int i7 = this.foregroundPlaybackCount;
        if (i7 == 0) {
            return 0.0f;
        }
        return this.totalSeekCount / i7;
    }

    public long getMeanSeekTimeMs() {
        return this.foregroundPlaybackCount == 0 ? C.TIME_UNSET : getTotalSeekTimeMs() / ((long) this.foregroundPlaybackCount);
    }

    public long getMeanSingleRebufferTimeMs() {
        return this.totalRebufferCount == 0 ? C.TIME_UNSET : (getPlaybackStateDurationMs(6) + getPlaybackStateDurationMs(7)) / ((long) this.totalRebufferCount);
    }

    public long getMeanSingleSeekTimeMs() {
        return this.totalSeekCount == 0 ? C.TIME_UNSET : getTotalSeekTimeMs() / ((long) this.totalSeekCount);
    }

    public float getMeanTimeBetweenFatalErrors() {
        return 1.0f / getFatalErrorRate();
    }

    public float getMeanTimeBetweenNonFatalErrors() {
        return 1.0f / getNonFatalErrorRate();
    }

    public float getMeanTimeBetweenRebuffers() {
        return 1.0f / getRebufferRate();
    }

    public int getMeanVideoFormatBitrate() {
        long j7 = this.totalVideoFormatBitrateTimeMs;
        if (j7 == 0) {
            return -1;
        }
        return (int) (this.totalVideoFormatBitrateTimeProduct / j7);
    }

    public int getMeanVideoFormatHeight() {
        long j7 = this.totalVideoFormatHeightTimeMs;
        if (j7 == 0) {
            return -1;
        }
        return (int) (this.totalVideoFormatHeightTimeProduct / j7);
    }

    public long getMeanWaitTimeMs() {
        return this.foregroundPlaybackCount == 0 ? C.TIME_UNSET : getTotalWaitTimeMs() / ((long) this.foregroundPlaybackCount);
    }

    public long getMediaTimeMsAtRealtimeMs(long j7) {
        if (this.mediaTimeHistory.isEmpty()) {
            return C.TIME_UNSET;
        }
        int i7 = 0;
        while (i7 < this.mediaTimeHistory.size() && this.mediaTimeHistory.get(i7)[0] <= j7) {
            i7++;
        }
        if (i7 == 0) {
            return this.mediaTimeHistory.get(0)[1];
        }
        if (i7 == this.mediaTimeHistory.size()) {
            List<long[]> list = this.mediaTimeHistory;
            return list.get(list.size() - 1)[1];
        }
        int i8 = i7 - 1;
        long j8 = this.mediaTimeHistory.get(i8)[0];
        long j9 = this.mediaTimeHistory.get(i8)[1];
        long j10 = this.mediaTimeHistory.get(i7)[0];
        long j11 = this.mediaTimeHistory.get(i7)[1];
        long j12 = j10 - j8;
        if (j12 == 0) {
            return j9;
        }
        return j9 + ((long) ((j11 - j9) * ((j7 - j8) / j12)));
    }

    public float getNonFatalErrorRate() {
        long totalPlayTimeMs = getTotalPlayTimeMs();
        if (totalPlayTimeMs == 0) {
            return 0.0f;
        }
        return (this.nonFatalErrorCount * 1000.0f) / totalPlayTimeMs;
    }

    public int getPlaybackStateAtTime(long j7) {
        int i7 = 0;
        for (EventTimeAndPlaybackState eventTimeAndPlaybackState : this.playbackStateHistory) {
            if (eventTimeAndPlaybackState.eventTime.realtimeMs > j7) {
                break;
            }
            i7 = eventTimeAndPlaybackState.playbackState;
        }
        return i7;
    }

    public long getPlaybackStateDurationMs(int i7) {
        return this.playbackStateDurationsMs[i7];
    }

    public float getRebufferRate() {
        long totalPlayTimeMs = getTotalPlayTimeMs();
        if (totalPlayTimeMs == 0) {
            return 0.0f;
        }
        return (this.totalRebufferCount * 1000.0f) / totalPlayTimeMs;
    }

    public float getRebufferTimeRatio() {
        long totalPlayAndWaitTimeMs = getTotalPlayAndWaitTimeMs();
        if (totalPlayAndWaitTimeMs == 0) {
            return 0.0f;
        }
        return getTotalRebufferTimeMs() / totalPlayAndWaitTimeMs;
    }

    public float getSeekTimeRatio() {
        long totalPlayAndWaitTimeMs = getTotalPlayAndWaitTimeMs();
        if (totalPlayAndWaitTimeMs == 0) {
            return 0.0f;
        }
        return getTotalSeekTimeMs() / totalPlayAndWaitTimeMs;
    }

    public long getTotalElapsedTimeMs() {
        long j7 = 0;
        for (int i7 = 0; i7 < 16; i7++) {
            j7 += this.playbackStateDurationsMs[i7];
        }
        return j7;
    }

    public long getTotalJoinTimeMs() {
        return getPlaybackStateDurationMs(2);
    }

    public long getTotalPausedTimeMs() {
        return getPlaybackStateDurationMs(4) + getPlaybackStateDurationMs(7);
    }

    public long getTotalPlayAndWaitTimeMs() {
        return getTotalPlayTimeMs() + getTotalWaitTimeMs();
    }

    public long getTotalPlayTimeMs() {
        return getPlaybackStateDurationMs(3);
    }

    public long getTotalRebufferTimeMs() {
        return getPlaybackStateDurationMs(6);
    }

    public long getTotalSeekTimeMs() {
        return getPlaybackStateDurationMs(5);
    }

    public long getTotalWaitTimeMs() {
        return getPlaybackStateDurationMs(2) + getPlaybackStateDurationMs(6) + getPlaybackStateDurationMs(5);
    }

    public float getWaitTimeRatio() {
        long totalPlayAndWaitTimeMs = getTotalPlayAndWaitTimeMs();
        if (totalPlayAndWaitTimeMs == 0) {
            return 0.0f;
        }
        return getTotalWaitTimeMs() / totalPlayAndWaitTimeMs;
    }
}
