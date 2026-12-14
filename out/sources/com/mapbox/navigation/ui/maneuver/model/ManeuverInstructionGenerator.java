package com.mapbox.navigation.ui.maneuver.model;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mapbox.api.directions.v5.models.MapboxShield;
import com.mapbox.navigation.ui.maneuver.view.MapboxExitText;
import com.mapbox.navigation.ui.shield.model.RouteShield;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J0\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\bH\u0002J2\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0018\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J8\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001cJ:\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001e2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001cJ:\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010 2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001cJ\"\u0010!\u001a\u0004\u0018\u00010\u00142\u0006\u0010\"\u001a\u00020#2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001cH\u0002¨\u0006$"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/ManeuverInstructionGenerator;", "", "()V", "addDelimiterToBuilder", "", "text", "", "builder", "Landroid/text/SpannableStringBuilder;", "addExitToBuilder", "exitText", "exitView", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxExitText;", "desiredHeight", "", "resources", "Landroid/content/res/Resources;", "addShieldToBuilder", "shieldText", "routeShield", "Lcom/mapbox/navigation/ui/shield/model/RouteShield;", "addTextToBuilder", "generatePrimary", "context", "Landroid/content/Context;", "maneuver", "Lcom/mapbox/navigation/ui/maneuver/model/PrimaryManeuver;", "roadShields", "", "generateSecondary", "Lcom/mapbox/navigation/ui/maneuver/model/SecondaryManeuver;", "generateSub", "Lcom/mapbox/navigation/ui/maneuver/model/SubManeuver;", "getShieldToRender", "node", "Lcom/mapbox/navigation/ui/maneuver/model/RoadShieldComponentNode;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ManeuverInstructionGenerator {

    @NotNull
    public static final ManeuverInstructionGenerator INSTANCE = new ManeuverInstructionGenerator();

    private ManeuverInstructionGenerator() {
    }

    private final void addDelimiterToBuilder(String text, SpannableStringBuilder builder) {
        builder.append((CharSequence) text);
        builder.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
    }

    private final void addExitToBuilder(String exitText, MapboxExitText exitView, int desiredHeight, Resources resources, SpannableStringBuilder builder) {
        builder.append((CharSequence) ExitStyleGenerator.INSTANCE.styleAndGetExit(exitText, exitView, desiredHeight, resources));
        builder.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
    }

    private final void addShieldToBuilder(String shieldText, int desiredHeight, Resources resources, RouteShield routeShield, SpannableStringBuilder builder) {
        builder.append((CharSequence) RoadShieldGenerator.INSTANCE.styleAndGetRoadShield(shieldText, desiredHeight, resources, routeShield));
        builder.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
    }

    private final void addTextToBuilder(String text, SpannableStringBuilder builder) {
        builder.append((CharSequence) text);
        builder.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpannableStringBuilder generatePrimary$default(ManeuverInstructionGenerator maneuverInstructionGenerator, Context context, int i7, MapboxExitText mapboxExitText, PrimaryManeuver primaryManeuver, Set set, int i8, Object obj) {
        if ((i8 & 16) != 0) {
            set = null;
        }
        return maneuverInstructionGenerator.generatePrimary(context, i7, mapboxExitText, primaryManeuver, set);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpannableStringBuilder generateSecondary$default(ManeuverInstructionGenerator maneuverInstructionGenerator, Context context, int i7, MapboxExitText mapboxExitText, SecondaryManeuver secondaryManeuver, Set set, int i8, Object obj) {
        if ((i8 & 16) != 0) {
            set = null;
        }
        return maneuverInstructionGenerator.generateSecondary(context, i7, mapboxExitText, secondaryManeuver, set);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpannableStringBuilder generateSub$default(ManeuverInstructionGenerator maneuverInstructionGenerator, Context context, int i7, MapboxExitText mapboxExitText, SubManeuver subManeuver, Set set, int i8, Object obj) {
        if ((i8 & 16) != 0) {
            set = null;
        }
        return maneuverInstructionGenerator.generateSub(context, i7, mapboxExitText, subManeuver, set);
    }

    private final RouteShield getShieldToRender(RoadShieldComponentNode node, Set<? extends RouteShield> roadShields) {
        Object next;
        RouteShield routeShield;
        MapboxShield mapboxShield = node.getMapboxShield();
        Object obj = null;
        if (mapboxShield == null || roadShields == null) {
            routeShield = null;
        } else {
            Iterator<T> it = roadShields.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                RouteShield routeShield2 = (RouteShield) next;
                if ((routeShield2 instanceof RouteShield.MapboxDesignedShield) && ((RouteShield.MapboxDesignedShield) routeShield2).compareWith(mapboxShield)) {
                    break;
                }
            }
            routeShield = (RouteShield) next;
        }
        if (routeShield != null) {
            return routeShield;
        }
        String shieldUrl = node.getShieldUrl();
        if (shieldUrl == null || roadShields == null) {
            return null;
        }
        for (Object obj2 : roadShields) {
            RouteShield routeShield3 = (RouteShield) obj2;
            if ((routeShield3 instanceof RouteShield.MapboxLegacyShield) && ((RouteShield.MapboxLegacyShield) routeShield3).compareWith(shieldUrl)) {
                obj = obj2;
                break;
            }
        }
        return (RouteShield) obj;
    }

    @NotNull
    public final SpannableStringBuilder generatePrimary(@NotNull Context context, int desiredHeight, @NotNull MapboxExitText exitView, @NotNull PrimaryManeuver maneuver, @Nullable Set<? extends RouteShield> roadShields) {
        Intrinsics.j(context, "context");
        Intrinsics.j(exitView, "exitView");
        Intrinsics.j(maneuver, "maneuver");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator<T> it = maneuver.getComponentList().iterator();
        while (it.hasNext()) {
            ComponentNode node = ((Component) it.next()).getNode();
            if (node instanceof TextComponentNode) {
                INSTANCE.addTextToBuilder(((TextComponentNode) node).getText(), spannableStringBuilder);
            } else if (node instanceof ExitNumberComponentNode) {
                ExitNumberComponentNode exitNumberComponentNode = (ExitNumberComponentNode) node;
                exitView.setExit(maneuver.getModifier(), exitNumberComponentNode);
                ManeuverInstructionGenerator maneuverInstructionGenerator = INSTANCE;
                String text = exitNumberComponentNode.getText();
                Resources resources = context.getResources();
                Intrinsics.i(resources, "context.resources");
                maneuverInstructionGenerator.addExitToBuilder(text, exitView, desiredHeight, resources, spannableStringBuilder);
            } else if (node instanceof RoadShieldComponentNode) {
                ManeuverInstructionGenerator maneuverInstructionGenerator2 = INSTANCE;
                RoadShieldComponentNode roadShieldComponentNode = (RoadShieldComponentNode) node;
                String text2 = roadShieldComponentNode.getText();
                Resources resources2 = context.getResources();
                Intrinsics.i(resources2, "context.resources");
                maneuverInstructionGenerator2.addShieldToBuilder(text2, desiredHeight, resources2, maneuverInstructionGenerator2.getShieldToRender(roadShieldComponentNode, roadShields), spannableStringBuilder);
            } else if (node instanceof DelimiterComponentNode) {
                INSTANCE.addDelimiterToBuilder(((DelimiterComponentNode) node).getText(), spannableStringBuilder);
            }
        }
        return spannableStringBuilder;
    }

    @NotNull
    public final SpannableStringBuilder generateSecondary(@NotNull Context context, int desiredHeight, @NotNull MapboxExitText exitView, @Nullable SecondaryManeuver maneuver, @Nullable Set<? extends RouteShield> roadShields) {
        List<Component> componentList;
        Intrinsics.j(context, "context");
        Intrinsics.j(exitView, "exitView");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (maneuver != null && (componentList = maneuver.getComponentList()) != null) {
            Iterator<T> it = componentList.iterator();
            while (it.hasNext()) {
                ComponentNode node = ((Component) it.next()).getNode();
                if (node instanceof TextComponentNode) {
                    INSTANCE.addTextToBuilder(((TextComponentNode) node).getText(), spannableStringBuilder);
                } else if (node instanceof ExitNumberComponentNode) {
                    ExitNumberComponentNode exitNumberComponentNode = (ExitNumberComponentNode) node;
                    exitView.setExit(maneuver.getModifier(), exitNumberComponentNode);
                    ManeuverInstructionGenerator maneuverInstructionGenerator = INSTANCE;
                    String text = exitNumberComponentNode.getText();
                    Resources resources = context.getResources();
                    Intrinsics.i(resources, "context.resources");
                    maneuverInstructionGenerator.addExitToBuilder(text, exitView, desiredHeight, resources, spannableStringBuilder);
                } else if (node instanceof RoadShieldComponentNode) {
                    ManeuverInstructionGenerator maneuverInstructionGenerator2 = INSTANCE;
                    RoadShieldComponentNode roadShieldComponentNode = (RoadShieldComponentNode) node;
                    String text2 = roadShieldComponentNode.getText();
                    Resources resources2 = context.getResources();
                    Intrinsics.i(resources2, "context.resources");
                    maneuverInstructionGenerator2.addShieldToBuilder(text2, desiredHeight, resources2, maneuverInstructionGenerator2.getShieldToRender(roadShieldComponentNode, roadShields), spannableStringBuilder);
                } else if (node instanceof DelimiterComponentNode) {
                    INSTANCE.addDelimiterToBuilder(((DelimiterComponentNode) node).getText(), spannableStringBuilder);
                }
            }
        }
        return spannableStringBuilder;
    }

    @NotNull
    public final SpannableStringBuilder generateSub(@NotNull Context context, int desiredHeight, @NotNull MapboxExitText exitView, @Nullable SubManeuver maneuver, @Nullable Set<? extends RouteShield> roadShields) {
        List<Component> componentList;
        Intrinsics.j(context, "context");
        Intrinsics.j(exitView, "exitView");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (maneuver != null && (componentList = maneuver.getComponentList()) != null) {
            Iterator<T> it = componentList.iterator();
            while (it.hasNext()) {
                ComponentNode node = ((Component) it.next()).getNode();
                if (node instanceof TextComponentNode) {
                    INSTANCE.addTextToBuilder(((TextComponentNode) node).getText(), spannableStringBuilder);
                } else if (node instanceof ExitNumberComponentNode) {
                    ExitNumberComponentNode exitNumberComponentNode = (ExitNumberComponentNode) node;
                    exitView.setExit(maneuver.getModifier(), exitNumberComponentNode);
                    ManeuverInstructionGenerator maneuverInstructionGenerator = INSTANCE;
                    String text = exitNumberComponentNode.getText();
                    Resources resources = context.getResources();
                    Intrinsics.i(resources, "context.resources");
                    maneuverInstructionGenerator.addExitToBuilder(text, exitView, desiredHeight, resources, spannableStringBuilder);
                } else if (node instanceof RoadShieldComponentNode) {
                    ManeuverInstructionGenerator maneuverInstructionGenerator2 = INSTANCE;
                    RoadShieldComponentNode roadShieldComponentNode = (RoadShieldComponentNode) node;
                    String text2 = roadShieldComponentNode.getText();
                    Resources resources2 = context.getResources();
                    Intrinsics.i(resources2, "context.resources");
                    maneuverInstructionGenerator2.addShieldToBuilder(text2, desiredHeight, resources2, maneuverInstructionGenerator2.getShieldToRender(roadShieldComponentNode, roadShields), spannableStringBuilder);
                } else if (node instanceof DelimiterComponentNode) {
                    INSTANCE.addDelimiterToBuilder(((DelimiterComponentNode) node).getText(), spannableStringBuilder);
                }
            }
        }
        return spannableStringBuilder;
    }
}
