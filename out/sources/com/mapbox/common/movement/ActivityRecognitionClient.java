package com.mapbox.common.movement;

import androidx.annotation.RestrictTo;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.common.MovementInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\ba\u0018\u00002\u00020\u0001:\u0001\u000bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\f"}, d2 = {"Lcom/mapbox/common/movement/ActivityRecognitionClient;", "", "addObserver", "", "observer", "Lcom/mapbox/common/movement/ActivityRecognitionClient$Observer;", "isPlatformActivityRecognitionAvailable", "", "removeObserver", TtmlNode.START, "stop", "Observer", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public interface ActivityRecognitionClient {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/common/movement/ActivityRecognitionClient$Observer;", "", "onMovementInfo", "", "info", "Lcom/mapbox/common/MovementInfo;", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface Observer {
        void onMovementInfo(@NotNull MovementInfo info);
    }

    void addObserver(@NotNull Observer observer);

    boolean isPlatformActivityRecognitionAvailable();

    void removeObserver(@NotNull Observer observer);

    void start();

    void stop();
}
