package com.mapbox.navigation.ui.shield;

import com.mapbox.bindgen.Expected;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J%\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0094@ø\u0001\u0000¢\u0006\u0002\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/ui/shield/ShieldByteArrayCache;", "Lcom/mapbox/navigation/ui/shield/ResourceCache;", "", "", "()V", "obtainResource", "Lcom/mapbox/bindgen/Expected;", "argument", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ShieldByteArrayCache extends ResourceCache<String, byte[]> {
    public ShieldByteArrayCache() {
        super(15);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.mapbox.navigation.ui.shield.ResourceCache
    @Nullable
    public Object obtainResource(@NotNull String str, @NotNull Continuation<? super Expected<String, byte[]>> continuation) {
        return RoadShieldDownloader.INSTANCE.download(str, continuation);
    }
}
