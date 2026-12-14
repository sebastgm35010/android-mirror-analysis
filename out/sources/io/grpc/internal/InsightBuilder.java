package io.grpc.internal;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class InsightBuilder {
    private final ArrayList<String> buffer = new ArrayList<>();

    public InsightBuilder append(@Nullable Object obj) {
        this.buffer.add(String.valueOf(obj));
        return this;
    }

    public InsightBuilder appendKeyValue(String str, @Nullable Object obj) {
        this.buffer.add(str + ContainerUtils.KEY_VALUE_DELIMITER + obj);
        return this;
    }

    public String toString() {
        return this.buffer.toString();
    }
}
