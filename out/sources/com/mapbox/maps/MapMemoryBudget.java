package com.mapbox.maps;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class MapMemoryBudget {
    private Type type;
    private Object value;

    public enum Type {
        MAP_MEMORY_BUDGET_IN_MEGABYTES,
        MAP_MEMORY_BUDGET_IN_TILES
    }

    public MapMemoryBudget(@NonNull MapMemoryBudgetInMegabytes mapMemoryBudgetInMegabytes) {
        this.type = Type.MAP_MEMORY_BUDGET_IN_MEGABYTES;
        this.value = mapMemoryBudgetInMegabytes;
    }

    public static MapMemoryBudget valueOf(@NonNull MapMemoryBudgetInMegabytes mapMemoryBudgetInMegabytes) {
        return new MapMemoryBudget(mapMemoryBudgetInMegabytes);
    }

    @NonNull
    public MapMemoryBudgetInMegabytes getMapMemoryBudgetInMegabytes() {
        if (isMapMemoryBudgetInMegabytes()) {
            return (MapMemoryBudgetInMegabytes) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (MapMemoryBudgetInMegabytes)");
    }

    @NonNull
    public MapMemoryBudgetInTiles getMapMemoryBudgetInTiles() {
        if (isMapMemoryBudgetInTiles()) {
            return (MapMemoryBudgetInTiles) this.value;
        }
        throw new IllegalStateException("The content of the variant does not have type (MapMemoryBudgetInTiles)");
    }

    public Type getTypeInfo() {
        return this.type;
    }

    public boolean isMapMemoryBudgetInMegabytes() {
        return this.type == Type.MAP_MEMORY_BUDGET_IN_MEGABYTES;
    }

    public boolean isMapMemoryBudgetInTiles() {
        return this.type == Type.MAP_MEMORY_BUDGET_IN_TILES;
    }

    public static MapMemoryBudget valueOf(@NonNull MapMemoryBudgetInTiles mapMemoryBudgetInTiles) {
        return new MapMemoryBudget(mapMemoryBudgetInTiles);
    }

    public MapMemoryBudget(@NonNull MapMemoryBudgetInTiles mapMemoryBudgetInTiles) {
        this.type = Type.MAP_MEMORY_BUDGET_IN_TILES;
        this.value = mapMemoryBudgetInTiles;
    }
}
