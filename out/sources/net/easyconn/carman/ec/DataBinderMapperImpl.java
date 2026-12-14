package net.easyconn.carman.ec;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.Key;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;

/* JADX INFO: loaded from: classes7.dex */
public class DataBinderMapperImpl extends DataBinderMapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseIntArray f55195a = new SparseIntArray(0);

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final SparseArray f55196a;

        static {
            SparseArray sparseArray = new SparseArray(166);
            f55196a = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "adapter");
            sparseArray.put(2, "afterTextChanged");
            sparseArray.put(3, "arriveTimeText");
            sparseArray.put(4, "autoTrackSwitch");
            sparseArray.put(5, "backImageDrawable");
            sparseArray.put(6, "backImagePressedDrawable");
            sparseArray.put(7, "blinkTrackBar");
            sparseArray.put(8, "btnImageRightDrawable");
            sparseArray.put(9, "btnImageRightEnabled");
            sparseArray.put(10, "btnTextRightEnabled");
            sparseArray.put(11, "btnTextRightText");
            sparseArray.put(12, "checked");
            sparseArray.put(13, "color");
            sparseArray.put(14, "colorAdapter");
            sparseArray.put(15, "colorCode");
            sparseArray.put(16, "dataAdapter");
            sparseArray.put(17, "debugInfo");
            sparseArray.put(18, RouteLayerConstants.WAYPOINT_DESTINATION_VALUE);
            sparseArray.put(19, "destinationAddr");
            sparseArray.put(20, "destinationName");
            sparseArray.put(21, "detailAddress");
            sparseArray.put(22, "detailCollected");
            sparseArray.put(23, "detailDistance");
            sparseArray.put(24, "detailName");
            sparseArray.put(25, "detailVisiable");
            sparseArray.put(26, "distanceStr");
            sparseArray.put(27, "distanceUnit");
            sparseArray.put(28, "empty");
            sparseArray.put(29, "entity");
            sparseArray.put(30, "fileInfo");
            sparseArray.put(31, "fileName");
            sparseArray.put(32, "fileSize");
            sparseArray.put(33, "filter");
            sparseArray.put(34, "followEnable");
            sparseArray.put(35, "groupDestination");
            sparseArray.put(36, "groupName");
            sparseArray.put(37, "groupNum");
            sparseArray.put(38, "hint");
            sparseArray.put(39, "hudDistance");
            sparseArray.put(40, "hudDistanceSuffix");
            sparseArray.put(41, "hudVisiable");
            sparseArray.put(42, "iconAdapter");
            sparseArray.put(43, "info");
            sparseArray.put(44, "inoperable");
            sparseArray.put(45, "isCollected");
            sparseArray.put(46, "isDebug");
            sparseArray.put(47, "isEdit");
            sparseArray.put(48, "isJoin");
            sparseArray.put(49, "isOffline");
            sparseArray.put(50, "isPause");
            sparseArray.put(51, "isSettingMode");
            sparseArray.put(52, "isTrack");
            sparseArray.put(53, "item");
            sparseArray.put(54, "joined");
            sparseArray.put(55, EasyDriveProp.LAT);
            sparseArray.put(56, "localContoursProgress");
            sparseArray.put(57, "localContoursProgressText");
            sparseArray.put(58, "localOsmProgress");
            sparseArray.put(59, "localOsmProgressText");
            sparseArray.put(60, "localTrailProgress");
            sparseArray.put(61, "localTrailProgressText");
            sparseArray.put(62, "logSwitch");
            sparseArray.put(63, EasyDriveProp.LIT);
            sparseArray.put(64, "map3DSwitch");
            sparseArray.put(65, "mapInfo");
            sparseArray.put(66, "mapStyle");
            sparseArray.put(67, "me");
            sparseArray.put(68, "name");
            sparseArray.put(69, "nickName");
            sparseArray.put(70, "noGps");
            sparseArray.put(71, "onlineUpdateEnable");
            sparseArray.put(72, "onlineUpdatePause");
            sparseArray.put(73, "onlineUpdateProgress");
            sparseArray.put(74, "onlineUpdateProgressText");
            sparseArray.put(75, "onlineUpdateStart");
            sparseArray.put(76, "paddingTop");
            sparseArray.put(77, "passcode");
            sparseArray.put(78, "planSwitch");
            sparseArray.put(79, TilequeryCriteria.TILEQUERY_GEOMETRY_POINT);
            sparseArray.put(80, "pointSwitch");
            sparseArray.put(81, "radioFrequency");
            sparseArray.put(82, "radioInfo");
            sparseArray.put(83, "remainingDistanceText");
            sparseArray.put(84, "remainingTimeText");
            sparseArray.put(85, "remainingTimeUnit");
            sparseArray.put(86, "rightsLabel");
            sparseArray.put(87, "rightsTime");
            sparseArray.put(88, "roadName");
            sparseArray.put(89, Key.ROTATION);
            sparseArray.put(90, "safeAreaMarginBottom");
            sparseArray.put(91, "safeAreaMarginEnd");
            sparseArray.put(92, "safeAreaMarginStart");
            sparseArray.put(93, "safeAreaMarginTop");
            sparseArray.put(94, "saveEnable");
            sparseArray.put(95, "searchRoute");
            sparseArray.put(96, "searchTitle");
            sparseArray.put(97, "select");
            sparseArray.put(98, "select_by_bike");
            sparseArray.put(99, "select_by_car");
            sparseArray.put(100, "select_by_walk");
            sparseArray.put(101, "selected");
            sparseArray.put(102, "show3D");
            sparseArray.put(103, "showAbout");
            sparseArray.put(104, "showAgreement");
            sparseArray.put(105, "showAutoTrack");
            sparseArray.put(106, "showBack");
            sparseArray.put(107, "showBtnImageRight");
            sparseArray.put(108, "showChangeSkin");
            sparseArray.put(109, "showClear");
            sparseArray.put(110, "showCompass");
            sparseArray.put(111, "showContours");
            sparseArray.put(112, "showDelete");
            sparseArray.put(113, "showDistanceUnit");
            sparseArray.put(114, "showEditText");
            sparseArray.put(115, "showEmpty");
            sparseArray.put(116, "showExplore");
            sparseArray.put(117, "showFilter");
            sparseArray.put(118, "showGroup");
            sparseArray.put(119, "showGroupDestinationInfo");
            sparseArray.put(120, "showGroupInfo");
            sparseArray.put(121, "showHome");
            sparseArray.put(122, "showLocation");
            sparseArray.put(123, "showMapStyle");
            sparseArray.put(124, "showMapSwitch");
            sparseArray.put(125, "showMenu");
            sparseArray.put(126, "showMirror");
            sparseArray.put(127, "showOsm");
            sparseArray.put(128, "showOverview");
            sparseArray.put(129, "showPass");
            sparseArray.put(130, "showPointIcon");
            sparseArray.put(131, "showPresentationCross");
            sparseArray.put(132, "showRadioInfo");
            sparseArray.put(133, "showRecycler");
            sparseArray.put(134, "showRights");
            sparseArray.put(135, "showSearch");
            sparseArray.put(136, "showSetting");
            sparseArray.put(137, "showStatusBar");
            sparseArray.put(138, "showTitle");
            sparseArray.put(139, "showTrack");
            sparseArray.put(140, "showTrackBar");
            sparseArray.put(141, "showTrackMenu");
            sparseArray.put(142, "showTraffic");
            sparseArray.put(143, "showTrail");
            sparseArray.put(144, "showUnderLine");
            sparseArray.put(145, "showUpdate");
            sparseArray.put(146, "showVoice");
            sparseArray.put(147, "show_img_right");
            sparseArray.put(148, "skinType");
            sparseArray.put(149, "subTitle");
            sparseArray.put(150, "tabSelected");
            sparseArray.put(151, "text");
            sparseArray.put(152, "the_last");
            sparseArray.put(153, H5PersonalNormalWebCover.KEY_TITLE);
            sparseArray.put(154, "totalDistance");
            sparseArray.put(155, "totalTime");
            sparseArray.put(156, "track");
            sparseArray.put(157, "trackDistance");
            sparseArray.put(158, "trackDuration");
            sparseArray.put(159, "trackSwitch");
            sparseArray.put(160, "trackingDrawable");
            sparseArray.put(161, "trackingPressedDrawable");
            sparseArray.put(162, "trafficSwitch");
            sparseArray.put(163, "type");
            sparseArray.put(164, "visible");
            sparseArray.put(165, "voiceSwitch");
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final HashMap f55197a = new HashMap(0);
    }

    @Override // androidx.databinding.DataBinderMapper
    public List collectDependencies() {
        ArrayList arrayList = new ArrayList(14);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.carbit.map.sdk.DataBinderMapperImpl());
        arrayList.add(new net.easyconn.carman.common.DataBinderMapperImpl());
        arrayList.add(new net.easyconn.carman.filedownload.DataBinderMapperImpl());
        arrayList.add(new net.easyconn.carman.hud.DataBinderMapperImpl());
        arrayList.add(new net.easyconn.carman.music.DataBinderMapperImpl());
        arrayList.add(new net.easyconn.carman.permission.DataBinderMapperImpl());
        arrayList.add(new net.easyconn.carman.phone.DataBinderMapperImpl());
        arrayList.add(new net.easyconn.carman.sdk.DataBinderMapperImpl());
        arrayList.add(new net.easyconn.carman.speech.DataBinderMapperImpl());
        arrayList.add(new net.easyconn.carman.system.DataBinderMapperImpl());
        arrayList.add(new net.easyconn.carman.theme.dark.DataBinderMapperImpl());
        arrayList.add(new net.easyconn.carman.thirdapp.DataBinderMapperImpl());
        arrayList.add(new net.easyconn.server.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i7) {
        return (String) a.f55196a.get(i7);
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i7) {
        if (f55195a.get(i7) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = (Integer) b.f55197a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i7) {
        if (viewArr == null || viewArr.length == 0 || f55195a.get(i7) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
