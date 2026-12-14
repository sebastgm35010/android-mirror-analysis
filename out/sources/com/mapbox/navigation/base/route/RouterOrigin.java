package com.mapbox.navigation.base.route;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/base/route/RouterOrigin;", "", "()V", TypedValues.Custom.NAME, "Offboard", "Onboard", "Lcom/mapbox/navigation/base/route/RouterOrigin$Offboard;", "Lcom/mapbox/navigation/base/route/RouterOrigin$Onboard;", "Lcom/mapbox/navigation/base/route/RouterOrigin$Custom;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class RouterOrigin {

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0013\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0004HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/base/route/RouterOrigin$Custom;", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "()V", "obj", "", "(Ljava/lang/Object;)V", "getObj$annotations", "getObj", "()Ljava/lang/Object;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class Custom extends RouterOrigin {

        @Nullable
        private final Object obj;

        public /* synthetic */ Custom(Object obj, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this((i7 & 1) != 0 ? null : obj);
        }

        public static /* synthetic */ Custom copy$default(Custom custom, Object obj, int i7, Object obj2) {
            if ((i7 & 1) != 0) {
                obj = custom.obj;
            }
            return custom.copy(obj);
        }

        @Deprecated(message = "`obj` is not supported anymore, it becomes `null` when passed in custom Router.")
        public static /* synthetic */ void getObj$annotations() {
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Object getObj() {
            return this.obj;
        }

        @NotNull
        public final Custom copy(@Nullable Object obj) {
            return new Custom(obj);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Custom) && Intrinsics.e(this.obj, ((Custom) other).obj);
        }

        @Nullable
        public final Object getObj() {
            return this.obj;
        }

        public int hashCode() {
            Object obj = this.obj;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @NotNull
        public String toString() {
            return "Custom(obj=" + this.obj + ')';
        }

        @Deprecated(message = "`Nullable obj` is not supported anymore, `obj` becomes `null` when it's passed in custom Router.", replaceWith = @ReplaceWith(expression = "RouterOrigin.Custom()", imports = {}))
        public Custom(@Nullable Object obj) {
            super(null);
            this.obj = obj;
        }

        public Custom() {
            this(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/base/route/RouterOrigin$Offboard;", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "()V", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Offboard extends RouterOrigin {

        @NotNull
        public static final Offboard INSTANCE = new Offboard();

        private Offboard() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/base/route/RouterOrigin$Onboard;", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "()V", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Onboard extends RouterOrigin {

        @NotNull
        public static final Onboard INSTANCE = new Onboard();

        private Onboard() {
            super(null);
        }
    }

    public /* synthetic */ RouterOrigin(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private RouterOrigin() {
    }
}
