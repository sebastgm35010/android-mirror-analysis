package com.mapbox.search.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.caverock.androidsvg.SVGParser;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.api.geocoding.v6.models.V6Worldview;
import com.umeng.analytics.pro.ay;
import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.search.common.IsoCountryCode, reason: from toString */
/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/mapbox/search/common/IsoCountryCode;", "Landroid/os/Parcelable;", "code", "", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "mapbox-search-android-common-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Country implements Parcelable {

    @NotNull
    private final String code;

    @NotNull
    public static final Parcelable.Creator<Country> CREATOR = new Creator();

    @JvmField
    @NotNull
    public static final Country AFGHANISTAN = new Country("af");

    @JvmField
    @NotNull
    public static final Country ALAND_ISLANDS = new Country("ax");

    @JvmField
    @NotNull
    public static final Country ALBANIA = new Country("al");

    @JvmField
    @NotNull
    public static final Country ALGERIA = new Country("dz");

    @JvmField
    @NotNull
    public static final Country AMERICAN_SAMOA = new Country("as");

    @JvmField
    @NotNull
    public static final Country ANDORRA = new Country(bc.aC);

    @JvmField
    @NotNull
    public static final Country ANGOLA = new Country("ao");

    @JvmField
    @NotNull
    public static final Country ANGUILLA = new Country("ai");

    @JvmField
    @NotNull
    public static final Country ANTARCTICA = new Country("aq");

    @JvmField
    @NotNull
    public static final Country ANTIGUA_AND_BARBUDA = new Country("ag");

    @JvmField
    @NotNull
    public static final Country ARGENTINA = new Country(V6Worldview.ARGENTINA);

    @JvmField
    @NotNull
    public static final Country ARMENIA = new Country("am");

    @JvmField
    @NotNull
    public static final Country ARUBA = new Country("aw");

    @JvmField
    @NotNull
    public static final Country AUSTRALIA = new Country("au");

    @JvmField
    @NotNull
    public static final Country AUSTRIA = new Country("at");

    @JvmField
    @NotNull
    public static final Country AZERBAIJAN = new Country("az");

    @JvmField
    @NotNull
    public static final Country BAHAMAS = new Country("bs");

    @JvmField
    @NotNull
    public static final Country BAHRAIN = new Country("bh");

    @JvmField
    @NotNull
    public static final Country BANGLADESH = new Country("bd");

    @JvmField
    @NotNull
    public static final Country BARBADOS = new Country("bb");

    @JvmField
    @NotNull
    public static final Country BELARUS = new Country("by");

    @JvmField
    @NotNull
    public static final Country BELGIUM = new Country("be");

    @JvmField
    @NotNull
    public static final Country BELIZE = new Country("bz");

    @JvmField
    @NotNull
    public static final Country BENIN = new Country("bj");

    @JvmField
    @NotNull
    public static final Country BERMUDA = new Country("bm");

    @JvmField
    @NotNull
    public static final Country BHUTAN = new Country("bt");

    @JvmField
    @NotNull
    public static final Country BOLIVIA = new Country("bo");

    @JvmField
    @NotNull
    public static final Country BOSNIA_AND_HERZEGOVINA = new Country("ba");

    @JvmField
    @NotNull
    public static final Country BOTSWANA = new Country("bw");

    @JvmField
    @NotNull
    public static final Country BOUVET_ISLAND = new Country("bv");

    @JvmField
    @NotNull
    public static final Country BRAZIL = new Country(TtmlNode.TAG_BR);

    @JvmField
    @NotNull
    public static final Country BRITISH_INDIAN_OCEAN_TERRITORY = new Country("io");

    @JvmField
    @NotNull
    public static final Country BRITISH_VIRGIN_ISLANDS = new Country("vg");

    @JvmField
    @NotNull
    public static final Country BRUNEI = new Country("bn");

    @JvmField
    @NotNull
    public static final Country BULGARIA = new Country("bg");

    @JvmField
    @NotNull
    public static final Country BURKINA_FASO = new Country("bf");

    @JvmField
    @NotNull
    public static final Country BURUNDI = new Country("bi");

    @JvmField
    @NotNull
    public static final Country CAMBODIA = new Country("kh");

    @JvmField
    @NotNull
    public static final Country CAMEROON = new Country("cm");

    @JvmField
    @NotNull
    public static final Country CANADA = new Country("ca");

    @JvmField
    @NotNull
    public static final Country CAPE_VERDE = new Country("cv");

    @JvmField
    @NotNull
    public static final Country CARIBBEAN_NETHERLANDS = new Country("bq");

    @JvmField
    @NotNull
    public static final Country CAYMAN_ISLANDS = new Country("ky");

    @JvmField
    @NotNull
    public static final Country CENTRAL_AFRICAN_REPUBLIC = new Country("cf");

    @JvmField
    @NotNull
    public static final Country CHAD = new Country("td");

    @JvmField
    @NotNull
    public static final Country CHILE = new Country("cl");

    @JvmField
    @NotNull
    public static final Country CHINA = new Country(V6Worldview.CHINA);

    @JvmField
    @NotNull
    public static final Country CHRISTMAS_ISLAND = new Country("cx");

    @JvmField
    @NotNull
    public static final Country COCOS_ISLANDS = new Country(a.f46617a);

    @JvmField
    @NotNull
    public static final Country COLOMBIA = new Country("co");

    @JvmField
    @NotNull
    public static final Country COMOROS = new Country("km");

    @JvmField
    @NotNull
    public static final Country CONGO_BRAZZAVILLE = new Country("cg");

    @JvmField
    @NotNull
    public static final Country CONGO_KINSHASA = new Country("cd");

    @JvmField
    @NotNull
    public static final Country COOK_ISLANDS = new Country("ck");

    @JvmField
    @NotNull
    public static final Country COSTA_RICA = new Country("cr");

    @JvmField
    @NotNull
    public static final Country COTE_DIVOIRE = new Country("ci");

    @JvmField
    @NotNull
    public static final Country CROATIA = new Country("hr");

    @JvmField
    @NotNull
    public static final Country CUBA = new Country("cu");

    @JvmField
    @NotNull
    public static final Country CURACAO = new Country("cw");

    @JvmField
    @NotNull
    public static final Country CYPRUS = new Country("cy");

    @JvmField
    @NotNull
    public static final Country CZECHIA = new Country("cz");

    @JvmField
    @NotNull
    public static final Country DENMARK = new Country(bc.bx);

    @JvmField
    @NotNull
    public static final Country DJIBOUTI = new Country("dj");

    @JvmField
    @NotNull
    public static final Country DOMINICA = new Country("dm");

    @JvmField
    @NotNull
    public static final Country DOMINICAN_REPUBLIC = new Country("do");

    @JvmField
    @NotNull
    public static final Country ECUADOR = new Country("ec");

    @JvmField
    @NotNull
    public static final Country EGYPT = new Country("eg");

    @JvmField
    @NotNull
    public static final Country EL_SALVADOR = new Country("sv");

    @JvmField
    @NotNull
    public static final Country EQUATORIAL_GUINEA = new Country("gq");

    @JvmField
    @NotNull
    public static final Country ERITREA = new Country("er");

    @JvmField
    @NotNull
    public static final Country ESTONIA = new Country("ee");

    @JvmField
    @NotNull
    public static final Country ETHIOPIA = new Country("et");

    @JvmField
    @NotNull
    public static final Country FALKLAND_ISLANDS_ = new Country("fk");

    @JvmField
    @NotNull
    public static final Country FAROE_ISLANDS = new Country("fo");

    @JvmField
    @NotNull
    public static final Country FIJI = new Country("fj");

    @JvmField
    @NotNull
    public static final Country FINLAND = new Country("fi");

    @JvmField
    @NotNull
    public static final Country FRANCE = new Country("fr");

    @JvmField
    @NotNull
    public static final Country FRENCH_GUIANA = new Country("gf");

    @JvmField
    @NotNull
    public static final Country FRENCH_POLYNESIA = new Country("pf");

    @JvmField
    @NotNull
    public static final Country FRENCH_SOUTHERN_TERRITORIES = new Country("tf");

    @JvmField
    @NotNull
    public static final Country GABON = new Country("ga");

    @JvmField
    @NotNull
    public static final Country GAMBIA = new Country("gm");

    @JvmField
    @NotNull
    public static final Country GEORGIA = new Country("ge");

    @JvmField
    @NotNull
    public static final Country GERMANY = new Country("de");

    @JvmField
    @NotNull
    public static final Country GHANA = new Country("gh");

    @JvmField
    @NotNull
    public static final Country GIBRALTAR = new Country("gi");

    @JvmField
    @NotNull
    public static final Country GREECE = new Country("gr");

    @JvmField
    @NotNull
    public static final Country GREENLAND = new Country("gl");

    @JvmField
    @NotNull
    public static final Country GRENADA = new Country("gd");

    @JvmField
    @NotNull
    public static final Country GUADELOUPE = new Country("gp");

    @JvmField
    @NotNull
    public static final Country GUAM = new Country("gu");

    @JvmField
    @NotNull
    public static final Country GUATEMALA = new Country("gt");

    @JvmField
    @NotNull
    public static final Country GUERNSEY = new Country("gg");

    @JvmField
    @NotNull
    public static final Country GUINEA = new Country("gn");

    @JvmField
    @NotNull
    public static final Country GUINEA_BISSAU = new Country("gw");

    @JvmField
    @NotNull
    public static final Country GUYANA = new Country("gy");

    @JvmField
    @NotNull
    public static final Country HAITI = new Country("ht");

    @JvmField
    @NotNull
    public static final Country HEARD_AND_MCDONALD_ISLANDS = new Country("hm");

    @JvmField
    @NotNull
    public static final Country HONDURAS = new Country("hn");

    @JvmField
    @NotNull
    public static final Country HONG_KONG = new Country("hk");

    @JvmField
    @NotNull
    public static final Country HUNGARY = new Country("hu");

    @JvmField
    @NotNull
    public static final Country ICELAND = new Country(bc.ae);

    @JvmField
    @NotNull
    public static final Country INDIA = new Country(V6Worldview.INDIA);

    @JvmField
    @NotNull
    public static final Country INDONESIA = new Country("id");

    @JvmField
    @NotNull
    public static final Country IRAN = new Country("ir");

    @JvmField
    @NotNull
    public static final Country IRAQ = new Country("iq");

    @JvmField
    @NotNull
    public static final Country IRELAND = new Country("ie");

    @JvmField
    @NotNull
    public static final Country ISLE_OF_MAN = new Country("im");

    @JvmField
    @NotNull
    public static final Country ISRAEL = new Country("il");

    @JvmField
    @NotNull
    public static final Country ITALY = new Country("it");

    @JvmField
    @NotNull
    public static final Country JAMAICA = new Country("jm");

    @JvmField
    @NotNull
    public static final Country JAPAN = new Country(V6Worldview.JAPAN);

    @JvmField
    @NotNull
    public static final Country JERSEY = new Country("je");

    @JvmField
    @NotNull
    public static final Country JORDAN = new Country("jo");

    @JvmField
    @NotNull
    public static final Country KAZAKHSTAN = new Country("kz");

    @JvmField
    @NotNull
    public static final Country KENYA = new Country("ke");

    @JvmField
    @NotNull
    public static final Country KIRIBATI = new Country("ki");

    @JvmField
    @NotNull
    public static final Country KUWAIT = new Country("kw");

    @JvmField
    @NotNull
    public static final Country KYRGYZSTAN = new Country("kg");

    @JvmField
    @NotNull
    public static final Country LAOS = new Country("la");

    @JvmField
    @NotNull
    public static final Country LATVIA = new Country("lv");

    @JvmField
    @NotNull
    public static final Country LEBANON = new Country("lb");

    @JvmField
    @NotNull
    public static final Country LESOTHO = new Country("ls");

    @JvmField
    @NotNull
    public static final Country LIBERIA = new Country("lr");

    @JvmField
    @NotNull
    public static final Country LIBYA = new Country("ly");

    @JvmField
    @NotNull
    public static final Country LIECHTENSTEIN = new Country("li");

    @JvmField
    @NotNull
    public static final Country LITHUANIA = new Country("lt");

    @JvmField
    @NotNull
    public static final Country LUXEMBOURG = new Country("lu");

    @JvmField
    @NotNull
    public static final Country MACAU = new Country("mo");

    @JvmField
    @NotNull
    public static final Country MACEDONIA = new Country("mk");

    @JvmField
    @NotNull
    public static final Country MADAGASCAR = new Country("mg");

    @JvmField
    @NotNull
    public static final Country MALAWI = new Country("mw");

    @JvmField
    @NotNull
    public static final Country MALAYSIA = new Country("my");

    @JvmField
    @NotNull
    public static final Country MALDIVES = new Country("mv");

    @JvmField
    @NotNull
    public static final Country MALI = new Country("ml");

    @JvmField
    @NotNull
    public static final Country MALTA = new Country("mt");

    @JvmField
    @NotNull
    public static final Country MARSHALL_ISLANDS = new Country("mh");

    @JvmField
    @NotNull
    public static final Country MARTINIQUE = new Country("mq");

    @JvmField
    @NotNull
    public static final Country MAURITANIA = new Country("mr");

    @JvmField
    @NotNull
    public static final Country MAURITIUS = new Country("mu");

    @JvmField
    @NotNull
    public static final Country MAYOTTE = new Country("yt");

    @JvmField
    @NotNull
    public static final Country MEXICO = new Country("mx");

    @JvmField
    @NotNull
    public static final Country MICRONESIA = new Country("fm");

    @JvmField
    @NotNull
    public static final Country MOLDOVA = new Country("md");

    @JvmField
    @NotNull
    public static final Country MONACO = new Country(bc.A);

    @JvmField
    @NotNull
    public static final Country MONGOLIA = new Country("mn");

    @JvmField
    @NotNull
    public static final Country MONTENEGRO = new Country("me");

    @JvmField
    @NotNull
    public static final Country MONTSERRAT = new Country("ms");

    @JvmField
    @NotNull
    public static final Country MOROCCO = new Country(V6Worldview.MOROCCO);

    @JvmField
    @NotNull
    public static final Country MOZAMBIQUE = new Country("mz");

    @JvmField
    @NotNull
    public static final Country MYANMAR = new Country("mm");

    @JvmField
    @NotNull
    public static final Country NAMIBIA = new Country("na");

    @JvmField
    @NotNull
    public static final Country NAURU = new Country("nr");

    @JvmField
    @NotNull
    public static final Country NEPAL = new Country("np");

    @JvmField
    @NotNull
    public static final Country NETHERLANDS = new Country("nl");

    @JvmField
    @NotNull
    public static final Country NEW_CALEDONIA = new Country("nc");

    @JvmField
    @NotNull
    public static final Country NEW_ZEALAND = new Country("nz");

    @JvmField
    @NotNull
    public static final Country NICARAGUA = new Country("ni");

    @JvmField
    @NotNull
    public static final Country NIGER = new Country("ne");

    @JvmField
    @NotNull
    public static final Country NIGERIA = new Country("ng");

    @JvmField
    @NotNull
    public static final Country NIUE = new Country("nu");

    @JvmField
    @NotNull
    public static final Country NORFOLK_ISLAND = new Country("nf");

    @JvmField
    @NotNull
    public static final Country NORTHERN_MARIANA_ISLANDS = new Country("mp");

    @JvmField
    @NotNull
    public static final Country NORTH_KOREA = new Country("kp");

    @JvmField
    @NotNull
    public static final Country NORWAY = new Country(SVGParser.XML_STYLESHEET_ATTR_ALTERNATE_NO);

    @JvmField
    @NotNull
    public static final Country OMAN = new Country("om");

    @JvmField
    @NotNull
    public static final Country PAKISTAN = new Country(f.S);

    @JvmField
    @NotNull
    public static final Country PALAU = new Country("pw");

    @JvmField
    @NotNull
    public static final Country PALESTINE = new Country("ps");

    @JvmField
    @NotNull
    public static final Country PANAMA = new Country("pa");

    @JvmField
    @NotNull
    public static final Country PAPUA_NEW_GUINEA = new Country(bc.aG);

    @JvmField
    @NotNull
    public static final Country PARAGUAY = new Country("py");

    @JvmField
    @NotNull
    public static final Country PERU = new Country("pe");

    @JvmField
    @NotNull
    public static final Country PHILIPPINES = new Country("ph");

    @JvmField
    @NotNull
    public static final Country PITCAIRN_ISLANDS = new Country("pn");

    @JvmField
    @NotNull
    public static final Country POLAND = new Country(bc.aF);

    @JvmField
    @NotNull
    public static final Country PORTUGAL = new Country("pt");

    @JvmField
    @NotNull
    public static final Country PUERTO_RICO = new Country("pr");

    @JvmField
    @NotNull
    public static final Country QATAR = new Country("qa");

    @JvmField
    @NotNull
    public static final Country REUNION = new Country("re");

    @JvmField
    @NotNull
    public static final Country ROMANIA = new Country("ro");

    @JvmField
    @NotNull
    public static final Country RUSSIA = new Country(V6Worldview.RUSSIA);

    @JvmField
    @NotNull
    public static final Country RWANDA = new Country("rw");

    @JvmField
    @NotNull
    public static final Country SAMOA = new Country("ws");

    @JvmField
    @NotNull
    public static final Country SAN_MARINO = new Country("sm");

    @JvmField
    @NotNull
    public static final Country SAO_TOME_AND_PRINCIPE = new Country("st");

    @JvmField
    @NotNull
    public static final Country SAUDI_ARABIA = new Country("sa");

    @JvmField
    @NotNull
    public static final Country SENEGAL = new Country("sn");

    @JvmField
    @NotNull
    public static final Country SERBIA = new Country("rs");

    @JvmField
    @NotNull
    public static final Country SEYCHELLES = new Country("sc");

    @JvmField
    @NotNull
    public static final Country SIERRA_LEONE = new Country("sl");

    @JvmField
    @NotNull
    public static final Country SINGAPORE = new Country("sg");

    @JvmField
    @NotNull
    public static final Country SINT_MAARTEN = new Country("sx");

    @JvmField
    @NotNull
    public static final Country SLOVAKIA = new Country("sk");

    @JvmField
    @NotNull
    public static final Country SLOVENIA = new Country("si");

    @JvmField
    @NotNull
    public static final Country SOLOMON_ISLANDS = new Country("sb");

    @JvmField
    @NotNull
    public static final Country SOMALIA = new Country("so");

    @JvmField
    @NotNull
    public static final Country SOUTH_AFRICA = new Country("za");

    @JvmField
    @NotNull
    public static final Country SOUTH_GEORGIA_AND_SOUTH_SANDWICH_ISLANDS = new Country("gs");

    @JvmField
    @NotNull
    public static final Country SOUTH_KOREA = new Country("kr");

    @JvmField
    @NotNull
    public static final Country SOUTH_SUDAN = new Country("ss");

    @JvmField
    @NotNull
    public static final Country SPAIN = new Country("es");

    @JvmField
    @NotNull
    public static final Country SRI_LANKA = new Country("lk");

    @JvmField
    @NotNull
    public static final Country ST_BARTHELEMY = new Country(ay.f46003t);

    @JvmField
    @NotNull
    public static final Country ST_HELENA = new Country("sh");

    @JvmField
    @NotNull
    public static final Country ST_KITTS_AND_NEVIS = new Country("kn");

    @JvmField
    @NotNull
    public static final Country ST_LUCIA = new Country("lc");

    @JvmField
    @NotNull
    public static final Country ST_MARTIN = new Country("mf");

    @JvmField
    @NotNull
    public static final Country ST_PIERRE_AND_MIQUELON = new Country("pm");

    @JvmField
    @NotNull
    public static final Country ST_VINCENT_AND_GRENADINES = new Country("vc");

    @JvmField
    @NotNull
    public static final Country SUDAN = new Country("sd");

    @JvmField
    @NotNull
    public static final Country SURINAME = new Country("sr");

    @JvmField
    @NotNull
    public static final Country SVALBARD_AND_JAN_MAYEN = new Country("sj");

    @JvmField
    @NotNull
    public static final Country SWAZILAND = new Country("sz");

    @JvmField
    @NotNull
    public static final Country SWEDEN = new Country("se");

    @JvmField
    @NotNull
    public static final Country SWITZERLAND = new Country("ch");

    @JvmField
    @NotNull
    public static final Country SYRIA = new Country("sy");

    @JvmField
    @NotNull
    public static final Country TAIWAN = new Country("tw");

    @JvmField
    @NotNull
    public static final Country TAJIKISTAN = new Country("tj");

    @JvmField
    @NotNull
    public static final Country TANZANIA = new Country("tz");

    @JvmField
    @NotNull
    public static final Country THAILAND = new Country("th");

    @JvmField
    @NotNull
    public static final Country TIMOR_LESTE = new Country("tl");

    @JvmField
    @NotNull
    public static final Country TOGO = new Country("tg");

    @JvmField
    @NotNull
    public static final Country TOKELAU = new Country("tk");

    @JvmField
    @NotNull
    public static final Country TONGA = new Country(TypedValues.TransitionType.S_TO);

    @JvmField
    @NotNull
    public static final Country TRINIDAD_AND_TOBAGO = new Country(TtmlNode.TAG_TT);

    @JvmField
    @NotNull
    public static final Country TUNISIA = new Country("tn");

    @JvmField
    @NotNull
    public static final Country TURKEY = new Country(V6Worldview.TURKEY);

    @JvmField
    @NotNull
    public static final Country TURKMENISTAN = new Country("tm");

    @JvmField
    @NotNull
    public static final Country TURKS_AND_CAICOS_ISLANDS = new Country("tc");

    @JvmField
    @NotNull
    public static final Country TUVALU = new Country("tv");

    @JvmField
    @NotNull
    public static final Country UGANDA = new Country("ug");

    @JvmField
    @NotNull
    public static final Country UKRAINE = new Country(ay.f45987d);

    @JvmField
    @NotNull
    public static final Country UNITED_ARAB_EMIRATES = new Country("ae");

    @JvmField
    @NotNull
    public static final Country UNITED_KINGDOM = new Country("gb");

    @JvmField
    @NotNull
    public static final Country UNITED_STATES = new Country(V6Worldview.USA);

    @JvmField
    @NotNull
    public static final Country URUGUAY = new Country("uy");

    @JvmField
    @NotNull
    public static final Country US_OUTLYING_ISLANDS = new Country("um");

    @JvmField
    @NotNull
    public static final Country US_VIRGIN_ISLANDS = new Country("vi");

    @JvmField
    @NotNull
    public static final Country UZBEKISTAN = new Country("uz");

    @JvmField
    @NotNull
    public static final Country VANUATU = new Country("vu");

    @JvmField
    @NotNull
    public static final Country VATICAN_CITY = new Country("va");

    @JvmField
    @NotNull
    public static final Country VENEZUELA = new Country("ve");

    @JvmField
    @NotNull
    public static final Country VIETNAM = new Country("vn");

    @JvmField
    @NotNull
    public static final Country WALLIS_AND_FUTUNA = new Country("wf");

    @JvmField
    @NotNull
    public static final Country WESTERN_SAHARA = new Country("eh");

    @JvmField
    @NotNull
    public static final Country YEMEN = new Country("ye");

    @JvmField
    @NotNull
    public static final Country ZAMBIA = new Country("zm");

    @JvmField
    @NotNull
    public static final Country ZIMBABWE = new Country("zw");

    /* JADX INFO: renamed from: com.mapbox.search.common.IsoCountryCode$Creator */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Country> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Country createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new Country(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Country[] newArray(int i7) {
            return new Country[i7];
        }
    }

    public Country(@NotNull String code) {
        Intrinsics.j(code, "code");
        this.code = code;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(Country.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.code, ((Country) other).code);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.common.IsoCountryCode");
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    public int hashCode() {
        return this.code.hashCode();
    }

    @NotNull
    public String toString() {
        return "Country(code='" + this.code + "')";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.code);
    }
}
