package com.mapbox.base.common.logger;

import androidx.core.app.NotificationCompat;
import com.mapbox.api.geocoding.v6.models.V6Worldview;
import com.mapbox.base.common.logger.model.Message;
import com.mapbox.base.common.logger.model.Tag;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J(\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J(\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J(\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J(\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\u000e"}, d2 = {"Lcom/mapbox/base/common/logger/Logger;", "", "d", "", "tag", "Lcom/mapbox/base/common/logger/model/Tag;", NotificationCompat.CATEGORY_MESSAGE, "Lcom/mapbox/base/common/logger/model/Message;", V6Worldview.TURKEY, "", "e", bc.aI, bc.aK, "w", "common-android"}, k = 1, mv = {1, 4, 0})
public interface Logger {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static final class DefaultImpls {
        public static /* synthetic */ void d$default(Logger logger, Tag tag, Message message, Throwable th, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: d");
            }
            if ((i7 & 1) != 0) {
                tag = null;
            }
            if ((i7 & 4) != 0) {
                th = null;
            }
            logger.d(tag, message, th);
        }

        public static /* synthetic */ void e$default(Logger logger, Tag tag, Message message, Throwable th, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
            }
            if ((i7 & 1) != 0) {
                tag = null;
            }
            if ((i7 & 4) != 0) {
                th = null;
            }
            logger.e(tag, message, th);
        }

        public static /* synthetic */ void i$default(Logger logger, Tag tag, Message message, Throwable th, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: i");
            }
            if ((i7 & 1) != 0) {
                tag = null;
            }
            if ((i7 & 4) != 0) {
                th = null;
            }
            logger.i(tag, message, th);
        }

        public static /* synthetic */ void v$default(Logger logger, Tag tag, Message message, Throwable th, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: v");
            }
            if ((i7 & 1) != 0) {
                tag = null;
            }
            if ((i7 & 4) != 0) {
                th = null;
            }
            logger.v(tag, message, th);
        }

        public static /* synthetic */ void w$default(Logger logger, Tag tag, Message message, Throwable th, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: w");
            }
            if ((i7 & 1) != 0) {
                tag = null;
            }
            if ((i7 & 4) != 0) {
                th = null;
            }
            logger.w(tag, message, th);
        }
    }

    void d(@Nullable Tag tag, @NotNull Message msg, @Nullable Throwable tr);

    void e(@Nullable Tag tag, @NotNull Message msg, @Nullable Throwable tr);

    void i(@Nullable Tag tag, @NotNull Message msg, @Nullable Throwable tr);

    void v(@Nullable Tag tag, @NotNull Message msg, @Nullable Throwable tr);

    void w(@Nullable Tag tag, @NotNull Message msg, @Nullable Throwable tr);
}
