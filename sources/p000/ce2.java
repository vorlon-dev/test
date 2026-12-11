package p000;

import android.content.Context;
import android.os.Build;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import kotlinx.serialization.json.AbstractC2427b;
import kotlinx.serialization.json.C2426a;
import kotlinx.serialization.json.C2428c;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ce2 implements bo1 {
    public static final C0520a Companion = new C0520a(null);

    /* JADX INFO: renamed from: a */
    public final oq1 f2198a;

    /* JADX INFO: renamed from: b */
    public final ck1 f2199b;

    /* JADX INFO: renamed from: c */
    public final xk1 f2200c;

    /* JADX INFO: renamed from: d */
    public final xp1 f2201d;

    /* JADX INFO: renamed from: e */
    public final mq1 f2202e;

    /* JADX INFO: renamed from: f */
    public final xg3 f2203f;

    /* JADX INFO: renamed from: g */
    public final c94 f2204g;

    /* JADX INFO: renamed from: h */
    public final g60 f2205h;

    /* JADX INFO: renamed from: i */
    public final zl1 f2206i;

    /* JADX INFO: renamed from: j */
    public final a42 f2207j;

    /* JADX INFO: renamed from: k */
    public final rq1 f2208k;

    /* JADX INFO: renamed from: l */
    public final lk1 f2209l;

    public ce2(oq1 oq1Var, ck1 ck1Var, xk1 xk1Var, xp1 xp1Var, mq1 mq1Var, xg3 xg3Var, c94 c94Var, g60 g60Var, zl1 zl1Var, a42 a42Var, rq1 rq1Var, lk1 lk1Var) {
        oq1Var.getClass();
        ck1Var.getClass();
        xk1Var.getClass();
        xp1Var.getClass();
        mq1Var.getClass();
        xg3Var.getClass();
        c94Var.getClass();
        g60Var.getClass();
        zl1Var.getClass();
        a42Var.getClass();
        rq1Var.getClass();
        lk1Var.getClass();
        this.f2198a = oq1Var;
        this.f2199b = ck1Var;
        this.f2200c = xk1Var;
        this.f2201d = xp1Var;
        this.f2202e = mq1Var;
        this.f2203f = xg3Var;
        this.f2204g = c94Var;
        this.f2205h = g60Var;
        this.f2206i = zl1Var;
        this.f2207j = a42Var;
        this.f2208k = rq1Var;
        this.f2209l = lk1Var;
    }

    /* JADX INFO: renamed from: c */
    public static vt0 m1931c(wt0 wt0Var, C2924vm c2924vm) {
        return new vt0(wt0Var, null, null, c2924vm.f17762c, Integer.valueOf(c2924vm.f17760a), c2924vm.f17761b, null, 70, null);
    }

    /* JADX INFO: renamed from: f */
    public static Boolean m1932f(g94 g94Var, be2 be2Var) {
        wd2.f18242a.getClass();
        p94 p94VarM10984e = wd2.m10984e(g94Var);
        int i = p94VarM10984e == null ? -1 : de2.f3611b[p94VarM10984e.ordinal()];
        if (i == 1) {
            return be2Var.getEmailEnabled$com_onesignal_core();
        }
        if (i != 2) {
            return null;
        }
        return be2Var.getSmsEnabled$com_onesignal_core();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00de  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static boolean m1933g(vt0 vt0Var) {
        ss2.EnumC2806a enumC2806aM9906a;
        ArrayList arrayList;
        c43 c43Var;
        Map map;
        boolean z;
        LinkedHashMap linkedHashMapM1830c;
        c43.C0508c c0508cM1831a;
        if (vt0Var.f17850a != wt0.FAIL_NORETRY) {
            return false;
        }
        Integer num = vt0Var.f17854e;
        Boolean boolValueOf = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        if (num != null) {
            int iIntValue = num.intValue();
            ss2.f15676a.getClass();
            enumC2806aM9906a = ss2.m9906a(iIntValue);
        } else {
            enumC2806aM9906a = null;
        }
        if (enumC2806aM9906a != ss2.EnumC2806a.MISSING) {
            if (enumC2806aM9906a != ss2.EnumC2806a.CONFLICT) {
                return false;
            }
            String str = vt0Var.f17855f;
            c43.Companion.getClass();
            if (str == null || o74.m7986g1(str)) {
                arrayList = null;
            } else {
                try {
                    z22 z22Var = c43.f2035b;
                    z22Var.getClass();
                    AbstractC2427b abstractC2427b = (AbstractC2427b) z22Var.m3516a(v22.f17429a, str);
                    C2428c c2428c = abstractC2427b instanceof C2428c ? (C2428c) abstractC2427b : null;
                    AbstractC2427b abstractC2427b2 = c2428c != null ? (AbstractC2427b) c2428c.get("errors") : null;
                    C2426a c2426a = abstractC2427b2 instanceof C2426a ? (C2426a) abstractC2427b2 : null;
                    if (c2426a != null) {
                        arrayList = new ArrayList();
                        for (AbstractC2427b abstractC2427b3 : c2426a.f9377a) {
                            C2428c c2428c2 = abstractC2427b3 instanceof C2428c ? (C2428c) abstractC2427b3 : null;
                            if (c2428c2 == null) {
                                c0508cM1831a = null;
                            } else {
                                c43.C0508c.a aVar = c43.C0508c.Companion;
                                ns0 ns0Var = ns0.BACKEND_ERROR;
                                c43.Companion.getClass();
                                String strM1828a = c43.C0507b.m1828a(c2428c2, "code");
                                String strM1828a2 = c43.C0507b.m1828a(c2428c2, LinkHeader.Parameters.Title);
                                Object obj = c2428c2.get("meta");
                                C2428c c2428c3 = obj instanceof C2428c ? (C2428c) obj : null;
                                if (c2428c3 != null) {
                                    linkedHashMapM1830c = c43.C0507b.m1830c(c2428c3);
                                    if (linkedHashMapM1830c.isEmpty()) {
                                        linkedHashMapM1830c = null;
                                    }
                                } else {
                                    linkedHashMapM1830c = null;
                                }
                                c0508cM1831a = c43.C0508c.a.m1831a(aVar, ns0Var, strM1828a, strM1828a2, linkedHashMapM1830c);
                            }
                            if (c0508cM1831a != null) {
                                arrayList.add(c0508cM1831a);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        arrayList = null;
                    }
                } catch (Exception unused) {
                }
            }
            if (arrayList != null) {
                c43Var = new c43(arrayList, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0);
            } else {
                if (str == null) {
                    str = null;
                } else {
                    if (o74.m7986g1(str)) {
                        str = null;
                    }
                    if (str == null) {
                        str = null;
                    }
                }
                ns0 ns0Var2 = ns0.BACKEND_ERROR;
                ns0Var2.getClass();
                c43Var = new c43(jd1.m6413S(c43.C0508c.a.m1831a(c43.C0508c.Companion, ns0Var2, null, str, null)), objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = c43Var.f2036a.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                map = nr0.f11321a;
                if (!zHasNext) {
                    break;
                }
                Object next = it.next();
                c43.C0508c c0508c = (c43.C0508c) next;
                if (c0508c.f2039b == null) {
                    Map map2 = c0508c.f2043f;
                    Object obj2 = map2 != null ? map2.get("conflicting_aliases") : null;
                    Map map3 = obj2 instanceof Map ? (Map) obj2 : null;
                    if (map3 != null) {
                        map = map3;
                    }
                    if (!map.isEmpty()) {
                    }
                }
                arrayList2.add(next);
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            if (arrayList2 != null) {
                if (arrayList2.isEmpty()) {
                    z = false;
                    break;
                }
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    Map map4 = ((c43.C0508c) it2.next()).f2043f;
                    Object obj3 = map4 != null ? map4.get("conflicting_aliases") : null;
                    Map map5 = obj3 instanceof Map ? (Map) obj3 : null;
                    if (map5 == null) {
                        map5 = map;
                    }
                    if (map5.containsKey("onesignal_id")) {
                        z = true;
                        break;
                    }
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (nz1.m7903b(boolValueOf, Boolean.FALSE)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.bo1
    /* JADX INFO: renamed from: a */
    public final Object mo1429a(List list, Continuation continuation) throws Exception {
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "LoginUserOperationExecutor(operation: " + list + ')', null);
        v53 v53Var = (v53) h10.m4361C0(list);
        if (v53Var instanceof be2) {
            return m1935e((be2) v53Var, h10.m4395y0(list), (z80) continuation);
        }
        qg1.m9213v(v53Var, "Unrecognized operation: ");
        return null;
    }

    @Override // p000.bo1
    /* JADX INFO: renamed from: b */
    public final List mo1430b() {
        return jd1.m6413S("login-user");
    }

    /* JADX WARN: Code duplicated, block: B:176:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:233:0x0749 A[Catch: vm -> 0x04d5, TryCatch #0 {vm -> 0x04d5, blocks: (B:231:0x0737, B:233:0x0749, B:237:0x0761, B:239:0x0767, B:241:0x077d, B:234:0x0756, B:236:0x075c, B:146:0x04fc, B:148:0x053b, B:149:0x053e, B:151:0x054c, B:152:0x0551, B:153:0x055d, B:155:0x0563, B:157:0x057e, B:159:0x0593, B:160:0x0599, B:162:0x05ab, B:163:0x05b4, B:165:0x05c1, B:187:0x0612, B:220:0x06d1, B:177:0x05f6, B:182:0x0600, B:185:0x060c, B:183:0x0606, B:173:0x05e9, B:174:0x05ee, B:168:0x05d9, B:188:0x061b, B:190:0x0626, B:192:0x0638, B:203:0x065b, B:201:0x0652, B:202:0x0657, B:196:0x0642, B:204:0x0662, B:207:0x066c, B:215:0x0683, B:216:0x069f, B:218:0x06b3, B:221:0x06e1, B:223:0x06ef, B:225:0x06f3, B:137:0x04a0, B:138:0x04c1, B:140:0x04c7, B:143:0x04d8), top: B:258:0x04a0 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x0756 A[Catch: vm -> 0x04d5, TryCatch #0 {vm -> 0x04d5, blocks: (B:231:0x0737, B:233:0x0749, B:237:0x0761, B:239:0x0767, B:241:0x077d, B:234:0x0756, B:236:0x075c, B:146:0x04fc, B:148:0x053b, B:149:0x053e, B:151:0x054c, B:152:0x0551, B:153:0x055d, B:155:0x0563, B:157:0x057e, B:159:0x0593, B:160:0x0599, B:162:0x05ab, B:163:0x05b4, B:165:0x05c1, B:187:0x0612, B:220:0x06d1, B:177:0x05f6, B:182:0x0600, B:185:0x060c, B:183:0x0606, B:173:0x05e9, B:174:0x05ee, B:168:0x05d9, B:188:0x061b, B:190:0x0626, B:192:0x0638, B:203:0x065b, B:201:0x0652, B:202:0x0657, B:196:0x0642, B:204:0x0662, B:207:0x066c, B:215:0x0683, B:216:0x069f, B:218:0x06b3, B:221:0x06e1, B:223:0x06ef, B:225:0x06f3, B:137:0x04a0, B:138:0x04c1, B:140:0x04c7, B:143:0x04d8), top: B:258:0x04a0 }] */
    /* JADX WARN: Code duplicated, block: B:236:0x075c A[Catch: vm -> 0x04d5, TryCatch #0 {vm -> 0x04d5, blocks: (B:231:0x0737, B:233:0x0749, B:237:0x0761, B:239:0x0767, B:241:0x077d, B:234:0x0756, B:236:0x075c, B:146:0x04fc, B:148:0x053b, B:149:0x053e, B:151:0x054c, B:152:0x0551, B:153:0x055d, B:155:0x0563, B:157:0x057e, B:159:0x0593, B:160:0x0599, B:162:0x05ab, B:163:0x05b4, B:165:0x05c1, B:187:0x0612, B:220:0x06d1, B:177:0x05f6, B:182:0x0600, B:185:0x060c, B:183:0x0606, B:173:0x05e9, B:174:0x05ee, B:168:0x05d9, B:188:0x061b, B:190:0x0626, B:192:0x0638, B:203:0x065b, B:201:0x0652, B:202:0x0657, B:196:0x0642, B:204:0x0662, B:207:0x066c, B:215:0x0683, B:216:0x069f, B:218:0x06b3, B:221:0x06e1, B:223:0x06ef, B:225:0x06f3, B:137:0x04a0, B:138:0x04c1, B:140:0x04c7, B:143:0x04d8), top: B:258:0x04a0 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x0767 A[Catch: vm -> 0x04d5, TryCatch #0 {vm -> 0x04d5, blocks: (B:231:0x0737, B:233:0x0749, B:237:0x0761, B:239:0x0767, B:241:0x077d, B:234:0x0756, B:236:0x075c, B:146:0x04fc, B:148:0x053b, B:149:0x053e, B:151:0x054c, B:152:0x0551, B:153:0x055d, B:155:0x0563, B:157:0x057e, B:159:0x0593, B:160:0x0599, B:162:0x05ab, B:163:0x05b4, B:165:0x05c1, B:187:0x0612, B:220:0x06d1, B:177:0x05f6, B:182:0x0600, B:185:0x060c, B:183:0x0606, B:173:0x05e9, B:174:0x05ee, B:168:0x05d9, B:188:0x061b, B:190:0x0626, B:192:0x0638, B:203:0x065b, B:201:0x0652, B:202:0x0657, B:196:0x0642, B:204:0x0662, B:207:0x066c, B:215:0x0683, B:216:0x069f, B:218:0x06b3, B:221:0x06e1, B:223:0x06ef, B:225:0x06f3, B:137:0x04a0, B:138:0x04c1, B:140:0x04c7, B:143:0x04d8), top: B:258:0x04a0 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x077b  */
    /* JADX WARN: Code duplicated, block: B:256:0x0804  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX INFO: renamed from: d */
    public final Object m1934d(be2 be2Var, List list, String str, z80 z80Var) throws Exception {
        ee2 ee2Var;
        List listM6512R;
        boolean z;
        Object obj;
        Object objM8922a;
        ListIterator listIterator;
        Object next;
        String str2;
        LinkedHashMap linkedHashMap;
        g94 g94VarM4081a;
        Map map;
        md0 md0Var;
        String str3;
        String str4;
        String str5;
        LinkedHashMap linkedHashMap2;
        yr3 yr3Var;
        be2 be2Var2;
        String str6;
        String str7;
        md0 md0Var2;
        LinkedHashMap linkedHashMap3;
        Map map2;
        String str8;
        ce2 ce2Var;
        String str9;
        Object obj2;
        String str10;
        String str11;
        Boolean boolM1932f;
        C2924vm e;
        vt0 vt0VarM1931c;
        Map map3;
        List listM6413S;
        ce2 ce2Var2 = this;
        be2 be2Var3 = be2Var;
        String str12 = str;
        if (z80Var instanceof ee2) {
            ee2Var = (ee2) z80Var;
            int i = ee2Var.f4268A;
            if ((i & Integer.MIN_VALUE) != 0) {
                ee2Var.f4268A = i - Integer.MIN_VALUE;
            } else {
                ee2Var = new ee2(ce2Var2, z80Var);
            }
        } else {
            ee2Var = new ee2(ce2Var2, z80Var);
        }
        ee2 ee2Var2 = ee2Var;
        Object obj3 = ee2Var2.f4278y;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ee2Var2.f4268A;
        int i3 = 1;
        int i4 = 2;
        String str13 = null;
        if (i2 != 0) {
            if (i2 == 1) {
                List list2 = (List) ee2Var2.f4273e;
                Map map4 = ee2Var2.f4272d;
                String str14 = ee2Var2.f4271c;
                be2 be2Var4 = ee2Var2.f4270b;
                ce2 ce2Var3 = ee2Var2.f4269a;
                try {
                    AbstractC2425a.m6890b(obj3);
                    objM8922a = obj3;
                    obj = coroutine_suspended;
                    str12 = str14;
                    be2Var3 = be2Var4;
                    z = false;
                    map = map4;
                    listM6512R = list2;
                    ce2Var2 = ce2Var3;
                } catch (C2924vm e2) {
                    e = e2;
                    str12 = str14;
                    be2Var3 = be2Var4;
                    ce2Var2 = ce2Var3;
                }
            } else {
                if (i2 != 2) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str9 = ee2Var2.f4277x;
                str7 = ee2Var2.f4276w;
                str8 = ee2Var2.f4275v;
                linkedHashMap3 = ee2Var2.f4274f;
                md0Var2 = (md0) ee2Var2.f4273e;
                Map map5 = ee2Var2.f4272d;
                str6 = ee2Var2.f4271c;
                be2Var2 = ee2Var2.f4270b;
                ce2Var = ee2Var2.f4269a;
                try {
                    AbstractC2425a.m6890b(obj3);
                    map2 = map5;
                    be2 be2Var5 = be2Var2;
                    str12 = str6;
                    be2Var3 = be2Var5;
                    str4 = str9;
                    str3 = str8;
                    linkedHashMap2 = linkedHashMap3;
                    map3 = map2;
                    ce2Var2 = ce2Var;
                    str5 = str7;
                    md0Var = md0Var2;
                    if (nz1.m7903b(((lq1) ce2Var2.f2202e.m10556a()).getOnesignalId(), str3)) {
                        wd2 wd2Var = wd2.f18242a;
                        mq1 mq1Var = ce2Var2.f2202e;
                        xg3 xg3Var = ce2Var2.f2203f;
                        wd2Var.getClass();
                        wd2.m10981b(be2Var3, md0Var, mq1Var, xg3Var);
                    } else if (be2Var3.m1433I()) {
                        qd2.m9189d("LoginUserOperationExecutor: skipped profile hydration because the current identity is not the created user");
                    }
                    if (map3.isEmpty()) {
                        listM6413S = null;
                    } else {
                        listM6413S = jd1.m6413S(new im3(be2Var3.getAppId(), str3, be2Var3.getExternalId()));
                    }
                    return new vt0(wt0.SUCCESS, linkedHashMap2, listM6413S, null, null, null, new he2(str3, str5, str4), 56, null);
                } catch (C2924vm e3) {
                    e = e3;
                    str12 = str6;
                    be2Var3 = be2Var2;
                    ce2Var2 = ce2Var;
                }
            }
            ss2.f15676a.getClass();
            int i5 = e.f17760a;
            ss2.EnumC2806a enumC2806aM9906a = ss2.m9906a(i5);
            int i6 = de2.f3612c[enumC2806aM9906a.ordinal()];
            if (i6 == 1) {
                wt0 wt0Var = wt0.FAIL_RETRY;
                ce2Var2.getClass();
                vt0VarM1931c = m1931c(wt0Var, e);
            } else if (i6 != 2) {
                wt0 wt0Var2 = wt0.FAIL_NORETRY;
                ce2Var2.getClass();
                vt0VarM1931c = m1931c(wt0Var2, e);
            } else {
                wt0 wt0Var3 = wt0.FAIL_UNAUTHORIZED;
                ce2Var2.getClass();
                vt0VarM1931c = m1931c(wt0Var3, e);
            }
            if (str12 != null) {
                ce2Var2.getClass();
                if (m1933g(vt0VarM1931c)) {
                    String strM7629e = n32.m7629e(i5, "LoginUserOperationExecutor merge attempt failed: HTTP ");
                    qd2 qd2Var = qd2.f14085a;
                    gc2 gc2Var = gc2.DEBUG;
                    qd2.m9188c(gc2Var, strM7629e, null);
                    if (enumC2806aM9906a == ss2.EnumC2806a.CONFLICT) {
                        qd2.m9188c(gc2Var, "LoginUserOperationExecutor now handling 409 response with \"code\": \"user-1\" by switching to user with \"external_id\": \"" + be2Var3.getExternalId() + '\"', null);
                    }
                } else {
                    String strM7629e2 = n32.m7629e(i5, "LoginUserOperationExecutor.createUser failed: HTTP ");
                    qd2 qd2Var2 = qd2.f14085a;
                    qd2.m9188c(gc2.ERROR, strM7629e2, null);
                }
            } else {
                String strM7629e3 = n32.m7629e(i5, "LoginUserOperationExecutor.createUser failed: HTTP ");
                qd2 qd2Var3 = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, strM7629e3, null);
            }
            return vt0VarM1931c;
        }
        AbstractC2425a.m6890b(obj3);
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        if (str12 != null) {
            linkedHashMap4.put("onesignal_id", str12);
        }
        Map<String, String> tags$com_onesignal_core = be2Var3.getTags$com_onesignal_core();
        Map<String, String> map6 = !tags$com_onesignal_core.isEmpty() ? tags$com_onesignal_core : null;
        String strM10320a = ((u52) ce2Var2.f2206i).m10320a();
        ve4.f17635a.getClass();
        zg3 zg3Var = new zg3(map6, strM10320a, ve4.m10677a(), null, null, null, 56, null);
        String externalId = be2Var3.getExternalId();
        if (externalId != null) {
            if (im4.m4995n(externalId)) {
                externalId = null;
            }
            if (externalId != null) {
                linkedHashMap4.put("external_id", externalId);
            }
        }
        for (Map.Entry<String, String> entry : be2Var3.getAliases$com_onesignal_core().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            key.getClass();
            if (o74.m7986g1(key) || key.equals("onesignal_id") || key.equals("external_id") || im4.m4995n(key) || im4.m4995n(value)) {
                qd2.m9189d("LoginUserOperationExecutor: skipping reserved or invalid alias label");
            } else {
                linkedHashMap4.put(key, value);
            }
        }
        Iterator it = list.iterator();
        Map map7 = nr0.f11321a;
        while (it.hasNext()) {
            v53 v53Var = (v53) it.next();
            if (v53Var instanceof ld0) {
                ld0 ld0Var = (ld0) v53Var;
                LinkedHashMap linkedHashMap5 = new LinkedHashMap(map7);
                int i7 = de2.f3611b[ld0Var.getType().ordinal()];
                if (i7 == i3) {
                    g94VarM4081a = g94.EMAIL;
                } else if (i7 != i4) {
                    g94.C1472a c1472a = g94.Companion;
                    vk1 vk1VarM6544a = ((jm0) ce2Var2.f2200c).m6544a();
                    c1472a.getClass();
                    g94VarM4081a = g94.C1472a.m4081a(vk1VarM6544a);
                } else {
                    g94VarM4081a = g94.SMS;
                }
                tk1 tk1Var = tk1.f16166a;
                String subscriptionId = ld0Var.getSubscriptionId();
                tk1Var.getClass();
                linkedHashMap5.put(ld0Var.getSubscriptionId(), ce2Var2.m1936h(g94VarM4081a, ld0Var.getAddress(), Boolean.valueOf(ld0Var.getEnabled()), Integer.valueOf(ld0Var.getStatus().m8012b()), !tk1.m10067b(subscriptionId) ? ld0Var.getSubscriptionId() : str13));
                map7 = linkedHashMap5;
                str13 = str13;
            } else {
                String str15 = str13;
                if (v53Var instanceof fk4) {
                    fk4 fk4Var = (fk4) v53Var;
                    linkedHashMap = new LinkedHashMap(map7);
                    if (linkedHashMap.containsKey(fk4Var.getSubscriptionId())) {
                        String subscriptionId2 = fk4Var.getSubscriptionId();
                        String subscriptionId3 = fk4Var.getSubscriptionId();
                        Object obj4 = map7.get(fk4Var.getSubscriptionId());
                        obj4.getClass();
                        g94 g94Var = ((e94) obj4).f4162b;
                        Object obj5 = map7.get(fk4Var.getSubscriptionId());
                        obj5.getClass();
                        String str16 = ((e94) obj5).f4163c;
                        Object obj6 = map7.get(fk4Var.getSubscriptionId());
                        obj6.getClass();
                        Boolean bool = ((e94) obj6).f4164d;
                        Object obj7 = map7.get(fk4Var.getSubscriptionId());
                        obj7.getClass();
                        Integer num = ((e94) obj7).f4165e;
                        Object obj8 = map7.get(fk4Var.getSubscriptionId());
                        obj8.getClass();
                        String str17 = ((e94) obj8).f4166f;
                        Object obj9 = map7.get(fk4Var.getSubscriptionId());
                        obj9.getClass();
                        String str18 = ((e94) obj9).f4167g;
                        Object obj10 = map7.get(fk4Var.getSubscriptionId());
                        obj10.getClass();
                        String str19 = ((e94) obj10).f4168h;
                        Object obj11 = map7.get(fk4Var.getSubscriptionId());
                        obj11.getClass();
                        Boolean bool2 = ((e94) obj11).f4169i;
                        Object obj12 = map7.get(fk4Var.getSubscriptionId());
                        obj12.getClass();
                        Integer num2 = ((e94) obj12).f4170j;
                        Object obj13 = map7.get(fk4Var.getSubscriptionId());
                        obj13.getClass();
                        String str20 = ((e94) obj13).f4171k;
                        Object obj14 = map7.get(fk4Var.getSubscriptionId());
                        obj14.getClass();
                        linkedHashMap.put(subscriptionId2, new e94(subscriptionId3, g94Var, str16, bool, num, str17, str18, str19, bool2, num2, str20, ((e94) obj14).f4172l));
                    } else {
                        linkedHashMap.put(fk4Var.getSubscriptionId(), new e94(fk4Var.getSubscriptionId(), null, null, null, null, null, null, null, null, null, null, null, 4094, null));
                    }
                } else if (v53Var instanceof yo4) {
                    yo4 yo4Var = (yo4) v53Var;
                    linkedHashMap = new LinkedHashMap(map7);
                    if (linkedHashMap.containsKey(yo4Var.getSubscriptionId())) {
                        String subscriptionId4 = yo4Var.getSubscriptionId();
                        Object obj15 = map7.get(yo4Var.getSubscriptionId());
                        obj15.getClass();
                        String str21 = ((e94) obj15).f4161a;
                        Object obj16 = map7.get(yo4Var.getSubscriptionId());
                        obj16.getClass();
                        g94 g94Var2 = ((e94) obj16).f4162b;
                        String address = yo4Var.getAddress();
                        Boolean boolValueOf = Boolean.valueOf(yo4Var.getEnabled());
                        Integer numValueOf = Integer.valueOf(yo4Var.getStatus().m8012b());
                        Object obj17 = map7.get(yo4Var.getSubscriptionId());
                        obj17.getClass();
                        String str22 = ((e94) obj17).f4166f;
                        Object obj18 = map7.get(yo4Var.getSubscriptionId());
                        obj18.getClass();
                        String str23 = ((e94) obj18).f4167g;
                        Object obj19 = map7.get(yo4Var.getSubscriptionId());
                        obj19.getClass();
                        String str24 = ((e94) obj19).f4168h;
                        Object obj20 = map7.get(yo4Var.getSubscriptionId());
                        obj20.getClass();
                        Boolean bool3 = ((e94) obj20).f4169i;
                        Object obj21 = map7.get(yo4Var.getSubscriptionId());
                        obj21.getClass();
                        Integer num3 = ((e94) obj21).f4170j;
                        Object obj22 = map7.get(yo4Var.getSubscriptionId());
                        obj22.getClass();
                        String str25 = ((e94) obj22).f4171k;
                        Object obj23 = map7.get(yo4Var.getSubscriptionId());
                        obj23.getClass();
                        linkedHashMap.put(subscriptionId4, new e94(str21, g94Var2, address, boolValueOf, numValueOf, str22, str23, str24, bool3, num3, str25, ((e94) obj23).f4172l));
                    }
                } else {
                    if (!(v53Var instanceof tl0)) {
                        qg1.m9213v(v53Var, "Unrecognized operation: ");
                        return str15;
                    }
                    linkedHashMap = new LinkedHashMap(map7);
                    linkedHashMap.remove(((tl0) v53Var).getSubscriptionId());
                }
                map7 = linkedHashMap;
                str13 = str15;
                i3 = 1;
            }
            i4 = 2;
        }
        String str26 = str13;
        wd2 wd2Var2 = wd2.f18242a;
        fe2 fe2Var = new fe2(ce2Var2, be2Var3);
        wd2Var2.getClass();
        LinkedHashMap linkedHashMap6 = new LinkedHashMap(map7);
        a82 a82VarM6405E = jd1.m6405E();
        String email$com_onesignal_core = be2Var3.getEmail$com_onesignal_core();
        if (email$com_onesignal_core != null) {
            if (o74.m7986g1(email$com_onesignal_core)) {
                email$com_onesignal_core = str26;
            }
            if (email$com_onesignal_core != null) {
                a82VarM6405E.add(new nl4(g94.EMAIL, email$com_onesignal_core, "__profile_email"));
            }
        }
        String sms$com_onesignal_core = be2Var3.getSms$com_onesignal_core();
        if (sms$com_onesignal_core != null) {
            if (o74.m7986g1(sms$com_onesignal_core)) {
                sms$com_onesignal_core = str26;
            }
            if (sms$com_onesignal_core != null) {
                a82VarM6405E.add(new nl4(g94.SMS, sms$com_onesignal_core, "__profile_sms"));
            }
        }
        ListIterator listIterator2 = jd1.m6422c(a82VarM6405E).listIterator(0);
        while (true) {
            x72 x72Var = (x72) listIterator2;
            if (x72Var.hasNext()) {
                nl4 nl4Var = (nl4) x72Var.next();
                g94 g94Var3 = (g94) nl4Var.f11262a;
                String str27 = (String) nl4Var.f11263b;
                String str28 = (String) nl4Var.f11264c;
                Iterator it2 = linkedHashMap6.entrySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        listIterator = listIterator2;
                        next = str26;
                        break;
                    }
                    next = it2.next();
                    Map.Entry entry2 = (Map.Entry) next;
                    if (((e94) entry2.getValue()).f4162b == g94Var3) {
                        String str29 = ((e94) entry2.getValue()).f4163c;
                        listIterator = listIterator2;
                        if (g94Var3 == g94.EMAIL ? v74.m10599M0(str29, str27, true) : nz1.m7903b(str29, str27)) {
                            break;
                        }
                    } else {
                        listIterator = listIterator2;
                    }
                    listIterator2 = listIterator;
                }
                Map.Entry entry3 = (Map.Entry) next;
                e94 e94Var = (e94) fe2Var.invoke(g94Var3, str27, entry3 != null ? (e94) entry3.getValue() : str26);
                if (e94Var != null) {
                    if (entry3 != null && (str2 = (String) entry3.getKey()) != null) {
                        str28 = str2;
                    }
                    linkedHashMap6.put(str28, e94Var);
                }
                listIterator2 = listIterator;
            } else {
                try {
                    break;
                } catch (C2924vm e4) {
                    e = e4;
                }
            }
        }
        listM6512R = jh2.m6512R(linkedHashMap6);
        String strM3896b = fu0.m3896b(be2Var3, ce2Var2.f2207j, ce2Var2.f2208k);
        xp1 xp1Var = ce2Var2.f2201d;
        String appId = be2Var3.getAppId();
        ArrayList arrayList = new ArrayList(j10.m6215t0(listM6512R, 10));
        Iterator it3 = listM6512R.iterator();
        while (it3.hasNext()) {
            arrayList.add((e94) ((c93) it3.next()).f2127b);
        }
        ee2Var2.f4269a = ce2Var2;
        ee2Var2.f4270b = be2Var3;
        ee2Var2.f4271c = str12;
        ee2Var2.f4272d = linkedHashMap4;
        ee2Var2.f4273e = listM6512R;
        ee2Var2.f4268A = 1;
        z = false;
        LinkedHashMap linkedHashMap7 = linkedHashMap4;
        obj = coroutine_suspended;
        objM8922a = ((pp4) xp1Var).m8922a(appId, linkedHashMap7, arrayList, zg3Var, strM3896b, ee2Var2);
        map = linkedHashMap7;
        if (objM8922a == obj) {
            return obj;
        }
        md0Var = (md0) objM8922a;
        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
        Object obj24 = md0Var.f10511a.get(r11);
        obj24.getClass();
        str3 = (String) obj24;
        linkedHashMap8.put(be2Var3.getOnesignalId(), str3);
        mq1 mq1Var2 = ce2Var2.f2202e;
        c94 c94Var = ce2Var2.f2204g;
        g60 g60Var = ce2Var2.f2205h;
        lq1 lq1Var = (lq1) mq1Var2.m10556a();
        wg3 wg3Var = (wg3) ce2Var2.f2203f.m10556a();
        List list3 = listM6512R;
        if (nz1.m7903b(lq1Var.getOnesignalId(), be2Var3.getOnesignalId())) {
            fm2.m3679E(lq1Var, "onesignal_id", str3, 8);
        }
        if (nz1.m7903b(wg3Var.getOnesignalId(), be2Var3.getOnesignalId())) {
            fm2.m3679E(wg3Var, "onesignalId", str3, 8);
        }
        Set setM4390f1 = h10.m4390f1(md0Var.f10513c);
        Iterator it4 = list3.iterator();
        String str30 = null;
        String str31 = null;
        while (it4.hasNext()) {
            c93 c93Var = (c93) it4.next();
            g60 g60Var2 = g60Var;
            Object obj25 = c93Var.f2126a;
            Iterator it5 = it4;
            e94 e94VarM8059N = AbstractC2606oe.m8059N(setM4390f1, (String) obj25, (e94) c93Var.f2127b);
            if (e94VarM8059N != null) {
                g94 g94Var4 = e94VarM8059N.f4162b;
                obj2 = obj;
                String str32 = e94VarM8059N.f4161a;
                wd2.f18242a.getClass();
                if (!wd2.m10982c((String) obj25)) {
                    str32.getClass();
                    linkedHashMap8.put(obj25, str32);
                }
                str11 = str31;
                if (nz1.m7903b(((e60) g60Var2.m10556a()).getPushSubscriptionId(), obj25)) {
                    ((e60) g60Var2.m10556a()).m3318G(str32);
                }
                b94 b94Var = (b94) c94Var.m7276f((String) obj25);
                if (b94Var != null) {
                    str32.getClass();
                    str10 = str30;
                    fm2.m3679E(b94Var, TtmlNode.ATTR_ID, str32, 8);
                    String str33 = e94VarM8059N.f4163c;
                    p94 p94VarM10984e = wd2.m10984e(g94Var4);
                    int i8 = p94VarM10984e != null ? de2.f3611b[p94VarM10984e.ordinal()] : -1;
                    String sms$com_onesignal_core2 = i8 != 1 ? i8 != 2 ? null : be2Var3.getSms$com_onesignal_core() : be2Var3.getEmail$com_onesignal_core();
                    if (sms$com_onesignal_core2 == null) {
                        boolM1932f = null;
                    } else if (g94Var4 == g94.EMAIL ? true : z ? v74.m10599M0(sms$com_onesignal_core2, str33, true) : nz1.m7903b(sms$com_onesignal_core2, str33)) {
                        boolM1932f = m1932f(g94Var4, be2Var3);
                    } else {
                        boolM1932f = null;
                    }
                    if (boolM1932f != null) {
                        wd2.m10980a(b94Var, boolM1932f.booleanValue());
                    }
                } else {
                    str10 = str30;
                    if (wd2.m10982c((String) obj25)) {
                        if (nz1.m7903b(((lq1) ce2Var2.f2202e.m10556a()).getOnesignalId(), str3)) {
                            p94 p94VarM10984e2 = wd2.m10984e(g94Var4);
                            int i9 = p94VarM10984e2 == null ? -1 : vd2.f17605b[p94VarM10984e2.ordinal()];
                            wd2.m10983d(e94VarM8059N, i9 != 1 ? i9 != 2 ? null : be2Var3.getSms$com_onesignal_core() : be2Var3.getEmail$com_onesignal_core(), c94Var, m1932f(g94Var4, be2Var3));
                        }
                        p94 p94VarM10984e3 = wd2.m10984e(g94Var4);
                        int i10 = p94VarM10984e3 != null ? de2.f3611b[p94VarM10984e3.ordinal()] : -1;
                        if (i10 != 1) {
                            if (i10 == 2) {
                                str31 = str32;
                            }
                            str30 = str10;
                        } else {
                            str30 = str32;
                            str31 = str11;
                        }
                        im4.m4982a(setM4390f1);
                        setM4390f1.remove(e94VarM8059N);
                        it4 = it5;
                        g60Var = g60Var2;
                        obj = obj2;
                    } else {
                        String str34 = "LoginUserOperationExecutor.createUser response is missing a local subscription model for " + ((String) obj25);
                        qd2 qd2Var4 = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, str34, null);
                    }
                }
            } else {
                obj2 = obj;
                str10 = str30;
                str11 = str31;
                wd2.f18242a.getClass();
                if (!wd2.m10982c((String) obj25)) {
                    String str35 = "LoginUserOperationExecutor.createUser response is missing subscription data for " + ((String) obj25);
                    qd2 qd2Var5 = qd2.f14085a;
                    qd2.m9188c(gc2.ERROR, str35, null);
                }
            }
            str31 = str11;
            str30 = str10;
            im4.m4982a(setM4390f1);
            setM4390f1.remove(e94VarM8059N);
            it4 = it5;
            g60Var = g60Var2;
            obj = obj2;
        }
        Object obj26 = obj;
        String str36 = str30;
        String str37 = str31;
        if (!ce2Var2.f2208k.m9629c() || (yr3Var = md0Var.f10514d) == null) {
            str4 = str37;
            str5 = str36;
            linkedHashMap2 = linkedHashMap8;
            map3 = map;
        } else {
            lk1 lk1Var = ce2Var2.f2209l;
            bq1 bq1Var = bq1.USER;
            ee2Var2.f4269a = ce2Var2;
            ee2Var2.f4270b = be2Var3;
            ee2Var2.f4271c = str12;
            ee2Var2.f4272d = map;
            ee2Var2.f4273e = md0Var;
            ee2Var2.f4274f = linkedHashMap8;
            ee2Var2.f4275v = str3;
            ee2Var2.f4276w = str36;
            ee2Var2.f4277x = str37;
            ee2Var2.f4268A = 2;
            if (((d70) lk1Var).m2915d(str3, bq1Var, yr3Var, ee2Var2) == obj26) {
                return obj26;
            }
            String str38 = str12;
            be2Var2 = be2Var3;
            str6 = str38;
            str7 = str36;
            md0Var2 = md0Var;
            linkedHashMap3 = linkedHashMap8;
            map2 = map;
            str8 = str3;
            ce2Var = ce2Var2;
            str9 = str37;
            be2 be2Var6 = be2Var2;
            str12 = str6;
            be2Var3 = be2Var6;
            str4 = str9;
            str3 = str8;
            linkedHashMap2 = linkedHashMap3;
            map3 = map2;
            ce2Var2 = ce2Var;
            str5 = str7;
            md0Var = md0Var2;
        }
        if (nz1.m7903b(((lq1) ce2Var2.f2202e.m10556a()).getOnesignalId(), str3)) {
            wd2 wd2Var3 = wd2.f18242a;
            mq1 mq1Var3 = ce2Var2.f2202e;
            xg3 xg3Var2 = ce2Var2.f2203f;
            wd2Var3.getClass();
            wd2.m10981b(be2Var3, md0Var, mq1Var3, xg3Var2);
        } else if (be2Var3.m1433I()) {
            qd2.m9189d("LoginUserOperationExecutor: skipped profile hydration because the current identity is not the created user");
        }
        if (map3.isEmpty()) {
            listM6413S = jd1.m6413S(new im3(be2Var3.getAppId(), str3, be2Var3.getExternalId()));
        } else {
            listM6413S = null;
        }
        return new vt0(wt0.SUCCESS, linkedHashMap2, listM6413S, null, null, null, new he2(str3, str5, str4), 56, null);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0265  */
    /* JADX WARN: Code duplicated, block: B:119:0x0292 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:76:0x0153  */
    /* JADX WARN: Code duplicated, block: B:78:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0159  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0173  */
    /* JADX WARN: Code duplicated, block: B:84:0x019f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:88:0x01cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:91:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:94:0x020c  */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0274, code lost:
    
        if (r3 == r5) goto L118;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x0173, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x01a0, please report this as an issue */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m1935e(p000.be2 r32, java.util.List r33, p000.z80 r34) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 659
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ce2.m1935e(be2, java.util.List, z80):java.lang.Object");
    }

    /* JADX INFO: renamed from: h */
    public final e94 m1936h(g94 g94Var, String str, Boolean bool, Integer num, String str2) {
        o53.f11607a.getClass();
        String strM7961a = o53.m7961a();
        String str3 = Build.MODEL;
        String str4 = Build.VERSION.RELEASE;
        ir3.f7492a.getClass();
        Boolean boolValueOf = Boolean.valueOf(ir3.m5743a());
        km0 km0Var = km0.f9341a;
        ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a = (ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f2199b;
        Context context = viewTreeObserverOnGlobalLayoutListenerC1093a.f3046e;
        context.getClass();
        km0Var.getClass();
        Integer numM6880b = km0.m6880b(context);
        Context context2 = viewTreeObserverOnGlobalLayoutListenerC1093a.f3046e;
        context2.getClass();
        String strM6879a = km0.m6879a(context2);
        AndroidUtils androidUtils = AndroidUtils.f3031a;
        Context context3 = viewTreeObserverOnGlobalLayoutListenerC1093a.f3046e;
        context3.getClass();
        androidUtils.getClass();
        return new e94(str2, g94Var, str, bool, num, strM7961a, str3, str4, boolValueOf, numM6880b, strM6879a, AndroidUtils.m2591a(context3));
    }

    /* JADX INFO: renamed from: ce2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0520a {
        public /* synthetic */ C0520a(si0 si0Var) {
            this();
        }

        private C0520a() {
        }
    }
}
