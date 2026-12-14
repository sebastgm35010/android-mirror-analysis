package com.mapbox.common.logger;

import kotlin.Metadata;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/mapbox/common/logger/LoggerObserver;", "", "log", "", HttpConstants.LEVEL, "", "entry", "Lcom/mapbox/common/logger/LogEntry;", "liblogger_release"}, k = 1, mv = {1, 4, 0})
public interface LoggerObserver {
    void log(int level, @NotNull LogEntry entry);
}
