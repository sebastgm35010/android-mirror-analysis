package com.google.android.libraries.navigation.internal.aau;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aeg.am;
import com.google.android.libraries.navigation.internal.aeg.an;
import com.google.android.libraries.navigation.internal.aeg.aq;
import com.google.android.libraries.navigation.internal.aeg.as;
import com.google.android.libraries.navigation.internal.aeg.au;
import com.google.android.libraries.navigation.internal.aeg.aw;
import com.google.android.libraries.navigation.internal.aeg.ay;
import com.google.android.libraries.navigation.internal.aeg.ba;
import com.google.android.libraries.navigation.internal.aeg.bc;
import com.google.android.libraries.navigation.internal.aeg.bd;
import com.google.android.libraries.navigation.internal.aeg.bg;
import com.google.android.libraries.navigation.internal.aeg.bi;
import com.google.android.libraries.navigation.internal.aeg.bk;
import com.google.android.libraries.navigation.internal.aeg.bm;
import com.google.android.libraries.navigation.internal.aeg.bo;
import com.google.android.libraries.navigation.internal.aeg.br;
import com.google.android.libraries.navigation.internal.aeg.bs;
import com.google.android.libraries.navigation.internal.aeg.bv;
import com.google.android.libraries.navigation.internal.aeg.bw;
import com.google.android.libraries.navigation.internal.aeg.bx;
import com.google.android.libraries.navigation.internal.aeg.ca;
import com.google.android.libraries.navigation.internal.aeg.cc;
import com.google.android.libraries.navigation.internal.aeg.ce;
import com.google.android.libraries.navigation.internal.aeg.cg;
import com.google.android.libraries.navigation.internal.aeg.cj;
import com.google.android.libraries.navigation.internal.aeg.ck;
import com.google.android.libraries.navigation.internal.aeg.cl;
import com.google.android.libraries.navigation.internal.aeg.m;
import com.google.android.libraries.navigation.internal.aeg.n;
import com.google.android.libraries.navigation.internal.aeg.z;
import com.google.maps.android.BuildConfig;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class l {
    @NonNull
    public static String a(@Nullable z zVar) {
        return zVar == null ? BuildConfig.TRAVIS : aj.f(zVar).a(EasyDriveProp.LAT, k.c(zVar.f18103c)).a(EasyDriveProp.LIT, k.c(zVar.f18104d)).toString();
    }

    @NonNull
    public static void b(@Nullable bx bxVar) {
        String string;
        if (bxVar == null) {
            return;
        }
        aj ajVarF = aj.f(bxVar);
        if ((bxVar.f17860b & 1) != 0) {
            ajVarF.g("pano_id", bxVar.f17861c);
        }
        if ((bxVar.f17860b & 2) != 0) {
            z zVar = bxVar.f17862d;
            if (zVar == null) {
                zVar = z.f18100a;
            }
            ajVarF.g("lat_lon", a(zVar));
        }
        if ((bxVar.f17860b & 4) != 0) {
            ajVarF.c("search_radius_meters", bxVar.f17863e);
        }
        if ((bxVar.f17860b & 8) != 0) {
            bm bmVarB = bm.b(bxVar.f17864f);
            if (bmVarB == null) {
                bmVarB = bm.UNKNOWN_SEARCH_FILTER;
            }
            ajVarF.g("search_filter", bmVarB);
        }
        if ((bxVar.f17860b & 16) != 0) {
            ajVarF.c("link_skip", bxVar.f17865g);
        }
        int i7 = bxVar.f17860b & 32;
        String string2 = BuildConfig.TRAVIS;
        if (i7 != 0) {
            bi biVar = bxVar.f17866h;
            if (biVar == null) {
                biVar = bi.f17812a;
            }
            if (biVar == null) {
                string = BuildConfig.TRAVIS;
            } else {
                aj ajVarF2 = aj.f(biVar);
                if ((biVar.f17814b & 1) != 0) {
                    ajVarF2.e("needs_link_street_range", biVar.f17815c);
                }
                if ((biVar.f17814b & 2) != 0) {
                    ajVarF2.e("fetch_depth_map", biVar.f17816d);
                }
                if ((biVar.f17814b & 4) != 0) {
                    ajVarF2.e("fetch_pano_map", biVar.f17817e);
                }
                string = ajVarF2.toString();
            }
            ajVarF.g("Metadata", string);
        }
        if ((bxVar.f17860b & 64) != 0) {
            bo boVar = bxVar.f17867i;
            if (boVar == null) {
                boVar = bo.f17828a;
            }
            ajVarF.g("SuperTile", boVar);
        }
        if ((bxVar.f17860b & 128) != 0) {
            bw bwVar = bxVar.f17868j;
            if (bwVar == null) {
                bwVar = bw.f17850a;
            }
            if (bwVar != null) {
                aj ajVarF3 = aj.f(bwVar);
                n nVar = bwVar.f17853c;
                if (nVar == null) {
                    nVar = n.f18059a;
                }
                if (nVar != null) {
                    aj ajVarF4 = aj.f(nVar);
                    if ((nVar.f18061b & 1) != 0) {
                        ajVarF4.c("max_image_width", nVar.f18062c);
                    }
                    if ((nVar.f18061b & 2) != 0) {
                        ajVarF4.c("max_image_height", nVar.f18063d);
                    }
                    if ((nVar.f18061b & 4) != 0) {
                        ajVarF4.c("available_image_memory", nVar.f18064e);
                    }
                    for (int i8 = 0; i8 < nVar.f18065f.size(); i8++) {
                        String strB = com.google.android.libraries.navigation.internal.b.b.b(i8, "preferred_image_format$");
                        m mVarB = m.b(nVar.f18065f.d(i8));
                        if (mVarB == null) {
                            mVarB = m.PNG;
                        }
                        ajVarF4.g(strB, mVarB);
                    }
                    if ((nVar.f18061b & 8) != 0) {
                        ajVarF4.e("html_body_only", nVar.f18066g);
                    }
                    if ((nVar.f18061b & 16) != 0) {
                        ajVarF4.e("embed_images", nVar.f18067h);
                    }
                    string2 = ajVarF4.toString();
                }
                ajVarF3.g("client_capabilities", string2);
                aj ajVarC = ajVarF3.c("tile_size", bwVar.f17854d).c("zoom", bwVar.f17855e);
                for (int i9 = 0; i9 < bwVar.f17856f.size(); i9++) {
                    bv bvVar = (bv) bwVar.f17856f.get(i9);
                    aj ajVarC2 = aj.f(bvVar).c("tile_xindex", bvVar.f17846c).c("tile_yindex", bvVar.f17847d);
                    if ((bvVar.f17845b & 4) != 0) {
                        bg bgVarB = bg.b(bvVar.f17848e);
                        if (bgVarB == null) {
                            bgVarB = bg.FRONT;
                        }
                        ajVarC2.g("face", bgVarB);
                    }
                    ajVarC.g(com.google.android.libraries.navigation.internal.b.b.b(i9, "Index$"), ajVarC2.toString());
                }
                string2 = ajVarC.toString();
            }
            ajVarF.g("Tiles", string2);
        }
        if ((bxVar.f17860b & 256) != 0) {
            bs bsVar = bxVar.f17869k;
            if (bsVar == null) {
                bsVar = bs.f17836a;
            }
            aj ajVarC3 = aj.f(bsVar).c("width", bsVar.f17839c).c("height", bsVar.f17840d);
            if ((bsVar.f17838b & 4) != 0) {
                br brVarB = br.b(bsVar.f17841e);
                if (brVarB == null) {
                    brVarB = br.DEFAULT_THUMBNAIL;
                }
                ajVarC3.g("thumbnail_type", brVarB);
            }
            ajVarF.g("Thumbnail", ajVarC3.toString());
        }
        if ((bxVar.f17860b & 512) != 0) {
            ajVarF.e("request_signature", bxVar.f17870l);
        }
        if ((bxVar.f17860b & 1024) != 0) {
            ajVarF.e("is_prefetch", bxVar.f17871m);
        }
        if ((bxVar.f17860b & 2048) != 0) {
            ajVarF.e("client_side_throttling_supported", bxVar.f17872n);
        }
        if ((bxVar.f17860b & 4096) != 0) {
            ajVarF.c("cbk_version", bxVar.f17873o);
        }
        for (int i10 = 0; i10 < bxVar.f17874p.size(); i10++) {
            String strB2 = com.google.android.libraries.navigation.internal.b.b.b(i10, "renderer$");
            bk bkVarB = bk.b(bxVar.f17874p.d(i10));
            if (bkVarB == null) {
                bkVarB = bk.SPHERICAL;
            }
            ajVarF.g(strB2, bkVarB);
        }
        ajVarF.toString();
    }

    @NonNull
    public static void c(@Nullable cl clVar) {
        String string;
        String string2;
        String string3;
        String string4;
        if (clVar == null) {
            return;
        }
        aj ajVarF = aj.f(clVar);
        if ((clVar.f17923b & 1) != 0) {
            ajVarF.g("pano_id", clVar.f17924c);
        }
        int i7 = clVar.f17923b & 2;
        String string5 = BuildConfig.TRAVIS;
        if (i7 != 0) {
            bd bdVar = clVar.f17925d;
            if (bdVar == null) {
                bdVar = bd.f17794a;
            }
            if (bdVar == null) {
                string4 = BuildConfig.TRAVIS;
            } else {
                aj ajVarF2 = aj.f(bdVar);
                aq aqVar = bdVar.f17797c;
                if (aqVar == null) {
                    aqVar = aq.f17734a;
                }
                if (aqVar == null) {
                    string = BuildConfig.TRAVIS;
                } else {
                    aj ajVarF3 = aj.f(aqVar);
                    ajVarF3.g("pano_id", aqVar.f17744j);
                    aj ajVarC = ajVarF3.c("image_width", aqVar.f17740f).c("image_height", aqVar.f17741g);
                    z zVar = aqVar.f17746l;
                    if (zVar == null) {
                        zVar = z.f18100a;
                    }
                    ajVarC.g("lat_lon", a(zVar));
                    aj ajVarC2 = ajVarC.c("max_zoom_level", aqVar.f17750p).c("radius", aqVar.f17751q);
                    if ((aqVar.f17736b & 1) != 0) {
                        ajVarC2.e("disabled", aqVar.f17737c);
                    }
                    if ((aqVar.f17736b & 2) != 0) {
                        ajVarC2.c("info_level ", aqVar.f17738d);
                    }
                    if ((aqVar.f17736b & 4) != 0) {
                        ajVarC2.c("info_value", aqVar.f17739e);
                    }
                    if ((aqVar.f17736b & 32) != 0) {
                        ajVarC2.c("tile_width", aqVar.f17742h);
                    }
                    if ((aqVar.f17736b & 64) != 0) {
                        ajVarC2.c("tile_height", aqVar.f17743i);
                    }
                    if ((aqVar.f17736b & 256) != 0) {
                        ajVarC2.c("num_zoom_levels", aqVar.f17745k);
                    }
                    if ((aqVar.f17736b & 1024) != 0) {
                        ajVarC2.g("copyright", aqVar.f17747m);
                    }
                    if ((aqVar.f17736b & 2048) != 0) {
                        ajVarC2.g("text", aqVar.f17748n);
                    }
                    if ((aqVar.f17736b & 4096) != 0) {
                        ajVarC2.g("street_range", aqVar.f17749o);
                    }
                    if ((aqVar.f17736b & 32768) != 0) {
                        as asVarB = as.b(aqVar.f17752r);
                        if (asVarB == null) {
                            asVarB = as.GOOGLE;
                        }
                        ajVarC2.g("image_source", asVarB);
                    }
                    if ((aqVar.f17736b & 65536) != 0) {
                        bc bcVarB = bc.b(aqVar.f17753s);
                        if (bcVarB == null) {
                            bcVarB = bc.OUTDOOR;
                        }
                        ajVarC2.g(com.umeng.ccg.a.f46626j, bcVarB);
                    }
                    string = ajVarC2.toString();
                }
                ajVarF2.g("DataProperties", string);
                ay ayVar = bdVar.f17798d;
                if (ayVar == null) {
                    ayVar = ay.f17773a;
                }
                if (ayVar == null) {
                    string2 = BuildConfig.TRAVIS;
                } else {
                    aj ajVarF4 = aj.f(ayVar);
                    if ((ayVar.f17775b & 1) != 0) {
                        ajVarF4.a("pano_yaw_degree", k.c(ayVar.f17776c));
                    }
                    if ((ayVar.f17775b & 2) != 0) {
                        ajVarF4.a("tilt_yaw_degree", k.c(ayVar.f17777d));
                    }
                    if ((ayVar.f17775b & 4) != 0) {
                        ajVarF4.a("tilt_pitch_degree", k.c(ayVar.f17778e));
                    }
                    if ((ayVar.f17775b & 8) != 0) {
                        ajVarF4.a("camera_pitch_degree", k.c(ayVar.f17779f));
                    }
                    if ((ayVar.f17775b & 16) != 0) {
                        ba baVarB = ba.b(ayVar.f17780g);
                        if (baVarB == null) {
                            baVarB = ba.SPHERICAL;
                        }
                        ajVarF4.g("projection_type", baVarB);
                    }
                    if ((ayVar.f17775b & 32) != 0) {
                        ajVarF4.a("horizontal_fov", k.c(ayVar.f17781h));
                    }
                    if ((ayVar.f17775b & 64) != 0) {
                        ajVarF4.a("min_visible_pitch", k.c(ayVar.f17782i));
                    }
                    if ((ayVar.f17775b & 128) != 0) {
                        ajVarF4.a("max_visible_pitch", k.c(ayVar.f17783j));
                    }
                    string2 = ajVarF4.toString();
                }
                ajVarF2.g("ProjectionProperties", string2);
                an anVar = bdVar.f17799e;
                if (anVar == null) {
                    anVar = an.f17727a;
                }
                if (anVar == null) {
                    string3 = BuildConfig.TRAVIS;
                } else {
                    aj ajVarF5 = aj.f(anVar);
                    if ((anVar.f17729b & 1) != 0) {
                        ajVarF5.a("horizon_height_fraction", k.c(anVar.f17730c));
                    }
                    if ((anVar.f17729b & 2) != 0) {
                        ajVarF5.a("annotation_height_fraction", k.c(anVar.f17731d));
                    }
                    for (int i8 = 0; i8 < anVar.f17732e.size(); i8++) {
                        am amVar = (am) anVar.f17732e.get(i8);
                        aj ajVarF6 = aj.f(amVar);
                        ajVarF6.g("pano_if", amVar.f17721d);
                        if ((amVar.f17719b & 1) != 0) {
                            ajVarF6.a("yaw_degree", k.c(amVar.f17720c));
                        }
                        if ((amVar.f17719b & 4) != 0) {
                            ajVarF6.c("road_argb", amVar.f17722e);
                        }
                        if ((amVar.f17719b & 8) != 0) {
                            ajVarF6.g("link_text", amVar.f17723f);
                        }
                        if ((amVar.f17719b & 16) != 0) {
                            ajVarF6.g("link_street_range", amVar.f17724g);
                        }
                        if ((amVar.f17719b & 32) != 0) {
                            bc bcVarB2 = bc.b(amVar.f17725h);
                            if (bcVarB2 == null) {
                                bcVarB2 = bc.OUTDOOR;
                            }
                            ajVarF6.g(com.umeng.ccg.a.f46626j, bcVarB2);
                        }
                        ajVarF5.g(com.google.android.libraries.navigation.internal.b.b.b(i8, "Link$"), ajVarF6.toString());
                    }
                    string3 = ajVarF5.toString();
                }
                ajVarF2.g("AnnotationProperties", string3);
                for (int i9 = 0; i9 < bdVar.f17800f.size(); i9++) {
                    au auVar = (au) bdVar.f17800f.get(i9);
                    aj ajVarF7 = aj.f(auVar);
                    if ((auVar.f17762b & 1) != 0) {
                        ajVarF7.g("pano_id", auVar.f17763c);
                    }
                    if ((auVar.f17762b & 2) != 0) {
                        ajVarF7.g("level_id", auVar.f17764d);
                    }
                    if ((auVar.f17762b & 4) != 0) {
                        ajVarF7.b("ordinal", auVar.f17765e);
                    }
                    if ((auVar.f17762b & 8) != 0) {
                        ajVarF7.g("text", auVar.f17766f);
                    }
                    if ((auVar.f17762b & 16) != 0) {
                        ajVarF7.g("abbreviation", auVar.f17767g);
                    }
                    ajVarF2.g(com.google.android.libraries.navigation.internal.b.b.b(i9, "Level$"), ajVarF7.toString());
                }
                if ((bdVar.f17796b & 8) != 0) {
                    aw awVar = bdVar.f17801g;
                    if (awVar == null) {
                        awVar = aw.f17768a;
                    }
                    aj ajVarF8 = aj.f(awVar);
                    if ((awVar.f17770b & 1) != 0) {
                        ajVarF8.c("#depth_map", awVar.f17771c.B().length);
                    }
                    if ((awVar.f17770b & 2) != 0) {
                        ajVarF8.c("#pano_map", awVar.f17772d.B().length);
                    }
                    ajVarF2.g(ExifInterface.TAG_MODEL, ajVarF8.toString());
                }
                string4 = ajVarF2.toString();
            }
            ajVarF.g(TtmlNode.TAG_METADATA, string4);
        }
        if ((clVar.f17923b & 4) != 0) {
            ce ceVar = clVar.f17926e;
            if (ceVar == null) {
                ceVar = ce.f17893a;
            }
            ajVarF.c("#super_tile_data", ceVar.f17895b.B().length);
        }
        if ((clVar.f17923b & 8) != 0) {
            ck ckVar = clVar.f17927f;
            if (ckVar == null) {
                ckVar = ck.f17913a;
            }
            if (ckVar != null) {
                aj ajVarC3 = aj.f(ckVar).c("zoom", ckVar.f17915b).c("num_horizontal_tiles", ckVar.f17916c).c("num_vertical_tiles", ckVar.f17917d);
                for (int i10 = 0; i10 < ckVar.f17918e.size(); i10++) {
                    cj cjVar = (cj) ckVar.f17918e.get(i10);
                    aj ajVarC4 = aj.f(cjVar).c("tile_xindex", cjVar.f17908c).c("tile_yindex", cjVar.f17909d).c("#tile_data", cjVar.f17911f.B().length);
                    if ((cjVar.f17907b & 4) != 0) {
                        ca caVarB = ca.b(cjVar.f17910e);
                        if (caVarB == null) {
                            caVarB = ca.FRONT;
                        }
                        ajVarC4.g("face", caVarB);
                    }
                    ajVarC3.g(com.google.android.libraries.navigation.internal.b.b.b(i10, "Tile$"), ajVarC4.toString());
                }
                string5 = ajVarC3.toString();
            }
            ajVarF.g("tiles", string5);
        }
        if ((clVar.f17923b & 16) != 0) {
            cg cgVar = clVar.f17928g;
            if (cgVar == null) {
                cgVar = cg.f17898a;
            }
            ajVarF.g("Thumbnail", aj.f(cgVar).c("width", cgVar.f17900b).c("height", cgVar.f17901c).c("#thumbnail_data", cgVar.f17902d.B().length).toString());
        }
        if ((clVar.f17923b & 32) != 0) {
            cc ccVar = clVar.f17929h;
            if (ccVar == null) {
                ccVar = cc.f17886a;
            }
            ajVarF.g("NavigationImage", aj.f(ccVar).c("width", ccVar.f17888b).c("height", ccVar.f17889c).c("#image_data", ccVar.f17890d.B().length).toString());
        }
        if ((clVar.f17923b & 64) != 0) {
            ajVarF.g(com.umeng.ccg.a.f46640x, clVar.f17930i);
        }
        if ((clVar.f17923b & 128) != 0) {
            ajVarF.e("throttled", clVar.f17931j);
        }
        ajVarF.toString();
    }
}
