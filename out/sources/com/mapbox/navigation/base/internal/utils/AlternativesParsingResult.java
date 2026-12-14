package com.mapbox.navigation.base.internal.utils;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/base/internal/utils/AlternativesParsingResult;", ExifInterface.GPS_DIRECTION_TRUE, "", "()V", "NotActual", "Parsed", "Lcom/mapbox/navigation/base/internal/utils/AlternativesParsingResult$NotActual;", "Lcom/mapbox/navigation/base/internal/utils/AlternativesParsingResult$Parsed;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class AlternativesParsingResult<T> {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mapbox/navigation/base/internal/utils/AlternativesParsingResult$NotActual;", "Lcom/mapbox/navigation/base/internal/utils/AlternativesParsingResult;", "", "()V", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class NotActual extends AlternativesParsingResult {

        @NotNull
        public static final NotActual INSTANCE = new NotActual();

        private NotActual() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/base/internal/utils/AlternativesParsingResult$Parsed;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/navigation/base/internal/utils/AlternativesParsingResult;", EasyDriveProp.VALUE, "(Ljava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/mapbox/navigation/base/internal/utils/AlternativesParsingResult$Parsed;", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class Parsed<T> extends AlternativesParsingResult<T> {
        private final T value;

        public Parsed(T t6) {
            super(null);
            this.value = t6;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Parsed copy$default(Parsed parsed, Object obj, int i7, Object obj2) {
            if ((i7 & 1) != 0) {
                obj = parsed.value;
            }
            return parsed.copy(obj);
        }

        public final T component1() {
            return this.value;
        }

        @NotNull
        public final Parsed<T> copy(T value) {
            return new Parsed<>(value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Parsed) && Intrinsics.e(this.value, ((Parsed) other).value);
        }

        public final T getValue() {
            return this.value;
        }

        public int hashCode() {
            T t6 = this.value;
            if (t6 == null) {
                return 0;
            }
            return t6.hashCode();
        }

        @NotNull
        public String toString() {
            return "Parsed(value=" + this.value + ')';
        }
    }

    public /* synthetic */ AlternativesParsingResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AlternativesParsingResult() {
    }
}
