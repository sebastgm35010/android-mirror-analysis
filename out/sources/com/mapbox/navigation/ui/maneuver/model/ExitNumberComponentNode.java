package com.mapbox.navigation.ui.maneuver.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/ExitNumberComponentNode;", "Lcom/mapbox/navigation/ui/maneuver/model/ComponentNode;", "text", "", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/ui/maneuver/model/ExitNumberComponentNode$Builder;", "toString", "Builder", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ExitNumberComponentNode implements ComponentNode {

    @NotNull
    private final String text;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/ExitNumberComponentNode$Builder;", "", "()V", "text", "", "build", "Lcom/mapbox/navigation/ui/maneuver/model/ExitNumberComponentNode;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private String text = "";

        @NotNull
        public final ExitNumberComponentNode build() {
            return new ExitNumberComponentNode(this.text, null);
        }

        @NotNull
        public final Builder text(@NotNull String text) {
            Intrinsics.j(text, "text");
            this.text = text;
            return this;
        }
    }

    public /* synthetic */ ExitNumberComponentNode(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ExitNumberComponentNode.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.text, ((ExitNumberComponentNode) other).text);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maneuver.model.ExitNumberComponentNode");
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return this.text.hashCode();
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().text(this.text);
    }

    @NotNull
    public String toString() {
        return "ExitNumberComponentNode(text='" + this.text + "')";
    }

    private ExitNumberComponentNode(String str) {
        this.text = str;
    }
}
