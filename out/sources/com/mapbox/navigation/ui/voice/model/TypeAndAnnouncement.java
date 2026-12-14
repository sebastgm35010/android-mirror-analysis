package com.mapbox.navigation.ui.voice.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/voice/model/TypeAndAnnouncement;", "", "type", "", "announcement", "(Ljava/lang/String;Ljava/lang/String;)V", "getAnnouncement", "()Ljava/lang/String;", "getType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class TypeAndAnnouncement {

    @NotNull
    private final String announcement;

    @NotNull
    private final String type;

    public TypeAndAnnouncement(@NotNull String type, @NotNull String announcement) {
        Intrinsics.j(type, "type");
        Intrinsics.j(announcement, "announcement");
        this.type = type;
        this.announcement = announcement;
    }

    public static /* synthetic */ TypeAndAnnouncement copy$default(TypeAndAnnouncement typeAndAnnouncement, String str, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = typeAndAnnouncement.type;
        }
        if ((i7 & 2) != 0) {
            str2 = typeAndAnnouncement.announcement;
        }
        return typeAndAnnouncement.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAnnouncement() {
        return this.announcement;
    }

    @NotNull
    public final TypeAndAnnouncement copy(@NotNull String type, @NotNull String announcement) {
        Intrinsics.j(type, "type");
        Intrinsics.j(announcement, "announcement");
        return new TypeAndAnnouncement(type, announcement);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeAndAnnouncement)) {
            return false;
        }
        TypeAndAnnouncement typeAndAnnouncement = (TypeAndAnnouncement) other;
        return Intrinsics.e(this.type, typeAndAnnouncement.type) && Intrinsics.e(this.announcement, typeAndAnnouncement.announcement);
    }

    @NotNull
    public final String getAnnouncement() {
        return this.announcement;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.announcement.hashCode();
    }

    @NotNull
    public String toString() {
        return "TypeAndAnnouncement(type=" + this.type + ", announcement=" + this.announcement + ')';
    }
}
