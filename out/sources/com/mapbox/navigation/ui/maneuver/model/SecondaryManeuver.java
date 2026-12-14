package com.mapbox.navigation.ui.maneuver.model;

import com.mapbox.turf.TurfConstants;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B[\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\u0010\rJ\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0003H\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/SecondaryManeuver;", "", "id", "", "text", "type", TurfConstants.UNIT_DEGREES, "", "modifier", "drivingSide", "componentList", "", "Lcom/mapbox/navigation/ui/maneuver/model/Component;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getComponentList", "()Ljava/util/List;", "getDegrees", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDrivingSide", "()Ljava/lang/String;", "getId", "getModifier", "getText", "getType", "equals", "", "other", "hashCode", "", "toString", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SecondaryManeuver {

    @NotNull
    private final List<Component> componentList;

    @Nullable
    private final Double degrees;

    @Nullable
    private final String drivingSide;

    @NotNull
    private final String id;

    @Nullable
    private final String modifier;

    @NotNull
    private final String text;

    @Nullable
    private final String type;

    public SecondaryManeuver() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SecondaryManeuver.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maneuver.model.SecondaryManeuver");
        }
        SecondaryManeuver secondaryManeuver = (SecondaryManeuver) other;
        return Intrinsics.e(this.id, secondaryManeuver.id) && Intrinsics.e(this.text, secondaryManeuver.text) && Intrinsics.e(this.type, secondaryManeuver.type) && Intrinsics.c(this.degrees, secondaryManeuver.degrees) && Intrinsics.e(this.modifier, secondaryManeuver.modifier) && Intrinsics.e(this.drivingSide, secondaryManeuver.drivingSide) && Intrinsics.e(this.componentList, secondaryManeuver.componentList);
    }

    @NotNull
    public final List<Component> getComponentList() {
        return this.componentList;
    }

    @Nullable
    public final Double getDegrees() {
        return this.degrees;
    }

    @Nullable
    public final String getDrivingSide() {
        return this.drivingSide;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getModifier() {
        return this.modifier;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.text.hashCode()) * 31;
        String str = this.type;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Double d7 = this.degrees;
        int iHashCode3 = (iHashCode2 + (d7 != null ? d7.hashCode() : 0)) * 31;
        String str2 = this.modifier;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.drivingSide;
        return ((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.componentList.hashCode();
    }

    @NotNull
    public String toString() {
        return "SecondaryManeuver(id='" + this.id + "', text='" + this.text + "', type=" + ((Object) this.type) + ", degrees=" + this.degrees + ", modifier=" + ((Object) this.modifier) + ", drivingSide=" + ((Object) this.drivingSide) + ", componentList=" + this.componentList + ')';
    }

    public SecondaryManeuver(@NotNull String id, @NotNull String text, @Nullable String str, @Nullable Double d7, @Nullable String str2, @Nullable String str3, @NotNull List<Component> componentList) {
        Intrinsics.j(id, "id");
        Intrinsics.j(text, "text");
        Intrinsics.j(componentList, "componentList");
        this.id = id;
        this.text = text;
        this.type = str;
        this.degrees = d7;
        this.modifier = str2;
        this.drivingSide = str3;
        this.componentList = componentList;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SecondaryManeuver(String str, String str2, String str3, Double d7, String str4, String str5, List list, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        String string;
        if ((i7 & 1) != 0) {
            string = UUID.randomUUID().toString();
            Intrinsics.i(string, "randomUUID().toString()");
        } else {
            string = str;
        }
        this(string, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? null : str3, (i7 & 8) != 0 ? null : d7, (i7 & 16) != 0 ? null : str4, (i7 & 32) == 0 ? str5 : null, (i7 & 64) != 0 ? f.k() : list);
    }
}
