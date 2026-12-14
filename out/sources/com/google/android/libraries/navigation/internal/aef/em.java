package com.google.android.libraries.navigation.internal.aef;

import androidx.mediarouter.media.MediaRouter;
import com.github.mjdev.libaums.fs.fat32.FatDirectoryEntry;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.api.client.http.HttpStatusCodes;
import org.apache.ftpserver.ftplet.FtpReply;

/* JADX INFO: loaded from: classes4.dex */
public enum em implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_TYPE(0),
    NAVIGATION(1),
    NAVIGATION2(247),
    NAVIGATION_CAMERA(254),
    ENABLE_FEATURES(2),
    SERVER_SETTING(3),
    VOICE_SEARCH(4),
    TILE_ZOOM_PROGRESSION(5),
    PREFETCHER_SETTINGS(6),
    DEPRECATED_7(7),
    VECTOR_MAPS(8),
    OFFERS(9),
    DEPRECATED_10(10),
    ADS(11),
    API(12),
    NEARBY_TRANSIT(13),
    GLS_REPORTING(14),
    EMERGENCY_MENU_ITEM(15),
    LOGGING(16),
    DEPRECATED_17(17),
    INSTALL_HANDSHAKE(18),
    PROMPT_TO_RATE_APP(19),
    USER_PREFERENCES_LOGGING(20),
    EXTERNAL_INVOCATION(21),
    CLIENT_URLS(22),
    SEARCH(23),
    PLACE_SHEET(24),
    PLACESHEET2(232),
    DIRECTIONS_PAGE(25),
    USER_GENERATED_CONTENT(26),
    OFFLINE_MAPS(27),
    TILE_TYPE_EXPIRATION(28),
    PARTNER_APPS(29),
    MEMORY_MANAGEMENT(30),
    SUGGEST(31),
    FEEDBACK(32),
    ODELAY(33),
    MAP_MOVEMENT_REQUERY(34),
    SEMANTIC_LOCATION(35),
    SURVEY(36),
    PAINT_PARAMETERS(37),
    TEXT_TO_SPEECH(38),
    HERE_NOTIFICATION(39),
    NETWORK(40),
    COMPASS_CALIBRATION(41),
    PROMO(42),
    CAR(43),
    PHOTO_TAKEN_NOTIFICATION(44),
    IMAGERY_VIEWER(45),
    DEPRECATED_46(46),
    MAPS_ACTIVITIES(47),
    DELHI_TRANSIT_PROMO(48),
    NUDGEBAR(49),
    DEPRECATED_50(50),
    LOCATION(51),
    ENROUTE(52),
    PASSIVE_ASSIST(53),
    DIRECTIONS_OVERVIEW(54),
    UGC_CONTRIBUTION_STATS(55),
    SAVED_STATE_EXPIRATION(56),
    NOTIFICATIONS(57),
    NOTIFICATIONS2(251),
    PLACE_LISTS(58),
    STARTUP_TIME(59),
    SATELLITE(60),
    DEPRECATED_61(61),
    TRAFFIC(62),
    IOS_TODAY_WIDGETS(63),
    SHARING(64),
    USER_LOCATION_ACTIONS(65),
    NAVIGATION_SHARING(66),
    ASSISTANT(67),
    RESOURCE_OVERRIDES(68),
    IMAGE_QUALITY(69),
    DEPRECATED_70(70),
    START_SCREEN(71),
    UGC_TASKS(72),
    DIRECTIONS_EXPERIMENTS(73),
    PROMO_PRESENTATION(74),
    TAXI(75),
    BATTERY_USAGE(76),
    ALIASED_LOCATIONS(77),
    PHOTO_UPLOAD(78),
    USER_TO_USER_BLOCKING(79),
    TANGO(80),
    PROMOTED_PLACES(81),
    HOTEL_BOOKING_MODULE(82),
    LOCATION_SHARING(83),
    SQLITE_TILE_CACHE(84),
    ACTIVE_DIRECTIONS(85),
    TRAFFIC_HUB(86),
    TUTORIAL(87),
    TRANSIT_PAGES(88),
    UGC_VIDEO(89),
    GMM_LAYER_CLIENTSIDE_EXPERIMENT(90),
    GOLDFINGER_LAYER_CLIENTSIDE_EXPERIMENT(91),
    NAVIGATION_SDK(92),
    PERSONAL_CONTEXT(93),
    TRANSIT_TRACKING(94),
    BADGES(95),
    EVENTS_UGC(96),
    COMMUTE_SETUP(97),
    COMMUTE_DRIVING_IMMERSIVE(132),
    REVIEW_BONUS(98),
    TWO_WHEELER(99),
    TRANSIT_CROWDEDNESS(100),
    CLIENT_FLAGS(101),
    LOCAL_STREAM(102),
    LOCAL_PREFERENCES(103),
    TRIGGER_EXPERIMENT_ID(104),
    VEHICLE_ROTATION(105),
    HOME_SCREEN_MOD_EXPERIMENTS(106),
    UGC_OFFERINGS(107),
    MAP_LAYERS(108),
    DEPRECATED_109(109),
    TRIP_ASSISTANCE_NOTIFICATIONS(110),
    CONTRIBUTIONS_PAGE(111),
    HASHTAG(112),
    TRANSIT_ASSISTANCE_NOTIFICATIONS(113),
    PERSONAL_PLACES(114),
    MAP_CONTENT_ANNOTATIONS(115),
    SOCIAL_PLANNING_SHORTLISTING(116),
    CATEGORICAL_SEARCH(117),
    BUSINESS_MESSAGING(118),
    SPOTLIGHT_HIGHLIGHTING(119),
    LOCAL_FOLLOW(120),
    INBOX(121),
    OFF_ROUTE_ALERTS(122),
    MERCHANT_MODE(123),
    CREATOR_PROFILE(124),
    DIRECTIONS_FRAMEWORK(242),
    DRIVING_DIRECTIONS(243),
    TRANSIT_DIRECTIONS(244),
    BIKESHARING_DIRECTIONS(125),
    MULTIMODAL_DIRECTIONS(144),
    PRIVACY_ADVISOR(126),
    MEDIA_INTEGRATION(127),
    MERCHANT(128),
    TRANSIT_TRIP_CHECK_IN(129),
    PEOPLE_FOLLOW(130),
    PLACE_OFFERINGS(131),
    DEALS(134),
    ZERO_RATING(135),
    SERVICE_RECOMMENDATION_POST_INTERACTION_NOTIFICATION(137),
    EXPERIENCE(138),
    FLIGHT_DIRECTIONS(139),
    LENS(140),
    INCOGNITO(141),
    PLACE_MENU(142),
    EXPERIMENT_ATTRIBUTION_MAP(143),
    DEPRECATED_145(145),
    TRANSIT_DIRECTIONS_TRACKS(146),
    MAPS_API_PARAMETERS(147),
    PARKING_PAYMENT(148),
    HOME_SCREEN(149),
    EXPLORE_MAP(150),
    AUGMENTED_REALITY(151),
    JANK_ABLATION(152),
    BUSINESS_CALLS(153),
    FEDERATED_LOCATION(154),
    SAVED_TRIPS(155),
    INFORMAL_TRANSIT(156),
    MEGA_PERSON(157),
    TRANSIT_TRIP_RESULTS(158),
    BUSINESS_DIRECTORY(159),
    MERCHANT_EXPERIENCE(160),
    GELLER(161),
    TRANSIT_PAYMENTS(162),
    TRANSIT_LINE_PAGE(163),
    STREET_VIEW_LAYER(164),
    ELECTRIC_VEHICLE(165),
    TWO_DIRECTION_PILOT(166),
    SYSTEM_HEALTH(167),
    NOTIFICATIONS_REPOSITORY(168),
    SERVICES_INTERACTIONS(169),
    LANGUAGE_SETTING(170),
    VMS_DATA_BACK(171),
    MAP_CONTENT(TsExtractor.TS_STREAM_TYPE_AC4),
    FACTUAL_PHOTO(173),
    PROFILE_INCEPTION(174),
    ASSISTIVE_ORDER_PICKUP(176),
    VOICE_PLATE(177),
    ATOMIC_MAPS(178),
    CRISIS(179),
    BLUE_DOT(180),
    CRITICAL_USER_INTERACTION_TRACE(181),
    VMS_PUBLISHING(182),
    PROACTIVE(183),
    TERRA(184),
    WEBVIEW(185),
    PLATFORM(186),
    PRIVACY(187),
    SERVICE_LISTS_NOTIFICATION(TsExtractor.TS_PACKET_SIZE),
    REVIEW_SOLICITATION_NOTIFICATION(PsExtractor.PRIVATE_STREAM_1),
    SAVED_PLACES(190),
    OMNI_MAPS(191),
    PLUS_CODES(PsExtractor.AUDIO_STREAM),
    ANDROID_WIDGET(193),
    DARK_MODE(194),
    LIVE_TRIPS(195),
    LOCALIZATION(196),
    ONBOARDING(197),
    UGC_PRIMITIVES(198),
    AREA_BUSYNESS(199),
    CURRENT_SEMANTIC_LOCATION(200),
    IOS_SIRI_SPOTLIGHT_INDEXING(201),
    NOVICE_EXPERIENCES(202),
    LOCALIZED_STRING(com.umeng.ccg.c.f46663n),
    FUTURE_MAP_NOW_CAMERA(HttpStatusCodes.STATUS_CODE_NO_CONTENT),
    ECOSYSTEMS_WATCH(205),
    AT_A_PLACE(206),
    INDOOR(207),
    MOBILITY_DATA_REPORT_A_PROBLEM(208),
    DECOMMISSIONING(209),
    MOBILITY_INTELLIGENCE(210),
    TRUCK_ROUTING(FtpReply.REPLY_211_SYSTEM_STATUS_REPLY),
    IMMERSIVE_VIEW(FtpReply.REPLY_212_DIRECTORY_STATUS),
    SHARED_WITH_YOU(FtpReply.REPLY_213_FILE_STATUS),
    TRANSPORTATION_LOGGER(FtpReply.REPLY_214_HELP_MESSAGE),
    ON_DEVICE_LOCATION_HISTORY(FtpReply.REPLY_215_NAME_SYSTEM_TYPE),
    ROUTE_DECORATIONS(216),
    ADAS(217),
    WEAR_MAPS_NAVIGATION(218),
    EXPLORE_THIS_AREA(219),
    AUTO_DESIGN_LIBRARY(FtpReply.REPLY_220_SERVICE_READY),
    UGC_REACTION(FtpReply.REPLY_221_CLOSING_CONTROL_CONNECTION),
    SETTINGS_PAGE(222),
    UGC_EXPERIMENT_ONLY(223),
    RAW_GNSS_LOGGING(224),
    UGC_PLACE_QA(225),
    VEHICLE_SETTINGS(FtpReply.REPLY_226_CLOSING_DATA_CONNECTION),
    UGC_LOCAL_GUIDE(FtpReply.REPLY_227_ENTERING_PASSIVE_MODE),
    FACTUAL_UGC(228),
    UGC_SUBJECTIVE(FatDirectoryEntry.ENTRY_DELETED),
    GROWTH_KIT(FtpReply.REPLY_230_USER_LOGGED_IN),
    PLACESHEET_INFRASTRUCTURE(231),
    VIDEO_PLAYBACK(233),
    ROUTING_FEEDBACK(234),
    UGC_MIDTRIP(235),
    MAP_ADS(236),
    MAP_CORE(237),
    LIGHTBOX(238),
    XUIKIT(239),
    PHENOTYPE(PsExtractor.VIDEO_STREAM_MASK),
    UGC_REVIEWS(241),
    MAP_CORE_GEO_CONSUMER(245),
    PHENOTYPE_MIGRATION(246),
    UGC_MODERATION(248),
    PHENOTYPE_EXPERIMENT_IDS(249),
    SHARING2(250),
    UGC_CSL_AAPN(252),
    EXPLORE_ALONG_ROUTE(253),
    UGC_POST(255),
    GMSCORE_FREE_STATS(256),
    INFERRED_DIRECTIONS(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_REMOVED),
    IMAGERY_VIEWER2(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED),
    OVERSIZE_UI(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED);

    public final int dX;

    em(int i7) {
        this.dX = i7;
    }

    public static em b(int i7) {
        switch (i7) {
            case 0:
                return UNKNOWN_TYPE;
            case 1:
                return NAVIGATION;
            case 2:
                return ENABLE_FEATURES;
            case 3:
                return SERVER_SETTING;
            case 4:
                return VOICE_SEARCH;
            case 5:
                return TILE_ZOOM_PROGRESSION;
            case 6:
                return PREFETCHER_SETTINGS;
            case 7:
                return DEPRECATED_7;
            case 8:
                return VECTOR_MAPS;
            case 9:
                return OFFERS;
            case 10:
                return DEPRECATED_10;
            case 11:
                return ADS;
            case 12:
                return API;
            case 13:
                return NEARBY_TRANSIT;
            case 14:
                return GLS_REPORTING;
            case 15:
                return EMERGENCY_MENU_ITEM;
            case 16:
                return LOGGING;
            case 17:
                return DEPRECATED_17;
            case 18:
                return INSTALL_HANDSHAKE;
            case 19:
                return PROMPT_TO_RATE_APP;
            case 20:
                return USER_PREFERENCES_LOGGING;
            case 21:
                return EXTERNAL_INVOCATION;
            case 22:
                return CLIENT_URLS;
            case 23:
                return SEARCH;
            case 24:
                return PLACE_SHEET;
            case 25:
                return DIRECTIONS_PAGE;
            case 26:
                return USER_GENERATED_CONTENT;
            case 27:
                return OFFLINE_MAPS;
            case 28:
                return TILE_TYPE_EXPIRATION;
            case 29:
                return PARTNER_APPS;
            case 30:
                return MEMORY_MANAGEMENT;
            case 31:
                return SUGGEST;
            case 32:
                return FEEDBACK;
            case 33:
                return ODELAY;
            case 34:
                return MAP_MOVEMENT_REQUERY;
            case 35:
                return SEMANTIC_LOCATION;
            case 36:
                return SURVEY;
            case 37:
                return PAINT_PARAMETERS;
            case 38:
                return TEXT_TO_SPEECH;
            case 39:
                return HERE_NOTIFICATION;
            case 40:
                return NETWORK;
            case 41:
                return COMPASS_CALIBRATION;
            case 42:
                return PROMO;
            case 43:
                return CAR;
            case 44:
                return PHOTO_TAKEN_NOTIFICATION;
            case 45:
                return IMAGERY_VIEWER;
            case 46:
                return DEPRECATED_46;
            case 47:
                return MAPS_ACTIVITIES;
            case 48:
                return DELHI_TRANSIT_PROMO;
            case 49:
                return NUDGEBAR;
            case 50:
                return DEPRECATED_50;
            case 51:
                return LOCATION;
            case 52:
                return ENROUTE;
            case 53:
                return PASSIVE_ASSIST;
            case 54:
                return DIRECTIONS_OVERVIEW;
            case 55:
                return UGC_CONTRIBUTION_STATS;
            case 56:
                return SAVED_STATE_EXPIRATION;
            case 57:
                return NOTIFICATIONS;
            case 58:
                return PLACE_LISTS;
            case 59:
                return STARTUP_TIME;
            case 60:
                return SATELLITE;
            case 61:
                return DEPRECATED_61;
            case 62:
                return TRAFFIC;
            case 63:
                return IOS_TODAY_WIDGETS;
            case 64:
                return SHARING;
            case 65:
                return USER_LOCATION_ACTIONS;
            case 66:
                return NAVIGATION_SHARING;
            case 67:
                return ASSISTANT;
            case 68:
                return RESOURCE_OVERRIDES;
            case 69:
                return IMAGE_QUALITY;
            case 70:
                return DEPRECATED_70;
            case 71:
                return START_SCREEN;
            case 72:
                return UGC_TASKS;
            case 73:
                return DIRECTIONS_EXPERIMENTS;
            case 74:
                return PROMO_PRESENTATION;
            case 75:
                return TAXI;
            case 76:
                return BATTERY_USAGE;
            case 77:
                return ALIASED_LOCATIONS;
            case 78:
                return PHOTO_UPLOAD;
            case 79:
                return USER_TO_USER_BLOCKING;
            case 80:
                return TANGO;
            case 81:
                return PROMOTED_PLACES;
            case 82:
                return HOTEL_BOOKING_MODULE;
            case 83:
                return LOCATION_SHARING;
            case 84:
                return SQLITE_TILE_CACHE;
            case 85:
                return ACTIVE_DIRECTIONS;
            case 86:
                return TRAFFIC_HUB;
            case 87:
                return TUTORIAL;
            case 88:
                return TRANSIT_PAGES;
            case 89:
                return UGC_VIDEO;
            case 90:
                return GMM_LAYER_CLIENTSIDE_EXPERIMENT;
            case 91:
                return GOLDFINGER_LAYER_CLIENTSIDE_EXPERIMENT;
            case 92:
                return NAVIGATION_SDK;
            case 93:
                return PERSONAL_CONTEXT;
            case 94:
                return TRANSIT_TRACKING;
            case 95:
                return BADGES;
            case 96:
                return EVENTS_UGC;
            case 97:
                return COMMUTE_SETUP;
            case 98:
                return REVIEW_BONUS;
            case 99:
                return TWO_WHEELER;
            case 100:
                return TRANSIT_CROWDEDNESS;
            case 101:
                return CLIENT_FLAGS;
            case 102:
                return LOCAL_STREAM;
            case 103:
                return LOCAL_PREFERENCES;
            case 104:
                return TRIGGER_EXPERIMENT_ID;
            case 105:
                return VEHICLE_ROTATION;
            case 106:
                return HOME_SCREEN_MOD_EXPERIMENTS;
            case 107:
                return UGC_OFFERINGS;
            case 108:
                return MAP_LAYERS;
            case 109:
                return DEPRECATED_109;
            case 110:
                return TRIP_ASSISTANCE_NOTIFICATIONS;
            case 111:
                return CONTRIBUTIONS_PAGE;
            case 112:
                return HASHTAG;
            case 113:
                return TRANSIT_ASSISTANCE_NOTIFICATIONS;
            case 114:
                return PERSONAL_PLACES;
            case 115:
                return MAP_CONTENT_ANNOTATIONS;
            case 116:
                return SOCIAL_PLANNING_SHORTLISTING;
            case 117:
                return CATEGORICAL_SEARCH;
            case 118:
                return BUSINESS_MESSAGING;
            case 119:
                return SPOTLIGHT_HIGHLIGHTING;
            case 120:
                return LOCAL_FOLLOW;
            case 121:
                return INBOX;
            case 122:
                return OFF_ROUTE_ALERTS;
            case 123:
                return MERCHANT_MODE;
            case 124:
                return CREATOR_PROFILE;
            case 125:
                return BIKESHARING_DIRECTIONS;
            case 126:
                return PRIVACY_ADVISOR;
            case 127:
                return MEDIA_INTEGRATION;
            case 128:
                return MERCHANT;
            case 129:
                return TRANSIT_TRIP_CHECK_IN;
            case 130:
                return PEOPLE_FOLLOW;
            case 131:
                return PLACE_OFFERINGS;
            case 132:
                return COMMUTE_DRIVING_IMMERSIVE;
            case 133:
            case 136:
            case 175:
            case 257:
            default:
                return null;
            case 134:
                return DEALS;
            case 135:
                return ZERO_RATING;
            case 137:
                return SERVICE_RECOMMENDATION_POST_INTERACTION_NOTIFICATION;
            case 138:
                return EXPERIENCE;
            case 139:
                return FLIGHT_DIRECTIONS;
            case 140:
                return LENS;
            case 141:
                return INCOGNITO;
            case 142:
                return PLACE_MENU;
            case 143:
                return EXPERIMENT_ATTRIBUTION_MAP;
            case 144:
                return MULTIMODAL_DIRECTIONS;
            case 145:
                return DEPRECATED_145;
            case 146:
                return TRANSIT_DIRECTIONS_TRACKS;
            case 147:
                return MAPS_API_PARAMETERS;
            case 148:
                return PARKING_PAYMENT;
            case 149:
                return HOME_SCREEN;
            case 150:
                return EXPLORE_MAP;
            case 151:
                return AUGMENTED_REALITY;
            case 152:
                return JANK_ABLATION;
            case 153:
                return BUSINESS_CALLS;
            case 154:
                return FEDERATED_LOCATION;
            case 155:
                return SAVED_TRIPS;
            case 156:
                return INFORMAL_TRANSIT;
            case 157:
                return MEGA_PERSON;
            case 158:
                return TRANSIT_TRIP_RESULTS;
            case 159:
                return BUSINESS_DIRECTORY;
            case 160:
                return MERCHANT_EXPERIENCE;
            case 161:
                return GELLER;
            case 162:
                return TRANSIT_PAYMENTS;
            case 163:
                return TRANSIT_LINE_PAGE;
            case 164:
                return STREET_VIEW_LAYER;
            case 165:
                return ELECTRIC_VEHICLE;
            case 166:
                return TWO_DIRECTION_PILOT;
            case 167:
                return SYSTEM_HEALTH;
            case 168:
                return NOTIFICATIONS_REPOSITORY;
            case 169:
                return SERVICES_INTERACTIONS;
            case 170:
                return LANGUAGE_SETTING;
            case 171:
                return VMS_DATA_BACK;
            case TsExtractor.TS_STREAM_TYPE_AC4 /* 172 */:
                return MAP_CONTENT;
            case 173:
                return FACTUAL_PHOTO;
            case 174:
                return PROFILE_INCEPTION;
            case 176:
                return ASSISTIVE_ORDER_PICKUP;
            case 177:
                return VOICE_PLATE;
            case 178:
                return ATOMIC_MAPS;
            case 179:
                return CRISIS;
            case 180:
                return BLUE_DOT;
            case 181:
                return CRITICAL_USER_INTERACTION_TRACE;
            case 182:
                return VMS_PUBLISHING;
            case 183:
                return PROACTIVE;
            case 184:
                return TERRA;
            case 185:
                return WEBVIEW;
            case 186:
                return PLATFORM;
            case 187:
                return PRIVACY;
            case TsExtractor.TS_PACKET_SIZE /* 188 */:
                return SERVICE_LISTS_NOTIFICATION;
            case PsExtractor.PRIVATE_STREAM_1 /* 189 */:
                return REVIEW_SOLICITATION_NOTIFICATION;
            case 190:
                return SAVED_PLACES;
            case 191:
                return OMNI_MAPS;
            case PsExtractor.AUDIO_STREAM /* 192 */:
                return PLUS_CODES;
            case 193:
                return ANDROID_WIDGET;
            case 194:
                return DARK_MODE;
            case 195:
                return LIVE_TRIPS;
            case 196:
                return LOCALIZATION;
            case 197:
                return ONBOARDING;
            case 198:
                return UGC_PRIMITIVES;
            case 199:
                return AREA_BUSYNESS;
            case 200:
                return CURRENT_SEMANTIC_LOCATION;
            case 201:
                return IOS_SIRI_SPOTLIGHT_INDEXING;
            case 202:
                return NOVICE_EXPERIENCES;
            case com.umeng.ccg.c.f46663n /* 203 */:
                return LOCALIZED_STRING;
            case HttpStatusCodes.STATUS_CODE_NO_CONTENT /* 204 */:
                return FUTURE_MAP_NOW_CAMERA;
            case 205:
                return ECOSYSTEMS_WATCH;
            case 206:
                return AT_A_PLACE;
            case 207:
                return INDOOR;
            case 208:
                return MOBILITY_DATA_REPORT_A_PROBLEM;
            case 209:
                return DECOMMISSIONING;
            case 210:
                return MOBILITY_INTELLIGENCE;
            case FtpReply.REPLY_211_SYSTEM_STATUS_REPLY /* 211 */:
                return TRUCK_ROUTING;
            case FtpReply.REPLY_212_DIRECTORY_STATUS /* 212 */:
                return IMMERSIVE_VIEW;
            case FtpReply.REPLY_213_FILE_STATUS /* 213 */:
                return SHARED_WITH_YOU;
            case FtpReply.REPLY_214_HELP_MESSAGE /* 214 */:
                return TRANSPORTATION_LOGGER;
            case FtpReply.REPLY_215_NAME_SYSTEM_TYPE /* 215 */:
                return ON_DEVICE_LOCATION_HISTORY;
            case 216:
                return ROUTE_DECORATIONS;
            case 217:
                return ADAS;
            case 218:
                return WEAR_MAPS_NAVIGATION;
            case 219:
                return EXPLORE_THIS_AREA;
            case FtpReply.REPLY_220_SERVICE_READY /* 220 */:
                return AUTO_DESIGN_LIBRARY;
            case FtpReply.REPLY_221_CLOSING_CONTROL_CONNECTION /* 221 */:
                return UGC_REACTION;
            case 222:
                return SETTINGS_PAGE;
            case 223:
                return UGC_EXPERIMENT_ONLY;
            case 224:
                return RAW_GNSS_LOGGING;
            case 225:
                return UGC_PLACE_QA;
            case FtpReply.REPLY_226_CLOSING_DATA_CONNECTION /* 226 */:
                return VEHICLE_SETTINGS;
            case FtpReply.REPLY_227_ENTERING_PASSIVE_MODE /* 227 */:
                return UGC_LOCAL_GUIDE;
            case 228:
                return FACTUAL_UGC;
            case FatDirectoryEntry.ENTRY_DELETED /* 229 */:
                return UGC_SUBJECTIVE;
            case FtpReply.REPLY_230_USER_LOGGED_IN /* 230 */:
                return GROWTH_KIT;
            case 231:
                return PLACESHEET_INFRASTRUCTURE;
            case 232:
                return PLACESHEET2;
            case 233:
                return VIDEO_PLAYBACK;
            case 234:
                return ROUTING_FEEDBACK;
            case 235:
                return UGC_MIDTRIP;
            case 236:
                return MAP_ADS;
            case 237:
                return MAP_CORE;
            case 238:
                return LIGHTBOX;
            case 239:
                return XUIKIT;
            case PsExtractor.VIDEO_STREAM_MASK /* 240 */:
                return PHENOTYPE;
            case 241:
                return UGC_REVIEWS;
            case 242:
                return DIRECTIONS_FRAMEWORK;
            case 243:
                return DRIVING_DIRECTIONS;
            case 244:
                return TRANSIT_DIRECTIONS;
            case 245:
                return MAP_CORE_GEO_CONSUMER;
            case 246:
                return PHENOTYPE_MIGRATION;
            case 247:
                return NAVIGATION2;
            case 248:
                return UGC_MODERATION;
            case 249:
                return PHENOTYPE_EXPERIMENT_IDS;
            case 250:
                return SHARING2;
            case 251:
                return NOTIFICATIONS2;
            case 252:
                return UGC_CSL_AAPN;
            case 253:
                return EXPLORE_ALONG_ROUTE;
            case 254:
                return NAVIGATION_CAMERA;
            case 255:
                return UGC_POST;
            case 256:
                return GMSCORE_FREE_STATS;
            case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_REMOVED /* 258 */:
                return INFERRED_DIRECTIONS;
            case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED /* 259 */:
                return IMAGERY_VIEWER2;
            case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED /* 260 */:
                return OVERSIZE_UI;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.dX;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.dX);
    }
}
