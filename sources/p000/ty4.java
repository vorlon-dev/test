package p000;

import io.ktor.client.HttpClientKt;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.engine.okhttp.OkHttp;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.util.reflect.TypeInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.serialization.json.AbstractC2427b;
import kotlinx.serialization.json.AbstractC2429d;
import kotlinx.serialization.json.JsonNull;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ty4 {

    /* JADX INFO: renamed from: a */
    public static final ty4 f16606a = new ty4();

    /* JADX INFO: renamed from: b */
    public static final cx1 f16607b;

    /* JADX INFO: renamed from: c */
    public static final rm3 f16608c;

    static {
        cx1 cx1Var = new cx1();
        cx1Var.f3305a = HttpClientKt.HttpClient(OkHttp.INSTANCE, new xw1(cx1Var, 0));
        String country = Locale.getDefault().getCountry();
        country.getClass();
        String languageTag = Locale.getDefault().toLanguageTag();
        languageTag.getClass();
        cx1Var.f3306b = new x05(country, languageTag);
        cx1Var.f3308d = g02.f5483a;
        f16607b = cx1Var;
        f16608c = new rm3("^Cg[t|s]");
    }

    /* JADX INFO: renamed from: b */
    public static final ArrayList m10200b(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(j10.m6215t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            tr3 tr3Var = (tr3) it.next();
            arrayList.add(new tr3(tr3Var.f16463a, tr3Var.f16464b));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:701:0x086d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0123  */
    /* JADX WARN: Code duplicated, block: B:741:0x08f4  */
    /* JADX WARN: Code duplicated, block: B:792:0x08f7 A[SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static ArrayList m10201d(List list) {
        Iterator it;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Iterator it2;
        Object f44Var;
        cq2 cq2Var;
        wr3 wr3Var;
        List list2;
        String str;
        cq2 cq2Var2;
        wr3 wr3Var2;
        List list3;
        tr3 tr3Var;
        xr2 xr2Var;
        fu4 fu4Var;
        kq2 kq2Var;
        jq2 jq2Var;
        iq2 iq2Var;
        xr2 xr2Var2;
        fu4 fu4Var2;
        fu4 fu4Var3;
        cq2 cq2Var3;
        wr3 wr3Var3;
        List list4;
        tr3 tr3Var2;
        String str2;
        List list5;
        C2692q7 c2692q7;
        ge4 ge4Var;
        String strM4146a;
        C2570nn c2570nn;
        Object next;
        C2530mn c2530mn;
        dq1 dq1Var;
        tr3 tr3Var3;
        String str3;
        tr3 tr3Var4;
        C3012xq c3012xq;
        C3012xq c3012xq2;
        fj2 fj2Var;
        C3012xq c3012xq3;
        String str4;
        cq2 cq2Var4;
        wr3 wr3Var4;
        List list6;
        tr3 tr3Var5;
        String str5;
        List list7;
        tr3 tr3Var6;
        cq2 cq2Var5;
        wr3 wr3Var5;
        List list8;
        tr3 tr3Var7;
        String str6;
        ge4 ge4Var2;
        String strM4146a2;
        kq2 kq2Var2;
        jq2 jq2Var2;
        iq2 iq2Var2;
        xr2 xr2Var3;
        fu4 fu4Var4;
        fj2 fj2Var2;
        List list9;
        Object next2;
        vi2 vi2Var;
        xr2 xr2Var4;
        fu4 fu4Var5;
        Object next3;
        vi2 vi2Var2;
        xr2 xr2Var5;
        fu4 fu4Var6;
        Object od3Var;
        vi2 vi2Var3;
        dq1 dq1Var2;
        vi2 vi2Var4;
        dq1 dq1Var3;
        C3012xq c3012xq4;
        C3012xq c3012xq5;
        C2970wq c2970wq;
        C2928vq c2928vq;
        C3012xq c3012xq6;
        String str7;
        kq2 kq2Var3;
        jq2 jq2Var3;
        iq2 iq2Var3;
        xr2 xr2Var6;
        fu4 fu4Var7;
        String str8;
        dq2 dq2Var;
        cq2 cq2Var6;
        wr3 wr3Var6;
        List list10;
        tr3 tr3Var8;
        String str9;
        List list11;
        ge4 ge4Var3;
        String strM4146a3;
        C2570nn c2570nn2;
        Object next4;
        C2530mn c2530mn2;
        dq1 dq1Var4;
        tr3 tr3Var9;
        String str10;
        C3012xq c3012xq7;
        C3012xq c3012xq8;
        String str11;
        dq2 dq2Var2;
        cq2 cq2Var7;
        wr3 wr3Var7;
        List list12;
        tr3 tr3Var10;
        String str12;
        ge4 ge4Var4;
        String strM4146a4;
        fj2 fj2Var3;
        List list13;
        Object next5;
        vi2 vi2Var5;
        xr2 xr2Var7;
        fu4 fu4Var8;
        Object next6;
        vi2 vi2Var6;
        xr2 xr2Var8;
        fu4 fu4Var9;
        vi2 vi2Var7;
        dq1 dq1Var5;
        vi2 vi2Var8;
        dq1 dq1Var6;
        List list14;
        tr3 tr3Var11;
        String str13;
        tr3 tr3Var12;
        cq2 cq2Var8;
        wr3 wr3Var8;
        List list15;
        Iterator it3;
        C3012xq c3012xq9;
        String str14;
        List list16;
        tr3 tr3Var13;
        String str15;
        ge4 ge4Var5;
        String strM4146a5;
        fj2 fj2Var4;
        List list17;
        Object next7;
        vi2 vi2Var9;
        xr2 xr2Var9;
        fu4 fu4Var10;
        Object next8;
        vi2 vi2Var10;
        xr2 xr2Var10;
        fu4 fu4Var11;
        hy4 c2700qe;
        vi2 vi2Var11;
        dq1 dq1Var7;
        vi2 vi2Var12;
        dq1 dq1Var8;
        C2970wq c2970wq2;
        C2928vq c2928vq2;
        String str16;
        tr3 tr3Var14;
        String str17;
        List list18;
        tr3 tr3Var15;
        String str18;
        String str19;
        C2657pe c2657pe;
        Object objPrevious;
        String strM4146a6;
        kq2 kq2Var4;
        jq2 jq2Var4;
        iq2 iq2Var4;
        xr2 xr2Var11;
        fu4 fu4Var12;
        fj2 fj2Var5;
        List list19;
        Object next9;
        vi2 vi2Var13;
        xr2 xr2Var12;
        fu4 fu4Var13;
        Object next10;
        hy4 od3Var2;
        vi2 vi2Var14;
        xr2 xr2Var13;
        vi2 vi2Var15;
        dq1 dq1Var9;
        vi2 vi2Var16;
        dq1 dq1Var10;
        C2970wq c2970wq3;
        C2928vq c2928vq3;
        String str20;
        kq2 kq2Var5;
        jq2 jq2Var5;
        iq2 iq2Var5;
        xr2 xr2Var14;
        fu4 fu4Var14;
        String str21;
        List list20;
        tr3 tr3Var16;
        String str22;
        ArrayList arrayList4;
        Integer numM10606T0;
        ge4 ge4Var6;
        String strM4146a7;
        C2570nn c2570nn3;
        Object next11;
        C2530mn c2530mn3;
        dq1 dq1Var11;
        List list21;
        tr3 tr3Var17;
        String str23;
        List list22;
        C3012xq c3012xq10;
        ArrayList arrayList5 = new ArrayList();
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            kv3 kv3Var = (kv3) it4.next();
            oo2 oo2Var = kv3Var.f9483a;
            if (oo2Var != null) {
                List list23 = oo2Var.f12812b;
                ArrayList arrayList6 = new ArrayList();
                Iterator it5 = list23.iterator();
                while (it5.hasNext()) {
                    uq2 uq2Var = ((jo2) it5.next()).f8588a;
                    if (uq2Var != null) {
                        arrayList6.add(uq2Var);
                    }
                }
                ArrayList arrayList7 = new ArrayList();
                Iterator it6 = arrayList6.iterator();
                while (it6.hasNext()) {
                    uq2 uq2Var2 = (uq2) it6.next();
                    en3.Companion.getClass();
                    uq2Var2.getClass();
                    xr2 xr2Var15 = uq2Var2.f17126f;
                    lq2 lq2Var = uq2Var2.f17127g;
                    he4 he4Var = uq2Var2.f17125e;
                    wr3 wr3Var9 = uq2Var2.f17121a;
                    gj2 gj2Var = uq2Var2.f17124d;
                    wr3 wr3Var10 = uq2Var2.f17122b;
                    if (uq2Var2.m10418a()) {
                        C3012xq c3012xq11 = xr2Var15.f19137c;
                        if (c3012xq11 == null || (str20 = c3012xq11.f19115b) == null || lq2Var == null || (kq2Var5 = lq2Var.f10136a) == null || (jq2Var5 = kq2Var5.f9407a) == null || (iq2Var5 = jq2Var5.f8621a) == null || (xr2Var14 = iq2Var5.f7474a) == null || (fu4Var14 = xr2Var14.f19136b) == null || (str21 = fu4Var14.f5411c) == null || (list20 = wr3Var9.f18515a) == null || (tr3Var16 = (tr3) h10.m4362D0(list20)) == null || (str22 = tr3Var16.f16463a) == null) {
                            it3 = it4;
                            it6 = it6;
                        } else {
                            if (wr3Var10 == null || (list22 = wr3Var10.f18515a) == null) {
                                it3 = it4;
                            } else {
                                it3 = it4;
                                List list24 = (List) h10.m4364F0(1, xr3.m11381d(list22));
                                if (list24 != null) {
                                    ArrayList arrayListM11380c = xr3.m11380c(list24);
                                    ArrayList arrayList8 = new ArrayList(j10.m6215t0(arrayListM11380c, 10));
                                    Iterator it7 = arrayListM11380c.iterator();
                                    while (it7.hasNext()) {
                                        tr3 tr3Var18 = (tr3) it7.next();
                                        Iterator it8 = it7;
                                        String str24 = tr3Var18.f16463a;
                                        xr2 xr2Var16 = tr3Var18.f16464b;
                                        arrayList8.add(new C2657pe(str24, (xr2Var16 == null || (c3012xq10 = xr2Var16.f19137c) == null) ? null : c3012xq10.f19115b));
                                        it7 = it8;
                                    }
                                    arrayList4 = arrayList8;
                                }
                                if (wr3Var10 != null || (list21 = wr3Var10.f18515a) == null || (tr3Var17 = (tr3) h10.m4369K0(list21)) == null || (str23 = tr3Var17.f16463a) == null) {
                                    numM10606T0 = null;
                                } else {
                                    numM10606T0 = v74.m10606T0(str23);
                                }
                                ge4Var6 = he4Var.f6576a;
                                if (ge4Var6 == null && (strM4146a7 = ge4Var6.m4146a()) != null) {
                                    List list25 = uq2Var2.f17123c;
                                    if (list25 != null) {
                                        Iterator it9 = list25.iterator();
                                        do {
                                            if (!it9.hasNext()) {
                                                next11 = null;
                                                break;
                                            }
                                            next11 = it9.next();
                                            c2530mn3 = ((C2570nn) next11).f11273a;
                                        } while (!nz1.m7903b((c2530mn3 == null || (dq1Var11 = c2530mn3.f10701a) == null) ? null : dq1Var11.f3861a, "MUSIC_EXPLICIT_BADGE"));
                                        c2570nn3 = (C2570nn) next11;
                                    } else {
                                        c2570nn3 = null;
                                    }
                                    c2700qe = new C2732r7(str20, str21, str22, arrayList4, numM10606T0, strM4146a7, c2570nn3 != null);
                                    od3Var2 = c2700qe;
                                }
                            }
                            arrayList4 = null;
                            if (wr3Var10 != null) {
                                numM10606T0 = null;
                            } else {
                                numM10606T0 = null;
                            }
                            ge4Var6 = he4Var.f6576a;
                            if (ge4Var6 == null) {
                            }
                        }
                        od3Var2 = null;
                    } else {
                        it3 = it4;
                        it6 = it6;
                        C3012xq c3012xq12 = xr2Var15.f19137c;
                        if (nz1.m7903b((c3012xq12 == null || (c2970wq3 = c3012xq12.f19117d) == null || (c2928vq3 = c2970wq3.f18503a) == null) ? null : c2928vq3.f17817a, "MUSIC_PAGE_TYPE_PLAYLIST")) {
                            C3012xq c3012xq13 = xr2Var15.f19137c;
                            if (c3012xq13 != null && (str16 = c3012xq13.f19115b) != null) {
                                String strM7995p1 = o74.m7995p1(str16, "VL");
                                List list26 = wr3Var9.f18515a;
                                if (list26 != null && (tr3Var14 = (tr3) h10.m4362D0(list26)) != null && (str17 = tr3Var14.f16463a) != null && wr3Var10 != null && (list18 = wr3Var10.f18515a) != null && (tr3Var15 = (tr3) h10.m4369K0(list18)) != null && (str18 = tr3Var15.f16463a) != null) {
                                    C2657pe c2657pe2 = new C2657pe(str18, null);
                                    ListIterator listIterator = list18.listIterator(list18.size());
                                    while (true) {
                                        if (!listIterator.hasPrevious()) {
                                            str19 = str17;
                                            c2657pe = c2657pe2;
                                            objPrevious = null;
                                            break;
                                        }
                                        objPrevious = listIterator.previous();
                                        tr3 tr3Var19 = (tr3) objPrevious;
                                        String str25 = tr3Var19.f16463a;
                                        str19 = str17;
                                        c2657pe = c2657pe2;
                                        for (int i = 0; i < str25.length(); i++) {
                                            if (Character.isDigit(str25.charAt(i))) {
                                                if (!o74.m7975V0(tr3Var19.f16463a, "view", true)) {
                                                    break;
                                                }
                                                break;
                                            }
                                        }
                                        str17 = str19;
                                        c2657pe2 = c2657pe;
                                    }
                                    tr3 tr3Var20 = (tr3) objPrevious;
                                    String str26 = tr3Var20 != null ? tr3Var20.f16463a : null;
                                    ge4 ge4Var7 = he4Var.f6576a;
                                    if (ge4Var7 != null && (strM4146a6 = ge4Var7.m4146a()) != null && lq2Var != null && (kq2Var4 = lq2Var.f10136a) != null && (jq2Var4 = kq2Var4.f9407a) != null && (iq2Var4 = jq2Var4.f8621a) != null && (xr2Var11 = iq2Var4.f7474a) != null && (fu4Var12 = xr2Var11.f19136b) != null && gj2Var != null && (fj2Var5 = gj2Var.f5948a) != null && (list19 = fj2Var5.f5084a) != null) {
                                        Iterator it10 = list19.iterator();
                                        do {
                                            if (!it10.hasNext()) {
                                                next9 = null;
                                                break;
                                            }
                                            next9 = it10.next();
                                            vi2Var16 = ((aj2) next9).f388a;
                                        } while (!nz1.m7903b((vi2Var16 == null || (dq1Var10 = vi2Var16.f17719b) == null) ? null : dq1Var10.f3861a, "MUSIC_SHUFFLE"));
                                        aj2 aj2Var = (aj2) next9;
                                        if (aj2Var != null && (vi2Var13 = aj2Var.f388a) != null && (xr2Var12 = vi2Var13.f17720c) != null && (fu4Var13 = xr2Var12.f19136b) != null) {
                                            Iterator it11 = list19.iterator();
                                            do {
                                                if (!it11.hasNext()) {
                                                    next10 = null;
                                                    break;
                                                }
                                                next10 = it11.next();
                                                vi2Var15 = ((aj2) next10).f388a;
                                            } while (!nz1.m7903b((vi2Var15 == null || (dq1Var9 = vi2Var15.f17719b) == null) ? null : dq1Var9.f3861a, "MIX"));
                                            aj2 aj2Var2 = (aj2) next10;
                                            od3Var2 = new od3(strM7995p1, str19, c2657pe, str26, strM4146a6, fu4Var12, fu4Var13, (aj2Var2 == null || (vi2Var14 = aj2Var2.f388a) == null || (xr2Var13 = vi2Var14.f17720c) == null) ? null : xr2Var13.f19136b, false);
                                        }
                                    }
                                }
                            }
                        } else {
                            C3012xq c3012xq14 = xr2Var15.f19137c;
                            if (nz1.m7903b((c3012xq14 == null || (c2970wq2 = c3012xq14.f19117d) == null || (c2928vq2 = c2970wq2.f18503a) == null) ? null : c2928vq2.f17817a, "MUSIC_PAGE_TYPE_ARTIST") && (c3012xq9 = xr2Var15.f19137c) != null && (str14 = c3012xq9.f19115b) != null && (list16 = wr3Var9.f18515a) != null && (tr3Var13 = (tr3) h10.m4362D0(list16)) != null && (str15 = tr3Var13.f16463a) != null && (ge4Var5 = he4Var.f6576a) != null && (strM4146a5 = ge4Var5.m4146a()) != null && gj2Var != null && (fj2Var4 = gj2Var.f5948a) != null && (list17 = fj2Var4.f5084a) != null) {
                                Iterator it12 = list17.iterator();
                                do {
                                    if (!it12.hasNext()) {
                                        next7 = null;
                                        break;
                                    }
                                    next7 = it12.next();
                                    vi2Var12 = ((aj2) next7).f388a;
                                } while (!nz1.m7903b((vi2Var12 == null || (dq1Var8 = vi2Var12.f17719b) == null) ? null : dq1Var8.f3861a, "MUSIC_SHUFFLE"));
                                aj2 aj2Var3 = (aj2) next7;
                                if (aj2Var3 != null && (vi2Var9 = aj2Var3.f388a) != null && (xr2Var9 = vi2Var9.f17720c) != null && (fu4Var10 = xr2Var9.f19136b) != null) {
                                    Iterator it13 = list17.iterator();
                                    do {
                                        if (!it13.hasNext()) {
                                            next8 = null;
                                            break;
                                        }
                                        next8 = it13.next();
                                        vi2Var11 = ((aj2) next8).f388a;
                                    } while (!nz1.m7903b((vi2Var11 == null || (dq1Var7 = vi2Var11.f17719b) == null) ? null : dq1Var7.f3861a, "MIX"));
                                    aj2 aj2Var4 = (aj2) next8;
                                    if (aj2Var4 != null && (vi2Var10 = aj2Var4.f388a) != null && (xr2Var10 = vi2Var10.f17720c) != null && (fu4Var11 = xr2Var10.f19136b) != null) {
                                        c2700qe = new C2700qe(str14, str15, strM4146a5, (String) null, fu4Var10, fu4Var11, 24);
                                        od3Var2 = c2700qe;
                                    }
                                }
                            }
                        }
                        od3Var2 = null;
                    }
                    if (od3Var2 != null) {
                        arrayList7.add(od3Var2);
                    }
                    it4 = it3;
                    it6 = it6;
                }
                it = it4;
                arrayList = arrayList5;
                arrayList2 = arrayList7;
            } else {
                it = it4;
                sq2 sq2Var = kv3Var.f9484b;
                if (sq2Var != null) {
                    List list27 = sq2Var.f15641b;
                    if (list27 != null) {
                        ArrayList arrayListM10767f = vx5.m10767f(list27);
                        ArrayList arrayList9 = new ArrayList();
                        Iterator it14 = arrayListM10767f.iterator();
                        while (it14.hasNext()) {
                            oq2 oq2Var = (oq2) it14.next();
                            fv3.Companion.getClass();
                            oq2Var.getClass();
                            xr2 xr2Var17 = oq2Var.f12848h;
                            List list28 = oq2Var.f12841a;
                            lq2 lq2Var2 = oq2Var.f12847g;
                            he4 he4Var2 = oq2Var.f12844d;
                            gj2 gj2Var2 = oq2Var.f12845e;
                            List list29 = oq2Var.f12843c;
                            dq2 dq2Var3 = (dq2) h10.m4364F0(1, list29);
                            if (dq2Var3 == null || (cq2Var = dq2Var3.f3862a) == null || (wr3Var = cq2Var.f3207a) == null || (list2 = wr3Var.f18515a) == null) {
                                arrayList3 = arrayList5;
                                it2 = it14;
                            } else {
                                ArrayList arrayListM11381d = xr3.m11381d(list2);
                                it2 = it14;
                                dq2 dq2Var4 = (dq2) h10.m4364F0(2, list29);
                                List listM4372N0 = h10.m4372N0((dq2Var4 == null || (cq2Var8 = dq2Var4.f3862a) == null || (wr3Var8 = cq2Var8.f3207a) == null || (list15 = wr3Var8.f18515a) == null) ? mr0.f10746a : xr3.m11381d(list15), arrayListM11381d);
                                arrayList3 = arrayList5;
                                List list30 = (List) h10.m4364F0(0, listM4372N0);
                                if (((list30 == null || (tr3Var12 = (tr3) h10.m4364F0(0, list30)) == null) ? null : tr3Var12.f16464b) == null && (list14 = (List) h10.m4364F0(0, listM4372N0)) != null && (tr3Var11 = (tr3) h10.m4364F0(0, list14)) != null && (str13 = tr3Var11.f16463a) != null) {
                                    Pattern patternCompile = Pattern.compile("[&,]");
                                    patternCompile.getClass();
                                    if (!patternCompile.matcher(str13).find()) {
                                        listM4372N0 = h10.m4395y0(listM4372N0);
                                    }
                                }
                                if (xr2Var17 != null && xr2Var17.f19135a == null && xr2Var17.f19136b == null) {
                                    if (oq2Var.m8558c()) {
                                        if (xr2Var17 != null && (c3012xq8 = xr2Var17.f19137c) != null && (str11 = c3012xq8.f19115b) != null && (dq2Var2 = (dq2) h10.m4362D0(list29)) != null && (cq2Var7 = dq2Var2.f3862a) != null && (wr3Var7 = cq2Var7.f3207a) != null && (list12 = wr3Var7.f18515a) != null && (tr3Var10 = (tr3) h10.m4362D0(list12)) != null && (str12 = tr3Var10.f16463a) != null && he4Var2 != null && (ge4Var4 = he4Var2.f6576a) != null && (strM4146a4 = ge4Var4.m4146a()) != null && gj2Var2 != null && (fj2Var3 = gj2Var2.f5948a) != null && (list13 = fj2Var3.f5084a) != null) {
                                            Iterator it15 = list13.iterator();
                                            do {
                                                if (!it15.hasNext()) {
                                                    next5 = null;
                                                    break;
                                                }
                                                next5 = it15.next();
                                                vi2Var8 = ((aj2) next5).f388a;
                                            } while (!nz1.m7903b((vi2Var8 == null || (dq1Var6 = vi2Var8.f17719b) == null) ? null : dq1Var6.f3861a, "MUSIC_SHUFFLE"));
                                            aj2 aj2Var5 = (aj2) next5;
                                            if (aj2Var5 != null && (vi2Var5 = aj2Var5.f388a) != null && (xr2Var7 = vi2Var5.f17720c) != null && (fu4Var8 = xr2Var7.f19136b) != null) {
                                                Iterator it16 = list13.iterator();
                                                do {
                                                    if (!it16.hasNext()) {
                                                        next6 = null;
                                                        break;
                                                    }
                                                    next6 = it16.next();
                                                    vi2Var7 = ((aj2) next6).f388a;
                                                } while (!nz1.m7903b((vi2Var7 == null || (dq1Var5 = vi2Var7.f17719b) == null) ? null : dq1Var5.f3861a, "MIX"));
                                                aj2 aj2Var6 = (aj2) next6;
                                                if (aj2Var6 != null && (vi2Var6 = aj2Var6.f388a) != null && (xr2Var8 = vi2Var6.f17720c) != null && (fu4Var9 = xr2Var8.f19136b) != null) {
                                                    od3Var = new C2700qe(str11, str12, strM4146a4, (String) null, fu4Var8, fu4Var9, 24);
                                                    f44Var = od3Var;
                                                }
                                            }
                                        }
                                    } else if (!oq2Var.m8557b()) {
                                        if (nz1.m7903b((xr2Var17 == null || (c3012xq5 = xr2Var17.f19137c) == null || (c2970wq = c3012xq5.f19117d) == null || (c2928vq = c2970wq.f18503a) == null) ? null : c2928vq.f17817a, "MUSIC_PAGE_TYPE_PLAYLIST") && xr2Var17 != null && (c3012xq3 = xr2Var17.f19137c) != null && (str4 = c3012xq3.f19115b) != null) {
                                            String strM7995p2 = o74.m7995p1(str4, "VL");
                                            dq2 dq2Var5 = (dq2) h10.m4362D0(list29);
                                            if (dq2Var5 != null && (cq2Var4 = dq2Var5.f3862a) != null && (wr3Var4 = cq2Var4.f3207a) != null && (list6 = wr3Var4.f18515a) != null && (tr3Var5 = (tr3) h10.m4362D0(list6)) != null && (str5 = tr3Var5.f16463a) != null && (list7 = (List) h10.m4364F0(1, arrayListM11381d)) != null && (tr3Var6 = (tr3) h10.m4362D0(list7)) != null) {
                                                String str27 = tr3Var6.f16463a;
                                                xr2 xr2Var18 = tr3Var6.f16464b;
                                                C2657pe c2657pe3 = new C2657pe(str27, (xr2Var18 == null || (c3012xq4 = xr2Var18.f19137c) == null) ? null : c3012xq4.f19115b);
                                                dq2 dq2Var6 = (dq2) h10.m4364F0(1, list29);
                                                if (dq2Var6 != null && (cq2Var5 = dq2Var6.f3862a) != null && (wr3Var5 = cq2Var5.f3207a) != null && (list8 = wr3Var5.f18515a) != null && (tr3Var7 = (tr3) h10.m4369K0(list8)) != null && (str6 = tr3Var7.f16463a) != null && he4Var2 != null && (ge4Var2 = he4Var2.f6576a) != null && (strM4146a2 = ge4Var2.m4146a()) != null && lq2Var2 != null && (kq2Var2 = lq2Var2.f10136a) != null && (jq2Var2 = kq2Var2.f9407a) != null && (iq2Var2 = jq2Var2.f8621a) != null && (xr2Var3 = iq2Var2.f7474a) != null && (fu4Var4 = xr2Var3.f19136b) != null && gj2Var2 != null && (fj2Var2 = gj2Var2.f5948a) != null && (list9 = fj2Var2.f5084a) != null) {
                                                    Iterator it17 = list9.iterator();
                                                    do {
                                                        if (!it17.hasNext()) {
                                                            next2 = null;
                                                            break;
                                                        }
                                                        next2 = it17.next();
                                                        vi2Var4 = ((aj2) next2).f388a;
                                                    } while (!nz1.m7903b((vi2Var4 == null || (dq1Var3 = vi2Var4.f17719b) == null) ? null : dq1Var3.f3861a, "MUSIC_SHUFFLE"));
                                                    aj2 aj2Var7 = (aj2) next2;
                                                    if (aj2Var7 != null && (vi2Var = aj2Var7.f388a) != null && (xr2Var4 = vi2Var.f17720c) != null && (fu4Var5 = xr2Var4.f19136b) != null) {
                                                        Iterator it18 = list9.iterator();
                                                        do {
                                                            if (!it18.hasNext()) {
                                                                next3 = null;
                                                                break;
                                                            }
                                                            next3 = it18.next();
                                                            vi2Var3 = ((aj2) next3).f388a;
                                                        } while (!nz1.m7903b((vi2Var3 == null || (dq1Var2 = vi2Var3.f17719b) == null) ? null : dq1Var2.f3861a, "MIX"));
                                                        aj2 aj2Var8 = (aj2) next3;
                                                        if (aj2Var8 != null && (vi2Var2 = aj2Var8.f388a) != null && (xr2Var5 = vi2Var2.f17720c) != null && (fu4Var6 = xr2Var5.f19136b) != null) {
                                                            od3Var = new od3(strM7995p2, str5, c2657pe3, str6, strM4146a2, fu4Var4, fu4Var5, fu4Var6, false);
                                                            f44Var = od3Var;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (xr2Var17 != null && (c3012xq6 = xr2Var17.f19137c) != null && (str7 = c3012xq6.f19115b) != null && lq2Var2 != null && (kq2Var3 = lq2Var2.f10136a) != null && (jq2Var3 = kq2Var3.f9407a) != null && (iq2Var3 = jq2Var3.f8621a) != null && (xr2Var6 = iq2Var3.f7474a) != null && (fu4Var7 = xr2Var6.f19136b) != null && (str8 = fu4Var7.f5411c) != null && (dq2Var = (dq2) h10.m4362D0(list29)) != null && (cq2Var6 = dq2Var.f3862a) != null && (wr3Var6 = cq2Var6.f3207a) != null && (list10 = wr3Var6.f18515a) != null && (tr3Var8 = (tr3) h10.m4362D0(list10)) != null && (str9 = tr3Var8.f16463a) != null && (list11 = (List) h10.m4364F0(1, arrayListM11381d)) != null) {
                                        ArrayList<tr3> arrayListM11380c2 = xr3.m11380c(list11);
                                        ArrayList arrayList10 = new ArrayList(j10.m6215t0(arrayListM11380c2, 10));
                                        for (tr3 tr3Var21 : arrayListM11380c2) {
                                            String str28 = tr3Var21.f16463a;
                                            xr2 xr2Var19 = tr3Var21.f16464b;
                                            arrayList10.add(new C2657pe(str28, (xr2Var19 == null || (c3012xq7 = xr2Var19.f19137c) == null) ? null : c3012xq7.f19115b));
                                        }
                                        List list31 = (List) h10.m4364F0(2, arrayListM11381d);
                                        Integer numM10606T1 = (list31 == null || (tr3Var9 = (tr3) h10.m4362D0(list31)) == null || (str10 = tr3Var9.f16463a) == null) ? null : v74.m10606T0(str10);
                                        if (he4Var2 != null && (ge4Var3 = he4Var2.f6576a) != null && (strM4146a3 = ge4Var3.m4146a()) != null) {
                                            if (list28 != null) {
                                                Iterator it19 = list28.iterator();
                                                do {
                                                    if (!it19.hasNext()) {
                                                        next4 = null;
                                                        break;
                                                    }
                                                    next4 = it19.next();
                                                    c2530mn2 = ((C2570nn) next4).f11273a;
                                                } while (!nz1.m7903b((c2530mn2 == null || (dq1Var4 = c2530mn2.f10701a) == null) ? null : dq1Var4.f3861a, "MUSIC_EXPLICIT_BADGE"));
                                                c2570nn2 = (C2570nn) next4;
                                            } else {
                                                c2570nn2 = null;
                                            }
                                            od3Var = new C2732r7(str7, str8, str9, arrayList10, numM10606T1, strM4146a3, c2570nn2 != null);
                                            f44Var = od3Var;
                                        }
                                    }
                                    if (f44Var != null) {
                                        arrayList9.add(f44Var);
                                    }
                                    it14 = it2;
                                    arrayList5 = arrayList3;
                                } else {
                                    Set set = b93.f1387a;
                                    a93 a93VarM1347a = b93.m1347a((gj2Var2 == null || (fj2Var = gj2Var2.f5948a) == null) ? null : fj2Var.f5084a);
                                    nq2 nq2Var = oq2Var.f12846f;
                                    if (nq2Var == null || (str = nq2Var.f11305b) == null) {
                                        str = (xr2Var17 == null || (fu4Var3 = xr2Var17.f19135a) == null) ? null : fu4Var3.f5410b;
                                        if (str == null) {
                                            str = (lq2Var2 == null || (kq2Var = lq2Var2.f10136a) == null || (jq2Var = kq2Var.f9407a) == null || (iq2Var = jq2Var.f8621a) == null || (xr2Var2 = iq2Var.f7474a) == null || (fu4Var2 = xr2Var2.f19135a) == null) ? null : fu4Var2.f5410b;
                                            if (str == null) {
                                                dq2 dq2Var7 = (dq2) h10.m4362D0(list29);
                                                str = (dq2Var7 == null || (cq2Var2 = dq2Var7.f3862a) == null || (wr3Var2 = cq2Var2.f3207a) == null || (list3 = wr3Var2.f18515a) == null || (tr3Var = (tr3) h10.m4362D0(list3)) == null || (xr2Var = tr3Var.f16464b) == null || (fu4Var = xr2Var.f19135a) == null) ? null : fu4Var.f5410b;
                                                if (str == null) {
                                                }
                                                if (f44Var != null) {
                                                    arrayList9.add(f44Var);
                                                }
                                                it14 = it2;
                                                arrayList5 = arrayList3;
                                            }
                                        }
                                    }
                                    String str29 = str;
                                    dq2 dq2Var8 = (dq2) h10.m4362D0(list29);
                                    if (dq2Var8 != null && (cq2Var3 = dq2Var8.f3862a) != null && (wr3Var3 = cq2Var3.f3207a) != null && (list4 = wr3Var3.f18515a) != null && (tr3Var2 = (tr3) h10.m4362D0(list4)) != null && (str2 = tr3Var2.f16463a) != null && (list5 = (List) h10.m4364F0(0, listM4372N0)) != null) {
                                        ArrayList<tr3> arrayListM11380c3 = xr3.m11380c(list5);
                                        ArrayList arrayList11 = new ArrayList(j10.m6215t0(arrayListM11380c3, 10));
                                        for (tr3 tr3Var22 : arrayListM11380c3) {
                                            oq2 oq2Var2 = oq2Var;
                                            String str30 = tr3Var22.f16463a;
                                            xr2 xr2Var20 = tr3Var22.f16464b;
                                            arrayList11.add(new C2657pe(str30, (xr2Var20 == null || (c3012xq2 = xr2Var20.f19137c) == null) ? null : c3012xq2.f19115b));
                                            oq2Var = oq2Var2;
                                        }
                                        oq2 oq2Var3 = oq2Var;
                                        List list32 = (List) h10.m4364F0(1, listM4372N0);
                                        if (list32 == null || (tr3Var4 = (tr3) h10.m4362D0(list32)) == null) {
                                            c2692q7 = null;
                                        } else {
                                            xr2 xr2Var21 = tr3Var4.f16464b;
                                            if ((xr2Var21 != null ? xr2Var21.f19137c : null) == null) {
                                                tr3Var4 = null;
                                            }
                                            if (tr3Var4 != null) {
                                                String str31 = tr3Var4.f16463a;
                                                xr2 xr2Var22 = tr3Var4.f16464b;
                                                String str32 = (xr2Var22 == null || (c3012xq = xr2Var22.f19137c) == null) ? null : c3012xq.f19115b;
                                                str32.getClass();
                                                c2692q7 = new C2692q7(str31, str32);
                                            } else {
                                                c2692q7 = null;
                                            }
                                        }
                                        List list33 = (List) h10.m4369K0(arrayListM11381d);
                                        Integer numM4999r = (list33 == null || (tr3Var3 = (tr3) h10.m4362D0(list33)) == null || (str3 = tr3Var3.f16463a) == null) ? null : im4.m4999r(str3);
                                        String strM8556a = oq2Var3.m8556a();
                                        if (he4Var2 != null && (ge4Var = he4Var2.f6576a) != null && (strM4146a = ge4Var.m4146a()) != null) {
                                            if (list28 != null) {
                                                Iterator it20 = list28.iterator();
                                                do {
                                                    if (!it20.hasNext()) {
                                                        next = null;
                                                        break;
                                                    }
                                                    next = it20.next();
                                                    c2530mn = ((C2570nn) next).f11273a;
                                                } while (!nz1.m7903b((c2530mn == null || (dq1Var = c2530mn.f10701a) == null) ? null : dq1Var.f3861a, "MUSIC_EXPLICIT_BADGE"));
                                                c2570nn = (C2570nn) next;
                                            } else {
                                                c2570nn = null;
                                            }
                                            f44Var = new f44(str29, str2, arrayList11, c2692q7, numM4999r, strM8556a, strM4146a, c2570nn != null, null, null, a93VarM1347a.f163a, a93VarM1347a.f164b, 19648);
                                        }
                                        if (f44Var != null) {
                                            arrayList9.add(f44Var);
                                        }
                                        it14 = it2;
                                        arrayList5 = arrayList3;
                                    }
                                    f44Var = null;
                                    if (f44Var != null) {
                                        arrayList9.add(f44Var);
                                    }
                                    it14 = it2;
                                    arrayList5 = arrayList3;
                                }
                                f44Var = null;
                                if (f44Var != null) {
                                    arrayList9.add(f44Var);
                                }
                                it14 = it2;
                                arrayList5 = arrayList3;
                            }
                            f44Var = null;
                            if (f44Var != null) {
                                arrayList9.add(f44Var);
                            }
                            it14 = it2;
                            arrayList5 = arrayList3;
                        }
                        arrayList2 = arrayList9;
                    } else {
                        arrayList2 = null;
                    }
                    arrayList = arrayList5;
                } else {
                    arrayList = arrayList5;
                    arrayList2 = null;
                }
            }
            arrayList5 = arrayList;
            if (arrayList2 != null) {
                arrayList5.add(arrayList2);
            }
            it4 = it;
        }
        ArrayList arrayList12 = new ArrayList();
        Iterator it21 = arrayList5.iterator();
        while (it21.hasNext()) {
            h10.m4392v0((Iterable) it21.next(), arrayList12);
        }
        return arrayList12;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
    
        if (r10 == r12) goto L32;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10202a(java.lang.String r11, p000.z80 r12) {
        /*
            Method dump skipped, instruction units count: 787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ty4.m10202a(java.lang.String, z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018b  */
    /* JADX WARN: Code duplicated, block: B:102:0x018e A[Catch: all -> 0x02fb, TryCatch #1 {all -> 0x02fb, blocks: (B:15:0x0040, B:136:0x0220, B:138:0x0231, B:140:0x0235, B:142:0x0239, B:144:0x023d, B:146:0x0245, B:148:0x0249, B:150:0x024d, B:152:0x0254, B:154:0x025a, B:156:0x025e, B:158:0x0262, B:160:0x0266, B:162:0x026e, B:164:0x0272, B:166:0x0276, B:168:0x027d, B:206:0x02ee, B:20:0x0061, B:38:0x00dd, B:40:0x00e7, B:63:0x011a, B:66:0x0120, B:68:0x0124, B:70:0x0128, B:72:0x012c, B:74:0x0134, B:76:0x0138, B:78:0x013c, B:80:0x0140, B:82:0x0144, B:84:0x0148, B:86:0x014c, B:88:0x0150, B:90:0x0158, B:92:0x015c, B:93:0x0167, B:95:0x016d, B:97:0x0177, B:99:0x017d, B:102:0x018e, B:104:0x0193, B:105:0x01a2, B:107:0x01a8, B:108:0x01b6, B:109:0x01bb, B:111:0x01c2, B:116:0x01d7, B:120:0x01e4, B:122:0x01ee, B:124:0x01f2, B:126:0x01f6, B:128:0x01fa, B:130:0x01fe, B:132:0x0202, B:169:0x028b, B:171:0x028f, B:173:0x0293, B:175:0x0297, B:177:0x029b, B:179:0x02a3, B:181:0x02a7, B:183:0x02ab, B:186:0x02b4, B:188:0x02b8, B:190:0x02bc, B:192:0x02c0, B:194:0x02c8, B:196:0x02cc, B:198:0x02d0, B:200:0x02d7, B:202:0x02db, B:205:0x02eb, B:114:0x01d3, B:42:0x00eb, B:44:0x00ef, B:46:0x00f3, B:48:0x00f7, B:50:0x00fb, B:52:0x0103, B:54:0x0107, B:56:0x010b, B:58:0x010f, B:60:0x0113, B:62:0x0117, B:207:0x02f3, B:208:0x02fa, B:24:0x006e, B:30:0x00b6, B:34:0x00c6, B:27:0x0077), top: B:214:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01a8 A[Catch: all -> 0x02fb, LOOP:1: B:105:0x01a2->B:107:0x01a8, LOOP_END, TryCatch #1 {all -> 0x02fb, blocks: (B:15:0x0040, B:136:0x0220, B:138:0x0231, B:140:0x0235, B:142:0x0239, B:144:0x023d, B:146:0x0245, B:148:0x0249, B:150:0x024d, B:152:0x0254, B:154:0x025a, B:156:0x025e, B:158:0x0262, B:160:0x0266, B:162:0x026e, B:164:0x0272, B:166:0x0276, B:168:0x027d, B:206:0x02ee, B:20:0x0061, B:38:0x00dd, B:40:0x00e7, B:63:0x011a, B:66:0x0120, B:68:0x0124, B:70:0x0128, B:72:0x012c, B:74:0x0134, B:76:0x0138, B:78:0x013c, B:80:0x0140, B:82:0x0144, B:84:0x0148, B:86:0x014c, B:88:0x0150, B:90:0x0158, B:92:0x015c, B:93:0x0167, B:95:0x016d, B:97:0x0177, B:99:0x017d, B:102:0x018e, B:104:0x0193, B:105:0x01a2, B:107:0x01a8, B:108:0x01b6, B:109:0x01bb, B:111:0x01c2, B:116:0x01d7, B:120:0x01e4, B:122:0x01ee, B:124:0x01f2, B:126:0x01f6, B:128:0x01fa, B:130:0x01fe, B:132:0x0202, B:169:0x028b, B:171:0x028f, B:173:0x0293, B:175:0x0297, B:177:0x029b, B:179:0x02a3, B:181:0x02a7, B:183:0x02ab, B:186:0x02b4, B:188:0x02b8, B:190:0x02bc, B:192:0x02c0, B:194:0x02c8, B:196:0x02cc, B:198:0x02d0, B:200:0x02d7, B:202:0x02db, B:205:0x02eb, B:114:0x01d3, B:42:0x00eb, B:44:0x00ef, B:46:0x00f3, B:48:0x00f7, B:50:0x00fb, B:52:0x0103, B:54:0x0107, B:56:0x010b, B:58:0x010f, B:60:0x0113, B:62:0x0117, B:207:0x02f3, B:208:0x02fa, B:24:0x006e, B:30:0x00b6, B:34:0x00c6, B:27:0x0077), top: B:214:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01c2 A[Catch: all -> 0x02fb, TryCatch #1 {all -> 0x02fb, blocks: (B:15:0x0040, B:136:0x0220, B:138:0x0231, B:140:0x0235, B:142:0x0239, B:144:0x023d, B:146:0x0245, B:148:0x0249, B:150:0x024d, B:152:0x0254, B:154:0x025a, B:156:0x025e, B:158:0x0262, B:160:0x0266, B:162:0x026e, B:164:0x0272, B:166:0x0276, B:168:0x027d, B:206:0x02ee, B:20:0x0061, B:38:0x00dd, B:40:0x00e7, B:63:0x011a, B:66:0x0120, B:68:0x0124, B:70:0x0128, B:72:0x012c, B:74:0x0134, B:76:0x0138, B:78:0x013c, B:80:0x0140, B:82:0x0144, B:84:0x0148, B:86:0x014c, B:88:0x0150, B:90:0x0158, B:92:0x015c, B:93:0x0167, B:95:0x016d, B:97:0x0177, B:99:0x017d, B:102:0x018e, B:104:0x0193, B:105:0x01a2, B:107:0x01a8, B:108:0x01b6, B:109:0x01bb, B:111:0x01c2, B:116:0x01d7, B:120:0x01e4, B:122:0x01ee, B:124:0x01f2, B:126:0x01f6, B:128:0x01fa, B:130:0x01fe, B:132:0x0202, B:169:0x028b, B:171:0x028f, B:173:0x0293, B:175:0x0297, B:177:0x029b, B:179:0x02a3, B:181:0x02a7, B:183:0x02ab, B:186:0x02b4, B:188:0x02b8, B:190:0x02bc, B:192:0x02c0, B:194:0x02c8, B:196:0x02cc, B:198:0x02d0, B:200:0x02d7, B:202:0x02db, B:205:0x02eb, B:114:0x01d3, B:42:0x00eb, B:44:0x00ef, B:46:0x00f3, B:48:0x00f7, B:50:0x00fb, B:52:0x0103, B:54:0x0107, B:56:0x010b, B:58:0x010f, B:60:0x0113, B:62:0x0117, B:207:0x02f3, B:208:0x02fa, B:24:0x006e, B:30:0x00b6, B:34:0x00c6, B:27:0x0077), top: B:214:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01d3 A[Catch: all -> 0x02fb, LOOP:2: B:109:0x01bb->B:114:0x01d3, LOOP_END, TryCatch #1 {all -> 0x02fb, blocks: (B:15:0x0040, B:136:0x0220, B:138:0x0231, B:140:0x0235, B:142:0x0239, B:144:0x023d, B:146:0x0245, B:148:0x0249, B:150:0x024d, B:152:0x0254, B:154:0x025a, B:156:0x025e, B:158:0x0262, B:160:0x0266, B:162:0x026e, B:164:0x0272, B:166:0x0276, B:168:0x027d, B:206:0x02ee, B:20:0x0061, B:38:0x00dd, B:40:0x00e7, B:63:0x011a, B:66:0x0120, B:68:0x0124, B:70:0x0128, B:72:0x012c, B:74:0x0134, B:76:0x0138, B:78:0x013c, B:80:0x0140, B:82:0x0144, B:84:0x0148, B:86:0x014c, B:88:0x0150, B:90:0x0158, B:92:0x015c, B:93:0x0167, B:95:0x016d, B:97:0x0177, B:99:0x017d, B:102:0x018e, B:104:0x0193, B:105:0x01a2, B:107:0x01a8, B:108:0x01b6, B:109:0x01bb, B:111:0x01c2, B:116:0x01d7, B:120:0x01e4, B:122:0x01ee, B:124:0x01f2, B:126:0x01f6, B:128:0x01fa, B:130:0x01fe, B:132:0x0202, B:169:0x028b, B:171:0x028f, B:173:0x0293, B:175:0x0297, B:177:0x029b, B:179:0x02a3, B:181:0x02a7, B:183:0x02ab, B:186:0x02b4, B:188:0x02b8, B:190:0x02bc, B:192:0x02c0, B:194:0x02c8, B:196:0x02cc, B:198:0x02d0, B:200:0x02d7, B:202:0x02db, B:205:0x02eb, B:114:0x01d3, B:42:0x00eb, B:44:0x00ef, B:46:0x00f3, B:48:0x00f7, B:50:0x00fb, B:52:0x0103, B:54:0x0107, B:56:0x010b, B:58:0x010f, B:60:0x0113, B:62:0x0117, B:207:0x02f3, B:208:0x02fa, B:24:0x006e, B:30:0x00b6, B:34:0x00c6, B:27:0x0077), top: B:214:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:184:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:199:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:202:0x02db A[Catch: all -> 0x02fb, TryCatch #1 {all -> 0x02fb, blocks: (B:15:0x0040, B:136:0x0220, B:138:0x0231, B:140:0x0235, B:142:0x0239, B:144:0x023d, B:146:0x0245, B:148:0x0249, B:150:0x024d, B:152:0x0254, B:154:0x025a, B:156:0x025e, B:158:0x0262, B:160:0x0266, B:162:0x026e, B:164:0x0272, B:166:0x0276, B:168:0x027d, B:206:0x02ee, B:20:0x0061, B:38:0x00dd, B:40:0x00e7, B:63:0x011a, B:66:0x0120, B:68:0x0124, B:70:0x0128, B:72:0x012c, B:74:0x0134, B:76:0x0138, B:78:0x013c, B:80:0x0140, B:82:0x0144, B:84:0x0148, B:86:0x014c, B:88:0x0150, B:90:0x0158, B:92:0x015c, B:93:0x0167, B:95:0x016d, B:97:0x0177, B:99:0x017d, B:102:0x018e, B:104:0x0193, B:105:0x01a2, B:107:0x01a8, B:108:0x01b6, B:109:0x01bb, B:111:0x01c2, B:116:0x01d7, B:120:0x01e4, B:122:0x01ee, B:124:0x01f2, B:126:0x01f6, B:128:0x01fa, B:130:0x01fe, B:132:0x0202, B:169:0x028b, B:171:0x028f, B:173:0x0293, B:175:0x0297, B:177:0x029b, B:179:0x02a3, B:181:0x02a7, B:183:0x02ab, B:186:0x02b4, B:188:0x02b8, B:190:0x02bc, B:192:0x02c0, B:194:0x02c8, B:196:0x02cc, B:198:0x02d0, B:200:0x02d7, B:202:0x02db, B:205:0x02eb, B:114:0x01d3, B:42:0x00eb, B:44:0x00ef, B:46:0x00f3, B:48:0x00f7, B:50:0x00fb, B:52:0x0103, B:54:0x0107, B:56:0x010b, B:58:0x010f, B:60:0x0113, B:62:0x0117, B:207:0x02f3, B:208:0x02fa, B:24:0x006e, B:30:0x00b6, B:34:0x00c6, B:27:0x0077), top: B:214:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:204:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:207:0x02f3 A[Catch: all -> 0x02fb, TryCatch #1 {all -> 0x02fb, blocks: (B:15:0x0040, B:136:0x0220, B:138:0x0231, B:140:0x0235, B:142:0x0239, B:144:0x023d, B:146:0x0245, B:148:0x0249, B:150:0x024d, B:152:0x0254, B:154:0x025a, B:156:0x025e, B:158:0x0262, B:160:0x0266, B:162:0x026e, B:164:0x0272, B:166:0x0276, B:168:0x027d, B:206:0x02ee, B:20:0x0061, B:38:0x00dd, B:40:0x00e7, B:63:0x011a, B:66:0x0120, B:68:0x0124, B:70:0x0128, B:72:0x012c, B:74:0x0134, B:76:0x0138, B:78:0x013c, B:80:0x0140, B:82:0x0144, B:84:0x0148, B:86:0x014c, B:88:0x0150, B:90:0x0158, B:92:0x015c, B:93:0x0167, B:95:0x016d, B:97:0x0177, B:99:0x017d, B:102:0x018e, B:104:0x0193, B:105:0x01a2, B:107:0x01a8, B:108:0x01b6, B:109:0x01bb, B:111:0x01c2, B:116:0x01d7, B:120:0x01e4, B:122:0x01ee, B:124:0x01f2, B:126:0x01f6, B:128:0x01fa, B:130:0x01fe, B:132:0x0202, B:169:0x028b, B:171:0x028f, B:173:0x0293, B:175:0x0297, B:177:0x029b, B:179:0x02a3, B:181:0x02a7, B:183:0x02ab, B:186:0x02b4, B:188:0x02b8, B:190:0x02bc, B:192:0x02c0, B:194:0x02c8, B:196:0x02cc, B:198:0x02d0, B:200:0x02d7, B:202:0x02db, B:205:0x02eb, B:114:0x01d3, B:42:0x00eb, B:44:0x00ef, B:46:0x00f3, B:48:0x00f7, B:50:0x00fb, B:52:0x0103, B:54:0x0107, B:56:0x010b, B:58:0x010f, B:60:0x0113, B:62:0x0117, B:207:0x02f3, B:208:0x02fa, B:24:0x006e, B:30:0x00b6, B:34:0x00c6, B:27:0x0077), top: B:214:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:217:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x01d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x01d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00dd A[Catch: all -> 0x02fb, TryCatch #1 {all -> 0x02fb, blocks: (B:15:0x0040, B:136:0x0220, B:138:0x0231, B:140:0x0235, B:142:0x0239, B:144:0x023d, B:146:0x0245, B:148:0x0249, B:150:0x024d, B:152:0x0254, B:154:0x025a, B:156:0x025e, B:158:0x0262, B:160:0x0266, B:162:0x026e, B:164:0x0272, B:166:0x0276, B:168:0x027d, B:206:0x02ee, B:20:0x0061, B:38:0x00dd, B:40:0x00e7, B:63:0x011a, B:66:0x0120, B:68:0x0124, B:70:0x0128, B:72:0x012c, B:74:0x0134, B:76:0x0138, B:78:0x013c, B:80:0x0140, B:82:0x0144, B:84:0x0148, B:86:0x014c, B:88:0x0150, B:90:0x0158, B:92:0x015c, B:93:0x0167, B:95:0x016d, B:97:0x0177, B:99:0x017d, B:102:0x018e, B:104:0x0193, B:105:0x01a2, B:107:0x01a8, B:108:0x01b6, B:109:0x01bb, B:111:0x01c2, B:116:0x01d7, B:120:0x01e4, B:122:0x01ee, B:124:0x01f2, B:126:0x01f6, B:128:0x01fa, B:130:0x01fe, B:132:0x0202, B:169:0x028b, B:171:0x028f, B:173:0x0293, B:175:0x0297, B:177:0x029b, B:179:0x02a3, B:181:0x02a7, B:183:0x02ab, B:186:0x02b4, B:188:0x02b8, B:190:0x02bc, B:192:0x02c0, B:194:0x02c8, B:196:0x02cc, B:198:0x02d0, B:200:0x02d7, B:202:0x02db, B:205:0x02eb, B:114:0x01d3, B:42:0x00eb, B:44:0x00ef, B:46:0x00f3, B:48:0x00f7, B:50:0x00fb, B:52:0x0103, B:54:0x0107, B:56:0x010b, B:58:0x010f, B:60:0x0113, B:62:0x0117, B:207:0x02f3, B:208:0x02fa, B:24:0x006e, B:30:0x00b6, B:34:0x00c6, B:27:0x0077), top: B:214:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00eb A[Catch: all -> 0x02fb, TryCatch #1 {all -> 0x02fb, blocks: (B:15:0x0040, B:136:0x0220, B:138:0x0231, B:140:0x0235, B:142:0x0239, B:144:0x023d, B:146:0x0245, B:148:0x0249, B:150:0x024d, B:152:0x0254, B:154:0x025a, B:156:0x025e, B:158:0x0262, B:160:0x0266, B:162:0x026e, B:164:0x0272, B:166:0x0276, B:168:0x027d, B:206:0x02ee, B:20:0x0061, B:38:0x00dd, B:40:0x00e7, B:63:0x011a, B:66:0x0120, B:68:0x0124, B:70:0x0128, B:72:0x012c, B:74:0x0134, B:76:0x0138, B:78:0x013c, B:80:0x0140, B:82:0x0144, B:84:0x0148, B:86:0x014c, B:88:0x0150, B:90:0x0158, B:92:0x015c, B:93:0x0167, B:95:0x016d, B:97:0x0177, B:99:0x017d, B:102:0x018e, B:104:0x0193, B:105:0x01a2, B:107:0x01a8, B:108:0x01b6, B:109:0x01bb, B:111:0x01c2, B:116:0x01d7, B:120:0x01e4, B:122:0x01ee, B:124:0x01f2, B:126:0x01f6, B:128:0x01fa, B:130:0x01fe, B:132:0x0202, B:169:0x028b, B:171:0x028f, B:173:0x0293, B:175:0x0297, B:177:0x029b, B:179:0x02a3, B:181:0x02a7, B:183:0x02ab, B:186:0x02b4, B:188:0x02b8, B:190:0x02bc, B:192:0x02c0, B:194:0x02c8, B:196:0x02cc, B:198:0x02d0, B:200:0x02d7, B:202:0x02db, B:205:0x02eb, B:114:0x01d3, B:42:0x00eb, B:44:0x00ef, B:46:0x00f3, B:48:0x00f7, B:50:0x00fb, B:52:0x0103, B:54:0x0107, B:56:0x010b, B:58:0x010f, B:60:0x0113, B:62:0x0117, B:207:0x02f3, B:208:0x02fa, B:24:0x006e, B:30:0x00b6, B:34:0x00c6, B:27:0x0077), top: B:214:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ef A[Catch: all -> 0x02fb, TryCatch #1 {all -> 0x02fb, blocks: (B:15:0x0040, B:136:0x0220, B:138:0x0231, B:140:0x0235, B:142:0x0239, B:144:0x023d, B:146:0x0245, B:148:0x0249, B:150:0x024d, B:152:0x0254, B:154:0x025a, B:156:0x025e, B:158:0x0262, B:160:0x0266, B:162:0x026e, B:164:0x0272, B:166:0x0276, B:168:0x027d, B:206:0x02ee, B:20:0x0061, B:38:0x00dd, B:40:0x00e7, B:63:0x011a, B:66:0x0120, B:68:0x0124, B:70:0x0128, B:72:0x012c, B:74:0x0134, B:76:0x0138, B:78:0x013c, B:80:0x0140, B:82:0x0144, B:84:0x0148, B:86:0x014c, B:88:0x0150, B:90:0x0158, B:92:0x015c, B:93:0x0167, B:95:0x016d, B:97:0x0177, B:99:0x017d, B:102:0x018e, B:104:0x0193, B:105:0x01a2, B:107:0x01a8, B:108:0x01b6, B:109:0x01bb, B:111:0x01c2, B:116:0x01d7, B:120:0x01e4, B:122:0x01ee, B:124:0x01f2, B:126:0x01f6, B:128:0x01fa, B:130:0x01fe, B:132:0x0202, B:169:0x028b, B:171:0x028f, B:173:0x0293, B:175:0x0297, B:177:0x029b, B:179:0x02a3, B:181:0x02a7, B:183:0x02ab, B:186:0x02b4, B:188:0x02b8, B:190:0x02bc, B:192:0x02c0, B:194:0x02c8, B:196:0x02cc, B:198:0x02d0, B:200:0x02d7, B:202:0x02db, B:205:0x02eb, B:114:0x01d3, B:42:0x00eb, B:44:0x00ef, B:46:0x00f3, B:48:0x00f7, B:50:0x00fb, B:52:0x0103, B:54:0x0107, B:56:0x010b, B:58:0x010f, B:60:0x0113, B:62:0x0117, B:207:0x02f3, B:208:0x02fa, B:24:0x006e, B:30:0x00b6, B:34:0x00c6, B:27:0x0077), top: B:214:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0116  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:91:0x015b  */
    /* JADX WARN: Code duplicated, block: B:95:0x016d A[Catch: all -> 0x02fb, TryCatch #1 {all -> 0x02fb, blocks: (B:15:0x0040, B:136:0x0220, B:138:0x0231, B:140:0x0235, B:142:0x0239, B:144:0x023d, B:146:0x0245, B:148:0x0249, B:150:0x024d, B:152:0x0254, B:154:0x025a, B:156:0x025e, B:158:0x0262, B:160:0x0266, B:162:0x026e, B:164:0x0272, B:166:0x0276, B:168:0x027d, B:206:0x02ee, B:20:0x0061, B:38:0x00dd, B:40:0x00e7, B:63:0x011a, B:66:0x0120, B:68:0x0124, B:70:0x0128, B:72:0x012c, B:74:0x0134, B:76:0x0138, B:78:0x013c, B:80:0x0140, B:82:0x0144, B:84:0x0148, B:86:0x014c, B:88:0x0150, B:90:0x0158, B:92:0x015c, B:93:0x0167, B:95:0x016d, B:97:0x0177, B:99:0x017d, B:102:0x018e, B:104:0x0193, B:105:0x01a2, B:107:0x01a8, B:108:0x01b6, B:109:0x01bb, B:111:0x01c2, B:116:0x01d7, B:120:0x01e4, B:122:0x01ee, B:124:0x01f2, B:126:0x01f6, B:128:0x01fa, B:130:0x01fe, B:132:0x0202, B:169:0x028b, B:171:0x028f, B:173:0x0293, B:175:0x0297, B:177:0x029b, B:179:0x02a3, B:181:0x02a7, B:183:0x02ab, B:186:0x02b4, B:188:0x02b8, B:190:0x02bc, B:192:0x02c0, B:194:0x02c8, B:196:0x02cc, B:198:0x02d0, B:200:0x02d7, B:202:0x02db, B:205:0x02eb, B:114:0x01d3, B:42:0x00eb, B:44:0x00ef, B:46:0x00f3, B:48:0x00f7, B:50:0x00fb, B:52:0x0103, B:54:0x0107, B:56:0x010b, B:58:0x010f, B:60:0x0113, B:62:0x0117, B:207:0x02f3, B:208:0x02fa, B:24:0x006e, B:30:0x00b6, B:34:0x00c6, B:27:0x0077), top: B:214:0x002e }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2, types: [xq] */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5, types: [xq] */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2, types: [xq] */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5, types: [xq] */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v6, types: [fu4, ty4] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [s42] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v21, types: [ud3] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Integer] */
    /* JADX INFO: renamed from: c */
    public final Object m10203c(fu4 fu4Var, z80 z80Var) {
        my4 my4Var;
        Object objM2827d;
        ?? M3702b;
        Object objBodyNullable;
        fu4 fu4Var2;
        tt2 tt2Var;
        it2 it2Var;
        kt2 kt2Var;
        ht2 ht2Var;
        ?? r5;
        gt2 gt2Var;
        ft2 ft2Var;
        List list;
        gc4 gc4Var;
        fc4 fc4Var;
        ec4 ec4Var;
        sp2 sp2Var;
        np2 np2Var;
        ?? r6;
        ht2 ht2Var2;
        ht2 ht2Var3;
        ?? r7;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        Iterator it2;
        int i;
        Integer num;
        ?? r8;
        td3 td3Var;
        ut2 ut2Var;
        ?? r20;
        ?? r21;
        List list2;
        ?? M4781m;
        gt2 gt2Var2;
        ft2 ft2Var2;
        List list3;
        gc4 gc4Var2;
        fc4 fc4Var2;
        xr2 xr2Var;
        gt2 gt2Var3;
        ft2 ft2Var3;
        List list4;
        gc4 gc4Var3;
        fc4 fc4Var3;
        xr2 xr2Var2;
        C2420km c2420km;
        C2371jm c2371jm;
        C1575im c1575im;
        xr2 xr2Var3;
        fu4 fu4Var3;
        Object objM10203c;
        ArrayList arrayList3;
        ?? r17;
        ?? r19;
        fu4 fu4Var4;
        wd3 wd3Var;
        ?? r9;
        f44 f44VarM7239v;
        c93 c93Var;
        gt2 gt2Var4;
        ft2 ft2Var4;
        List list5;
        gc4 gc4Var4;
        fc4 fc4Var4;
        ec4 ec4Var2;
        sp2 sp2Var2;
        rp2 rp2Var;
        qp2 qp2Var;
        wr3 wr3Var;
        List list6;
        tr3 tr3Var;
        ud3 ud3Var;
        ?? r2;
        gt2 gt2Var5;
        ft2 ft2Var5;
        List list7;
        gc4 gc4Var5;
        fc4 fc4Var5;
        xr2 xr2Var4;
        gt2 gt2Var6;
        ft2 ft2Var6;
        List list8;
        gc4 gc4Var6;
        fc4 fc4Var6;
        xr2 xr2Var5;
        ty4 ty4Var = this;
        fu4 fu4Var5 = fu4Var;
        if (z80Var instanceof my4) {
            my4Var = (my4) z80Var;
            int i2 = my4Var.f10883y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                my4Var.f10883y = i2 - Integer.MIN_VALUE;
            } else {
                my4Var = new my4(ty4Var, z80Var);
            }
        } else {
            my4Var = new my4(ty4Var, z80Var);
        }
        my4 my4Var2 = my4Var;
        Object obj = my4Var2.f10881w;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = my4Var2.f10883y;
        ?? r10 = 0;
        try {
            try {
                if (i3 == 0) {
                    AbstractC2425a.m6890b(obj);
                    cx1 cx1Var = f16607b;
                    vy4.Companion.getClass();
                    vy4 vy4Var = vy4.f17966s;
                    String str = fu4Var5.f5410b;
                    String str2 = fu4Var5.f5411c;
                    String str3 = fu4Var5.f5412d;
                    Integer num2 = fu4Var5.f5414f;
                    String str4 = fu4Var5.f5413e;
                    my4Var2.f10874a = fu4Var5;
                    my4Var2.f10875b = ty4Var;
                    my4Var2.f10883y = 1;
                    cx1Var.getClass();
                    objM2827d = cx1Var.m2827d(3, 500L, 2.0d, new zw1(cx1Var, vy4Var, str, str2, str3, num2, str4, null), my4Var2);
                    if (objM2827d == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i3 == 1) {
                    ty4Var = my4Var2.f10875b;
                    fu4Var5 = my4Var2.f10874a;
                    AbstractC2425a.m6890b(obj);
                    objM2827d = obj;
                } else {
                    if (i3 == 2) {
                        ty4Var = my4Var2.f10875b;
                        fu4Var5 = my4Var2.f10874a;
                        AbstractC2425a.m6890b(obj);
                        objBodyNullable = obj;
                        r10 = 0;
                        fu4Var2 = fu4Var5;
                        if (objBodyNullable != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.music.innertube.models.response.NextResponse");
                        }
                        tt2Var = (tt2) objBodyNullable;
                        it2Var = tt2Var.f16491a;
                        kt2Var = tt2Var.f16493c;
                        if (kt2Var != null || (ud3Var = kt2Var.f9447a) == null) {
                            r6 = ud3Var;
                            ht2Var = it2Var.f7525a;
                            if (ht2Var != null || (gt2Var = ht2Var.f6785a) == null || (ft2Var = gt2Var.f6126a) == null || (list = ft2Var.f5396a) == null || (gc4Var = (gc4) list.get(0)) == null || (fc4Var = gc4Var.f5774a) == null || (ec4Var = fc4Var.f4947b) == null || (sp2Var = ec4Var.f4254b) == null || (np2Var = sp2Var.f15627a) == null) {
                                r5 = r10;
                            } else {
                                r5 = np2Var.f11294a;
                            }
                            r5.getClass();
                            r6 = r5;
                        }
                        r6 = ud3Var;
                        ht2Var2 = it2Var.f7525a;
                        ht2Var3 = it2Var.f7525a;
                        if (ht2Var2 != null || (gt2Var4 = ht2Var2.f6785a) == null || (ft2Var4 = gt2Var4.f6126a) == null || (list5 = ft2Var4.f5396a) == null || (gc4Var4 = (gc4) list5.get(0)) == null || (fc4Var4 = gc4Var4.f5774a) == null || (ec4Var2 = fc4Var4.f4947b) == null || (sp2Var2 = ec4Var2.f4254b) == null || (rp2Var = sp2Var2.f15628b) == null || (qp2Var = rp2Var.f14931a) == null || (wr3Var = qp2Var.f14304b) == null || (list6 = wr3Var.f18515a) == null || (tr3Var = (tr3) h10.m4362D0(list6)) == null) {
                            r7 = r10;
                        } else {
                            r7 = tr3Var.f16463a;
                        }
                        List<td3> list9 = r6.f16917d;
                        arrayList = new ArrayList();
                        for (td3 td3Var2 : list9) {
                            wd3Var = td3Var2.f16044a;
                            if (wd3Var != null || (f44VarM7239v = lh0.m7239v(wd3Var)) == null) {
                                r9 = r10;
                            } else {
                                c93Var = new c93(f44VarM7239v, Boolean.valueOf(td3Var2.f16044a.f18251h));
                            }
                            if (r9 != 0) {
                                r9 = c93Var;
                                arrayList.add(r9);
                            } else {
                                r9 = c93Var;
                            }
                        }
                        arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add((f44) ((c93) it.next()).f2126a);
                        }
                        it2 = arrayList.iterator();
                        i = 0;
                        while (true) {
                            if (it2.hasNext()) {
                                i = -1;
                                break;
                            }
                            if (((Boolean) ((c93) it2.next()).f2127b).booleanValue()) {
                                break;
                            }
                            i++;
                        }
                        num = new Integer(i);
                        if (num.intValue() != -1) {
                            r8 = num;
                        } else {
                            r8 = r10;
                        }
                        td3Var = (td3) h10.m4369K0(r6.f16917d);
                        if (td3Var == null && (c2420km = td3Var.f16045b) != null && (c2371jm = c2420km.f9340a) != null && (c1575im = c2371jm.f8555a) != null && (xr2Var3 = c1575im.f7300a) != null && (fu4Var3 = xr2Var3.f19136b) != null) {
                            my4Var2.f10874a = r10;
                            my4Var2.f10875b = r10;
                            my4Var2.f10876c = r7;
                            my4Var2.f10877d = arrayList2;
                            my4Var2.f10878e = r8;
                            my4Var2.f10879f = tt2Var;
                            my4Var2.f10880v = fu4Var3;
                            my4Var2.f10883y = 3;
                            objM10203c = ty4Var.m10203c(fu4Var3, my4Var2);
                            if (objM10203c != coroutine_suspended) {
                                arrayList3 = arrayList2;
                                r17 = r7;
                                r19 = r8;
                                fu4Var4 = fu4Var3;
                                r2 = r10;
                            }
                            return coroutine_suspended;
                        }
                        if (ht2Var3 != null || (gt2Var3 = ht2Var3.f6785a) == null || (ft2Var3 = gt2Var3.f6126a) == null || (list4 = ft2Var3.f5396a) == null || (gc4Var3 = (gc4) h10.m4364F0(1, list4)) == null || (fc4Var3 = gc4Var3.f5774a) == null || (xr2Var2 = fc4Var3.f4948c) == null) {
                            r20 = r10;
                        } else {
                            r20 = xr2Var2.f19137c;
                        }
                        if (ht2Var3 != null || (gt2Var2 = ht2Var3.f6785a) == null || (ft2Var2 = gt2Var2.f6126a) == null || (list3 = ft2Var2.f5396a) == null || (gc4Var2 = (gc4) h10.m4364F0(2, list3)) == null || (fc4Var2 = gc4Var2.f5774a) == null || (xr2Var = fc4Var2.f4948c) == null) {
                            r21 = r10;
                        } else {
                            r21 = xr2Var.f19137c;
                        }
                        list2 = r6.f16921h;
                        if (list2 != null) {
                            M4781m = i15.m4781m(list2);
                        } else {
                            M4781m = r10;
                        }
                        ut2Var = new ut2(r7, arrayList2, r8, r20, r21, M4781m, fu4Var2);
                        return Result.m12273constructorimpl(ut2Var);
                    }
                    if (i3 != 3) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fu4 fu4Var6 = my4Var2.f10880v;
                    tt2Var = my4Var2.f10879f;
                    Integer num3 = my4Var2.f10878e;
                    arrayList3 = my4Var2.f10877d;
                    String str5 = my4Var2.f10876c;
                    AbstractC2425a.m6890b(obj);
                    fu4Var4 = fu4Var6;
                    objM10203c = ((Result) obj).m12282unboximpl();
                    r19 = num3;
                    r17 = str5;
                    r2 = 0;
                }
                AbstractC2425a.m6890b(objM10203c);
                ut2 ut2Var2 = (ut2) objM10203c;
                ArrayList arrayListM4372N0 = h10.m4372N0(ut2Var2.f17191b, arrayList3);
                ht2 ht2Var4 = tt2Var.f16491a.f7525a;
                ?? r22 = (ht2Var4 == null || (gt2Var6 = ht2Var4.f6785a) == null || (ft2Var6 = gt2Var6.f6126a) == null || (list8 = ft2Var6.f5396a) == null || (gc4Var6 = (gc4) h10.m4364F0(1, list8)) == null || (fc4Var6 = gc4Var6.f5774a) == null || (xr2Var5 = fc4Var6.f4948c) == null) ? r2 : xr2Var5.f19137c;
                ht2 ht2Var5 = tt2Var.f16491a.f7525a;
                ?? r23 = (ht2Var5 == null || (gt2Var5 = ht2Var5.f6785a) == null || (ft2Var5 = gt2Var5.f6126a) == null || (list7 = ft2Var5.f5396a) == null || (gc4Var5 = (gc4) h10.m4364F0(2, list7)) == null || (fc4Var5 = gc4Var5.f5774a) == null || (xr2Var4 = fc4Var5.f4948c) == null) ? r2 : xr2Var4.f19137c;
                String str6 = ut2Var2.f17195f;
                fu4Var4.getClass();
                ut2Var = new ut2(r17, arrayListM4372N0, r19, r22, r23, str6, fu4Var4);
                return Result.m12273constructorimpl(ut2Var);
                M3702b = fm3.m3702b(tt2.class);
            } catch (Throwable unused) {
                M3702b = r10;
            }
            HttpClientCall call = ((HttpResponse) objM2827d).getCall();
            C1337dz c1337dzM3701a = fm3.m3701a(tt2.class);
            TypeInfo typeInfo = new TypeInfo(c1337dzM3701a, M3702b);
            my4Var2.f10874a = fu4Var5;
            my4Var2.f10875b = ty4Var;
            my4Var2.f10876c = r10;
            my4Var2.f10883y = 2;
            objBodyNullable = call.bodyNullable(typeInfo, my4Var2);
            if (objBodyNullable != coroutine_suspended) {
                fu4Var2 = fu4Var5;
                if (objBodyNullable != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.music.innertube.models.response.NextResponse");
                }
                tt2Var = (tt2) objBodyNullable;
                it2Var = tt2Var.f16491a;
                kt2Var = tt2Var.f16493c;
                if (kt2Var != null) {
                    r6 = ud3Var;
                    ht2Var = it2Var.f7525a;
                    if (ht2Var != null) {
                        r5 = r10;
                    } else {
                        r5 = r10;
                    }
                    r5.getClass();
                    r6 = r5;
                } else {
                    r6 = ud3Var;
                    ht2Var = it2Var.f7525a;
                    if (ht2Var != null) {
                        r5 = r10;
                    } else {
                        r5 = r10;
                    }
                    r5.getClass();
                    r6 = r5;
                }
                r6 = ud3Var;
                ht2Var2 = it2Var.f7525a;
                ht2Var3 = it2Var.f7525a;
                if (ht2Var2 != null) {
                    r7 = r10;
                } else {
                    r7 = r10;
                }
                List<td3> list10 = r6.f16917d;
                arrayList = new ArrayList();
                while (r8.hasNext()) {
                    wd3Var = td3Var2.f16044a;
                    if (wd3Var != null) {
                        r9 = r10;
                    } else {
                        r9 = r10;
                    }
                    if (r9 != 0) {
                        r9 = c93Var;
                        arrayList.add(r9);
                    } else {
                        r9 = c93Var;
                    }
                }
                arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
                it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add((f44) ((c93) it.next()).f2126a);
                }
                it2 = arrayList.iterator();
                i = 0;
                while (true) {
                    if (it2.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (((Boolean) ((c93) it2.next()).f2127b).booleanValue()) {
                        break;
                        break;
                    }
                    i++;
                }
                num = new Integer(i);
                if (num.intValue() != -1) {
                    r8 = num;
                } else {
                    r8 = r10;
                }
                td3Var = (td3) h10.m4369K0(r6.f16917d);
                if (td3Var == null) {
                }
                if (ht2Var3 != null) {
                    r20 = r10;
                } else {
                    r20 = r10;
                }
                if (ht2Var3 != null) {
                    r21 = r10;
                } else {
                    r21 = r10;
                }
                list2 = r6.f16921h;
                if (list2 != null) {
                    M4781m = i15.m4781m(list2);
                } else {
                    M4781m = r10;
                }
                ut2Var = new ut2(r7, arrayList2, r8, r20, r21, M4781m, fu4Var2);
                return Result.m12273constructorimpl(ut2Var);
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            return ba0.m1370i(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        if (r13 == r0) goto L27;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10204e(java.lang.String r14, p000.vy4 r15, java.lang.Integer r16, p000.z80 r17) {
        /*
            r13 = this;
            r0 = r17
            java.lang.Class<kd3> r1 = p000.kd3.class
            boolean r2 = r0 instanceof p000.ny4
            if (r2 == 0) goto L18
            r2 = r0
            ny4 r2 = (p000.ny4) r2
            int r3 = r2.f11466c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f11466c = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            ny4 r2 = new ny4
            r2.<init>(r13, r0)
            goto L16
        L1e:
            java.lang.Object r13 = r10.f11464a
            java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r10.f11466c
            r11 = 2
            r3 = 1
            r12 = 0
            if (r2 == 0) goto L3d
            if (r2 == r3) goto L39
            if (r2 != r11) goto L33
            kotlin.AbstractC2425a.m6890b(r13)     // Catch: java.lang.Throwable -> L8c
            goto L7b
        L33:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r13)
            return r12
        L39:
            kotlin.AbstractC2425a.m6890b(r13)     // Catch: java.lang.Throwable -> L8c
            goto L5f
        L3d:
            kotlin.AbstractC2425a.m6890b(r13)
            cx1 r13 = p000.ty4.f16607b     // Catch: java.lang.Throwable -> L8c
            r10.f11466c = r3     // Catch: java.lang.Throwable -> L8c
            r13.getClass()     // Catch: java.lang.Throwable -> L8c
            qg0 r2 = new qg0     // Catch: java.lang.Throwable -> L8c
            r7 = 0
            r3 = r13
            r5 = r14
            r4 = r15
            r6 = r16
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L8c
            r5 = 500(0x1f4, double:2.47E-321)
            r7 = 4611686018427387904(0x4000000000000000, double:2.0)
            r4 = 3
            r9 = r2
            java.lang.Object r13 = r3.m2827d(r4, r5, r7, r9, r10)     // Catch: java.lang.Throwable -> L8c
            if (r13 != r0) goto L5f
            goto L7a
        L5f:
            io.ktor.client.statement.HttpResponse r13 = (io.ktor.client.statement.HttpResponse) r13     // Catch: java.lang.Throwable -> L8c
            io.ktor.client.call.HttpClientCall r13 = r13.getCall()     // Catch: java.lang.Throwable -> L8c
            dz r14 = p000.fm3.m3701a(r1)     // Catch: java.lang.Throwable -> L8c
            mm4 r12 = p000.fm3.m3702b(r1)     // Catch: java.lang.Throwable -> L6d
        L6d:
            io.ktor.util.reflect.TypeInfo r15 = new io.ktor.util.reflect.TypeInfo     // Catch: java.lang.Throwable -> L8c
            r15.<init>(r14, r12)     // Catch: java.lang.Throwable -> L8c
            r10.f11466c = r11     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r13 = r13.bodyNullable(r15, r10)     // Catch: java.lang.Throwable -> L8c
            if (r13 != r0) goto L7b
        L7a:
            return r0
        L7b:
            if (r13 == 0) goto L84
            kd3 r13 = (p000.kd3) r13     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r13 = kotlin.Result.m12273constructorimpl(r13)     // Catch: java.lang.Throwable -> L8c
            goto L92
        L84:
            java.lang.NullPointerException r13 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L8c
            java.lang.String r14 = "null cannot be cast to non-null type com.music.innertube.models.response.PlayerResponse"
            r13.<init>(r14)     // Catch: java.lang.Throwable -> L8c
            throw r13     // Catch: java.lang.Throwable -> L8c
        L8c:
            r0 = move-exception
            r13 = r0
            java.lang.Object r13 = p000.ba0.m1370i(r13)
        L92:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ty4.m10204e(java.lang.String, vy4, java.lang.Integer, z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:128:0x0216 A[Catch: all -> 0x0420, TRY_ENTER, TryCatch #0 {all -> 0x0420, blocks: (B:16:0x004d, B:112:0x01d7, B:114:0x01dd, B:116:0x01e1, B:118:0x01e5, B:120:0x01f2, B:121:0x01f4, B:128:0x0216, B:130:0x021a, B:132:0x021e, B:134:0x0226, B:140:0x0232, B:142:0x0236, B:144:0x023a, B:146:0x0242, B:148:0x024a, B:150:0x024e, B:152:0x0252, B:155:0x025c, B:157:0x0260, B:159:0x0264, B:161:0x026c, B:164:0x0275, B:166:0x0279, B:168:0x027d, B:170:0x0281, B:172:0x0285, B:174:0x028d, B:180:0x0299, B:182:0x029d, B:184:0x02a5, B:186:0x02a9, B:188:0x02ad, B:190:0x02b5, B:192:0x02b9, B:194:0x02bd, B:197:0x02c6, B:199:0x02ca, B:201:0x02d2, B:203:0x02d6, B:205:0x02da, B:206:0x02de, B:208:0x02e4, B:210:0x02ef, B:212:0x02f3, B:214:0x02f7, B:218:0x0301, B:220:0x0305, B:222:0x0309, B:224:0x030d, B:226:0x0314, B:230:0x031d, B:232:0x0326, B:234:0x032a, B:236:0x032e, B:238:0x0332, B:240:0x0336, B:242:0x033e, B:244:0x0342, B:246:0x0346, B:254:0x035b, B:255:0x0364, B:257:0x036a, B:259:0x037b, B:263:0x0387, B:265:0x038b, B:267:0x038f, B:269:0x0393, B:271:0x0397, B:273:0x039f, B:275:0x03a3, B:277:0x03a7, B:302:0x03e2, B:304:0x03e6, B:306:0x03ea, B:308:0x03ee, B:310:0x03f2, B:312:0x03fb, B:314:0x0402, B:319:0x040e, B:279:0x03ad, B:281:0x03b1, B:283:0x03b5, B:286:0x03bd, B:288:0x03c1, B:290:0x03c5, B:293:0x03cd, B:295:0x03d1, B:297:0x03d5, B:247:0x034b, B:249:0x034f, B:251:0x0353, B:261:0x0382, B:123:0x01fe, B:124:0x0203, B:21:0x0068, B:103:0x01a8, B:107:0x01b8, B:24:0x0078, B:41:0x00e4, B:43:0x00ea, B:45:0x00ee, B:47:0x00f2, B:49:0x00fa, B:51:0x00fe, B:53:0x0102, B:55:0x0106, B:57:0x010a, B:60:0x0114, B:70:0x0128, B:76:0x0133, B:78:0x0137, B:80:0x013b, B:82:0x013f, B:84:0x0146, B:86:0x014a, B:88:0x0157, B:90:0x015b, B:95:0x0168, B:97:0x016c, B:99:0x0172, B:63:0x011a, B:65:0x011e, B:67:0x0122, B:320:0x041a, B:321:0x041f, B:27:0x0083, B:33:0x00bd, B:37:0x00cd, B:30:0x008d), top: B:325:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x022e  */
    /* JADX WARN: Code duplicated, block: B:140:0x0232 A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:16:0x004d, B:112:0x01d7, B:114:0x01dd, B:116:0x01e1, B:118:0x01e5, B:120:0x01f2, B:121:0x01f4, B:128:0x0216, B:130:0x021a, B:132:0x021e, B:134:0x0226, B:140:0x0232, B:142:0x0236, B:144:0x023a, B:146:0x0242, B:148:0x024a, B:150:0x024e, B:152:0x0252, B:155:0x025c, B:157:0x0260, B:159:0x0264, B:161:0x026c, B:164:0x0275, B:166:0x0279, B:168:0x027d, B:170:0x0281, B:172:0x0285, B:174:0x028d, B:180:0x0299, B:182:0x029d, B:184:0x02a5, B:186:0x02a9, B:188:0x02ad, B:190:0x02b5, B:192:0x02b9, B:194:0x02bd, B:197:0x02c6, B:199:0x02ca, B:201:0x02d2, B:203:0x02d6, B:205:0x02da, B:206:0x02de, B:208:0x02e4, B:210:0x02ef, B:212:0x02f3, B:214:0x02f7, B:218:0x0301, B:220:0x0305, B:222:0x0309, B:224:0x030d, B:226:0x0314, B:230:0x031d, B:232:0x0326, B:234:0x032a, B:236:0x032e, B:238:0x0332, B:240:0x0336, B:242:0x033e, B:244:0x0342, B:246:0x0346, B:254:0x035b, B:255:0x0364, B:257:0x036a, B:259:0x037b, B:263:0x0387, B:265:0x038b, B:267:0x038f, B:269:0x0393, B:271:0x0397, B:273:0x039f, B:275:0x03a3, B:277:0x03a7, B:302:0x03e2, B:304:0x03e6, B:306:0x03ea, B:308:0x03ee, B:310:0x03f2, B:312:0x03fb, B:314:0x0402, B:319:0x040e, B:279:0x03ad, B:281:0x03b1, B:283:0x03b5, B:286:0x03bd, B:288:0x03c1, B:290:0x03c5, B:293:0x03cd, B:295:0x03d1, B:297:0x03d5, B:247:0x034b, B:249:0x034f, B:251:0x0353, B:261:0x0382, B:123:0x01fe, B:124:0x0203, B:21:0x0068, B:103:0x01a8, B:107:0x01b8, B:24:0x0078, B:41:0x00e4, B:43:0x00ea, B:45:0x00ee, B:47:0x00f2, B:49:0x00fa, B:51:0x00fe, B:53:0x0102, B:55:0x0106, B:57:0x010a, B:60:0x0114, B:70:0x0128, B:76:0x0133, B:78:0x0137, B:80:0x013b, B:82:0x013f, B:84:0x0146, B:86:0x014a, B:88:0x0157, B:90:0x015b, B:95:0x0168, B:97:0x016c, B:99:0x0172, B:63:0x011a, B:65:0x011e, B:67:0x0122, B:320:0x041a, B:321:0x041f, B:27:0x0083, B:33:0x00bd, B:37:0x00cd, B:30:0x008d), top: B:325:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0258  */
    /* JADX WARN: Code duplicated, block: B:155:0x025c A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:16:0x004d, B:112:0x01d7, B:114:0x01dd, B:116:0x01e1, B:118:0x01e5, B:120:0x01f2, B:121:0x01f4, B:128:0x0216, B:130:0x021a, B:132:0x021e, B:134:0x0226, B:140:0x0232, B:142:0x0236, B:144:0x023a, B:146:0x0242, B:148:0x024a, B:150:0x024e, B:152:0x0252, B:155:0x025c, B:157:0x0260, B:159:0x0264, B:161:0x026c, B:164:0x0275, B:166:0x0279, B:168:0x027d, B:170:0x0281, B:172:0x0285, B:174:0x028d, B:180:0x0299, B:182:0x029d, B:184:0x02a5, B:186:0x02a9, B:188:0x02ad, B:190:0x02b5, B:192:0x02b9, B:194:0x02bd, B:197:0x02c6, B:199:0x02ca, B:201:0x02d2, B:203:0x02d6, B:205:0x02da, B:206:0x02de, B:208:0x02e4, B:210:0x02ef, B:212:0x02f3, B:214:0x02f7, B:218:0x0301, B:220:0x0305, B:222:0x0309, B:224:0x030d, B:226:0x0314, B:230:0x031d, B:232:0x0326, B:234:0x032a, B:236:0x032e, B:238:0x0332, B:240:0x0336, B:242:0x033e, B:244:0x0342, B:246:0x0346, B:254:0x035b, B:255:0x0364, B:257:0x036a, B:259:0x037b, B:263:0x0387, B:265:0x038b, B:267:0x038f, B:269:0x0393, B:271:0x0397, B:273:0x039f, B:275:0x03a3, B:277:0x03a7, B:302:0x03e2, B:304:0x03e6, B:306:0x03ea, B:308:0x03ee, B:310:0x03f2, B:312:0x03fb, B:314:0x0402, B:319:0x040e, B:279:0x03ad, B:281:0x03b1, B:283:0x03b5, B:286:0x03bd, B:288:0x03c1, B:290:0x03c5, B:293:0x03cd, B:295:0x03d1, B:297:0x03d5, B:247:0x034b, B:249:0x034f, B:251:0x0353, B:261:0x0382, B:123:0x01fe, B:124:0x0203, B:21:0x0068, B:103:0x01a8, B:107:0x01b8, B:24:0x0078, B:41:0x00e4, B:43:0x00ea, B:45:0x00ee, B:47:0x00f2, B:49:0x00fa, B:51:0x00fe, B:53:0x0102, B:55:0x0106, B:57:0x010a, B:60:0x0114, B:70:0x0128, B:76:0x0133, B:78:0x0137, B:80:0x013b, B:82:0x013f, B:84:0x0146, B:86:0x014a, B:88:0x0157, B:90:0x015b, B:95:0x0168, B:97:0x016c, B:99:0x0172, B:63:0x011a, B:65:0x011e, B:67:0x0122, B:320:0x041a, B:321:0x041f, B:27:0x0083, B:33:0x00bd, B:37:0x00cd, B:30:0x008d), top: B:325:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0271  */
    /* JADX WARN: Code duplicated, block: B:164:0x0275 A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:16:0x004d, B:112:0x01d7, B:114:0x01dd, B:116:0x01e1, B:118:0x01e5, B:120:0x01f2, B:121:0x01f4, B:128:0x0216, B:130:0x021a, B:132:0x021e, B:134:0x0226, B:140:0x0232, B:142:0x0236, B:144:0x023a, B:146:0x0242, B:148:0x024a, B:150:0x024e, B:152:0x0252, B:155:0x025c, B:157:0x0260, B:159:0x0264, B:161:0x026c, B:164:0x0275, B:166:0x0279, B:168:0x027d, B:170:0x0281, B:172:0x0285, B:174:0x028d, B:180:0x0299, B:182:0x029d, B:184:0x02a5, B:186:0x02a9, B:188:0x02ad, B:190:0x02b5, B:192:0x02b9, B:194:0x02bd, B:197:0x02c6, B:199:0x02ca, B:201:0x02d2, B:203:0x02d6, B:205:0x02da, B:206:0x02de, B:208:0x02e4, B:210:0x02ef, B:212:0x02f3, B:214:0x02f7, B:218:0x0301, B:220:0x0305, B:222:0x0309, B:224:0x030d, B:226:0x0314, B:230:0x031d, B:232:0x0326, B:234:0x032a, B:236:0x032e, B:238:0x0332, B:240:0x0336, B:242:0x033e, B:244:0x0342, B:246:0x0346, B:254:0x035b, B:255:0x0364, B:257:0x036a, B:259:0x037b, B:263:0x0387, B:265:0x038b, B:267:0x038f, B:269:0x0393, B:271:0x0397, B:273:0x039f, B:275:0x03a3, B:277:0x03a7, B:302:0x03e2, B:304:0x03e6, B:306:0x03ea, B:308:0x03ee, B:310:0x03f2, B:312:0x03fb, B:314:0x0402, B:319:0x040e, B:279:0x03ad, B:281:0x03b1, B:283:0x03b5, B:286:0x03bd, B:288:0x03c1, B:290:0x03c5, B:293:0x03cd, B:295:0x03d1, B:297:0x03d5, B:247:0x034b, B:249:0x034f, B:251:0x0353, B:261:0x0382, B:123:0x01fe, B:124:0x0203, B:21:0x0068, B:103:0x01a8, B:107:0x01b8, B:24:0x0078, B:41:0x00e4, B:43:0x00ea, B:45:0x00ee, B:47:0x00f2, B:49:0x00fa, B:51:0x00fe, B:53:0x0102, B:55:0x0106, B:57:0x010a, B:60:0x0114, B:70:0x0128, B:76:0x0133, B:78:0x0137, B:80:0x013b, B:82:0x013f, B:84:0x0146, B:86:0x014a, B:88:0x0157, B:90:0x015b, B:95:0x0168, B:97:0x016c, B:99:0x0172, B:63:0x011a, B:65:0x011e, B:67:0x0122, B:320:0x041a, B:321:0x041f, B:27:0x0083, B:33:0x00bd, B:37:0x00cd, B:30:0x008d), top: B:325:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0295  */
    /* JADX WARN: Code duplicated, block: B:180:0x0299 A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:16:0x004d, B:112:0x01d7, B:114:0x01dd, B:116:0x01e1, B:118:0x01e5, B:120:0x01f2, B:121:0x01f4, B:128:0x0216, B:130:0x021a, B:132:0x021e, B:134:0x0226, B:140:0x0232, B:142:0x0236, B:144:0x023a, B:146:0x0242, B:148:0x024a, B:150:0x024e, B:152:0x0252, B:155:0x025c, B:157:0x0260, B:159:0x0264, B:161:0x026c, B:164:0x0275, B:166:0x0279, B:168:0x027d, B:170:0x0281, B:172:0x0285, B:174:0x028d, B:180:0x0299, B:182:0x029d, B:184:0x02a5, B:186:0x02a9, B:188:0x02ad, B:190:0x02b5, B:192:0x02b9, B:194:0x02bd, B:197:0x02c6, B:199:0x02ca, B:201:0x02d2, B:203:0x02d6, B:205:0x02da, B:206:0x02de, B:208:0x02e4, B:210:0x02ef, B:212:0x02f3, B:214:0x02f7, B:218:0x0301, B:220:0x0305, B:222:0x0309, B:224:0x030d, B:226:0x0314, B:230:0x031d, B:232:0x0326, B:234:0x032a, B:236:0x032e, B:238:0x0332, B:240:0x0336, B:242:0x033e, B:244:0x0342, B:246:0x0346, B:254:0x035b, B:255:0x0364, B:257:0x036a, B:259:0x037b, B:263:0x0387, B:265:0x038b, B:267:0x038f, B:269:0x0393, B:271:0x0397, B:273:0x039f, B:275:0x03a3, B:277:0x03a7, B:302:0x03e2, B:304:0x03e6, B:306:0x03ea, B:308:0x03ee, B:310:0x03f2, B:312:0x03fb, B:314:0x0402, B:319:0x040e, B:279:0x03ad, B:281:0x03b1, B:283:0x03b5, B:286:0x03bd, B:288:0x03c1, B:290:0x03c5, B:293:0x03cd, B:295:0x03d1, B:297:0x03d5, B:247:0x034b, B:249:0x034f, B:251:0x0353, B:261:0x0382, B:123:0x01fe, B:124:0x0203, B:21:0x0068, B:103:0x01a8, B:107:0x01b8, B:24:0x0078, B:41:0x00e4, B:43:0x00ea, B:45:0x00ee, B:47:0x00f2, B:49:0x00fa, B:51:0x00fe, B:53:0x0102, B:55:0x0106, B:57:0x010a, B:60:0x0114, B:70:0x0128, B:76:0x0133, B:78:0x0137, B:80:0x013b, B:82:0x013f, B:84:0x0146, B:86:0x014a, B:88:0x0157, B:90:0x015b, B:95:0x0168, B:97:0x016c, B:99:0x0172, B:63:0x011a, B:65:0x011e, B:67:0x0122, B:320:0x041a, B:321:0x041f, B:27:0x0083, B:33:0x00bd, B:37:0x00cd, B:30:0x008d), top: B:325:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:197:0x02c6 A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:16:0x004d, B:112:0x01d7, B:114:0x01dd, B:116:0x01e1, B:118:0x01e5, B:120:0x01f2, B:121:0x01f4, B:128:0x0216, B:130:0x021a, B:132:0x021e, B:134:0x0226, B:140:0x0232, B:142:0x0236, B:144:0x023a, B:146:0x0242, B:148:0x024a, B:150:0x024e, B:152:0x0252, B:155:0x025c, B:157:0x0260, B:159:0x0264, B:161:0x026c, B:164:0x0275, B:166:0x0279, B:168:0x027d, B:170:0x0281, B:172:0x0285, B:174:0x028d, B:180:0x0299, B:182:0x029d, B:184:0x02a5, B:186:0x02a9, B:188:0x02ad, B:190:0x02b5, B:192:0x02b9, B:194:0x02bd, B:197:0x02c6, B:199:0x02ca, B:201:0x02d2, B:203:0x02d6, B:205:0x02da, B:206:0x02de, B:208:0x02e4, B:210:0x02ef, B:212:0x02f3, B:214:0x02f7, B:218:0x0301, B:220:0x0305, B:222:0x0309, B:224:0x030d, B:226:0x0314, B:230:0x031d, B:232:0x0326, B:234:0x032a, B:236:0x032e, B:238:0x0332, B:240:0x0336, B:242:0x033e, B:244:0x0342, B:246:0x0346, B:254:0x035b, B:255:0x0364, B:257:0x036a, B:259:0x037b, B:263:0x0387, B:265:0x038b, B:267:0x038f, B:269:0x0393, B:271:0x0397, B:273:0x039f, B:275:0x03a3, B:277:0x03a7, B:302:0x03e2, B:304:0x03e6, B:306:0x03ea, B:308:0x03ee, B:310:0x03f2, B:312:0x03fb, B:314:0x0402, B:319:0x040e, B:279:0x03ad, B:281:0x03b1, B:283:0x03b5, B:286:0x03bd, B:288:0x03c1, B:290:0x03c5, B:293:0x03cd, B:295:0x03d1, B:297:0x03d5, B:247:0x034b, B:249:0x034f, B:251:0x0353, B:261:0x0382, B:123:0x01fe, B:124:0x0203, B:21:0x0068, B:103:0x01a8, B:107:0x01b8, B:24:0x0078, B:41:0x00e4, B:43:0x00ea, B:45:0x00ee, B:47:0x00f2, B:49:0x00fa, B:51:0x00fe, B:53:0x0102, B:55:0x0106, B:57:0x010a, B:60:0x0114, B:70:0x0128, B:76:0x0133, B:78:0x0137, B:80:0x013b, B:82:0x013f, B:84:0x0146, B:86:0x014a, B:88:0x0157, B:90:0x015b, B:95:0x0168, B:97:0x016c, B:99:0x0172, B:63:0x011a, B:65:0x011e, B:67:0x0122, B:320:0x041a, B:321:0x041f, B:27:0x0083, B:33:0x00bd, B:37:0x00cd, B:30:0x008d), top: B:325:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x0312  */
    /* JADX WARN: Code duplicated, block: B:228:0x0318  */
    /* JADX WARN: Code duplicated, block: B:229:0x031b  */
    /* JADX WARN: Code duplicated, block: B:232:0x0326 A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:16:0x004d, B:112:0x01d7, B:114:0x01dd, B:116:0x01e1, B:118:0x01e5, B:120:0x01f2, B:121:0x01f4, B:128:0x0216, B:130:0x021a, B:132:0x021e, B:134:0x0226, B:140:0x0232, B:142:0x0236, B:144:0x023a, B:146:0x0242, B:148:0x024a, B:150:0x024e, B:152:0x0252, B:155:0x025c, B:157:0x0260, B:159:0x0264, B:161:0x026c, B:164:0x0275, B:166:0x0279, B:168:0x027d, B:170:0x0281, B:172:0x0285, B:174:0x028d, B:180:0x0299, B:182:0x029d, B:184:0x02a5, B:186:0x02a9, B:188:0x02ad, B:190:0x02b5, B:192:0x02b9, B:194:0x02bd, B:197:0x02c6, B:199:0x02ca, B:201:0x02d2, B:203:0x02d6, B:205:0x02da, B:206:0x02de, B:208:0x02e4, B:210:0x02ef, B:212:0x02f3, B:214:0x02f7, B:218:0x0301, B:220:0x0305, B:222:0x0309, B:224:0x030d, B:226:0x0314, B:230:0x031d, B:232:0x0326, B:234:0x032a, B:236:0x032e, B:238:0x0332, B:240:0x0336, B:242:0x033e, B:244:0x0342, B:246:0x0346, B:254:0x035b, B:255:0x0364, B:257:0x036a, B:259:0x037b, B:263:0x0387, B:265:0x038b, B:267:0x038f, B:269:0x0393, B:271:0x0397, B:273:0x039f, B:275:0x03a3, B:277:0x03a7, B:302:0x03e2, B:304:0x03e6, B:306:0x03ea, B:308:0x03ee, B:310:0x03f2, B:312:0x03fb, B:314:0x0402, B:319:0x040e, B:279:0x03ad, B:281:0x03b1, B:283:0x03b5, B:286:0x03bd, B:288:0x03c1, B:290:0x03c5, B:293:0x03cd, B:295:0x03d1, B:297:0x03d5, B:247:0x034b, B:249:0x034f, B:251:0x0353, B:261:0x0382, B:123:0x01fe, B:124:0x0203, B:21:0x0068, B:103:0x01a8, B:107:0x01b8, B:24:0x0078, B:41:0x00e4, B:43:0x00ea, B:45:0x00ee, B:47:0x00f2, B:49:0x00fa, B:51:0x00fe, B:53:0x0102, B:55:0x0106, B:57:0x010a, B:60:0x0114, B:70:0x0128, B:76:0x0133, B:78:0x0137, B:80:0x013b, B:82:0x013f, B:84:0x0146, B:86:0x014a, B:88:0x0157, B:90:0x015b, B:95:0x0168, B:97:0x016c, B:99:0x0172, B:63:0x011a, B:65:0x011e, B:67:0x0122, B:320:0x041a, B:321:0x041f, B:27:0x0083, B:33:0x00bd, B:37:0x00cd, B:30:0x008d), top: B:325:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:261:0x0382 A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:16:0x004d, B:112:0x01d7, B:114:0x01dd, B:116:0x01e1, B:118:0x01e5, B:120:0x01f2, B:121:0x01f4, B:128:0x0216, B:130:0x021a, B:132:0x021e, B:134:0x0226, B:140:0x0232, B:142:0x0236, B:144:0x023a, B:146:0x0242, B:148:0x024a, B:150:0x024e, B:152:0x0252, B:155:0x025c, B:157:0x0260, B:159:0x0264, B:161:0x026c, B:164:0x0275, B:166:0x0279, B:168:0x027d, B:170:0x0281, B:172:0x0285, B:174:0x028d, B:180:0x0299, B:182:0x029d, B:184:0x02a5, B:186:0x02a9, B:188:0x02ad, B:190:0x02b5, B:192:0x02b9, B:194:0x02bd, B:197:0x02c6, B:199:0x02ca, B:201:0x02d2, B:203:0x02d6, B:205:0x02da, B:206:0x02de, B:208:0x02e4, B:210:0x02ef, B:212:0x02f3, B:214:0x02f7, B:218:0x0301, B:220:0x0305, B:222:0x0309, B:224:0x030d, B:226:0x0314, B:230:0x031d, B:232:0x0326, B:234:0x032a, B:236:0x032e, B:238:0x0332, B:240:0x0336, B:242:0x033e, B:244:0x0342, B:246:0x0346, B:254:0x035b, B:255:0x0364, B:257:0x036a, B:259:0x037b, B:263:0x0387, B:265:0x038b, B:267:0x038f, B:269:0x0393, B:271:0x0397, B:273:0x039f, B:275:0x03a3, B:277:0x03a7, B:302:0x03e2, B:304:0x03e6, B:306:0x03ea, B:308:0x03ee, B:310:0x03f2, B:312:0x03fb, B:314:0x0402, B:319:0x040e, B:279:0x03ad, B:281:0x03b1, B:283:0x03b5, B:286:0x03bd, B:288:0x03c1, B:290:0x03c5, B:293:0x03cd, B:295:0x03d1, B:297:0x03d5, B:247:0x034b, B:249:0x034f, B:251:0x0353, B:261:0x0382, B:123:0x01fe, B:124:0x0203, B:21:0x0068, B:103:0x01a8, B:107:0x01b8, B:24:0x0078, B:41:0x00e4, B:43:0x00ea, B:45:0x00ee, B:47:0x00f2, B:49:0x00fa, B:51:0x00fe, B:53:0x0102, B:55:0x0106, B:57:0x010a, B:60:0x0114, B:70:0x0128, B:76:0x0133, B:78:0x0137, B:80:0x013b, B:82:0x013f, B:84:0x0146, B:86:0x014a, B:88:0x0157, B:90:0x015b, B:95:0x0168, B:97:0x016c, B:99:0x0172, B:63:0x011a, B:65:0x011e, B:67:0x0122, B:320:0x041a, B:321:0x041f, B:27:0x0083, B:33:0x00bd, B:37:0x00cd, B:30:0x008d), top: B:325:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x0387 A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:16:0x004d, B:112:0x01d7, B:114:0x01dd, B:116:0x01e1, B:118:0x01e5, B:120:0x01f2, B:121:0x01f4, B:128:0x0216, B:130:0x021a, B:132:0x021e, B:134:0x0226, B:140:0x0232, B:142:0x0236, B:144:0x023a, B:146:0x0242, B:148:0x024a, B:150:0x024e, B:152:0x0252, B:155:0x025c, B:157:0x0260, B:159:0x0264, B:161:0x026c, B:164:0x0275, B:166:0x0279, B:168:0x027d, B:170:0x0281, B:172:0x0285, B:174:0x028d, B:180:0x0299, B:182:0x029d, B:184:0x02a5, B:186:0x02a9, B:188:0x02ad, B:190:0x02b5, B:192:0x02b9, B:194:0x02bd, B:197:0x02c6, B:199:0x02ca, B:201:0x02d2, B:203:0x02d6, B:205:0x02da, B:206:0x02de, B:208:0x02e4, B:210:0x02ef, B:212:0x02f3, B:214:0x02f7, B:218:0x0301, B:220:0x0305, B:222:0x0309, B:224:0x030d, B:226:0x0314, B:230:0x031d, B:232:0x0326, B:234:0x032a, B:236:0x032e, B:238:0x0332, B:240:0x0336, B:242:0x033e, B:244:0x0342, B:246:0x0346, B:254:0x035b, B:255:0x0364, B:257:0x036a, B:259:0x037b, B:263:0x0387, B:265:0x038b, B:267:0x038f, B:269:0x0393, B:271:0x0397, B:273:0x039f, B:275:0x03a3, B:277:0x03a7, B:302:0x03e2, B:304:0x03e6, B:306:0x03ea, B:308:0x03ee, B:310:0x03f2, B:312:0x03fb, B:314:0x0402, B:319:0x040e, B:279:0x03ad, B:281:0x03b1, B:283:0x03b5, B:286:0x03bd, B:288:0x03c1, B:290:0x03c5, B:293:0x03cd, B:295:0x03d1, B:297:0x03d5, B:247:0x034b, B:249:0x034f, B:251:0x0353, B:261:0x0382, B:123:0x01fe, B:124:0x0203, B:21:0x0068, B:103:0x01a8, B:107:0x01b8, B:24:0x0078, B:41:0x00e4, B:43:0x00ea, B:45:0x00ee, B:47:0x00f2, B:49:0x00fa, B:51:0x00fe, B:53:0x0102, B:55:0x0106, B:57:0x010a, B:60:0x0114, B:70:0x0128, B:76:0x0133, B:78:0x0137, B:80:0x013b, B:82:0x013f, B:84:0x0146, B:86:0x014a, B:88:0x0157, B:90:0x015b, B:95:0x0168, B:97:0x016c, B:99:0x0172, B:63:0x011a, B:65:0x011e, B:67:0x0122, B:320:0x041a, B:321:0x041f, B:27:0x0083, B:33:0x00bd, B:37:0x00cd, B:30:0x008d), top: B:325:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:300:0x03de  */
    /* JADX WARN: Code duplicated, block: B:302:0x03e2 A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:16:0x004d, B:112:0x01d7, B:114:0x01dd, B:116:0x01e1, B:118:0x01e5, B:120:0x01f2, B:121:0x01f4, B:128:0x0216, B:130:0x021a, B:132:0x021e, B:134:0x0226, B:140:0x0232, B:142:0x0236, B:144:0x023a, B:146:0x0242, B:148:0x024a, B:150:0x024e, B:152:0x0252, B:155:0x025c, B:157:0x0260, B:159:0x0264, B:161:0x026c, B:164:0x0275, B:166:0x0279, B:168:0x027d, B:170:0x0281, B:172:0x0285, B:174:0x028d, B:180:0x0299, B:182:0x029d, B:184:0x02a5, B:186:0x02a9, B:188:0x02ad, B:190:0x02b5, B:192:0x02b9, B:194:0x02bd, B:197:0x02c6, B:199:0x02ca, B:201:0x02d2, B:203:0x02d6, B:205:0x02da, B:206:0x02de, B:208:0x02e4, B:210:0x02ef, B:212:0x02f3, B:214:0x02f7, B:218:0x0301, B:220:0x0305, B:222:0x0309, B:224:0x030d, B:226:0x0314, B:230:0x031d, B:232:0x0326, B:234:0x032a, B:236:0x032e, B:238:0x0332, B:240:0x0336, B:242:0x033e, B:244:0x0342, B:246:0x0346, B:254:0x035b, B:255:0x0364, B:257:0x036a, B:259:0x037b, B:263:0x0387, B:265:0x038b, B:267:0x038f, B:269:0x0393, B:271:0x0397, B:273:0x039f, B:275:0x03a3, B:277:0x03a7, B:302:0x03e2, B:304:0x03e6, B:306:0x03ea, B:308:0x03ee, B:310:0x03f2, B:312:0x03fb, B:314:0x0402, B:319:0x040e, B:279:0x03ad, B:281:0x03b1, B:283:0x03b5, B:286:0x03bd, B:288:0x03c1, B:290:0x03c5, B:293:0x03cd, B:295:0x03d1, B:297:0x03d5, B:247:0x034b, B:249:0x034f, B:251:0x0353, B:261:0x0382, B:123:0x01fe, B:124:0x0203, B:21:0x0068, B:103:0x01a8, B:107:0x01b8, B:24:0x0078, B:41:0x00e4, B:43:0x00ea, B:45:0x00ee, B:47:0x00f2, B:49:0x00fa, B:51:0x00fe, B:53:0x0102, B:55:0x0106, B:57:0x010a, B:60:0x0114, B:70:0x0128, B:76:0x0133, B:78:0x0137, B:80:0x013b, B:82:0x013f, B:84:0x0146, B:86:0x014a, B:88:0x0157, B:90:0x015b, B:95:0x0168, B:97:0x016c, B:99:0x0172, B:63:0x011a, B:65:0x011e, B:67:0x0122, B:320:0x041a, B:321:0x041f, B:27:0x0083, B:33:0x00bd, B:37:0x00cd, B:30:0x008d), top: B:325:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:311:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:314:0x0402 A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:16:0x004d, B:112:0x01d7, B:114:0x01dd, B:116:0x01e1, B:118:0x01e5, B:120:0x01f2, B:121:0x01f4, B:128:0x0216, B:130:0x021a, B:132:0x021e, B:134:0x0226, B:140:0x0232, B:142:0x0236, B:144:0x023a, B:146:0x0242, B:148:0x024a, B:150:0x024e, B:152:0x0252, B:155:0x025c, B:157:0x0260, B:159:0x0264, B:161:0x026c, B:164:0x0275, B:166:0x0279, B:168:0x027d, B:170:0x0281, B:172:0x0285, B:174:0x028d, B:180:0x0299, B:182:0x029d, B:184:0x02a5, B:186:0x02a9, B:188:0x02ad, B:190:0x02b5, B:192:0x02b9, B:194:0x02bd, B:197:0x02c6, B:199:0x02ca, B:201:0x02d2, B:203:0x02d6, B:205:0x02da, B:206:0x02de, B:208:0x02e4, B:210:0x02ef, B:212:0x02f3, B:214:0x02f7, B:218:0x0301, B:220:0x0305, B:222:0x0309, B:224:0x030d, B:226:0x0314, B:230:0x031d, B:232:0x0326, B:234:0x032a, B:236:0x032e, B:238:0x0332, B:240:0x0336, B:242:0x033e, B:244:0x0342, B:246:0x0346, B:254:0x035b, B:255:0x0364, B:257:0x036a, B:259:0x037b, B:263:0x0387, B:265:0x038b, B:267:0x038f, B:269:0x0393, B:271:0x0397, B:273:0x039f, B:275:0x03a3, B:277:0x03a7, B:302:0x03e2, B:304:0x03e6, B:306:0x03ea, B:308:0x03ee, B:310:0x03f2, B:312:0x03fb, B:314:0x0402, B:319:0x040e, B:279:0x03ad, B:281:0x03b1, B:283:0x03b5, B:286:0x03bd, B:288:0x03c1, B:290:0x03c5, B:293:0x03cd, B:295:0x03d1, B:297:0x03d5, B:247:0x034b, B:249:0x034f, B:251:0x0353, B:261:0x0382, B:123:0x01fe, B:124:0x0203, B:21:0x0068, B:103:0x01a8, B:107:0x01b8, B:24:0x0078, B:41:0x00e4, B:43:0x00ea, B:45:0x00ee, B:47:0x00f2, B:49:0x00fa, B:51:0x00fe, B:53:0x0102, B:55:0x0106, B:57:0x010a, B:60:0x0114, B:70:0x0128, B:76:0x0133, B:78:0x0137, B:80:0x013b, B:82:0x013f, B:84:0x0146, B:86:0x014a, B:88:0x0157, B:90:0x015b, B:95:0x0168, B:97:0x016c, B:99:0x0172, B:63:0x011a, B:65:0x011e, B:67:0x0122, B:320:0x041a, B:321:0x041f, B:27:0x0083, B:33:0x00bd, B:37:0x00cd, B:30:0x008d), top: B:325:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:316:0x0408  */
    /* JADX WARN: Code duplicated, block: B:318:0x040c  */
    /* JADX WARN: Code duplicated, block: B:320:0x041a A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:16:0x004d, B:112:0x01d7, B:114:0x01dd, B:116:0x01e1, B:118:0x01e5, B:120:0x01f2, B:121:0x01f4, B:128:0x0216, B:130:0x021a, B:132:0x021e, B:134:0x0226, B:140:0x0232, B:142:0x0236, B:144:0x023a, B:146:0x0242, B:148:0x024a, B:150:0x024e, B:152:0x0252, B:155:0x025c, B:157:0x0260, B:159:0x0264, B:161:0x026c, B:164:0x0275, B:166:0x0279, B:168:0x027d, B:170:0x0281, B:172:0x0285, B:174:0x028d, B:180:0x0299, B:182:0x029d, B:184:0x02a5, B:186:0x02a9, B:188:0x02ad, B:190:0x02b5, B:192:0x02b9, B:194:0x02bd, B:197:0x02c6, B:199:0x02ca, B:201:0x02d2, B:203:0x02d6, B:205:0x02da, B:206:0x02de, B:208:0x02e4, B:210:0x02ef, B:212:0x02f3, B:214:0x02f7, B:218:0x0301, B:220:0x0305, B:222:0x0309, B:224:0x030d, B:226:0x0314, B:230:0x031d, B:232:0x0326, B:234:0x032a, B:236:0x032e, B:238:0x0332, B:240:0x0336, B:242:0x033e, B:244:0x0342, B:246:0x0346, B:254:0x035b, B:255:0x0364, B:257:0x036a, B:259:0x037b, B:263:0x0387, B:265:0x038b, B:267:0x038f, B:269:0x0393, B:271:0x0397, B:273:0x039f, B:275:0x03a3, B:277:0x03a7, B:302:0x03e2, B:304:0x03e6, B:306:0x03ea, B:308:0x03ee, B:310:0x03f2, B:312:0x03fb, B:314:0x0402, B:319:0x040e, B:279:0x03ad, B:281:0x03b1, B:283:0x03b5, B:286:0x03bd, B:288:0x03c1, B:290:0x03c5, B:293:0x03cd, B:295:0x03d1, B:297:0x03d5, B:247:0x034b, B:249:0x034f, B:251:0x0353, B:261:0x0382, B:123:0x01fe, B:124:0x0203, B:21:0x0068, B:103:0x01a8, B:107:0x01b8, B:24:0x0078, B:41:0x00e4, B:43:0x00ea, B:45:0x00ee, B:47:0x00f2, B:49:0x00fa, B:51:0x00fe, B:53:0x0102, B:55:0x0106, B:57:0x010a, B:60:0x0114, B:70:0x0128, B:76:0x0133, B:78:0x0137, B:80:0x013b, B:82:0x013f, B:84:0x0146, B:86:0x014a, B:88:0x0157, B:90:0x015b, B:95:0x0168, B:97:0x016c, B:99:0x0172, B:63:0x011a, B:65:0x011e, B:67:0x0122, B:320:0x041a, B:321:0x041f, B:27:0x0083, B:33:0x00bd, B:37:0x00cd, B:30:0x008d), top: B:325:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4 A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:16:0x004d, B:112:0x01d7, B:114:0x01dd, B:116:0x01e1, B:118:0x01e5, B:120:0x01f2, B:121:0x01f4, B:128:0x0216, B:130:0x021a, B:132:0x021e, B:134:0x0226, B:140:0x0232, B:142:0x0236, B:144:0x023a, B:146:0x0242, B:148:0x024a, B:150:0x024e, B:152:0x0252, B:155:0x025c, B:157:0x0260, B:159:0x0264, B:161:0x026c, B:164:0x0275, B:166:0x0279, B:168:0x027d, B:170:0x0281, B:172:0x0285, B:174:0x028d, B:180:0x0299, B:182:0x029d, B:184:0x02a5, B:186:0x02a9, B:188:0x02ad, B:190:0x02b5, B:192:0x02b9, B:194:0x02bd, B:197:0x02c6, B:199:0x02ca, B:201:0x02d2, B:203:0x02d6, B:205:0x02da, B:206:0x02de, B:208:0x02e4, B:210:0x02ef, B:212:0x02f3, B:214:0x02f7, B:218:0x0301, B:220:0x0305, B:222:0x0309, B:224:0x030d, B:226:0x0314, B:230:0x031d, B:232:0x0326, B:234:0x032a, B:236:0x032e, B:238:0x0332, B:240:0x0336, B:242:0x033e, B:244:0x0342, B:246:0x0346, B:254:0x035b, B:255:0x0364, B:257:0x036a, B:259:0x037b, B:263:0x0387, B:265:0x038b, B:267:0x038f, B:269:0x0393, B:271:0x0397, B:273:0x039f, B:275:0x03a3, B:277:0x03a7, B:302:0x03e2, B:304:0x03e6, B:306:0x03ea, B:308:0x03ee, B:310:0x03f2, B:312:0x03fb, B:314:0x0402, B:319:0x040e, B:279:0x03ad, B:281:0x03b1, B:283:0x03b5, B:286:0x03bd, B:288:0x03c1, B:290:0x03c5, B:293:0x03cd, B:295:0x03d1, B:297:0x03d5, B:247:0x034b, B:249:0x034f, B:251:0x0353, B:261:0x0382, B:123:0x01fe, B:124:0x0203, B:21:0x0068, B:103:0x01a8, B:107:0x01b8, B:24:0x0078, B:41:0x00e4, B:43:0x00ea, B:45:0x00ee, B:47:0x00f2, B:49:0x00fa, B:51:0x00fe, B:53:0x0102, B:55:0x0106, B:57:0x010a, B:60:0x0114, B:70:0x0128, B:76:0x0133, B:78:0x0137, B:80:0x013b, B:82:0x013f, B:84:0x0146, B:86:0x014a, B:88:0x0157, B:90:0x015b, B:95:0x0168, B:97:0x016c, B:99:0x0172, B:63:0x011a, B:65:0x011e, B:67:0x0122, B:320:0x041a, B:321:0x041f, B:27:0x0083, B:33:0x00bd, B:37:0x00cd, B:30:0x008d), top: B:325:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0111  */
    /* JADX WARN: Code duplicated, block: B:62:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x011a A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:16:0x004d, B:112:0x01d7, B:114:0x01dd, B:116:0x01e1, B:118:0x01e5, B:120:0x01f2, B:121:0x01f4, B:128:0x0216, B:130:0x021a, B:132:0x021e, B:134:0x0226, B:140:0x0232, B:142:0x0236, B:144:0x023a, B:146:0x0242, B:148:0x024a, B:150:0x024e, B:152:0x0252, B:155:0x025c, B:157:0x0260, B:159:0x0264, B:161:0x026c, B:164:0x0275, B:166:0x0279, B:168:0x027d, B:170:0x0281, B:172:0x0285, B:174:0x028d, B:180:0x0299, B:182:0x029d, B:184:0x02a5, B:186:0x02a9, B:188:0x02ad, B:190:0x02b5, B:192:0x02b9, B:194:0x02bd, B:197:0x02c6, B:199:0x02ca, B:201:0x02d2, B:203:0x02d6, B:205:0x02da, B:206:0x02de, B:208:0x02e4, B:210:0x02ef, B:212:0x02f3, B:214:0x02f7, B:218:0x0301, B:220:0x0305, B:222:0x0309, B:224:0x030d, B:226:0x0314, B:230:0x031d, B:232:0x0326, B:234:0x032a, B:236:0x032e, B:238:0x0332, B:240:0x0336, B:242:0x033e, B:244:0x0342, B:246:0x0346, B:254:0x035b, B:255:0x0364, B:257:0x036a, B:259:0x037b, B:263:0x0387, B:265:0x038b, B:267:0x038f, B:269:0x0393, B:271:0x0397, B:273:0x039f, B:275:0x03a3, B:277:0x03a7, B:302:0x03e2, B:304:0x03e6, B:306:0x03ea, B:308:0x03ee, B:310:0x03f2, B:312:0x03fb, B:314:0x0402, B:319:0x040e, B:279:0x03ad, B:281:0x03b1, B:283:0x03b5, B:286:0x03bd, B:288:0x03c1, B:290:0x03c5, B:293:0x03cd, B:295:0x03d1, B:297:0x03d5, B:247:0x034b, B:249:0x034f, B:251:0x0353, B:261:0x0382, B:123:0x01fe, B:124:0x0203, B:21:0x0068, B:103:0x01a8, B:107:0x01b8, B:24:0x0078, B:41:0x00e4, B:43:0x00ea, B:45:0x00ee, B:47:0x00f2, B:49:0x00fa, B:51:0x00fe, B:53:0x0102, B:55:0x0106, B:57:0x010a, B:60:0x0114, B:70:0x0128, B:76:0x0133, B:78:0x0137, B:80:0x013b, B:82:0x013f, B:84:0x0146, B:86:0x014a, B:88:0x0157, B:90:0x015b, B:95:0x0168, B:97:0x016c, B:99:0x0172, B:63:0x011a, B:65:0x011e, B:67:0x0122, B:320:0x041a, B:321:0x041f, B:27:0x0083, B:33:0x00bd, B:37:0x00cd, B:30:0x008d), top: B:325:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0125  */
    /* JADX WARN: Code duplicated, block: B:70:0x0128 A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:16:0x004d, B:112:0x01d7, B:114:0x01dd, B:116:0x01e1, B:118:0x01e5, B:120:0x01f2, B:121:0x01f4, B:128:0x0216, B:130:0x021a, B:132:0x021e, B:134:0x0226, B:140:0x0232, B:142:0x0236, B:144:0x023a, B:146:0x0242, B:148:0x024a, B:150:0x024e, B:152:0x0252, B:155:0x025c, B:157:0x0260, B:159:0x0264, B:161:0x026c, B:164:0x0275, B:166:0x0279, B:168:0x027d, B:170:0x0281, B:172:0x0285, B:174:0x028d, B:180:0x0299, B:182:0x029d, B:184:0x02a5, B:186:0x02a9, B:188:0x02ad, B:190:0x02b5, B:192:0x02b9, B:194:0x02bd, B:197:0x02c6, B:199:0x02ca, B:201:0x02d2, B:203:0x02d6, B:205:0x02da, B:206:0x02de, B:208:0x02e4, B:210:0x02ef, B:212:0x02f3, B:214:0x02f7, B:218:0x0301, B:220:0x0305, B:222:0x0309, B:224:0x030d, B:226:0x0314, B:230:0x031d, B:232:0x0326, B:234:0x032a, B:236:0x032e, B:238:0x0332, B:240:0x0336, B:242:0x033e, B:244:0x0342, B:246:0x0346, B:254:0x035b, B:255:0x0364, B:257:0x036a, B:259:0x037b, B:263:0x0387, B:265:0x038b, B:267:0x038f, B:269:0x0393, B:271:0x0397, B:273:0x039f, B:275:0x03a3, B:277:0x03a7, B:302:0x03e2, B:304:0x03e6, B:306:0x03ea, B:308:0x03ee, B:310:0x03f2, B:312:0x03fb, B:314:0x0402, B:319:0x040e, B:279:0x03ad, B:281:0x03b1, B:283:0x03b5, B:286:0x03bd, B:288:0x03c1, B:290:0x03c5, B:293:0x03cd, B:295:0x03d1, B:297:0x03d5, B:247:0x034b, B:249:0x034f, B:251:0x0353, B:261:0x0382, B:123:0x01fe, B:124:0x0203, B:21:0x0068, B:103:0x01a8, B:107:0x01b8, B:24:0x0078, B:41:0x00e4, B:43:0x00ea, B:45:0x00ee, B:47:0x00f2, B:49:0x00fa, B:51:0x00fe, B:53:0x0102, B:55:0x0106, B:57:0x010a, B:60:0x0114, B:70:0x0128, B:76:0x0133, B:78:0x0137, B:80:0x013b, B:82:0x013f, B:84:0x0146, B:86:0x014a, B:88:0x0157, B:90:0x015b, B:95:0x0168, B:97:0x016c, B:99:0x0172, B:63:0x011a, B:65:0x011e, B:67:0x0122, B:320:0x041a, B:321:0x041f, B:27:0x0083, B:33:0x00bd, B:37:0x00cd, B:30:0x008d), top: B:325:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x012b  */
    /* JADX WARN: Code duplicated, block: B:73:0x012e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0130  */
    /* JADX WARN: Code duplicated, block: B:81:0x013e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0156  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0168 A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:16:0x004d, B:112:0x01d7, B:114:0x01dd, B:116:0x01e1, B:118:0x01e5, B:120:0x01f2, B:121:0x01f4, B:128:0x0216, B:130:0x021a, B:132:0x021e, B:134:0x0226, B:140:0x0232, B:142:0x0236, B:144:0x023a, B:146:0x0242, B:148:0x024a, B:150:0x024e, B:152:0x0252, B:155:0x025c, B:157:0x0260, B:159:0x0264, B:161:0x026c, B:164:0x0275, B:166:0x0279, B:168:0x027d, B:170:0x0281, B:172:0x0285, B:174:0x028d, B:180:0x0299, B:182:0x029d, B:184:0x02a5, B:186:0x02a9, B:188:0x02ad, B:190:0x02b5, B:192:0x02b9, B:194:0x02bd, B:197:0x02c6, B:199:0x02ca, B:201:0x02d2, B:203:0x02d6, B:205:0x02da, B:206:0x02de, B:208:0x02e4, B:210:0x02ef, B:212:0x02f3, B:214:0x02f7, B:218:0x0301, B:220:0x0305, B:222:0x0309, B:224:0x030d, B:226:0x0314, B:230:0x031d, B:232:0x0326, B:234:0x032a, B:236:0x032e, B:238:0x0332, B:240:0x0336, B:242:0x033e, B:244:0x0342, B:246:0x0346, B:254:0x035b, B:255:0x0364, B:257:0x036a, B:259:0x037b, B:263:0x0387, B:265:0x038b, B:267:0x038f, B:269:0x0393, B:271:0x0397, B:273:0x039f, B:275:0x03a3, B:277:0x03a7, B:302:0x03e2, B:304:0x03e6, B:306:0x03ea, B:308:0x03ee, B:310:0x03f2, B:312:0x03fb, B:314:0x0402, B:319:0x040e, B:279:0x03ad, B:281:0x03b1, B:283:0x03b5, B:286:0x03bd, B:288:0x03c1, B:290:0x03c5, B:293:0x03cd, B:295:0x03d1, B:297:0x03d5, B:247:0x034b, B:249:0x034f, B:251:0x0353, B:261:0x0382, B:123:0x01fe, B:124:0x0203, B:21:0x0068, B:103:0x01a8, B:107:0x01b8, B:24:0x0078, B:41:0x00e4, B:43:0x00ea, B:45:0x00ee, B:47:0x00f2, B:49:0x00fa, B:51:0x00fe, B:53:0x0102, B:55:0x0106, B:57:0x010a, B:60:0x0114, B:70:0x0128, B:76:0x0133, B:78:0x0137, B:80:0x013b, B:82:0x013f, B:84:0x0146, B:86:0x014a, B:88:0x0157, B:90:0x015b, B:95:0x0168, B:97:0x016c, B:99:0x0172, B:63:0x011a, B:65:0x011e, B:67:0x0122, B:320:0x041a, B:321:0x041f, B:27:0x0083, B:33:0x00bd, B:37:0x00cd, B:30:0x008d), top: B:325:0x0033 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [s42] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6, types: [mr0] */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [pe] */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [fu4] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [fu4] */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r28v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v5, types: [ns] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [tv3] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3, types: [s42] */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v44, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v6, types: [kv3] */
    /* JADX INFO: renamed from: f */
    public final Object m10205f(String str, z80 z80Var) {
        oy4 oy4Var;
        int i;
        yp2 yp2Var;
        Object objM2825b;
        ?? M3702b;
        Object objBodyNullable;
        yp2 yp2Var2;
        C2575ns c2575ns;
        C0442ar c0442ar;
        ?? r7;
        yp2 yp2Var3;
        yo2 yo2Var;
        xo2 xo2Var;
        Object obj;
        int i2;
        ?? r6;
        bm3 bm3Var;
        ?? M10201d;
        yp2 yp2Var4;
        List list;
        String strM4781m;
        ty4 ty4Var;
        String str2;
        C2575ns c2575ns2;
        int i3;
        yp2 yp2Var5;
        bm3 bm3Var2;
        List list2;
        C2536ms c2536ms;
        C2433ks c2433ks;
        yp2 yp2Var6;
        C2536ms c2536ms2;
        List list3;
        gc4 gc4Var;
        fc4 fc4Var;
        ec4 ec4Var;
        tv3 tv3Var;
        List list4;
        kv3 kv3Var;
        ?? r3;
        ?? M3702b2;
        yp2 yp2Var7;
        ?? r4;
        String str3;
        ?? c2657pe;
        ?? r21;
        String str4;
        ?? r24;
        ?? r25;
        boolean z;
        C0442ar c0442ar2;
        ?? arrayList;
        ?? r29;
        ?? M4781m;
        List list5;
        ?? r31;
        ?? r8;
        C2536ms c2536ms3;
        C2433ks c2433ks2;
        tv3 tv3Var2;
        List list6;
        C2536ms c2536ms4;
        C2433ks c2433ks3;
        tv3 tv3Var3;
        List list7;
        kv3 kv3Var2;
        ?? M4781m2;
        List list8;
        List list9;
        String strM10765d;
        List list10;
        String strM4781m2;
        List list11;
        C2536ms c2536ms5;
        C2433ks c2433ks4;
        tv3 tv3Var4;
        List list12;
        kv3 kv3Var3;
        ?? r9;
        List list13;
        ArrayList arrayListM10767f;
        List list14;
        ArrayList arrayListM10767f2;
        List list15;
        xp2 xp2Var;
        fj2 fj2Var;
        List list16;
        ?? r1;
        vi2 vi2Var;
        xr2 xr2Var;
        dq1 dq1Var;
        List list17;
        xp2 xp2Var2;
        fj2 fj2Var2;
        List list18;
        aj2 aj2Var;
        vi2 vi2Var2;
        xr2 xr2Var2;
        he4 he4Var;
        ge4 ge4Var;
        je4 je4Var;
        List list19;
        be4 be4Var;
        String str5;
        wr3 wr3Var;
        List list20;
        tr3 tr3Var;
        wr3 wr3Var2;
        List list21;
        tr3 tr3Var2;
        C3012xq c3012xq;
        wr3 wr3Var3;
        List list22;
        tr3 tr3Var3;
        String str6;
        ?? r5;
        C1542hr c1542hr;
        List list23;
        ty4 ty4Var2 = this;
        String str7 = str;
        if (z80Var instanceof oy4) {
            oy4Var = (oy4) z80Var;
            int i4 = oy4Var.f13025y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                oy4Var.f13025y = i4 - Integer.MIN_VALUE;
            } else {
                oy4Var = new oy4(ty4Var2, z80Var);
            }
        } else {
            oy4Var = new oy4(ty4Var2, z80Var);
        }
        oy4 oy4Var2 = oy4Var;
        Object objBodyNullable2 = oy4Var2.f13023w;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i5 = oy4Var2.f13025y;
        try {
            try {
                if (i5 == 0) {
                    AbstractC2425a.m6890b(objBodyNullable2);
                    cx1 cx1Var = f16607b;
                    vy4.Companion.getClass();
                    oy4Var2.f13016a = str7;
                    oy4Var2.f13017b = ty4Var2;
                    oy4Var2.f13025y = 1;
                    i = 1;
                    yp2Var = null;
                    objM2825b = cx1.m2825b(cx1Var, vy4.f17966s, "VL" + str7, null, oy4Var2, 12);
                    if (objM2825b == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i5 == 1) {
                    ty4Var2 = oy4Var2.f13017b;
                    str7 = oy4Var2.f13016a;
                    AbstractC2425a.m6890b(objBodyNullable2);
                    objM2825b = objBodyNullable2;
                    i = 1;
                    yp2Var = null;
                } else {
                    if (i5 == 2) {
                        ty4Var2 = oy4Var2.f13017b;
                        str7 = oy4Var2.f13016a;
                        AbstractC2425a.m6890b(objBodyNullable2);
                        objBodyNullable = objBodyNullable2;
                        i = 1;
                        yp2Var2 = null;
                        if (objBodyNullable != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.music.innertube.models.response.BrowseResponse");
                        }
                        c2575ns = (C2575ns) objBodyNullable;
                        c0442ar = c2575ns.f11341a;
                        if (c0442ar != null || (c2536ms2 = c0442ar.f1063c) == null || (list3 = c2536ms2.f10761a) == null || (gc4Var = (gc4) h10.m4362D0(list3)) == null || (fc4Var = gc4Var.f5774a) == null || (ec4Var = fc4Var.f4947b) == null || (tv3Var = ec4Var.f4253a) == null || (list4 = tv3Var.f16525b) == null) {
                            r7 = yp2Var2;
                        } else {
                            kv3Var = (kv3) h10.m4362D0(list4);
                        }
                        if (r7 != 0 || (yp2Var6 = r7.f9488f) == null) {
                            if (r7 != 0 || (yo2Var = r7.f9489g) == null || (xo2Var = yo2Var.f19885a) == null) {
                                yp2Var3 = yp2Var2;
                            } else {
                                yp2Var3 = xo2Var.f19096b;
                            }
                        }
                        if (r7 != 0) {
                            obj = r7.f9489g;
                        } else {
                            obj = yp2Var2;
                        }
                        if (obj != null) {
                            i2 = i;
                        } else {
                            i2 = 0;
                        }
                        if (c0442ar != null || (c2536ms = c0442ar.f1063c) == null || (c2433ks = c2536ms.f10762b) == null) {
                            r6 = yp2Var2;
                        } else {
                            r6 = c2433ks.f9426a;
                        }
                        bm3Var = new bm3();
                        if (r6 != 0 || (list2 = r6.f16525b) == null) {
                            M10201d = yp2Var2;
                        } else {
                            List listM4395y0 = h10.m4395y0(list2);
                            ty4Var2.getClass();
                            M10201d = m10201d(listM4395y0);
                        }
                        bm3Var.f1638a = M10201d;
                        if (M10201d != 0 || M10201d.isEmpty()) {
                            if (r6 == 0 && (list = r6.f16526c) != null && (strM4781m = i15.m4781m(list)) != null) {
                                cx1 cx1Var2 = f16607b;
                                vy4.Companion.getClass();
                                vy4 vy4Var = vy4.f17966s;
                                oy4Var2.f13016a = str7;
                                oy4Var2.f13017b = ty4Var2;
                                oy4Var2.f13018c = yp2Var3;
                                oy4Var2.f13019d = bm3Var;
                                oy4Var2.f13020e = c2575ns;
                                oy4Var2.f13022v = i2;
                                oy4Var2.f13025y = 3;
                                int i6 = i2;
                                yp2 yp2Var8 = yp2Var3;
                                Object objM2825b2 = cx1.m2825b(cx1Var2, vy4Var, null, strM4781m, oy4Var2, 6);
                                if (objM2825b2 == coroutine_suspended) {
                                    r4 = yp2Var2;
                                    yp2Var4 = yp2Var3;
                                } else {
                                    r4 = yp2Var2;
                                    yp2Var4 = yp2Var3;
                                    ty4Var = ty4Var2;
                                    str2 = str7;
                                    c2575ns2 = c2575ns;
                                    objBodyNullable2 = objM2825b2;
                                    i3 = i6;
                                    yp2Var5 = yp2Var8;
                                    bm3Var2 = bm3Var;
                                    r3 = yp2Var2;
                                    HttpClientCall call = ((HttpResponse) objBodyNullable2).getCall();
                                    C1337dz c1337dzM3701a = fm3.m3701a(C2575ns.class);
                                    M3702b2 = fm3.m3702b(C2575ns.class);
                                    TypeInfo typeInfo = new TypeInfo(c1337dzM3701a, M3702b2);
                                    oy4Var2.f13016a = str2;
                                    oy4Var2.f13017b = ty4Var;
                                    oy4Var2.f13018c = yp2Var5;
                                    oy4Var2.f13019d = bm3Var2;
                                    oy4Var2.f13020e = r3;
                                    oy4Var2.f13021f = c2575ns2;
                                    oy4Var2.f13022v = i3;
                                    oy4Var2.f13025y = 4;
                                    objBodyNullable2 = call.bodyNullable(typeInfo, oy4Var2);
                                    if (objBodyNullable2 != coroutine_suspended) {
                                        yp2Var7 = yp2Var5;
                                    }
                                }
                                return coroutine_suspended;
                            }
                            r4 = yp2Var2;
                            yp2Var4 = yp2Var3;
                            r4 = yp2Var2;
                            yp2Var4 = yp2Var3;
                            r4 = yp2Var2;
                            yp2Var4 = yp2Var3;
                            c2575ns = c2575ns;
                            i2 = i2;
                            yp2Var4 = yp2Var3;
                            bm3Var = bm3Var;
                            r4 = yp2Var2;
                        }
                        r4 = yp2Var2;
                        yp2Var4 = yp2Var3;
                        String str8 = str7;
                        if (yp2Var4 != null || (wr3Var3 = yp2Var4.f19905c) == null || (list22 = wr3Var3.f18515a) == null || (tr3Var3 = (tr3) h10.m4362D0(list22)) == null || (str6 = tr3Var3.f16463a) == null) {
                            str3 = "";
                        } else {
                            str3 = str6;
                        }
                        if (yp2Var4 != null || (wr3Var2 = yp2Var4.f19908f) == null || (list21 = wr3Var2.f18515a) == null || (tr3Var2 = (tr3) h10.m4362D0(list21)) == null) {
                            c2657pe = r4;
                        } else {
                            String str9 = tr3Var2.f16463a;
                            xr2 xr2Var3 = tr3Var2.f16464b;
                            c2657pe = new C2657pe(str9, (xr2Var3 == null || (c3012xq = xr2Var3.f19137c) == null) ? r4 : c3012xq.f19115b);
                        }
                        if (yp2Var4 != null || (wr3Var = yp2Var4.f19907e) == null || (list20 = wr3Var.f18515a) == null || (tr3Var = (tr3) h10.m4362D0(list20)) == null) {
                            r21 = r4;
                        } else {
                            r21 = tr3Var.f16463a;
                        }
                        if (yp2Var4 != null || (he4Var = yp2Var4.f19903a) == null || (ge4Var = he4Var.f6576a) == null || (je4Var = ge4Var.f5831a) == null || (list19 = je4Var.f8379a) == null || (be4Var = (be4) h10.m4369K0(list19)) == null || (str5 = be4Var.f1488a) == null) {
                            str4 = "";
                        } else {
                            str4 = str5;
                        }
                        if (yp2Var4 != null || (list17 = yp2Var4.f19904b) == null || (xp2Var2 = (xp2) h10.m4369K0(list17)) == null || (fj2Var2 = xp2Var2.f19111b) == null || (list18 = fj2Var2.f5084a) == null || (aj2Var = (aj2) h10.m4362D0(list18)) == null || (vi2Var2 = aj2Var.f388a) == null || (xr2Var2 = vi2Var2.f17720c) == null) {
                            r24 = r4;
                        } else {
                            r24 = xr2Var2.f19136b;
                        }
                        if (yp2Var4 != null || (list15 = yp2Var4.f19904b) == null || (xp2Var = (xp2) h10.m4364F0(2, list15)) == null || (fj2Var = xp2Var.f19111b) == null || (list16 = fj2Var.f5084a) == null) {
                            r25 = r4;
                        } else {
                            Iterator it = list16.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    r1 = r4;
                                    break;
                                }
                                Object next = it.next();
                                vi2 vi2Var3 = ((aj2) next).f388a;
                                if (nz1.m7903b((vi2Var3 == null || (dq1Var = vi2Var3.f17719b) == null) ? r4 : dq1Var.f3861a, "MIX")) {
                                    r1 = next;
                                    break;
                                }
                            }
                            aj2 aj2Var2 = (aj2) r1;
                            if (aj2Var2 == null || (vi2Var = aj2Var2.f388a) == null || (xr2Var = vi2Var.f17720c) == null) {
                                r25 = r4;
                            } else {
                                r25 = xr2Var.f19136b;
                            }
                        }
                        if (i2 != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        od3 od3Var = new od3(str8, str3, c2657pe, r21, str4, null, r24, r25, z);
                        c0442ar2 = c2575ns.f11341a;
                        if (c0442ar2 != null || (c2536ms5 = c0442ar2.f1063c) == null || (c2433ks4 = c2536ms5.f10762b) == null || (tv3Var4 = c2433ks4.f9426a) == null || (list12 = tv3Var4.f16525b) == null || (kv3Var3 = (kv3) h10.m4362D0(list12)) == null) {
                            r9 = arrayListM10767f;
                            r9 = arrayListM10767f2;
                            arrayList = mr0.f10746a;
                        } else {
                            kp2 kp2Var = kv3Var3.f9486d;
                            if (kp2Var == null || (list14 = kp2Var.f9390b) == null) {
                                sq2 sq2Var = kv3Var3.f9484b;
                                if (sq2Var == null || (list13 = sq2Var.f15641b) == null) {
                                    r9 = r4;
                                } else {
                                    arrayListM10767f = vx5.m10767f(list13);
                                }
                            } else {
                                arrayListM10767f2 = vx5.m10767f(list14);
                            }
                            if (r9 != 0) {
                                r9 = arrayListM10767f;
                                r9 = arrayListM10767f2;
                                arrayList = new ArrayList();
                                for (oq2 oq2Var : r9) {
                                    qd3.Companion.getClass();
                                    f44 f44VarM8833a = pd3.m8833a(oq2Var);
                                    if (f44VarM8833a != null) {
                                        arrayList.add(f44VarM8833a);
                                    }
                                }
                            } else {
                                r9 = arrayListM10767f;
                                r9 = arrayListM10767f2;
                                arrayList = mr0.f10746a;
                            }
                        }
                        ?? r28 = arrayList;
                        if (c0442ar2 != null || (c2536ms4 = c0442ar2.f1063c) == null || (c2433ks3 = c2536ms4.f10762b) == null || (tv3Var3 = c2433ks3.f9426a) == null || (list7 = tv3Var3.f16525b) == null || (kv3Var2 = (kv3) h10.m4362D0(list7)) == null) {
                            r29 = r4;
                        } else {
                            kp2 kp2Var2 = kv3Var2.f9486d;
                            if (kp2Var2 == null || (list11 = kp2Var2.f9390b) == null || (M4781m2 = vx5.m10765d(list11)) == 0) {
                                kp2 kp2Var3 = kv3Var2.f9486d;
                                if (kp2Var3 == null || (list10 = kp2Var3.f9392d) == null) {
                                    M4781m2 = r4;
                                } else {
                                    strM4781m2 = i15.m4781m(list10);
                                }
                                if (M4781m2 == 0) {
                                    sq2 sq2Var2 = kv3Var2.f9484b;
                                    if (sq2Var2 == null || (list9 = sq2Var2.f15641b) == null) {
                                        M4781m2 = strM4781m2;
                                        M4781m2 = strM4781m2;
                                        M4781m2 = r4;
                                    } else {
                                        strM10765d = vx5.m10765d(list9);
                                    }
                                    if (M4781m2 == 0) {
                                        sq2 sq2Var3 = kv3Var2.f9484b;
                                        if (sq2Var3 == null || (list8 = sq2Var3.f15642c) == null) {
                                            M4781m2 = strM4781m2;
                                            M4781m2 = strM10765d;
                                            M4781m2 = strM4781m2;
                                            M4781m2 = strM10765d;
                                            M4781m2 = r4;
                                        } else {
                                            M4781m2 = strM4781m2;
                                            M4781m2 = strM10765d;
                                            M4781m2 = i15.m4781m(list8);
                                        }
                                    }
                                }
                            }
                            M4781m2 = strM4781m2;
                            M4781m2 = strM10765d;
                            M4781m2 = strM4781m2;
                            r29 = M4781m2;
                        }
                        if (c0442ar2 != null || (c2536ms3 = c0442ar2.f1063c) == null || (c2433ks2 = c2536ms3.f10762b) == null || (tv3Var2 = c2433ks2.f9426a) == null || (list6 = tv3Var2.f16526c) == null) {
                            M4781m = r4;
                        } else {
                            M4781m = i15.m4781m(list6);
                        }
                        list5 = (List) bm3Var.f1638a;
                        if (list5 != null) {
                            if (list5.isEmpty()) {
                                r8 = list5;
                                r8 = r4;
                            }
                            r8 = list5;
                            r31 = r8;
                        } else {
                            r31 = r4;
                        }
                        return Result.m12273constructorimpl(new qd3(od3Var, r28, r29, M4781m, r31));
                    }
                    if (i5 == 3) {
                        i3 = oy4Var2.f13022v;
                        c2575ns2 = oy4Var2.f13020e;
                        bm3 bm3Var3 = oy4Var2.f13019d;
                        yp2 yp2Var9 = oy4Var2.f13018c;
                        ty4Var = oy4Var2.f13017b;
                        str2 = oy4Var2.f13016a;
                        AbstractC2425a.m6890b(objBodyNullable2);
                        yp2Var5 = yp2Var9;
                        bm3Var2 = bm3Var3;
                        r3 = 0;
                        HttpClientCall call2 = ((HttpResponse) objBodyNullable2).getCall();
                        C1337dz c1337dzM3701a2 = fm3.m3701a(C2575ns.class);
                        try {
                            M3702b2 = fm3.m3702b(C2575ns.class);
                        } catch (Throwable unused) {
                            M3702b2 = r3;
                        }
                        TypeInfo typeInfo2 = new TypeInfo(c1337dzM3701a2, M3702b2);
                        oy4Var2.f13016a = str2;
                        oy4Var2.f13017b = ty4Var;
                        oy4Var2.f13018c = yp2Var5;
                        oy4Var2.f13019d = bm3Var2;
                        oy4Var2.f13020e = r3;
                        oy4Var2.f13021f = c2575ns2;
                        oy4Var2.f13022v = i3;
                        oy4Var2.f13025y = 4;
                        objBodyNullable2 = call2.bodyNullable(typeInfo2, oy4Var2);
                        if (objBodyNullable2 != coroutine_suspended) {
                            yp2Var7 = yp2Var5;
                        }
                        return coroutine_suspended;
                    }
                    if (i5 != 4) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i3 = oy4Var2.f13022v;
                    c2575ns2 = oy4Var2.f13021f;
                    bm3 bm3Var4 = oy4Var2.f13019d;
                    yp2 yp2Var10 = oy4Var2.f13018c;
                    ty4 ty4Var3 = oy4Var2.f13017b;
                    String str10 = oy4Var2.f13016a;
                    AbstractC2425a.m6890b(objBodyNullable2);
                    str2 = str10;
                    ty4Var = ty4Var3;
                    bm3Var2 = bm3Var4;
                    r5 = 0;
                    yp2Var7 = yp2Var10;
                }
                if (objBodyNullable2 == null) {
                    r5 = r3;
                    throw new NullPointerException("null cannot be cast to non-null type com.music.innertube.models.response.BrowseResponse");
                }
                r5 = r3;
                C2127ir c2127ir = ((C2575ns) objBodyNullable2).f11342b;
                if (c2127ir != null && (c1542hr = c2127ir.f7480a) != null && (list23 = c1542hr.f6751a) != null) {
                    ty4Var.getClass();
                    ArrayList arrayListM10201d = m10201d(list23);
                    if (!arrayListM10201d.isEmpty()) {
                        bm3Var2.f1638a = arrayListM10201d;
                    }
                    Unit unit = Unit.INSTANCE;
                }
                bm3 bm3Var5 = bm3Var2;
                c2575ns = c2575ns2;
                str7 = str2;
                bm3Var = bm3Var5;
                i2 = i3;
                yp2Var4 = yp2Var7;
                r4 = r5;
                r4 = yp2Var2;
                yp2Var4 = yp2Var3;
                String str11 = str7;
                if (yp2Var4 != null) {
                    str3 = "";
                } else {
                    str3 = "";
                }
                if (yp2Var4 != null) {
                    c2657pe = r4;
                } else {
                    c2657pe = r4;
                }
                if (yp2Var4 != null) {
                    r21 = r4;
                } else {
                    r21 = r4;
                }
                if (yp2Var4 != null) {
                    str4 = "";
                } else {
                    str4 = "";
                }
                if (yp2Var4 != null) {
                    r24 = r4;
                } else {
                    r24 = r4;
                }
                if (yp2Var4 != null) {
                    r25 = r4;
                } else {
                    r25 = r4;
                }
                if (i2 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                od3 od3Var2 = new od3(str11, str3, c2657pe, r21, str4, null, r24, r25, z);
                c0442ar2 = c2575ns.f11341a;
                if (c0442ar2 != null) {
                    r9 = arrayListM10767f;
                    r9 = arrayListM10767f2;
                    arrayList = mr0.f10746a;
                } else {
                    r9 = arrayListM10767f;
                    r9 = arrayListM10767f2;
                    arrayList = mr0.f10746a;
                }
                ?? r210 = arrayList;
                if (c0442ar2 != null) {
                    r29 = r4;
                } else {
                    r29 = r4;
                }
                if (c0442ar2 != null) {
                    M4781m = r4;
                } else {
                    M4781m = r4;
                }
                list5 = (List) bm3Var.f1638a;
                if (list5 != null) {
                    if (list5.isEmpty()) {
                        r8 = list5;
                        r8 = r4;
                    }
                    r8 = list5;
                    r31 = r8;
                } else {
                    r31 = r4;
                }
                return Result.m12273constructorimpl(new qd3(od3Var2, r210, r29, M4781m, r31));
                M3702b = fm3.m3702b(C2575ns.class);
            } catch (Throwable unused2) {
                M3702b = yp2Var;
            }
            HttpClientCall call3 = ((HttpResponse) objM2825b).getCall();
            C1337dz c1337dzM3701a3 = fm3.m3701a(C2575ns.class);
            TypeInfo typeInfo3 = new TypeInfo(c1337dzM3701a3, M3702b);
            oy4Var2.f13016a = str7;
            oy4Var2.f13017b = ty4Var2;
            oy4Var2.f13018c = yp2Var;
            oy4Var2.f13025y = 2;
            objBodyNullable = call3.bodyNullable(typeInfo3, oy4Var2);
            yp2Var2 = yp2Var;
            if (objBodyNullable != coroutine_suspended) {
                if (objBodyNullable != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.music.innertube.models.response.BrowseResponse");
                }
                c2575ns = (C2575ns) objBodyNullable;
                c0442ar = c2575ns.f11341a;
                if (c0442ar != null) {
                    r7 = yp2Var2;
                } else {
                    r7 = yp2Var2;
                }
                if (r7 != 0) {
                    if (r7 != 0) {
                        yp2Var3 = yp2Var2;
                    } else {
                        yp2Var3 = yp2Var2;
                    }
                } else if (r7 != 0) {
                    yp2Var3 = yp2Var2;
                } else {
                    yp2Var3 = yp2Var2;
                }
                if (r7 != 0) {
                    obj = r7.f9489g;
                } else {
                    obj = yp2Var2;
                }
                if (obj != null) {
                    i2 = i;
                } else {
                    i2 = 0;
                }
                if (c0442ar != null) {
                    r6 = yp2Var2;
                } else {
                    r6 = yp2Var2;
                }
                bm3Var = new bm3();
                if (r6 != 0) {
                    M10201d = yp2Var2;
                } else {
                    M10201d = yp2Var2;
                }
                bm3Var.f1638a = M10201d;
                if (M10201d != 0) {
                    if (r6 == 0) {
                    }
                    r4 = yp2Var2;
                    yp2Var4 = yp2Var3;
                    r4 = yp2Var2;
                    yp2Var4 = yp2Var3;
                    r4 = yp2Var2;
                    yp2Var4 = yp2Var3;
                    c2575ns = c2575ns;
                    i2 = i2;
                    yp2Var4 = yp2Var3;
                    bm3Var = bm3Var;
                    r4 = yp2Var2;
                } else {
                    if (r6 == 0) {
                    }
                    r4 = yp2Var2;
                    yp2Var4 = yp2Var3;
                    r4 = yp2Var2;
                    yp2Var4 = yp2Var3;
                    r4 = yp2Var2;
                    yp2Var4 = yp2Var3;
                    c2575ns = c2575ns;
                    i2 = i2;
                    yp2Var4 = yp2Var3;
                    bm3Var = bm3Var;
                    r4 = yp2Var2;
                }
                r4 = yp2Var2;
                yp2Var4 = yp2Var3;
                String str12 = str7;
                if (yp2Var4 != null) {
                    str3 = "";
                } else {
                    str3 = "";
                }
                if (yp2Var4 != null) {
                    c2657pe = r4;
                } else {
                    c2657pe = r4;
                }
                if (yp2Var4 != null) {
                    r21 = r4;
                } else {
                    r21 = r4;
                }
                if (yp2Var4 != null) {
                    str4 = "";
                } else {
                    str4 = "";
                }
                if (yp2Var4 != null) {
                    r24 = r4;
                } else {
                    r24 = r4;
                }
                if (yp2Var4 != null) {
                    r25 = r4;
                } else {
                    r25 = r4;
                }
                if (i2 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                od3 od3Var3 = new od3(str12, str3, c2657pe, r21, str4, null, r24, r25, z);
                c0442ar2 = c2575ns.f11341a;
                if (c0442ar2 != null) {
                    r9 = arrayListM10767f;
                    r9 = arrayListM10767f2;
                    arrayList = mr0.f10746a;
                } else {
                    r9 = arrayListM10767f;
                    r9 = arrayListM10767f2;
                    arrayList = mr0.f10746a;
                }
                ?? r211 = arrayList;
                if (c0442ar2 != null) {
                    r29 = r4;
                } else {
                    r29 = r4;
                }
                if (c0442ar2 != null) {
                    M4781m = r4;
                } else {
                    M4781m = r4;
                }
                list5 = (List) bm3Var.f1638a;
                if (list5 != null) {
                    if (list5.isEmpty()) {
                        r8 = list5;
                        r8 = r4;
                    }
                    r8 = list5;
                    r31 = r8;
                } else {
                    r31 = r4;
                }
                return Result.m12273constructorimpl(new qd3(od3Var3, r211, r29, M4781m, r31));
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            return ba0.m1370i(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006f, code lost:
    
        if (r10 == r12) goto L29;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10206g(java.lang.String r11, p000.z80 r12) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ty4.m10206g(java.lang.String, z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        if (r11 == r14) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v7, types: [mr0] */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10207h(java.lang.String r12, java.lang.String r13, p000.z80 r14) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ty4.m10207h(java.lang.String, java.lang.String, z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        if (r11 == r13) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [mr0] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10208i(java.lang.String r12, p000.z80 r13) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ty4.m10208i(java.lang.String, z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a8 A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:14:0x002d, B:30:0x006d, B:31:0x00a2, B:33:0x00a8, B:35:0x00b3, B:38:0x00b9, B:43:0x00c5, B:46:0x00d5, B:41:0x00bf, B:48:0x00e4, B:49:0x00eb, B:19:0x0039, B:26:0x005f, B:22:0x0040), top: B:53:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3 A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:14:0x002d, B:30:0x006d, B:31:0x00a2, B:33:0x00a8, B:35:0x00b3, B:38:0x00b9, B:43:0x00c5, B:46:0x00d5, B:41:0x00bf, B:48:0x00e4, B:49:0x00eb, B:19:0x0039, B:26:0x005f, B:22:0x0040), top: B:53:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b9 A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:14:0x002d, B:30:0x006d, B:31:0x00a2, B:33:0x00a8, B:35:0x00b3, B:38:0x00b9, B:43:0x00c5, B:46:0x00d5, B:41:0x00bf, B:48:0x00e4, B:49:0x00eb, B:19:0x0039, B:26:0x005f, B:22:0x0040), top: B:53:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:14:0x002d, B:30:0x006d, B:31:0x00a2, B:33:0x00a8, B:35:0x00b3, B:38:0x00b9, B:43:0x00c5, B:46:0x00d5, B:41:0x00bf, B:48:0x00e4, B:49:0x00eb, B:19:0x0039, B:26:0x005f, B:22:0x0040), top: B:53:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c5 A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:14:0x002d, B:30:0x006d, B:31:0x00a2, B:33:0x00a8, B:35:0x00b3, B:38:0x00b9, B:43:0x00c5, B:46:0x00d5, B:41:0x00bf, B:48:0x00e4, B:49:0x00eb, B:19:0x0039, B:26:0x005f, B:22:0x0040), top: B:53:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[LOOP:0: B:31:0x00a2->B:58:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: j */
    public final Object m10209j(z80 z80Var) {
        sy4 sy4Var;
        e22 e22Var;
        e22 e22Var2;
        AbstractC2427b abstractC2427b;
        AbstractC2429d abstractC2429d;
        boolean zFind;
        String strMo1807a;
        if (z80Var instanceof sy4) {
            sy4Var = (sy4) z80Var;
            int i = sy4Var.f15762d;
            if ((i & Integer.MIN_VALUE) != 0) {
                sy4Var.f15762d = i - Integer.MIN_VALUE;
            } else {
                sy4Var = new sy4(this, z80Var);
            }
        } else {
            sy4Var = new sy4(this, z80Var);
        }
        sy4 sy4Var2 = sy4Var;
        Object objBodyAsText$default = sy4Var2.f15760b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = sy4Var2.f15762d;
        int i3 = 2;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(objBodyAsText$default);
                e22 e22Var3 = f22.f4743d;
                cx1 cx1Var = f16607b;
                sy4Var2.f15759a = e22Var3;
                sy4Var2.f15762d = 1;
                cx1Var.getClass();
                Object objM2827d = cx1Var.m2827d(3, 500L, 2.0d, new of0(cx1Var, continuation, i3), sy4Var2);
                if (objM2827d != coroutine_suspended) {
                    e22Var = e22Var3;
                    objBodyAsText$default = objM2827d;
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                e22Var = sy4Var2.f15759a;
                AbstractC2425a.m6890b(objBodyAsText$default);
            } else {
                if (i2 != 2) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e22Var2 = sy4Var2.f15759a;
                AbstractC2425a.m6890b(objBodyAsText$default);
            }
            String strSubstring = ((String) objBodyAsText$default).substring(5);
            e22Var2.getClass();
            for (Object obj : s22.m9726b((AbstractC2427b) s22.m9726b((AbstractC2427b) s22.m9726b((AbstractC2427b) e22Var2.m3516a(v22.f17429a, strSubstring)).f9377a.get(0)).f9377a.get(2)).f9377a) {
                abstractC2427b = (AbstractC2427b) obj;
                if (abstractC2427b instanceof AbstractC2429d) {
                    abstractC2429d = (AbstractC2429d) abstractC2427b;
                } else {
                    abstractC2429d = null;
                }
                if (abstractC2429d == null) {
                    zFind = false;
                } else {
                    if (abstractC2429d instanceof JsonNull) {
                        strMo1807a = null;
                    } else {
                        strMo1807a = abstractC2429d.mo1807a();
                    }
                    if (strMo1807a != null) {
                        zFind = f16608c.f14892a.matcher(strMo1807a).find();
                    } else {
                        zFind = false;
                    }
                }
                if (zFind) {
                    return Result.m12273constructorimpl(s22.m9727c((AbstractC2427b) obj).mo1807a());
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
            sy4Var2.f15759a = e22Var;
            sy4Var2.f15762d = 2;
            objBodyAsText$default = HttpResponseKt.bodyAsText$default((HttpResponse) objBodyAsText$default, null, sy4Var2, 1, null);
            if (objBodyAsText$default != coroutine_suspended) {
                e22Var2 = e22Var;
                String strSubstring2 = ((String) objBodyAsText$default).substring(5);
                e22Var2.getClass();
                while (r13.hasNext()) {
                    abstractC2427b = (AbstractC2427b) obj;
                    if (abstractC2427b instanceof AbstractC2429d) {
                        abstractC2429d = (AbstractC2429d) abstractC2427b;
                    } else {
                        abstractC2429d = null;
                    }
                    if (abstractC2429d == null) {
                        zFind = false;
                    } else {
                        if (abstractC2429d instanceof JsonNull) {
                            strMo1807a = null;
                        } else {
                            strMo1807a = abstractC2429d.mo1807a();
                        }
                        if (strMo1807a != null) {
                            zFind = f16608c.f14892a.matcher(strMo1807a).find();
                        } else {
                            zFind = false;
                        }
                    }
                    if (zFind) {
                        return Result.m12273constructorimpl(s22.m9727c((AbstractC2427b) obj).mo1807a());
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            return ba0.m1370i(th);
        }
    }
}
