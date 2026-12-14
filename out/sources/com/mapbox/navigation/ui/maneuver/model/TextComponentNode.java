package com.mapbox.navigation.ui.maneuver.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0016B'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0003H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/TextComponentNode;", "Lcom/mapbox/navigation/ui/maneuver/model/ComponentNode;", "text", "", "abbr", "abbrPriority", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getAbbr", "()Ljava/lang/String;", "getAbbrPriority", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getText", "equals", "", "other", "", "hashCode", "toBuilder", "Lcom/mapbox/navigation/ui/maneuver/model/TextComponentNode$Builder;", "toString", "Builder", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TextComponentNode implements ComponentNode {

    @Nullable
    private final String abbr;

    @Nullable
    private final Integer abbrPriority;

    @NotNull
    private final String text;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0015\u0010\u0005\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/TextComponentNode$Builder;", "", "()V", "abbr", "", "abbrPriority", "", "Ljava/lang/Integer;", "text", "(Ljava/lang/Integer;)Lcom/mapbox/navigation/ui/maneuver/model/TextComponentNode$Builder;", "build", "Lcom/mapbox/navigation/ui/maneuver/model/TextComponentNode;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @Nullable
        private String abbr;

        @Nullable
        private Integer abbrPriority;

        @NotNull
        private String text = "";

        @NotNull
        public final Builder abbr(@Nullable String abbr) {
            this.abbr = abbr;
            return this;
        }

        @NotNull
        public final Builder abbrPriority(@Nullable Integer abbrPriority) {
            this.abbrPriority = abbrPriority;
            return this;
        }

        @NotNull
        public final TextComponentNode build() {
            return new TextComponentNode(this.text, this.abbr, this.abbrPriority, null);
        }

        @NotNull
        public final Builder text(@NotNull String text) {
            Intrinsics.j(text, "text");
            this.text = text;
            return this;
        }
    }

    public /* synthetic */ TextComponentNode(String str, String str2, Integer num, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, num);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(TextComponentNode.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maneuver.model.TextComponentNode");
        }
        TextComponentNode textComponentNode = (TextComponentNode) other;
        return Intrinsics.e(this.text, textComponentNode.text) && Intrinsics.e(this.abbr, textComponentNode.abbr) && Intrinsics.e(this.abbrPriority, textComponentNode.abbrPriority);
    }

    @Nullable
    public final String getAbbr() {
        return this.abbr;
    }

    @Nullable
    public final Integer getAbbrPriority() {
        return this.abbrPriority;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.abbr;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Integer num = this.abbrPriority;
        return iHashCode2 + (num != null ? num.intValue() : 0);
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().text(this.text).abbr(this.abbr).abbrPriority(this.abbrPriority);
    }

    @NotNull
    public String toString() {
        return "TextComponentNode(text='" + this.text + "', abbr=" + ((Object) this.abbr) + ", abbrPriority=" + this.abbrPriority + ')';
    }

    private TextComponentNode(String str, String str2, Integer num) {
        this.text = str;
        this.abbr = str2;
        this.abbrPriority = num;
    }

    /* synthetic */ TextComponentNode(String str, String str2, Integer num, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? null : str2, (i7 & 4) != 0 ? null : num);
    }
}
