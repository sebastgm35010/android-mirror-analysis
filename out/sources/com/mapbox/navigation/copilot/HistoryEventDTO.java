package com.mapbox.navigation.copilot;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/copilot/HistoryEventDTO;", "", "type", "", "json", "(Ljava/lang/String;Ljava/lang/String;)V", "getJson", "()Ljava/lang/String;", "getType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class HistoryEventDTO {

    @NotNull
    private final String json;

    @NotNull
    private final String type;

    public HistoryEventDTO(@NotNull String type, @NotNull String json) {
        Intrinsics.j(type, "type");
        Intrinsics.j(json, "json");
        this.type = type;
        this.json = json;
    }

    public static /* synthetic */ HistoryEventDTO copy$default(HistoryEventDTO historyEventDTO, String str, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = historyEventDTO.type;
        }
        if ((i7 & 2) != 0) {
            str2 = historyEventDTO.json;
        }
        return historyEventDTO.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getJson() {
        return this.json;
    }

    @NotNull
    public final HistoryEventDTO copy(@NotNull String type, @NotNull String json) {
        Intrinsics.j(type, "type");
        Intrinsics.j(json, "json");
        return new HistoryEventDTO(type, json);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HistoryEventDTO)) {
            return false;
        }
        HistoryEventDTO historyEventDTO = (HistoryEventDTO) other;
        return Intrinsics.e(this.type, historyEventDTO.type) && Intrinsics.e(this.json, historyEventDTO.json);
    }

    @NotNull
    public final String getJson() {
        return this.json;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.json.hashCode();
    }

    @NotNull
    public String toString() {
        return "HistoryEventDTO(type=" + this.type + ", json=" + this.json + ')';
    }
}
