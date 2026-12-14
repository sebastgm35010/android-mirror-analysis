package com.mapbox.navigation.core;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/navigation/core/DeveloperMetadataObserver;", "", "onDeveloperMetadataChanged", "", TtmlNode.TAG_METADATA, "Lcom/mapbox/navigation/core/DeveloperMetadata;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public interface DeveloperMetadataObserver {
    void onDeveloperMetadataChanged(@NotNull DeveloperMetadata metadata);
}
