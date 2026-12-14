package com.mapbox.navigation.core;

import androidx.annotation.UiThread;
import com.mapbox.navigation.core.internal.HistoryRecordingSessionState;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\fH\u0007J\u0006\u0010\u0013\u001a\u00020\u000eJ\u000e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\fR\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/core/DeveloperMetadataAggregator;", "Lcom/mapbox/navigation/core/CopilotSessionObserver;", "initialCopilotSessionId", "", "(Ljava/lang/String;)V", EasyDriveProp.VALUE, "Lcom/mapbox/navigation/core/DeveloperMetadata;", "currentMetadata", "setCurrentMetadata", "(Lcom/mapbox/navigation/core/DeveloperMetadata;)V", "observers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/navigation/core/DeveloperMetadataObserver;", "onCopilotSessionChanged", "", com.umeng.analytics.pro.f.aC, "Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState;", "registerObserver", "observer", "unregisterAllObservers", "unregisterObserver", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DeveloperMetadataAggregator implements CopilotSessionObserver {

    @NotNull
    private DeveloperMetadata currentMetadata;

    @NotNull
    private final CopyOnWriteArraySet<DeveloperMetadataObserver> observers;

    public DeveloperMetadataAggregator(@NotNull String initialCopilotSessionId) {
        Intrinsics.j(initialCopilotSessionId, "initialCopilotSessionId");
        this.observers = new CopyOnWriteArraySet<>();
        this.currentMetadata = new DeveloperMetadata(initialCopilotSessionId);
    }

    private final void setCurrentMetadata(DeveloperMetadata developerMetadata) {
        if (Intrinsics.e(this.currentMetadata, developerMetadata)) {
            return;
        }
        this.currentMetadata = developerMetadata;
        Iterator<T> it = this.observers.iterator();
        while (it.hasNext()) {
            ((DeveloperMetadataObserver) it.next()).onDeveloperMetadataChanged(developerMetadata);
        }
    }

    @Override // com.mapbox.navigation.core.CopilotSessionObserver
    public void onCopilotSessionChanged(@NotNull HistoryRecordingSessionState session) {
        Intrinsics.j(session, "session");
        setCurrentMetadata(this.currentMetadata.copy$libnavigation_core_release(session.getSessionId()));
    }

    @UiThread
    public final void registerObserver(@NotNull DeveloperMetadataObserver observer) {
        Intrinsics.j(observer, "observer");
        this.observers.add(observer);
        observer.onDeveloperMetadataChanged(this.currentMetadata);
    }

    public final void unregisterAllObservers() {
        this.observers.clear();
    }

    public final void unregisterObserver(@NotNull DeveloperMetadataObserver observer) {
        Intrinsics.j(observer, "observer");
        this.observers.remove(observer);
    }
}
