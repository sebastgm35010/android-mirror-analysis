package com.mapbox.common;

import android.os.SystemClock;
import androidx.annotation.RestrictTo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/mapbox/common/InitializerData;", "", "firstInitElapsedTimeMs", "", "state", "Lcom/mapbox/common/InitializerState;", "currentInitAttempt", "", "(JLcom/mapbox/common/InitializerState;I)V", "getCurrentInitAttempt", "()I", "getFirstInitElapsedTimeMs", "()J", "getState", "()Lcom/mapbox/common/InitializerState;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final /* data */ class InitializerData {
    private final int currentInitAttempt;
    private final long firstInitElapsedTimeMs;

    @NotNull
    private final InitializerState state;

    public InitializerData() {
        this(0L, null, 0, 7, null);
    }

    public static /* synthetic */ InitializerData copy$default(InitializerData initializerData, long j7, InitializerState initializerState, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            j7 = initializerData.firstInitElapsedTimeMs;
        }
        if ((i8 & 2) != 0) {
            initializerState = initializerData.state;
        }
        if ((i8 & 4) != 0) {
            i7 = initializerData.currentInitAttempt;
        }
        return initializerData.copy(j7, initializerState, i7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getFirstInitElapsedTimeMs() {
        return this.firstInitElapsedTimeMs;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InitializerState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCurrentInitAttempt() {
        return this.currentInitAttempt;
    }

    @NotNull
    public final InitializerData copy(long firstInitElapsedTimeMs, @NotNull InitializerState state, int currentInitAttempt) {
        Intrinsics.j(state, "state");
        return new InitializerData(firstInitElapsedTimeMs, state, currentInitAttempt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitializerData)) {
            return false;
        }
        InitializerData initializerData = (InitializerData) other;
        return this.firstInitElapsedTimeMs == initializerData.firstInitElapsedTimeMs && this.state == initializerData.state && this.currentInitAttempt == initializerData.currentInitAttempt;
    }

    public final int getCurrentInitAttempt() {
        return this.currentInitAttempt;
    }

    public final long getFirstInitElapsedTimeMs() {
        return this.firstInitElapsedTimeMs;
    }

    @NotNull
    public final InitializerState getState() {
        return this.state;
    }

    public int hashCode() {
        return (((Long.hashCode(this.firstInitElapsedTimeMs) * 31) + this.state.hashCode()) * 31) + Integer.hashCode(this.currentInitAttempt);
    }

    @NotNull
    public String toString() {
        return "InitializerData(firstInitElapsedTimeMs=" + this.firstInitElapsedTimeMs + ", state=" + this.state + ", currentInitAttempt=" + this.currentInitAttempt + ')';
    }

    public InitializerData(long j7, @NotNull InitializerState state, int i7) {
        Intrinsics.j(state, "state");
        this.firstInitElapsedTimeMs = j7;
        this.state = state;
        this.currentInitAttempt = i7;
    }

    public /* synthetic */ InitializerData(long j7, InitializerState initializerState, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? SystemClock.elapsedRealtime() : j7, (i8 & 2) != 0 ? InitializerState.IN_PROGRESS : initializerState, (i8 & 4) != 0 ? 0 : i7);
    }
}
