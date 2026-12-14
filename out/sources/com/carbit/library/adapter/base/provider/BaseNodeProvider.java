package com.carbit.library.adapter.base.provider;

import com.carbit.library.adapter.base.BaseNodeAdapter;
import com.carbit.library.adapter.base.BaseProviderMultiAdapter;
import com.carbit.library.adapter.base.entity.node.BaseNode;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/carbit/library/adapter/base/provider/BaseNodeProvider;", "Lcom/carbit/library/adapter/base/provider/BaseItemProvider;", "Lcom/carbit/library/adapter/base/entity/node/BaseNode;", "()V", "getAdapter", "Lcom/carbit/library/adapter/base/BaseNodeAdapter;", "com.carbit.library"}, k = 1, mv = {1, 1, 16})
public abstract class BaseNodeProvider extends BaseItemProvider<BaseNode> {
    @Override // com.carbit.library.adapter.base.provider.BaseItemProvider
    @Nullable
    /* JADX INFO: renamed from: getAdapter, reason: merged with bridge method [inline-methods] */
    public BaseProviderMultiAdapter<BaseNode> getAdapter2() {
        BaseProviderMultiAdapter adapter2 = super.getAdapter2();
        if (!(adapter2 instanceof BaseNodeAdapter)) {
            adapter2 = null;
        }
        return (BaseNodeAdapter) adapter2;
    }
}
