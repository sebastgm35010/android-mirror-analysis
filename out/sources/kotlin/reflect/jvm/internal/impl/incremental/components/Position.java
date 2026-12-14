package kotlin.reflect.jvm.internal.impl.incremental.components;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class Position implements Serializable {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final Companion f50132g0 = new Companion(null);

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final Position f50133h0 = new Position(-1, -1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f50134b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final int f50135f0;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Position a() {
            return Position.f50133h0;
        }

        private Companion() {
        }
    }

    public Position(int i7, int i8) {
        this.f50134b = i7;
        this.f50135f0 = i8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Position)) {
            return false;
        }
        Position position = (Position) obj;
        return this.f50134b == position.f50134b && this.f50135f0 == position.f50135f0;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f50134b) * 31) + Integer.hashCode(this.f50135f0);
    }

    public String toString() {
        return "Position(line=" + this.f50134b + ", column=" + this.f50135f0 + ')';
    }
}
