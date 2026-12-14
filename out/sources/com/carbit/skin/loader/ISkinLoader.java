package com.carbit.skin.loader;

import com.carbit.skin.ISkinUpdate;

/* JADX INFO: loaded from: classes3.dex */
public interface ISkinLoader {
    void attach(ISkinUpdate iSkinUpdate);

    void detach(ISkinUpdate iSkinUpdate);

    void notifySkinUpdate();
}
