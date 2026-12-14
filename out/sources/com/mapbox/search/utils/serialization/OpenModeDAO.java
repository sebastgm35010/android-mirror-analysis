package com.mapbox.search.utils.serialization;

import com.mapbox.search.common.metadata.OpenHours;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0001\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/mapbox/search/utils/serialization/OpenModeDAO;", "", "(Ljava/lang/String;I)V", "ALWAYS_OPEN", "TEMPORARILY_CLOSED", "PERMANENTLY_CLOSED", "SCHEDULED", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum OpenModeDAO {
    ALWAYS_OPEN,
    TEMPORARILY_CLOSED,
    PERMANENTLY_CLOSED,
    SCHEDULED;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/utils/serialization/OpenModeDAO$Companion;", "", "()V", "create", "Lcom/mapbox/search/utils/serialization/OpenModeDAO;", "type", "Lcom/mapbox/search/common/metadata/OpenHours;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OpenModeDAO create(@NotNull OpenHours type) {
            String simpleName;
            Intrinsics.j(type, "type");
            if (type instanceof OpenHours.AlwaysOpen) {
                return OpenModeDAO.ALWAYS_OPEN;
            }
            if (type instanceof OpenHours.TemporaryClosed) {
                return OpenModeDAO.TEMPORARILY_CLOSED;
            }
            if (type instanceof OpenHours.PermanentlyClosed) {
                return OpenModeDAO.PERMANENTLY_CLOSED;
            }
            if (type instanceof OpenHours.Scheduled) {
                return OpenModeDAO.SCHEDULED;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Unknown OpenHours subclass: ");
            Class<?> cls = type.getClass();
            if (cls.isAnonymousClass()) {
                simpleName = cls.getName();
                Intrinsics.i(simpleName, "{\n        name\n    }");
            } else {
                simpleName = cls.getSimpleName();
                Intrinsics.i(simpleName, "{\n        simpleName\n    }");
            }
            sb.append(simpleName);
            sb.append('.');
            throw new IllegalStateException(sb.toString().toString());
        }

        private Companion() {
        }
    }
}
