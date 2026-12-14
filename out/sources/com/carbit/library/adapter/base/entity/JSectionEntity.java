package com.carbit.library.adapter.base.entity;

/* JADX INFO: loaded from: classes3.dex */
public abstract class JSectionEntity implements SectionEntity {
    @Override // com.carbit.library.adapter.base.entity.SectionEntity, com.carbit.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return isHeader() ? -99 : -100;
    }
}
