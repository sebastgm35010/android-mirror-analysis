package com.mapbox.navigation.base.internal.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/base/internal/utils/ParseArguments;", "", "optimiseDirectionsResponseStructure", "", "(Z)V", "getOptimiseDirectionsResponseStructure", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ParseArguments {
    private final boolean optimiseDirectionsResponseStructure;

    public ParseArguments(boolean z6) {
        this.optimiseDirectionsResponseStructure = z6;
    }

    public static /* synthetic */ ParseArguments copy$default(ParseArguments parseArguments, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = parseArguments.optimiseDirectionsResponseStructure;
        }
        return parseArguments.copy(z6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getOptimiseDirectionsResponseStructure() {
        return this.optimiseDirectionsResponseStructure;
    }

    @NotNull
    public final ParseArguments copy(boolean optimiseDirectionsResponseStructure) {
        return new ParseArguments(optimiseDirectionsResponseStructure);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ParseArguments) && this.optimiseDirectionsResponseStructure == ((ParseArguments) other).optimiseDirectionsResponseStructure;
    }

    public final boolean getOptimiseDirectionsResponseStructure() {
        return this.optimiseDirectionsResponseStructure;
    }

    public int hashCode() {
        boolean z6 = this.optimiseDirectionsResponseStructure;
        if (z6) {
            return 1;
        }
        return z6 ? 1 : 0;
    }

    @NotNull
    public String toString() {
        return "ParseArguments(optimiseDirectionsResponseStructure=" + this.optimiseDirectionsResponseStructure + ')';
    }
}
