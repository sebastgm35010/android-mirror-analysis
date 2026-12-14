package com.carbit.map.sdk;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.Key;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.databinding.ItemColorPickerBindingImpl;
import com.carbit.map.sdk.databinding.ItemEmptyViewBindingImpl;
import com.carbit.map.sdk.databinding.ItemExplorePointBindingImpl;
import com.carbit.map.sdk.databinding.ItemExplorePointLandBindingImpl;
import com.carbit.map.sdk.databinding.ItemExploreTrackBindingImpl;
import com.carbit.map.sdk.databinding.ItemExploreTrackLandBindingImpl;
import com.carbit.map.sdk.databinding.ItemFootViewBindingImpl;
import com.carbit.map.sdk.databinding.ItemGroupHeadViewBindingImpl;
import com.carbit.map.sdk.databinding.ItemGroupListBindingImpl;
import com.carbit.map.sdk.databinding.ItemGroupMemberBindingImpl;
import com.carbit.map.sdk.databinding.ItemIconPickerBindingImpl;
import com.carbit.map.sdk.databinding.ItemSavedPointBindingImpl;
import com.carbit.map.sdk.databinding.ItemSavedPointLandBindingImpl;
import com.carbit.map.sdk.databinding.ItemSavedTrackBindingImpl;
import com.carbit.map.sdk.databinding.ItemSavedTrackLandBindingImpl;
import com.carbit.map.sdk.databinding.ItemSearchBindingImpl;
import com.carbit.map.sdk.databinding.ItemSearchCollectBindingImpl;
import com.carbit.map.sdk.databinding.ItemSearchHistoryBindingImpl;
import com.carbit.map.sdk.databinding.ItemSearchNearbyBindingImpl;
import com.carbit.map.sdk.databinding.ItemSearchNearbyLandBindingImpl;
import com.carbit.map.sdk.databinding.ItemSearchResultBindingImpl;
import com.carbit.map.sdk.databinding.ItemSearchRouteBindingImpl;
import com.carbit.map.sdk.databinding.ItemSettingMapStyleBindingImpl;
import com.carbit.map.sdk.databinding.ItemSuggestSearchBindingImpl;
import com.carbit.map.sdk.databinding.ItemUsbFileListBindingImpl;
import com.carbit.map.sdk.databinding.LayoutFilePickerBindingImpl;
import com.carbit.map.sdk.databinding.PopupRatingBarBindingImpl;
import com.carbit.map.sdk.databinding.ViewCarbitFloatMapBindingImpl;
import com.carbit.map.sdk.databinding.ViewCarbitMapBindingImpl;
import com.carbit.map.sdk.databinding.ViewClearEditTextBindingImpl;
import com.carbit.map.sdk.databinding.ViewCodeInputBindingImpl;
import com.carbit.map.sdk.databinding.ViewColorPickerBindingImpl;
import com.carbit.map.sdk.databinding.ViewColorPickerLandBindingImpl;
import com.carbit.map.sdk.databinding.ViewCommonInputBindingImpl;
import com.carbit.map.sdk.databinding.ViewExploreBindingImpl;
import com.carbit.map.sdk.databinding.ViewExplorePointDetailBindingImpl;
import com.carbit.map.sdk.databinding.ViewExploreTrackDetailBindingImpl;
import com.carbit.map.sdk.databinding.ViewGroupCreateBindingImpl;
import com.carbit.map.sdk.databinding.ViewGroupDestinationFloatingBindingImpl;
import com.carbit.map.sdk.databinding.ViewGroupDestinationFloatingLandBindingImpl;
import com.carbit.map.sdk.databinding.ViewGroupFloatingBindingImpl;
import com.carbit.map.sdk.databinding.ViewGroupFloatingLandBindingImpl;
import com.carbit.map.sdk.databinding.ViewGroupListBindingImpl;
import com.carbit.map.sdk.databinding.ViewGroupPassInputBindingImpl;
import com.carbit.map.sdk.databinding.ViewGroupProfileBindingImpl;
import com.carbit.map.sdk.databinding.ViewGroupRadioSettingBindingImpl;
import com.carbit.map.sdk.databinding.ViewGroupSettingBindingImpl;
import com.carbit.map.sdk.databinding.ViewHudInfoBindingImpl;
import com.carbit.map.sdk.databinding.ViewMapUpdateBindingImpl;
import com.carbit.map.sdk.databinding.ViewNavigationBindingImpl;
import com.carbit.map.sdk.databinding.ViewNavigationLandBindingImpl;
import com.carbit.map.sdk.databinding.ViewOfflineFloatingBindingImpl;
import com.carbit.map.sdk.databinding.ViewOfflineFloatingWithGroupBindingImpl;
import com.carbit.map.sdk.databinding.ViewOnlineFloatingBindingImpl;
import com.carbit.map.sdk.databinding.ViewOnlineFloatingLandBindingImpl;
import com.carbit.map.sdk.databinding.ViewPreviewDetailBindingImpl;
import com.carbit.map.sdk.databinding.ViewPreviewMapBindingImpl;
import com.carbit.map.sdk.databinding.ViewPreviewMapLandBindingImpl;
import com.carbit.map.sdk.databinding.ViewSavedDataBindingImpl;
import com.carbit.map.sdk.databinding.ViewSearchBindingImpl;
import com.carbit.map.sdk.databinding.ViewSearchCollectBindingImpl;
import com.carbit.map.sdk.databinding.ViewSearchHistoryBindingImpl;
import com.carbit.map.sdk.databinding.ViewSearchNearbyBindingImpl;
import com.carbit.map.sdk.databinding.ViewSearchResultBindingImpl;
import com.carbit.map.sdk.databinding.ViewSearchResultLandBindingImpl;
import com.carbit.map.sdk.databinding.ViewSearchRouteBindingImpl;
import com.carbit.map.sdk.databinding.ViewSearchRouteLandBindingImpl;
import com.carbit.map.sdk.databinding.ViewSettingBindingImpl;
import com.carbit.map.sdk.databinding.ViewShareDataBindingImpl;
import com.carbit.map.sdk.databinding.ViewShareImageBindingImpl;
import com.carbit.map.sdk.databinding.ViewToolbarBindingImpl;
import com.carbit.map.sdk.databinding.ViewTrackDetailBindingImpl;
import com.carbit.map.sdk.databinding.ViewTrackFloatingBindingImpl;
import com.carbit.map.sdk.databinding.ViewTrackFloatingLandBindingImpl;
import com.carbit.map.sdk.databinding.ViewTrailDetailBindingImpl;
import com.carbit.map.sdk.databinding.ViewWayPointDetailBindingImpl;
import com.carbit.map.sdk.databinding.ViewWayPointEditDetailBindingImpl;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_ITEMCOLORPICKER = 1;
    private static final int LAYOUT_ITEMEMPTYVIEW = 2;
    private static final int LAYOUT_ITEMEXPLOREPOINT = 3;
    private static final int LAYOUT_ITEMEXPLOREPOINTLAND = 4;
    private static final int LAYOUT_ITEMEXPLORETRACK = 5;
    private static final int LAYOUT_ITEMEXPLORETRACKLAND = 6;
    private static final int LAYOUT_ITEMFOOTVIEW = 7;
    private static final int LAYOUT_ITEMGROUPHEADVIEW = 8;
    private static final int LAYOUT_ITEMGROUPLIST = 9;
    private static final int LAYOUT_ITEMGROUPMEMBER = 10;
    private static final int LAYOUT_ITEMICONPICKER = 11;
    private static final int LAYOUT_ITEMSAVEDPOINT = 12;
    private static final int LAYOUT_ITEMSAVEDPOINTLAND = 13;
    private static final int LAYOUT_ITEMSAVEDTRACK = 14;
    private static final int LAYOUT_ITEMSAVEDTRACKLAND = 15;
    private static final int LAYOUT_ITEMSEARCH = 16;
    private static final int LAYOUT_ITEMSEARCHCOLLECT = 17;
    private static final int LAYOUT_ITEMSEARCHHISTORY = 18;
    private static final int LAYOUT_ITEMSEARCHNEARBY = 19;
    private static final int LAYOUT_ITEMSEARCHNEARBYLAND = 20;
    private static final int LAYOUT_ITEMSEARCHRESULT = 21;
    private static final int LAYOUT_ITEMSEARCHROUTE = 22;
    private static final int LAYOUT_ITEMSETTINGMAPSTYLE = 23;
    private static final int LAYOUT_ITEMSUGGESTSEARCH = 24;
    private static final int LAYOUT_ITEMUSBFILELIST = 25;
    private static final int LAYOUT_LAYOUTFILEPICKER = 26;
    private static final int LAYOUT_POPUPRATINGBAR = 27;
    private static final int LAYOUT_VIEWCARBITFLOATMAP = 28;
    private static final int LAYOUT_VIEWCARBITMAP = 29;
    private static final int LAYOUT_VIEWCLEAREDITTEXT = 30;
    private static final int LAYOUT_VIEWCODEINPUT = 31;
    private static final int LAYOUT_VIEWCOLORPICKER = 32;
    private static final int LAYOUT_VIEWCOLORPICKERLAND = 33;
    private static final int LAYOUT_VIEWCOMMONINPUT = 34;
    private static final int LAYOUT_VIEWEXPLORE = 35;
    private static final int LAYOUT_VIEWEXPLOREPOINTDETAIL = 36;
    private static final int LAYOUT_VIEWEXPLORETRACKDETAIL = 37;
    private static final int LAYOUT_VIEWGROUPCREATE = 38;
    private static final int LAYOUT_VIEWGROUPDESTINATIONFLOATING = 39;
    private static final int LAYOUT_VIEWGROUPDESTINATIONFLOATINGLAND = 40;
    private static final int LAYOUT_VIEWGROUPFLOATING = 41;
    private static final int LAYOUT_VIEWGROUPFLOATINGLAND = 42;
    private static final int LAYOUT_VIEWGROUPLIST = 43;
    private static final int LAYOUT_VIEWGROUPPASSINPUT = 44;
    private static final int LAYOUT_VIEWGROUPPROFILE = 45;
    private static final int LAYOUT_VIEWGROUPRADIOSETTING = 46;
    private static final int LAYOUT_VIEWGROUPSETTING = 47;
    private static final int LAYOUT_VIEWHUDINFO = 48;
    private static final int LAYOUT_VIEWMAPUPDATE = 49;
    private static final int LAYOUT_VIEWNAVIGATION = 50;
    private static final int LAYOUT_VIEWNAVIGATIONLAND = 51;
    private static final int LAYOUT_VIEWOFFLINEFLOATING = 52;
    private static final int LAYOUT_VIEWOFFLINEFLOATINGWITHGROUP = 53;
    private static final int LAYOUT_VIEWONLINEFLOATING = 54;
    private static final int LAYOUT_VIEWONLINEFLOATINGLAND = 55;
    private static final int LAYOUT_VIEWPREVIEWDETAIL = 56;
    private static final int LAYOUT_VIEWPREVIEWMAP = 57;
    private static final int LAYOUT_VIEWPREVIEWMAPLAND = 58;
    private static final int LAYOUT_VIEWSAVEDDATA = 59;
    private static final int LAYOUT_VIEWSEARCH = 60;
    private static final int LAYOUT_VIEWSEARCHCOLLECT = 61;
    private static final int LAYOUT_VIEWSEARCHHISTORY = 62;
    private static final int LAYOUT_VIEWSEARCHNEARBY = 63;
    private static final int LAYOUT_VIEWSEARCHRESULT = 64;
    private static final int LAYOUT_VIEWSEARCHRESULTLAND = 65;
    private static final int LAYOUT_VIEWSEARCHROUTE = 66;
    private static final int LAYOUT_VIEWSEARCHROUTELAND = 67;
    private static final int LAYOUT_VIEWSETTING = 68;
    private static final int LAYOUT_VIEWSHAREDATA = 69;
    private static final int LAYOUT_VIEWSHAREIMAGE = 70;
    private static final int LAYOUT_VIEWTOOLBAR = 71;
    private static final int LAYOUT_VIEWTRACKDETAIL = 72;
    private static final int LAYOUT_VIEWTRACKFLOATING = 73;
    private static final int LAYOUT_VIEWTRACKFLOATINGLAND = 74;
    private static final int LAYOUT_VIEWTRAILDETAIL = 75;
    private static final int LAYOUT_VIEWWAYPOINTDETAIL = 76;
    private static final int LAYOUT_VIEWWAYPOINTEDITDETAIL = 77;

    private static class InnerBrLookup {
        static final SparseArray<String> sKeys;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(166);
            sKeys = sparseArray;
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

        private InnerBrLookup() {
        }
    }

    private static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys;

        static {
            HashMap<String, Integer> map = new HashMap<>(77);
            sKeys = map;
            map.put("layout/item_color_picker_0", Integer.valueOf(R.layout.item_color_picker));
            map.put("layout/item_empty_view_0", Integer.valueOf(R.layout.item_empty_view));
            map.put("layout/item_explore_point_0", Integer.valueOf(R.layout.item_explore_point));
            map.put("layout/item_explore_point_land_0", Integer.valueOf(R.layout.item_explore_point_land));
            map.put("layout/item_explore_track_0", Integer.valueOf(R.layout.item_explore_track));
            map.put("layout/item_explore_track_land_0", Integer.valueOf(R.layout.item_explore_track_land));
            map.put("layout/item_foot_view_0", Integer.valueOf(R.layout.item_foot_view));
            map.put("layout/item_group_head_view_0", Integer.valueOf(R.layout.item_group_head_view));
            map.put("layout/item_group_list_0", Integer.valueOf(R.layout.item_group_list));
            map.put("layout/item_group_member_0", Integer.valueOf(R.layout.item_group_member));
            map.put("layout/item_icon_picker_0", Integer.valueOf(R.layout.item_icon_picker));
            map.put("layout/item_saved_point_0", Integer.valueOf(R.layout.item_saved_point));
            map.put("layout/item_saved_point_land_0", Integer.valueOf(R.layout.item_saved_point_land));
            map.put("layout/item_saved_track_0", Integer.valueOf(R.layout.item_saved_track));
            map.put("layout/item_saved_track_land_0", Integer.valueOf(R.layout.item_saved_track_land));
            map.put("layout/item_search_0", Integer.valueOf(R.layout.item_search));
            map.put("layout/item_search_collect_0", Integer.valueOf(R.layout.item_search_collect));
            map.put("layout/item_search_history_0", Integer.valueOf(R.layout.item_search_history));
            map.put("layout/item_search_nearby_0", Integer.valueOf(R.layout.item_search_nearby));
            map.put("layout/item_search_nearby_land_0", Integer.valueOf(R.layout.item_search_nearby_land));
            map.put("layout/item_search_result_0", Integer.valueOf(R.layout.item_search_result));
            map.put("layout/item_search_route_0", Integer.valueOf(R.layout.item_search_route));
            map.put("layout/item_setting_map_style_0", Integer.valueOf(R.layout.item_setting_map_style));
            map.put("layout/item_suggest_search_0", Integer.valueOf(R.layout.item_suggest_search));
            map.put("layout/item_usb_file_list_0", Integer.valueOf(R.layout.item_usb_file_list));
            map.put("layout/layout_file_picker_0", Integer.valueOf(R.layout.layout_file_picker));
            map.put("layout/popup_rating_bar_0", Integer.valueOf(R.layout.popup_rating_bar));
            map.put("layout/view_carbit_float_map_0", Integer.valueOf(R.layout.view_carbit_float_map));
            map.put("layout/view_carbit_map_0", Integer.valueOf(R.layout.view_carbit_map));
            map.put("layout/view_clear_edit_text_0", Integer.valueOf(R.layout.view_clear_edit_text));
            map.put("layout/view_code_input_0", Integer.valueOf(R.layout.view_code_input));
            map.put("layout/view_color_picker_0", Integer.valueOf(R.layout.view_color_picker));
            map.put("layout/view_color_picker_land_0", Integer.valueOf(R.layout.view_color_picker_land));
            map.put("layout/view_common_input_0", Integer.valueOf(R.layout.view_common_input));
            map.put("layout/view_explore_0", Integer.valueOf(R.layout.view_explore));
            map.put("layout/view_explore_point_detail_0", Integer.valueOf(R.layout.view_explore_point_detail));
            map.put("layout/view_explore_track_detail_0", Integer.valueOf(R.layout.view_explore_track_detail));
            map.put("layout/view_group_create_0", Integer.valueOf(R.layout.view_group_create));
            map.put("layout/view_group_destination_floating_0", Integer.valueOf(R.layout.view_group_destination_floating));
            map.put("layout/view_group_destination_floating_land_0", Integer.valueOf(R.layout.view_group_destination_floating_land));
            map.put("layout/view_group_floating_0", Integer.valueOf(R.layout.view_group_floating));
            map.put("layout/view_group_floating_land_0", Integer.valueOf(R.layout.view_group_floating_land));
            map.put("layout/view_group_list_0", Integer.valueOf(R.layout.view_group_list));
            map.put("layout/view_group_pass_input_0", Integer.valueOf(R.layout.view_group_pass_input));
            map.put("layout/view_group_profile_0", Integer.valueOf(R.layout.view_group_profile));
            map.put("layout/view_group_radio_setting_0", Integer.valueOf(R.layout.view_group_radio_setting));
            map.put("layout/view_group_setting_0", Integer.valueOf(R.layout.view_group_setting));
            map.put("layout/view_hud_info_0", Integer.valueOf(R.layout.view_hud_info));
            map.put("layout/view_map_update_0", Integer.valueOf(R.layout.view_map_update));
            map.put("layout/view_navigation_0", Integer.valueOf(R.layout.view_navigation));
            map.put("layout/view_navigation_land_0", Integer.valueOf(R.layout.view_navigation_land));
            map.put("layout/view_offline_floating_0", Integer.valueOf(R.layout.view_offline_floating));
            map.put("layout/view_offline_floating_with_group_0", Integer.valueOf(R.layout.view_offline_floating_with_group));
            map.put("layout/view_online_floating_0", Integer.valueOf(R.layout.view_online_floating));
            map.put("layout/view_online_floating_land_0", Integer.valueOf(R.layout.view_online_floating_land));
            map.put("layout/view_preview_detail_0", Integer.valueOf(R.layout.view_preview_detail));
            map.put("layout/view_preview_map_0", Integer.valueOf(R.layout.view_preview_map));
            map.put("layout/view_preview_map_land_0", Integer.valueOf(R.layout.view_preview_map_land));
            map.put("layout/view_saved_data_0", Integer.valueOf(R.layout.view_saved_data));
            map.put("layout/view_search_0", Integer.valueOf(R.layout.view_search));
            map.put("layout/view_search_collect_0", Integer.valueOf(R.layout.view_search_collect));
            map.put("layout/view_search_history_0", Integer.valueOf(R.layout.view_search_history));
            map.put("layout/view_search_nearby_0", Integer.valueOf(R.layout.view_search_nearby));
            map.put("layout/view_search_result_0", Integer.valueOf(R.layout.view_search_result));
            map.put("layout/view_search_result_land_0", Integer.valueOf(R.layout.view_search_result_land));
            map.put("layout/view_search_route_0", Integer.valueOf(R.layout.view_search_route));
            map.put("layout/view_search_route_land_0", Integer.valueOf(R.layout.view_search_route_land));
            map.put("layout/view_setting_0", Integer.valueOf(R.layout.view_setting));
            map.put("layout/view_share_data_0", Integer.valueOf(R.layout.view_share_data));
            map.put("layout/view_share_image_0", Integer.valueOf(R.layout.view_share_image));
            map.put("layout/view_toolbar_0", Integer.valueOf(R.layout.view_toolbar));
            map.put("layout/view_track_detail_0", Integer.valueOf(R.layout.view_track_detail));
            map.put("layout/view_track_floating_0", Integer.valueOf(R.layout.view_track_floating));
            map.put("layout/view_track_floating_land_0", Integer.valueOf(R.layout.view_track_floating_land));
            map.put("layout/view_trail_detail_0", Integer.valueOf(R.layout.view_trail_detail));
            map.put("layout/view_way_point_detail_0", Integer.valueOf(R.layout.view_way_point_detail));
            map.put("layout/view_way_point_edit_detail_0", Integer.valueOf(R.layout.view_way_point_edit_detail));
        }

        private InnerLayoutIdLookup() {
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(77);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.item_color_picker, 1);
        sparseIntArray.put(R.layout.item_empty_view, 2);
        sparseIntArray.put(R.layout.item_explore_point, 3);
        sparseIntArray.put(R.layout.item_explore_point_land, 4);
        sparseIntArray.put(R.layout.item_explore_track, 5);
        sparseIntArray.put(R.layout.item_explore_track_land, 6);
        sparseIntArray.put(R.layout.item_foot_view, 7);
        sparseIntArray.put(R.layout.item_group_head_view, 8);
        sparseIntArray.put(R.layout.item_group_list, 9);
        sparseIntArray.put(R.layout.item_group_member, 10);
        sparseIntArray.put(R.layout.item_icon_picker, 11);
        sparseIntArray.put(R.layout.item_saved_point, 12);
        sparseIntArray.put(R.layout.item_saved_point_land, 13);
        sparseIntArray.put(R.layout.item_saved_track, 14);
        sparseIntArray.put(R.layout.item_saved_track_land, 15);
        sparseIntArray.put(R.layout.item_search, 16);
        sparseIntArray.put(R.layout.item_search_collect, 17);
        sparseIntArray.put(R.layout.item_search_history, 18);
        sparseIntArray.put(R.layout.item_search_nearby, 19);
        sparseIntArray.put(R.layout.item_search_nearby_land, 20);
        sparseIntArray.put(R.layout.item_search_result, 21);
        sparseIntArray.put(R.layout.item_search_route, 22);
        sparseIntArray.put(R.layout.item_setting_map_style, 23);
        sparseIntArray.put(R.layout.item_suggest_search, 24);
        sparseIntArray.put(R.layout.item_usb_file_list, 25);
        sparseIntArray.put(R.layout.layout_file_picker, 26);
        sparseIntArray.put(R.layout.popup_rating_bar, 27);
        sparseIntArray.put(R.layout.view_carbit_float_map, 28);
        sparseIntArray.put(R.layout.view_carbit_map, 29);
        sparseIntArray.put(R.layout.view_clear_edit_text, 30);
        sparseIntArray.put(R.layout.view_code_input, 31);
        sparseIntArray.put(R.layout.view_color_picker, 32);
        sparseIntArray.put(R.layout.view_color_picker_land, 33);
        sparseIntArray.put(R.layout.view_common_input, 34);
        sparseIntArray.put(R.layout.view_explore, 35);
        sparseIntArray.put(R.layout.view_explore_point_detail, 36);
        sparseIntArray.put(R.layout.view_explore_track_detail, 37);
        sparseIntArray.put(R.layout.view_group_create, 38);
        sparseIntArray.put(R.layout.view_group_destination_floating, 39);
        sparseIntArray.put(R.layout.view_group_destination_floating_land, 40);
        sparseIntArray.put(R.layout.view_group_floating, 41);
        sparseIntArray.put(R.layout.view_group_floating_land, 42);
        sparseIntArray.put(R.layout.view_group_list, 43);
        sparseIntArray.put(R.layout.view_group_pass_input, 44);
        sparseIntArray.put(R.layout.view_group_profile, 45);
        sparseIntArray.put(R.layout.view_group_radio_setting, 46);
        sparseIntArray.put(R.layout.view_group_setting, 47);
        sparseIntArray.put(R.layout.view_hud_info, 48);
        sparseIntArray.put(R.layout.view_map_update, 49);
        sparseIntArray.put(R.layout.view_navigation, 50);
        sparseIntArray.put(R.layout.view_navigation_land, 51);
        sparseIntArray.put(R.layout.view_offline_floating, 52);
        sparseIntArray.put(R.layout.view_offline_floating_with_group, 53);
        sparseIntArray.put(R.layout.view_online_floating, 54);
        sparseIntArray.put(R.layout.view_online_floating_land, 55);
        sparseIntArray.put(R.layout.view_preview_detail, 56);
        sparseIntArray.put(R.layout.view_preview_map, 57);
        sparseIntArray.put(R.layout.view_preview_map_land, 58);
        sparseIntArray.put(R.layout.view_saved_data, 59);
        sparseIntArray.put(R.layout.view_search, 60);
        sparseIntArray.put(R.layout.view_search_collect, 61);
        sparseIntArray.put(R.layout.view_search_history, 62);
        sparseIntArray.put(R.layout.view_search_nearby, 63);
        sparseIntArray.put(R.layout.view_search_result, 64);
        sparseIntArray.put(R.layout.view_search_result_land, 65);
        sparseIntArray.put(R.layout.view_search_route, 66);
        sparseIntArray.put(R.layout.view_search_route_land, 67);
        sparseIntArray.put(R.layout.view_setting, 68);
        sparseIntArray.put(R.layout.view_share_data, 69);
        sparseIntArray.put(R.layout.view_share_image, 70);
        sparseIntArray.put(R.layout.view_toolbar, 71);
        sparseIntArray.put(R.layout.view_track_detail, 72);
        sparseIntArray.put(R.layout.view_track_floating, 73);
        sparseIntArray.put(R.layout.view_track_floating_land, 74);
        sparseIntArray.put(R.layout.view_trail_detail, 75);
        sparseIntArray.put(R.layout.view_way_point_detail, 76);
        sparseIntArray.put(R.layout.view_way_point_edit_detail, 77);
    }

    private final ViewDataBinding internalGetViewDataBinding0(DataBindingComponent dataBindingComponent, View view, int i7, Object obj) {
        switch (i7) {
            case 1:
                if ("layout/item_color_picker_0".equals(obj)) {
                    return new ItemColorPickerBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_color_picker is invalid. Received: " + obj);
            case 2:
                if ("layout/item_empty_view_0".equals(obj)) {
                    return new ItemEmptyViewBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_empty_view is invalid. Received: " + obj);
            case 3:
                if ("layout/item_explore_point_0".equals(obj)) {
                    return new ItemExplorePointBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_explore_point is invalid. Received: " + obj);
            case 4:
                if ("layout/item_explore_point_land_0".equals(obj)) {
                    return new ItemExplorePointLandBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_explore_point_land is invalid. Received: " + obj);
            case 5:
                if ("layout/item_explore_track_0".equals(obj)) {
                    return new ItemExploreTrackBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_explore_track is invalid. Received: " + obj);
            case 6:
                if ("layout/item_explore_track_land_0".equals(obj)) {
                    return new ItemExploreTrackLandBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_explore_track_land is invalid. Received: " + obj);
            case 7:
                if ("layout/item_foot_view_0".equals(obj)) {
                    return new ItemFootViewBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_foot_view is invalid. Received: " + obj);
            case 8:
                if ("layout/item_group_head_view_0".equals(obj)) {
                    return new ItemGroupHeadViewBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_group_head_view is invalid. Received: " + obj);
            case 9:
                if ("layout/item_group_list_0".equals(obj)) {
                    return new ItemGroupListBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_group_list is invalid. Received: " + obj);
            case 10:
                if ("layout/item_group_member_0".equals(obj)) {
                    return new ItemGroupMemberBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_group_member is invalid. Received: " + obj);
            case 11:
                if ("layout/item_icon_picker_0".equals(obj)) {
                    return new ItemIconPickerBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_icon_picker is invalid. Received: " + obj);
            case 12:
                if ("layout/item_saved_point_0".equals(obj)) {
                    return new ItemSavedPointBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_saved_point is invalid. Received: " + obj);
            case 13:
                if ("layout/item_saved_point_land_0".equals(obj)) {
                    return new ItemSavedPointLandBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_saved_point_land is invalid. Received: " + obj);
            case 14:
                if ("layout/item_saved_track_0".equals(obj)) {
                    return new ItemSavedTrackBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_saved_track is invalid. Received: " + obj);
            case 15:
                if ("layout/item_saved_track_land_0".equals(obj)) {
                    return new ItemSavedTrackLandBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_saved_track_land is invalid. Received: " + obj);
            case 16:
                if ("layout/item_search_0".equals(obj)) {
                    return new ItemSearchBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_search is invalid. Received: " + obj);
            case 17:
                if ("layout/item_search_collect_0".equals(obj)) {
                    return new ItemSearchCollectBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_search_collect is invalid. Received: " + obj);
            case 18:
                if ("layout/item_search_history_0".equals(obj)) {
                    return new ItemSearchHistoryBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_search_history is invalid. Received: " + obj);
            case 19:
                if ("layout/item_search_nearby_0".equals(obj)) {
                    return new ItemSearchNearbyBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_search_nearby is invalid. Received: " + obj);
            case 20:
                if ("layout/item_search_nearby_land_0".equals(obj)) {
                    return new ItemSearchNearbyLandBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_search_nearby_land is invalid. Received: " + obj);
            case 21:
                if ("layout/item_search_result_0".equals(obj)) {
                    return new ItemSearchResultBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_search_result is invalid. Received: " + obj);
            case 22:
                if ("layout/item_search_route_0".equals(obj)) {
                    return new ItemSearchRouteBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_search_route is invalid. Received: " + obj);
            case 23:
                if ("layout/item_setting_map_style_0".equals(obj)) {
                    return new ItemSettingMapStyleBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_setting_map_style is invalid. Received: " + obj);
            case 24:
                if ("layout/item_suggest_search_0".equals(obj)) {
                    return new ItemSuggestSearchBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_suggest_search is invalid. Received: " + obj);
            case 25:
                if ("layout/item_usb_file_list_0".equals(obj)) {
                    return new ItemUsbFileListBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_usb_file_list is invalid. Received: " + obj);
            case 26:
                if ("layout/layout_file_picker_0".equals(obj)) {
                    return new LayoutFilePickerBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_file_picker is invalid. Received: " + obj);
            case 27:
                if ("layout/popup_rating_bar_0".equals(obj)) {
                    return new PopupRatingBarBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for popup_rating_bar is invalid. Received: " + obj);
            case 28:
                if ("layout/view_carbit_float_map_0".equals(obj)) {
                    return new ViewCarbitFloatMapBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_carbit_float_map is invalid. Received: " + obj);
            case 29:
                if ("layout/view_carbit_map_0".equals(obj)) {
                    return new ViewCarbitMapBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_carbit_map is invalid. Received: " + obj);
            case 30:
                if ("layout/view_clear_edit_text_0".equals(obj)) {
                    return new ViewClearEditTextBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_clear_edit_text is invalid. Received: " + obj);
            case 31:
                if ("layout/view_code_input_0".equals(obj)) {
                    return new ViewCodeInputBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_code_input is invalid. Received: " + obj);
            case 32:
                if ("layout/view_color_picker_0".equals(obj)) {
                    return new ViewColorPickerBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_color_picker is invalid. Received: " + obj);
            case 33:
                if ("layout/view_color_picker_land_0".equals(obj)) {
                    return new ViewColorPickerLandBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_color_picker_land is invalid. Received: " + obj);
            case 34:
                if ("layout/view_common_input_0".equals(obj)) {
                    return new ViewCommonInputBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_common_input is invalid. Received: " + obj);
            case 35:
                if ("layout/view_explore_0".equals(obj)) {
                    return new ViewExploreBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_explore is invalid. Received: " + obj);
            case 36:
                if ("layout/view_explore_point_detail_0".equals(obj)) {
                    return new ViewExplorePointDetailBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_explore_point_detail is invalid. Received: " + obj);
            case 37:
                if ("layout/view_explore_track_detail_0".equals(obj)) {
                    return new ViewExploreTrackDetailBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_explore_track_detail is invalid. Received: " + obj);
            case 38:
                if ("layout/view_group_create_0".equals(obj)) {
                    return new ViewGroupCreateBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_group_create is invalid. Received: " + obj);
            case 39:
                if ("layout/view_group_destination_floating_0".equals(obj)) {
                    return new ViewGroupDestinationFloatingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_group_destination_floating is invalid. Received: " + obj);
            case 40:
                if ("layout/view_group_destination_floating_land_0".equals(obj)) {
                    return new ViewGroupDestinationFloatingLandBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_group_destination_floating_land is invalid. Received: " + obj);
            case 41:
                if ("layout/view_group_floating_0".equals(obj)) {
                    return new ViewGroupFloatingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_group_floating is invalid. Received: " + obj);
            case 42:
                if ("layout/view_group_floating_land_0".equals(obj)) {
                    return new ViewGroupFloatingLandBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_group_floating_land is invalid. Received: " + obj);
            case 43:
                if ("layout/view_group_list_0".equals(obj)) {
                    return new ViewGroupListBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_group_list is invalid. Received: " + obj);
            case 44:
                if ("layout/view_group_pass_input_0".equals(obj)) {
                    return new ViewGroupPassInputBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_group_pass_input is invalid. Received: " + obj);
            case 45:
                if ("layout/view_group_profile_0".equals(obj)) {
                    return new ViewGroupProfileBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_group_profile is invalid. Received: " + obj);
            case 46:
                if ("layout/view_group_radio_setting_0".equals(obj)) {
                    return new ViewGroupRadioSettingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_group_radio_setting is invalid. Received: " + obj);
            case 47:
                if ("layout/view_group_setting_0".equals(obj)) {
                    return new ViewGroupSettingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_group_setting is invalid. Received: " + obj);
            case 48:
                if ("layout/view_hud_info_0".equals(obj)) {
                    return new ViewHudInfoBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_hud_info is invalid. Received: " + obj);
            case 49:
                if ("layout/view_map_update_0".equals(obj)) {
                    return new ViewMapUpdateBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_map_update is invalid. Received: " + obj);
            case 50:
                if ("layout/view_navigation_0".equals(obj)) {
                    return new ViewNavigationBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_navigation is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    private final ViewDataBinding internalGetViewDataBinding1(DataBindingComponent dataBindingComponent, View view, int i7, Object obj) {
        switch (i7) {
            case 51:
                if ("layout/view_navigation_land_0".equals(obj)) {
                    return new ViewNavigationLandBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_navigation_land is invalid. Received: " + obj);
            case 52:
                if ("layout/view_offline_floating_0".equals(obj)) {
                    return new ViewOfflineFloatingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_offline_floating is invalid. Received: " + obj);
            case 53:
                if ("layout/view_offline_floating_with_group_0".equals(obj)) {
                    return new ViewOfflineFloatingWithGroupBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_offline_floating_with_group is invalid. Received: " + obj);
            case 54:
                if ("layout/view_online_floating_0".equals(obj)) {
                    return new ViewOnlineFloatingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_online_floating is invalid. Received: " + obj);
            case 55:
                if ("layout/view_online_floating_land_0".equals(obj)) {
                    return new ViewOnlineFloatingLandBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_online_floating_land is invalid. Received: " + obj);
            case 56:
                if ("layout/view_preview_detail_0".equals(obj)) {
                    return new ViewPreviewDetailBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_preview_detail is invalid. Received: " + obj);
            case 57:
                if ("layout/view_preview_map_0".equals(obj)) {
                    return new ViewPreviewMapBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_preview_map is invalid. Received: " + obj);
            case 58:
                if ("layout/view_preview_map_land_0".equals(obj)) {
                    return new ViewPreviewMapLandBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_preview_map_land is invalid. Received: " + obj);
            case 59:
                if ("layout/view_saved_data_0".equals(obj)) {
                    return new ViewSavedDataBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_saved_data is invalid. Received: " + obj);
            case 60:
                if ("layout/view_search_0".equals(obj)) {
                    return new ViewSearchBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_search is invalid. Received: " + obj);
            case 61:
                if ("layout/view_search_collect_0".equals(obj)) {
                    return new ViewSearchCollectBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_search_collect is invalid. Received: " + obj);
            case 62:
                if ("layout/view_search_history_0".equals(obj)) {
                    return new ViewSearchHistoryBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_search_history is invalid. Received: " + obj);
            case 63:
                if ("layout/view_search_nearby_0".equals(obj)) {
                    return new ViewSearchNearbyBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_search_nearby is invalid. Received: " + obj);
            case 64:
                if ("layout/view_search_result_0".equals(obj)) {
                    return new ViewSearchResultBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_search_result is invalid. Received: " + obj);
            case 65:
                if ("layout/view_search_result_land_0".equals(obj)) {
                    return new ViewSearchResultLandBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_search_result_land is invalid. Received: " + obj);
            case 66:
                if ("layout/view_search_route_0".equals(obj)) {
                    return new ViewSearchRouteBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_search_route is invalid. Received: " + obj);
            case 67:
                if ("layout/view_search_route_land_0".equals(obj)) {
                    return new ViewSearchRouteLandBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_search_route_land is invalid. Received: " + obj);
            case 68:
                if ("layout/view_setting_0".equals(obj)) {
                    return new ViewSettingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_setting is invalid. Received: " + obj);
            case 69:
                if ("layout/view_share_data_0".equals(obj)) {
                    return new ViewShareDataBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_share_data is invalid. Received: " + obj);
            case 70:
                if ("layout/view_share_image_0".equals(obj)) {
                    return new ViewShareImageBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_share_image is invalid. Received: " + obj);
            case 71:
                if ("layout/view_toolbar_0".equals(obj)) {
                    return new ViewToolbarBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_toolbar is invalid. Received: " + obj);
            case 72:
                if ("layout/view_track_detail_0".equals(obj)) {
                    return new ViewTrackDetailBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_track_detail is invalid. Received: " + obj);
            case 73:
                if ("layout/view_track_floating_0".equals(obj)) {
                    return new ViewTrackFloatingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_track_floating is invalid. Received: " + obj);
            case 74:
                if ("layout/view_track_floating_land_0".equals(obj)) {
                    return new ViewTrackFloatingLandBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_track_floating_land is invalid. Received: " + obj);
            case 75:
                if ("layout/view_trail_detail_0".equals(obj)) {
                    return new ViewTrailDetailBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_trail_detail is invalid. Received: " + obj);
            case 76:
                if ("layout/view_way_point_detail_0".equals(obj)) {
                    return new ViewWayPointDetailBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_way_point_detail is invalid. Received: " + obj);
            case 77:
                if ("layout/view_way_point_edit_detail_0".equals(obj)) {
                    return new ViewWayPointEditDetailBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_way_point_edit_detail is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.carbit.base.DataBinderMapperImpl());
        arrayList.add(new com.carbit.library.DataBinderMapperImpl());
        arrayList.add(new com.carbit.map.server.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i7) {
        return InnerBrLookup.sKeys.get(i7);
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i7) {
        int i8 = INTERNAL_LAYOUT_ID_LOOKUP.get(i7);
        if (i8 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i9 = (i8 - 1) / 50;
        if (i9 == 0) {
            return internalGetViewDataBinding0(dataBindingComponent, view, i8, tag);
        }
        if (i9 != 1) {
            return null;
        }
        return internalGetViewDataBinding1(dataBindingComponent, view, i8, tag);
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = InnerLayoutIdLookup.sKeys.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i7) {
        if (viewArr == null || viewArr.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(i7) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
