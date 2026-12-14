package com.mapbox.navigation.ui.maneuver;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.api.directions.v5.models.BannerInstructions;
import com.mapbox.api.directions.v5.models.BannerText;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.LegStep;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directions.v5.models.StepIntersection;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.formatter.DistanceFormatter;
import com.mapbox.navigation.base.internal.utils.DirectionsRouteEx;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.trip.model.RouteStepProgress;
import com.mapbox.navigation.ui.maneuver.model.Component;
import com.mapbox.navigation.ui.maneuver.model.DelimiterComponentNode;
import com.mapbox.navigation.ui.maneuver.model.ExitComponentNode;
import com.mapbox.navigation.ui.maneuver.model.ExitNumberComponentNode;
import com.mapbox.navigation.ui.maneuver.model.Lane;
import com.mapbox.navigation.ui.maneuver.model.LaneIndicator;
import com.mapbox.navigation.ui.maneuver.model.LegIndexToManeuvers;
import com.mapbox.navigation.ui.maneuver.model.Maneuver;
import com.mapbox.navigation.ui.maneuver.model.ManeuverOptions;
import com.mapbox.navigation.ui.maneuver.model.PrimaryManeuver;
import com.mapbox.navigation.ui.maneuver.model.RoadShieldComponentNode;
import com.mapbox.navigation.ui.maneuver.model.SecondaryManeuver;
import com.mapbox.navigation.ui.maneuver.model.StepDistance;
import com.mapbox.navigation.ui.maneuver.model.StepIndexToManeuvers;
import com.mapbox.navigation.ui.maneuver.model.SubManeuver;
import com.mapbox.navigation.ui.maneuver.model.TextComponentNode;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH\u0002J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J9\u0010\"\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010&\u001a\u00020'2\u0006\u0010\t\u001a\u00020\nH\u0002¢\u0006\u0002\u0010(J(\u0010\"\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010&\u001a\u00020'2\u0006\u0010\t\u001a\u00020\nH\u0002J(\u0010,\u001a\u00020-2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010.\u001a\u00020/2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\nH\u0002J\u001a\u00100\u001a\u000201*\u00020%2\f\u00102\u001a\b\u0012\u0004\u0012\u0002010\fH\u0002J\u001a\u00100\u001a\u000203*\u00020%2\f\u00104\u001a\b\u0012\u0004\u0012\u0002030\fH\u0002J1\u00105\u001a\b\u0012\u0004\u0012\u00020-0\f*\b\u0012\u0004\u0012\u0002010\f2\u0006\u00106\u001a\u0002072\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0002\u00108J\u0018\u00109\u001a\b\u0012\u0004\u0012\u00020-0\f*\b\u0012\u0004\u0012\u0002030\fH\u0002J\u0018\u0010:\u001a\b\u0012\u0004\u0012\u00020-0\f*\b\u0012\u0004\u0012\u0002030\fH\u0002J(\u0010;\u001a\b\u0012\u0004\u0012\u00020-0\f*\b\u0012\u0004\u0012\u0002030\f2\u0006\u0010<\u001a\u00020%2\u0006\u0010=\u001a\u00020%H\u0002J(\u0010>\u001a\b\u0012\u0004\u0012\u00020-0\f*\b\u0012\u0004\u0012\u0002030\f2\u0006\u0010<\u001a\u00020%2\u0006\u0010=\u001a\u00020%H\u0002J\u001c\u0010?\u001a\u00020\u0004*\u0002032\u0006\u0010<\u001a\u00020%2\u0006\u0010@\u001a\u00020AH\u0002¨\u0006B"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/ManeuverProcessor;", "", "()V", "createAllManeuversForRoute", "", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "maneuverState", "Lcom/mapbox/navigation/ui/maneuver/ManeuverState;", "distanceFormatter", "Lcom/mapbox/navigation/base/formatter/DistanceFormatter;", "createComponents", "", "Lcom/mapbox/navigation/ui/maneuver/model/Component;", "bannerComponentList", "Lcom/mapbox/api/directions/v5/models/BannerComponents;", "getLaneGuidance", "Lcom/mapbox/navigation/ui/maneuver/model/Lane;", "drivingSide", "", "bannerInstruction", "Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "getPrimaryManeuver", "Lcom/mapbox/navigation/ui/maneuver/model/PrimaryManeuver;", "bannerText", "Lcom/mapbox/api/directions/v5/models/BannerText;", "getSecondaryManeuver", "Lcom/mapbox/navigation/ui/maneuver/model/SecondaryManeuver;", "getSubManeuverText", "Lcom/mapbox/navigation/ui/maneuver/model/SubManeuver;", UMModuleRegister.PROCESS, "Lcom/mapbox/navigation/ui/maneuver/ManeuverResult;", "action", "Lcom/mapbox/navigation/ui/maneuver/ManeuverAction;", "processManeuverList", "Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverList;", "routeLegIndex", "", "maneuverOptions", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverOptions;", "(Lcom/mapbox/api/directions/v5/models/DirectionsRoute;Ljava/lang/Integer;Lcom/mapbox/navigation/ui/maneuver/ManeuverState;Lcom/mapbox/navigation/ui/maneuver/model/ManeuverOptions;Lcom/mapbox/navigation/base/formatter/DistanceFormatter;)Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverList;", "Lcom/mapbox/navigation/ui/maneuver/ManeuverResult$GetManeuverListWithProgress;", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "transformToManeuver", "Lcom/mapbox/navigation/ui/maneuver/model/Maneuver;", "maneuverPoint", "Lcom/mapbox/geojson/Point;", "findIn", "Lcom/mapbox/navigation/ui/maneuver/model/LegIndexToManeuvers;", "legs", "Lcom/mapbox/navigation/ui/maneuver/model/StepIndexToManeuvers;", "steps", "getManeuversForRouteLeg", "filterManeuvers", "", "(Ljava/util/List;ZLjava/lang/Integer;)Ljava/util/List;", "getManeuversForSteps", "getManeuversForStepsAndFilter", "getManeuversForStepsWithProgress", "currentInstructionIndex", "indexOfStepToManeuvers", "getManeuversForStepsWithProgressAndFilter", "updateDistanceRemainingForCurrentManeuver", "stepDistanceRemaining", "", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ManeuverProcessor {

    @NotNull
    public static final ManeuverProcessor INSTANCE = new ManeuverProcessor();

    private ManeuverProcessor() {
    }

    private final void createAllManeuversForRoute(DirectionsRoute route, ManeuverState maneuverState, DistanceFormatter distanceFormatter) {
        Unit unit;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        List<RouteLeg> listLegs = route.legs();
        if (listLegs != null) {
            int i7 = 0;
            for (Object obj : listLegs) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    f.u();
                }
                RouteLeg routeLeg = (RouteLeg) obj;
                List<LegStep> listSteps = routeLeg == null ? null : routeLeg.steps();
                if (listSteps != null) {
                    ArrayList arrayList = new ArrayList();
                    int iM = f.m(listSteps);
                    if (iM >= 0) {
                        int i9 = 0;
                        while (true) {
                            int i10 = i9 + 1;
                            List<StepIntersection> listIntersections = i9 == f.m(listSteps) ? listSteps.get(i9).intersections() : listSteps.get(i10).intersections();
                            List<BannerInstructions> listBannerInstructions = listSteps.get(i9).bannerInstructions();
                            if (listBannerInstructions == null || listIntersections == null) {
                                boolValueOf2 = null;
                            } else {
                                Point pointLocation = ((StepIntersection) CollectionsKt___CollectionsKt.g0(listIntersections)).location();
                                Intrinsics.i(pointLocation, "intersections.first().location()");
                                ArrayList arrayList2 = new ArrayList();
                                String strDrivingSide = listSteps.get(i9).drivingSide();
                                Intrinsics.g(strDrivingSide);
                                Intrinsics.i(strDrivingSide, "steps[stepIndex].drivingSide()!!");
                                for (BannerInstructions banner : listBannerInstructions) {
                                    ManeuverProcessor maneuverProcessor = INSTANCE;
                                    Intrinsics.i(banner, "banner");
                                    arrayList2.add(maneuverProcessor.transformToManeuver(strDrivingSide, pointLocation, banner, distanceFormatter));
                                }
                                boolValueOf2 = Boolean.valueOf(arrayList.add(new StepIndexToManeuvers(i9, arrayList2)));
                            }
                            if (boolValueOf2 == null) {
                                throw new RuntimeException("LegStep should have valid banner instructions");
                            }
                            if (i9 == iM) {
                                break;
                            } else {
                                i9 = i10;
                            }
                        }
                    }
                    boolValueOf = Boolean.valueOf(maneuverState.getAllManeuvers().add(new LegIndexToManeuvers(i7, arrayList)));
                } else {
                    boolValueOf = null;
                }
                if (boolValueOf == null) {
                    throw new RuntimeException("RouteLeg should have valid steps");
                }
                i7 = i8;
            }
            unit = Unit.f48771a;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new RuntimeException("Route should have valid legs");
        }
        if (maneuverState.getAllManeuvers().isEmpty()) {
            throw new RuntimeException("Maneuver list could not be created");
        }
    }

    private final List<Component> createComponents(List<? extends BannerComponents> bannerComponentList) {
        ArrayList arrayList = new ArrayList();
        for (BannerComponents bannerComponents : bannerComponentList) {
            if (Intrinsics.e(bannerComponents.type(), "exit")) {
                ExitComponentNode.Builder builder = new ExitComponentNode.Builder();
                String strText = bannerComponents.text();
                Intrinsics.i(strText, "component.text()");
                arrayList.add(new Component("exit", builder.text(strText).build()));
            } else if (Intrinsics.e(bannerComponents.type(), BannerComponents.EXIT_NUMBER)) {
                ExitNumberComponentNode.Builder builder2 = new ExitNumberComponentNode.Builder();
                String strText2 = bannerComponents.text();
                Intrinsics.i(strText2, "component.text()");
                arrayList.add(new Component(BannerComponents.EXIT_NUMBER, builder2.text(strText2).build()));
            } else if (Intrinsics.e(bannerComponents.type(), "text")) {
                TextComponentNode.Builder builder3 = new TextComponentNode.Builder();
                String strText3 = bannerComponents.text();
                Intrinsics.i(strText3, "component.text()");
                arrayList.add(new Component("text", builder3.text(strText3).abbr(bannerComponents.abbreviation()).abbrPriority(bannerComponents.abbreviationPriority()).build()));
            } else if (Intrinsics.e(bannerComponents.type(), "delimiter")) {
                DelimiterComponentNode.Builder builder4 = new DelimiterComponentNode.Builder();
                String strText4 = bannerComponents.text();
                Intrinsics.i(strText4, "component.text()");
                arrayList.add(new Component("delimiter", builder4.text(strText4).build()));
            } else if (Intrinsics.e(bannerComponents.type(), BannerComponents.ICON)) {
                RoadShieldComponentNode.Builder builder5 = new RoadShieldComponentNode.Builder();
                String strText5 = bannerComponents.text();
                Intrinsics.i(strText5, "component.text()");
                arrayList.add(new Component(BannerComponents.ICON, builder5.text(strText5).shieldUrl(bannerComponents.imageBaseUrl()).mapboxShield(bannerComponents.mapboxShield()).build()));
            }
        }
        return arrayList;
    }

    private final LegIndexToManeuvers findIn(int i7, List<LegIndexToManeuvers> list) {
        Object next;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((LegIndexToManeuvers) next).getLegIndex() != i7);
        LegIndexToManeuvers legIndexToManeuvers = (LegIndexToManeuvers) next;
        if (legIndexToManeuvers != null) {
            return legIndexToManeuvers;
        }
        throw new RuntimeException(Intrinsics.s("Could not find leg with index ", Integer.valueOf(i7)));
    }

    private final Lane getLaneGuidance(String drivingSide, BannerInstructions bannerInstruction) {
        List<BannerComponents> listComponents;
        BannerText bannerTextSub = bannerInstruction.sub();
        if (bannerTextSub == null || bannerTextSub.type() != null) {
            return null;
        }
        String strText = bannerTextSub.text();
        Intrinsics.i(strText, "subBanner.text()");
        if (strText.length() != 0 || (listComponents = bannerTextSub.components()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (BannerComponents bannerComponents : listComponents) {
            if (Intrinsics.e(bannerComponents.type(), BannerComponents.LANE)) {
                List<String> listDirections = bannerComponents.directions();
                Boolean boolActive = bannerComponents.active();
                Intrinsics.g(boolActive);
                String strModifier = (boolActive.booleanValue() && bannerComponents.activeDirection() == null) ? bannerInstruction.primary().modifier() : bannerComponents.activeDirection();
                List<String> list = listDirections;
                if (list != null && !list.isEmpty()) {
                    arrayList.add(new LaneIndicator.Builder().isActive(boolActive.booleanValue()).directions(listDirections).drivingSide(drivingSide).activeDirection(strModifier).build());
                }
            }
        }
        return new Lane(arrayList);
    }

    private final List<Maneuver> getManeuversForRouteLeg(List<LegIndexToManeuvers> list, boolean z6, Integer num) {
        Object next;
        LegIndexToManeuvers legIndexToManeuvers;
        if (list.isEmpty()) {
            throw new RuntimeException("maneuver list cannot be empty");
        }
        if (num == null) {
            legIndexToManeuvers = list.get(0);
        } else {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((LegIndexToManeuvers) next).getLegIndex() != num.intValue());
            legIndexToManeuvers = (LegIndexToManeuvers) next;
            if (legIndexToManeuvers == null) {
                throw new RuntimeException("provided leg for which maneuvers should be generated is not found in the route");
            }
        }
        List<Maneuver> maneuversForStepsAndFilter = z6 ? getManeuversForStepsAndFilter(legIndexToManeuvers.getStepIndexToManeuvers()) : getManeuversForSteps(legIndexToManeuvers.getStepIndexToManeuvers());
        if (maneuversForStepsAndFilter.isEmpty()) {
            throw new RuntimeException("no maneuvers available for the current route or its leg");
        }
        return maneuversForStepsAndFilter;
    }

    static /* synthetic */ List getManeuversForRouteLeg$default(ManeuverProcessor maneuverProcessor, List list, boolean z6, Integer num, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            num = null;
        }
        return maneuverProcessor.getManeuversForRouteLeg(list, z6, num);
    }

    private final List<Maneuver> getManeuversForSteps(List<StepIndexToManeuvers> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((StepIndexToManeuvers) it.next()).getManeuverList());
        }
        return arrayList;
    }

    private final List<Maneuver> getManeuversForStepsAndFilter(List<StepIndexToManeuvers> list) {
        ArrayList arrayList = new ArrayList();
        for (StepIndexToManeuvers stepIndexToManeuvers : list) {
            if (stepIndexToManeuvers.getManeuverList().size() > 1) {
                arrayList.add(stepIndexToManeuvers.getManeuverList().get(0));
            } else {
                arrayList.addAll(stepIndexToManeuvers.getManeuverList());
            }
        }
        return arrayList;
    }

    private final List<Maneuver> getManeuversForStepsWithProgress(List<StepIndexToManeuvers> list, int i7, int i8) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(CollectionsKt___CollectionsKt.a0(list.get(i8).getManeuverList(), i7));
        arrayList.addAll(getManeuversForSteps(CollectionsKt___CollectionsKt.a0(list, i8 + 1)));
        return arrayList;
    }

    private final List<Maneuver> getManeuversForStepsWithProgressAndFilter(List<StepIndexToManeuvers> list, int i7, int i8) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(list.get(i8).getManeuverList().get(i7));
        arrayList.addAll(getManeuversForStepsAndFilter(CollectionsKt___CollectionsKt.a0(list, i8 + 1)));
        return arrayList;
    }

    private final PrimaryManeuver getPrimaryManeuver(String drivingSide, BannerText bannerText) {
        List<BannerComponents> listComponents = bannerText.components();
        List<BannerComponents> list = listComponents;
        if (!(!(list == null || list.isEmpty()))) {
            return new PrimaryManeuver(null, null, null, null, null, null, null, 127, null);
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.i(string, "randomUUID().toString()");
        String strText = bannerText.text();
        Intrinsics.i(strText, "bannerText.text()");
        String strType = bannerText.type();
        Double dDegrees = bannerText.degrees();
        String strModifier = bannerText.modifier();
        String strDrivingSide = bannerText.drivingSide();
        return new PrimaryManeuver(string, strText, strType, dDegrees, strModifier, strDrivingSide == null ? drivingSide : strDrivingSide, createComponents(listComponents));
    }

    private final SecondaryManeuver getSecondaryManeuver(String drivingSide, BannerText bannerText) {
        SecondaryManeuver secondaryManeuver = null;
        List<BannerComponents> listComponents = bannerText == null ? null : bannerText.components();
        List<BannerComponents> list = listComponents;
        if (!(list == null || list.isEmpty())) {
            String string = UUID.randomUUID().toString();
            Intrinsics.i(string, "randomUUID().toString()");
            String strText = bannerText.text();
            Intrinsics.i(strText, "bannerText.text()");
            String strType = bannerText.type();
            Double dDegrees = bannerText.degrees();
            String strModifier = bannerText.modifier();
            String strDrivingSide = bannerText.drivingSide();
            secondaryManeuver = new SecondaryManeuver(string, strText, strType, dDegrees, strModifier, strDrivingSide == null ? drivingSide : strDrivingSide, createComponents(listComponents));
        }
        return secondaryManeuver;
    }

    private final SubManeuver getSubManeuverText(String drivingSide, BannerText bannerText) {
        SubManeuver subManeuver = null;
        if (bannerText != null && bannerText.type() != null) {
            String strText = bannerText.text();
            Intrinsics.i(strText, "subBanner.text()");
            if (strText.length() > 0) {
                List<BannerComponents> listComponents = bannerText.components();
                List<BannerComponents> list = listComponents;
                if (!(list == null || list.isEmpty())) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.i(string, "randomUUID().toString()");
                    String strText2 = bannerText.text();
                    Intrinsics.i(strText2, "bannerText.text()");
                    String strType = bannerText.type();
                    Double dDegrees = bannerText.degrees();
                    String strModifier = bannerText.modifier();
                    String strDrivingSide = bannerText.drivingSide();
                    subManeuver = new SubManeuver(string, strText2, strType, dDegrees, strModifier, strDrivingSide == null ? drivingSide : strDrivingSide, INSTANCE.createComponents(listComponents));
                }
            }
        }
        return subManeuver;
    }

    private final ManeuverResult.GetManeuverList processManeuverList(DirectionsRoute route, Integer routeLegIndex, ManeuverState maneuverState, ManeuverOptions maneuverOptions, DistanceFormatter distanceFormatter) {
        if (!DirectionsRouteEx.isSameRoute(route, maneuverState.getRoute())) {
            maneuverState.setRoute(route);
            maneuverState.getAllManeuvers().clear();
            maneuverState.getRoadShields().clear();
            try {
                createAllManeuversForRoute(route, maneuverState, distanceFormatter);
            } catch (RuntimeException e7) {
                return new ManeuverResult.GetManeuverList.Failure(e7.getMessage());
            }
        }
        try {
            return new ManeuverResult.GetManeuverList.Success(getManeuversForRouteLeg(maneuverState.getAllManeuvers(), maneuverOptions.getFilterDuplicateManeuvers(), routeLegIndex));
        } catch (RuntimeException e8) {
            return new ManeuverResult.GetManeuverList.Failure(e8.getMessage());
        }
    }

    static /* synthetic */ ManeuverResult.GetManeuverList processManeuverList$default(ManeuverProcessor maneuverProcessor, DirectionsRoute directionsRoute, Integer num, ManeuverState maneuverState, ManeuverOptions maneuverOptions, DistanceFormatter distanceFormatter, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            num = null;
        }
        return maneuverProcessor.processManeuverList(directionsRoute, num, maneuverState, maneuverOptions, distanceFormatter);
    }

    private final Maneuver transformToManeuver(String drivingSide, Point maneuverPoint, BannerInstructions bannerInstruction, DistanceFormatter distanceFormatter) {
        BannerText bannerTextPrimary = bannerInstruction.primary();
        Intrinsics.i(bannerTextPrimary, "bannerInstruction.primary()");
        return new Maneuver(getPrimaryManeuver(drivingSide, bannerTextPrimary), new StepDistance(distanceFormatter, bannerInstruction.distanceAlongGeometry(), null), getSecondaryManeuver(drivingSide, bannerInstruction.secondary()), getSubManeuverText(drivingSide, bannerInstruction.sub()), getLaneGuidance(drivingSide, bannerInstruction), maneuverPoint);
    }

    private final void updateDistanceRemainingForCurrentManeuver(StepIndexToManeuvers stepIndexToManeuvers, int i7, double d7) {
        Maneuver maneuver = stepIndexToManeuvers.getManeuverList().get(i7);
        stepIndexToManeuvers.getManeuverList().set(i7, Maneuver.copy$libnavui_maneuver_release$default(maneuver, null, new StepDistance(maneuver.getStepDistance().getDistanceFormatter(), maneuver.getStepDistance().getTotalDistance(), Double.valueOf(d7)), null, null, null, null, 61, null));
    }

    @NotNull
    public final ManeuverResult process(@NotNull ManeuverAction action) {
        Intrinsics.j(action, "action");
        if (action instanceof ManeuverAction.GetManeuverListWithRoute) {
            ManeuverAction.GetManeuverListWithRoute getManeuverListWithRoute = (ManeuverAction.GetManeuverListWithRoute) action;
            return processManeuverList(getManeuverListWithRoute.getRoute(), getManeuverListWithRoute.getRouteLegIndex(), getManeuverListWithRoute.getManeuverState(), getManeuverListWithRoute.getManeuverOption(), getManeuverListWithRoute.getDistanceFormatter());
        }
        if (!(action instanceof ManeuverAction.GetManeuverList)) {
            throw new NoWhenBranchMatchedException();
        }
        ManeuverAction.GetManeuverList getManeuverList = (ManeuverAction.GetManeuverList) action;
        return processManeuverList(getManeuverList.getRouteProgress(), getManeuverList.getManeuverState(), getManeuverList.getManeuverOption(), getManeuverList.getDistanceFormatter());
    }

    /* JADX INFO: renamed from: findIn, reason: collision with other method in class */
    private final StepIndexToManeuvers m2079findIn(int i7, List<StepIndexToManeuvers> list) {
        Object next;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((StepIndexToManeuvers) next).getStepIndex() != i7);
        StepIndexToManeuvers stepIndexToManeuvers = (StepIndexToManeuvers) next;
        if (stepIndexToManeuvers != null) {
            return stepIndexToManeuvers;
        }
        throw new RuntimeException(Intrinsics.s("Could not find step with index ", Integer.valueOf(i7)));
    }

    private final ManeuverResult.GetManeuverListWithProgress processManeuverList(RouteProgress routeProgress, ManeuverState maneuverState, ManeuverOptions maneuverOptions, DistanceFormatter distanceFormatter) {
        RouteStepProgress currentStepProgress;
        RouteStepProgress currentStepProgress2;
        RouteStepProgress currentStepProgress3;
        List<Maneuver> maneuversForStepsWithProgress;
        try {
            DirectionsRoute route = routeProgress.getRoute();
            RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
            Double dValueOf = null;
            Integer numValueOf = currentLegProgress == null ? null : Integer.valueOf(currentLegProgress.getLegIndex());
            RouteLegProgress currentLegProgress2 = routeProgress.getCurrentLegProgress();
            Integer numValueOf2 = (currentLegProgress2 == null || (currentStepProgress = currentLegProgress2.getCurrentStepProgress()) == null) ? null : Integer.valueOf(currentStepProgress.getStepIndex());
            RouteLegProgress currentLegProgress3 = routeProgress.getCurrentLegProgress();
            Integer instructionIndex = (currentLegProgress3 == null || (currentStepProgress2 = currentLegProgress3.getCurrentStepProgress()) == null) ? null : currentStepProgress2.getInstructionIndex();
            RouteLegProgress currentLegProgress4 = routeProgress.getCurrentLegProgress();
            if (currentLegProgress4 != null && (currentStepProgress3 = currentLegProgress4.getCurrentStepProgress()) != null) {
                dValueOf = Double.valueOf(currentStepProgress3.getDistanceRemaining());
            }
            if (numValueOf == null) {
                return new ManeuverResult.GetManeuverListWithProgress.Failure("currentLegProgress is null");
            }
            if (numValueOf2 == null) {
                return new ManeuverResult.GetManeuverListWithProgress.Failure("stepIndex is null");
            }
            if (instructionIndex == null) {
                return new ManeuverResult.GetManeuverListWithProgress.Failure("instructionIndex is null");
            }
            if (dValueOf == null) {
                return new ManeuverResult.GetManeuverListWithProgress.Failure("distanceRemaining is null");
            }
            if (!DirectionsRouteEx.isSameRoute(route, maneuverState.getRoute())) {
                maneuverState.setRoute(route);
                maneuverState.getAllManeuvers().clear();
                maneuverState.getRoadShields().clear();
                createAllManeuversForRoute(route, maneuverState, distanceFormatter);
            }
            List<StepIndexToManeuvers> stepIndexToManeuvers = findIn(numValueOf.intValue(), maneuverState.getAllManeuvers()).getStepIndexToManeuvers();
            StepIndexToManeuvers stepIndexToManeuversM2079findIn = m2079findIn(numValueOf2.intValue(), stepIndexToManeuvers);
            int iIndexOf = stepIndexToManeuvers.indexOf(stepIndexToManeuversM2079findIn);
            updateDistanceRemainingForCurrentManeuver(stepIndexToManeuversM2079findIn, instructionIndex.intValue(), dValueOf.doubleValue());
            if (maneuverOptions.getFilterDuplicateManeuvers()) {
                maneuversForStepsWithProgress = getManeuversForStepsWithProgressAndFilter(stepIndexToManeuvers, instructionIndex.intValue(), iIndexOf);
            } else {
                maneuversForStepsWithProgress = getManeuversForStepsWithProgress(stepIndexToManeuvers, instructionIndex.intValue(), iIndexOf);
            }
            return new ManeuverResult.GetManeuverListWithProgress.Success(maneuversForStepsWithProgress);
        } catch (Exception e7) {
            return new ManeuverResult.GetManeuverListWithProgress.Failure(e7.getMessage());
        }
    }
}
