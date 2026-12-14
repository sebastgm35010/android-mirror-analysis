package com.mapbox.navigation.ui.maneuver.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/Component;", "", "type", "", "node", "Lcom/mapbox/navigation/ui/maneuver/model/ComponentNode;", "(Ljava/lang/String;Lcom/mapbox/navigation/ui/maneuver/model/ComponentNode;)V", "getNode", "()Lcom/mapbox/navigation/ui/maneuver/model/ComponentNode;", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class Component {

    @NotNull
    private final ComponentNode node;

    @NotNull
    private final String type;

    public Component(@NotNull String type, @NotNull ComponentNode node) {
        Intrinsics.j(type, "type");
        Intrinsics.j(node, "node");
        this.type = type;
        this.node = node;
    }

    public static /* synthetic */ Component copy$default(Component component, String str, ComponentNode componentNode, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = component.type;
        }
        if ((i7 & 2) != 0) {
            componentNode = component.node;
        }
        return component.copy(str, componentNode);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ComponentNode getNode() {
        return this.node;
    }

    @NotNull
    public final Component copy(@NotNull String type, @NotNull ComponentNode node) {
        Intrinsics.j(type, "type");
        Intrinsics.j(node, "node");
        return new Component(type, node);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Component)) {
            return false;
        }
        Component component = (Component) other;
        return Intrinsics.e(this.type, component.type) && Intrinsics.e(this.node, component.node);
    }

    @NotNull
    public final ComponentNode getNode() {
        return this.node;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.node.hashCode();
    }

    @NotNull
    public String toString() {
        return "Component(type=" + this.type + ", node=" + this.node + ')';
    }
}
