package com.mapbox.navigation.copilot;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0017\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0006\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/copilot/HistoryEvent;", "", "snakeCaseEventName", "", "eventDTO", "Lcom/mapbox/navigation/copilot/EventDTO;", "(Ljava/lang/String;Lcom/mapbox/navigation/copilot/EventDTO;)V", "getEventDTO$libnavigation_copilot_release", "()Lcom/mapbox/navigation/copilot/EventDTO;", "getSnakeCaseEventName$libnavigation_copilot_release", "()Ljava/lang/String;", "Lcom/mapbox/navigation/copilot/SearchResultsEvent;", "Lcom/mapbox/navigation/copilot/SearchResultUsedEvent;", "Lcom/mapbox/navigation/copilot/DriveEndsEvent;", "Lcom/mapbox/navigation/copilot/GoingToForegroundEvent;", "Lcom/mapbox/navigation/copilot/GoingToBackgroundEvent;", "Lcom/mapbox/navigation/copilot/NavFeedbackSubmittedEvent;", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public abstract class HistoryEvent {

    @NotNull
    private final EventDTO eventDTO;

    @NotNull
    private final String snakeCaseEventName;

    public /* synthetic */ HistoryEvent(String str, EventDTO eventDTO, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, eventDTO);
    }

    @NotNull
    /* JADX INFO: renamed from: getEventDTO$libnavigation_copilot_release, reason: from getter */
    public final EventDTO getEventDTO() {
        return this.eventDTO;
    }

    @NotNull
    /* JADX INFO: renamed from: getSnakeCaseEventName$libnavigation_copilot_release, reason: from getter */
    public final String getSnakeCaseEventName() {
        return this.snakeCaseEventName;
    }

    private HistoryEvent(String str, EventDTO eventDTO) {
        this.snakeCaseEventName = str;
        this.eventDTO = eventDTO;
    }
}
