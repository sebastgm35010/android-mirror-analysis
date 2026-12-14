package com.mapbox.api.staticmap.v1.models;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.auto.value.AutoValue;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.mapbox.core.utils.ColorUtils;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class StaticPolylineAnnotation {

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract StaticPolylineAnnotation build();

        public Builder fillColor(int i7, int i8, int i9) {
            return fillColor(ColorUtils.toHexString(i7, i8, i9));
        }

        public abstract Builder fillColor(@Nullable String str);

        public abstract Builder fillOpacity(@Nullable @FloatRange(from = 0.0d, to = 1.0d) Float f7);

        public abstract Builder polyline(@NonNull String str);

        public Builder strokeColor(int i7, int i8, int i9) {
            return strokeColor(ColorUtils.toHexString(i7, i8, i9));
        }

        public abstract Builder strokeColor(@Nullable String str);

        public abstract Builder strokeOpacity(@Nullable @FloatRange(from = 0.0d, to = 1.0d) Float f7);

        public abstract Builder strokeWidth(@Nullable @FloatRange(from = 0.0d) Double d7);
    }

    public static Builder builder() {
        return new AutoValue_StaticPolylineAnnotation.Builder();
    }

    @Nullable
    abstract String fillColor();

    @Nullable
    abstract Float fillOpacity();

    @NonNull
    abstract String polyline();

    @Nullable
    abstract String strokeColor();

    @Nullable
    abstract Float strokeOpacity();

    @Nullable
    abstract Double strokeWidth();

    public abstract Builder toBuilder();

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public String url() {
        StringBuilder sb = new StringBuilder();
        sb.append(FileDownloadModel.PATH);
        if (strokeWidth() != null) {
            sb.append("-");
            sb.append(strokeWidth());
        }
        if (strokeColor() != null) {
            sb.append("+");
            sb.append(strokeColor());
        }
        if (strokeOpacity() != null) {
            sb.append("-");
            sb.append(strokeOpacity());
        }
        if (fillColor() != null) {
            sb.append("+");
            sb.append(fillColor());
        }
        if (fillOpacity() != null) {
            sb.append("-");
            sb.append(fillOpacity());
        }
        sb.append("(");
        sb.append(polyline());
        sb.append(")");
        return sb.toString();
    }
}
