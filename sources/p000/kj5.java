package p000;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.media3.extractor.flac.FlacConstants;
import com.google.protobuf.DescriptorProtos;
import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kj5 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f9298a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f9299b;

    public kj5(int i) {
        this.f9299b = i;
    }

    /* JADX INFO: renamed from: c */
    public static ai5 m6844c(lb4 lb4Var, List list) {
        tk5 tk5Var = tk5.ADD;
        yk3.m11659v("FN", 2, list);
        mi5 mi5VarM1542S = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) list.get(0));
        mi5 mi5VarM1542S2 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) list.get(1));
        if (!(mi5VarM1542S2 instanceof ga5)) {
            C0522cg.m1952l(n32.m7632h("FN requires an ArrayValue of parameter names found ", mi5VarM1542S2.getClass().getCanonicalName()));
            return null;
        }
        List listM4088g = ((ga5) mi5VarM1542S2).m4088g();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new ai5(mi5VarM1542S.zzc(), (ArrayList) listM4088g, arrayList, lb4Var);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m6845d(mi5 mi5Var, mi5 mi5Var2) {
        if (mi5Var instanceof ug5) {
            mi5Var = new ej5(mi5Var.zzc());
        }
        if (mi5Var2 instanceof ug5) {
            mi5Var2 = new ej5(mi5Var2.zzc());
        }
        if ((mi5Var instanceof ej5) && (mi5Var2 instanceof ej5)) {
            return ((ej5) mi5Var).f4441a.compareTo(((ej5) mi5Var2).f4441a) < 0;
        }
        double dDoubleValue = mi5Var.zzd().doubleValue();
        double dDoubleValue2 = mi5Var2.zzd().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public static mi5 m6846e(ok5 ok5Var, mi5 mi5Var, mi5 mi5Var2) {
        if (mi5Var instanceof Iterable) {
            return m6848g(ok5Var, ((Iterable) mi5Var).iterator(), mi5Var2);
        }
        C0522cg.m1952l("Non-iterable type in for...of loop.");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m6847f(mi5 mi5Var, mi5 mi5Var2) {
        if (mi5Var.getClass().equals(mi5Var2.getClass())) {
            if ((mi5Var instanceof hj5) || (mi5Var instanceof rh5)) {
                return true;
            }
            if (mi5Var instanceof jd5) {
                return (Double.isNaN(mi5Var.zzd().doubleValue()) || Double.isNaN(mi5Var2.zzd().doubleValue()) || mi5Var.zzd().doubleValue() != mi5Var2.zzd().doubleValue()) ? false : true;
            }
            if (mi5Var instanceof ej5) {
                return mi5Var.zzc().equals(mi5Var2.zzc());
            }
            if (mi5Var instanceof fb5) {
                return mi5Var.zze().equals(mi5Var2.zze());
            }
            return mi5Var == mi5Var2;
        }
        if (((mi5Var instanceof hj5) || (mi5Var instanceof rh5)) && ((mi5Var2 instanceof hj5) || (mi5Var2 instanceof rh5))) {
            return true;
        }
        boolean z = mi5Var instanceof jd5;
        if (z && (mi5Var2 instanceof ej5)) {
            return m6847f(mi5Var, new jd5(mi5Var2.zzd()));
        }
        boolean z2 = mi5Var instanceof ej5;
        if (z2 && (mi5Var2 instanceof jd5)) {
            return m6847f(new jd5(mi5Var.zzd()), mi5Var2);
        }
        if (mi5Var instanceof fb5) {
            return m6847f(new jd5(mi5Var.zzd()), mi5Var2);
        }
        if (mi5Var2 instanceof fb5) {
            return m6847f(mi5Var, new jd5(mi5Var2.zzd()));
        }
        if ((z2 || z) && (mi5Var2 instanceof ug5)) {
            return m6847f(mi5Var, new ej5(mi5Var2.zzc()));
        }
        if ((mi5Var instanceof ug5) && ((mi5Var2 instanceof ej5) || (mi5Var2 instanceof jd5))) {
            return m6847f(new ej5(mi5Var.zzc()), mi5Var2);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static mi5 m6848g(ok5 ok5Var, Iterator it, mi5 mi5Var) {
        if (it != null) {
            while (it.hasNext()) {
                mi5 mi5VarM7133s = ok5Var.mo1550d((mi5) it.next()).m7133s((ga5) mi5Var);
                if (mi5VarM7133s instanceof gc5) {
                    gc5 gc5Var = (gc5) mi5VarM7133s;
                    String str = gc5Var.f5776b;
                    if ("break".equals(str)) {
                        return mi5.f10626n;
                    }
                    if ("return".equals(str)) {
                        return gc5Var;
                    }
                }
            }
        }
        return mi5.f10626n;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m6849h(mi5 mi5Var, mi5 mi5Var2) {
        if (mi5Var instanceof ug5) {
            mi5Var = new ej5(mi5Var.zzc());
        }
        if (mi5Var2 instanceof ug5) {
            mi5Var2 = new ej5(mi5Var2.zzc());
        }
        return (((mi5Var instanceof ej5) && (mi5Var2 instanceof ej5)) || !(Double.isNaN(mi5Var.zzd().doubleValue()) || Double.isNaN(mi5Var2.zzd().doubleValue()))) && !m6845d(mi5Var2, mi5Var);
    }

    /* JADX WARN: Code duplicated, block: B:400:0x0bb8  */
    /* JADX WARN: Code duplicated, block: B:564:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v315 */
    /* JADX WARN: Type inference failed for: r10v320 */
    /* JADX WARN: Type inference failed for: r10v340, types: [ga5] */
    /* JADX WARN: Type inference failed for: r10v347, types: [eh5] */
    /* JADX WARN: Type inference failed for: r10v382 */
    /* JADX WARN: Type inference failed for: r10v383 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, lb4] */
    /* JADX WARN: Type inference failed for: r7v54, types: [mi5] */
    /* JADX INFO: renamed from: a */
    public final mi5 m6850a(String str, lb4 lb4Var, ArrayList arrayList) {
        boolean zM6847f;
        boolean zM6847f2;
        mi5 mi5Var;
        mi5 mi5VarM7133s;
        hj5 hj5Var;
        gc5 gc5Var;
        mi5 ej5Var;
        ?? ga5Var;
        String str2;
        int i = 0;
        switch (this.f9299b) {
            case 0:
                tk5 tk5Var = tk5.ADD;
                switch (yk3.m11662y(str).ordinal()) {
                    case 4:
                        yk3.m11658u("BITWISE_AND", 2, arrayList);
                        return new jd5(Double.valueOf(yk3.m11635A(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzd().doubleValue()) & yk3.m11635A(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)).zzd().doubleValue())));
                    case 5:
                        yk3.m11658u("BITWISE_LEFT_SHIFT", 2, arrayList);
                        return new jd5(Double.valueOf(yk3.m11635A(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzd().doubleValue()) << ((int) (((long) yk3.m11635A(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)).zzd().doubleValue())) & 31))));
                    case 6:
                        yk3.m11658u("BITWISE_NOT", 1, arrayList);
                        return new jd5(Double.valueOf(~yk3.m11635A(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzd().doubleValue())));
                    case 7:
                        yk3.m11658u("BITWISE_OR", 2, arrayList);
                        return new jd5(Double.valueOf(yk3.m11635A(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzd().doubleValue()) | yk3.m11635A(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)).zzd().doubleValue())));
                    case 8:
                        yk3.m11658u("BITWISE_RIGHT_SHIFT", 2, arrayList);
                        return new jd5(Double.valueOf(yk3.m11635A(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzd().doubleValue()) >> ((int) (((long) yk3.m11635A(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)).zzd().doubleValue())) & 31))));
                    case 9:
                        yk3.m11658u("BITWISE_UNSIGNED_RIGHT_SHIFT", 2, arrayList);
                        return new jd5(Double.valueOf((((long) yk3.m11635A(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzd().doubleValue())) & KeyboardMap.kValueMask) >>> ((int) (((long) yk3.m11635A(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)).zzd().doubleValue())) & 31))));
                    case 10:
                        yk3.m11658u("BITWISE_XOR", 2, arrayList);
                        return new jd5(Double.valueOf(yk3.m11635A(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzd().doubleValue()) ^ yk3.m11635A(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)).zzd().doubleValue())));
                    default:
                        m6851b(str);
                        throw null;
                }
            case 1:
                yk3.m11658u(yk3.m11662y(str).name(), 2, arrayList);
                mi5 mi5VarM1542S = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0));
                mi5 mi5VarM1542S2 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1));
                int iOrdinal = yk3.m11662y(str).ordinal();
                if (iOrdinal != 23) {
                    if (iOrdinal == 48) {
                        zM6847f2 = m6847f(mi5VarM1542S, mi5VarM1542S2);
                    } else if (iOrdinal == 42) {
                        zM6847f = m6845d(mi5VarM1542S, mi5VarM1542S2);
                    } else if (iOrdinal != 43) {
                        switch (iOrdinal) {
                            case 37:
                                zM6847f = m6845d(mi5VarM1542S2, mi5VarM1542S);
                                break;
                            case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                                zM6847f = m6849h(mi5VarM1542S2, mi5VarM1542S);
                                break;
                            case 39:
                                zM6847f = yk3.m11663z(mi5VarM1542S, mi5VarM1542S2);
                                break;
                            case 40:
                                zM6847f2 = yk3.m11663z(mi5VarM1542S, mi5VarM1542S2);
                                break;
                            default:
                                m6851b(str);
                                throw null;
                        }
                    } else {
                        zM6847f = m6849h(mi5VarM1542S, mi5VarM1542S2);
                    }
                    zM6847f = !zM6847f2;
                } else {
                    zM6847f = m6847f(mi5VarM1542S, mi5VarM1542S2);
                }
                return zM6847f ? mi5.f10631s : mi5.f10632t;
            case 2:
                tk5 tk5Var2 = tk5.ADD;
                int iOrdinal2 = yk3.m11662y(str).ordinal();
                if (iOrdinal2 == 2) {
                    yk3.m11658u("APPLY", 3, arrayList);
                    mi5 mi5Var2 = (mi5) arrayList.get(0);
                    bm0 bm0Var = (bm0) lb4Var.f9771c;
                    bm0 bm0Var2 = (bm0) lb4Var.f9771c;
                    mi5 mi5VarM1542S3 = bm0Var.m1542S(lb4Var, mi5Var2);
                    String strZzc = bm0Var2.m1542S(lb4Var, (mi5) arrayList.get(1)).zzc();
                    mi5 mi5VarM1542S4 = bm0Var2.m1542S(lb4Var, (mi5) arrayList.get(2));
                    if (!(mi5VarM1542S4 instanceof ga5)) {
                        C0522cg.m1952l(n32.m7632h("Function arguments for Apply are not a list found ", mi5VarM1542S4.getClass().getCanonicalName()));
                        return null;
                    }
                    if (!strZzc.isEmpty()) {
                        return mi5VarM1542S3.mo3409b(strZzc, lb4Var, (ArrayList) ((ga5) mi5VarM1542S4).m4088g());
                    }
                    C0522cg.m1952l("Function name for apply is undefined");
                    return null;
                }
                if (iOrdinal2 == 15) {
                    yk3.m11658u("BREAK", 0, arrayList);
                    return mi5.f10628p;
                }
                if (iOrdinal2 == 25) {
                    return m6844c(lb4Var, arrayList);
                }
                if (iOrdinal2 == 41) {
                    yk3.m11659v("IF", 2, arrayList);
                    mi5 mi5Var3 = (mi5) arrayList.get(0);
                    bm0 bm0Var3 = (bm0) lb4Var.f9771c;
                    bm0 bm0Var4 = (bm0) lb4Var.f9771c;
                    mi5 mi5VarM1542S5 = bm0Var3.m1542S(lb4Var, mi5Var3);
                    mi5 mi5VarM1542S6 = bm0Var4.m1542S(lb4Var, (mi5) arrayList.get(1));
                    mi5 mi5VarM1542S7 = arrayList.size() > 2 ? bm0Var4.m1542S(lb4Var, (mi5) arrayList.get(2)) : null;
                    hj5 hj5Var2 = mi5.f10626n;
                    if (!mi5VarM1542S5.zze().booleanValue()) {
                        if (mi5VarM1542S7 != null) {
                            mi5VarM7133s = lb4Var.m7133s((ga5) mi5VarM1542S7);
                        } else {
                            mi5Var = hj5Var2;
                        }
                        if (true != (mi5Var instanceof gc5)) {
                            return hj5Var2;
                        }
                        return mi5Var;
                    }
                    mi5VarM7133s = lb4Var.m7133s((ga5) mi5VarM1542S6);
                    mi5Var = mi5VarM7133s;
                    if (true != (mi5Var instanceof gc5)) {
                        return hj5Var2;
                    }
                    return mi5Var;
                }
                if (iOrdinal2 == 54) {
                    return new ga5(arrayList);
                }
                if (iOrdinal2 == 57) {
                    if (arrayList.isEmpty()) {
                        return mi5.f10630r;
                    }
                    yk3.m11658u("RETURN", 1, arrayList);
                    return new gc5("return", ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)));
                }
                if (iOrdinal2 != 19) {
                    if (iOrdinal2 == 20) {
                        yk3.m11659v("DEFINE_FUNCTION", 2, arrayList);
                        ai5 ai5VarM6844c = m6844c(lb4Var, arrayList);
                        String str3 = ai5VarM6844c.f15406a;
                        if (str3 == null) {
                            lb4Var.m7139y("", ai5VarM6844c);
                            return ai5VarM6844c;
                        }
                        lb4Var.m7139y(str3, ai5VarM6844c);
                        return ai5VarM6844c;
                    }
                    if (iOrdinal2 == 60) {
                        yk3.m11658u("SWITCH", 3, arrayList);
                        mi5 mi5Var4 = (mi5) arrayList.get(0);
                        bm0 bm0Var5 = (bm0) lb4Var.f9771c;
                        bm0 bm0Var6 = (bm0) lb4Var.f9771c;
                        mi5 mi5VarM1542S8 = bm0Var5.m1542S(lb4Var, mi5Var4);
                        mi5 mi5VarM1542S9 = bm0Var6.m1542S(lb4Var, (mi5) arrayList.get(1));
                        mi5 mi5VarM1542S10 = bm0Var6.m1542S(lb4Var, (mi5) arrayList.get(2));
                        if (!(mi5VarM1542S9 instanceof ga5)) {
                            C0522cg.m1952l("Malformed SWITCH statement, cases are not a list");
                            return null;
                        }
                        if (!(mi5VarM1542S10 instanceof ga5)) {
                            C0522cg.m1952l("Malformed SWITCH statement, case statements are not a list");
                            return null;
                        }
                        ga5 ga5Var2 = (ga5) mi5VarM1542S9;
                        ga5 ga5Var3 = (ga5) mi5VarM1542S10;
                        boolean z = false;
                        for (int i2 = 0; i2 < ga5Var2.m4090i(); i2++) {
                            if (z || mi5VarM1542S8.equals(bm0Var6.m1542S(lb4Var, ga5Var2.m4091j(i2)))) {
                                mi5 mi5VarM1542S11 = bm0Var6.m1542S(lb4Var, ga5Var3.m4091j(i2));
                                if (mi5VarM1542S11 instanceof gc5) {
                                    return ((gc5) mi5VarM1542S11).f5776b.equals("break") ? mi5.f10626n : mi5VarM1542S11;
                                }
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (ga5Var2.m4090i() + 1 == ga5Var3.m4090i()) {
                            mi5 mi5VarM1542S12 = bm0Var6.m1542S(lb4Var, ga5Var3.m4091j(ga5Var2.m4090i()));
                            if (mi5VarM1542S12 instanceof gc5) {
                                String str4 = ((gc5) mi5VarM1542S12).f5776b;
                                if (str4.equals("return") || str4.equals("continue")) {
                                    return mi5VarM1542S12;
                                }
                            }
                        }
                        return mi5.f10626n;
                    }
                    if (iOrdinal2 == 61) {
                        yk3.m11658u("TERNARY", 3, arrayList);
                        mi5 mi5Var5 = (mi5) arrayList.get(0);
                        bm0 bm0Var7 = (bm0) lb4Var.f9771c;
                        bm0 bm0Var8 = (bm0) lb4Var.f9771c;
                        return bm0Var7.m1542S(lb4Var, mi5Var5).zze().booleanValue() ? bm0Var8.m1542S(lb4Var, (mi5) arrayList.get(1)) : bm0Var8.m1542S(lb4Var, (mi5) arrayList.get(2));
                    }
                    switch (iOrdinal2) {
                        case 11:
                            return lb4Var.m7135u().m7133s(new ga5(arrayList));
                        case 12:
                            yk3.m11658u("BREAK", 0, arrayList);
                            return mi5.f10629q;
                        case 13:
                            break;
                        default:
                            m6851b(str);
                            throw null;
                    }
                }
                if (arrayList.isEmpty()) {
                    return mi5.f10626n;
                }
                mi5 mi5VarM1542S13 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0));
                return mi5VarM1542S13 instanceof ga5 ? lb4Var.m7133s((ga5) mi5VarM1542S13) : mi5.f10626n;
            case 3:
                tk5 tk5Var3 = tk5.ADD;
                int iOrdinal3 = yk3.m11662y(str).ordinal();
                if (iOrdinal3 == 1) {
                    yk3.m11658u("AND", 2, arrayList);
                    mi5 mi5VarM1542S14 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0));
                    if (mi5VarM1542S14.zze().booleanValue()) {
                        return ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1));
                    }
                    return mi5VarM1542S14;
                }
                if (iOrdinal3 == 47) {
                    yk3.m11658u("NOT", 1, arrayList);
                    return new fb5(Boolean.valueOf(!((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zze().booleanValue()));
                }
                if (iOrdinal3 != 50) {
                    m6851b(str);
                    throw null;
                }
                yk3.m11658u("OR", 2, arrayList);
                mi5 mi5VarM1542S15 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0));
                if (mi5VarM1542S15.zze().booleanValue()) {
                    return mi5VarM1542S15;
                }
                return ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1));
            case 4:
                tk5 tk5Var4 = tk5.ADD;
                int iOrdinal4 = yk3.m11662y(str).ordinal();
                if (iOrdinal4 == 65) {
                    yk3.m11658u("WHILE", 4, arrayList);
                    mi5 mi5Var6 = (mi5) arrayList.get(0);
                    mi5 mi5Var7 = (mi5) arrayList.get(1);
                    mi5 mi5Var8 = (mi5) arrayList.get(2);
                    mi5 mi5Var9 = (mi5) arrayList.get(3);
                    bm0 bm0Var9 = (bm0) lb4Var.f9771c;
                    bm0 bm0Var10 = (bm0) lb4Var.f9771c;
                    mi5 mi5VarM1542S16 = bm0Var9.m1542S(lb4Var, mi5Var9);
                    if (bm0Var10.m1542S(lb4Var, mi5Var8).zze().booleanValue()) {
                        mi5 mi5VarM7133s2 = lb4Var.m7133s((ga5) mi5VarM1542S16);
                        if (mi5VarM7133s2 instanceof gc5) {
                            gc5 gc5Var2 = (gc5) mi5VarM7133s2;
                            String str5 = gc5Var2.f5776b;
                            if ("break".equals(str5)) {
                                return mi5.f10626n;
                            }
                            if ("return".equals(str5)) {
                                return gc5Var2;
                            }
                        }
                    }
                    while (bm0Var10.m1542S(lb4Var, mi5Var6).zze().booleanValue()) {
                        mi5 mi5VarM7133s3 = lb4Var.m7133s((ga5) mi5VarM1542S16);
                        if (mi5VarM7133s3 instanceof gc5) {
                            gc5 gc5Var3 = (gc5) mi5VarM7133s3;
                            String str6 = gc5Var3.f5776b;
                            if ("break".equals(str6)) {
                                return mi5.f10626n;
                            }
                            if ("return".equals(str6)) {
                                return gc5Var3;
                            }
                        }
                        lb4Var.m7127l(mi5Var7);
                    }
                    return mi5.f10626n;
                }
                switch (iOrdinal4) {
                    case 26:
                        yk3.m11658u("FOR_IN", 3, arrayList);
                        if (!(arrayList.get(0) instanceof ej5)) {
                            C0522cg.m1952l("Variable name in FOR_IN must be a string");
                            return null;
                        }
                        String strZzc2 = ((mi5) arrayList.get(0)).zzc();
                        mi5 mi5VarM1542S17 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1));
                        mi5 mi5VarM1542S18 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(2));
                        Iterator itZzf = mi5VarM1542S17.zzf();
                        if (itZzf != null) {
                            while (itZzf.hasNext()) {
                                lb4Var.m7140z(strZzc2, (mi5) itZzf.next());
                                mi5 mi5VarM7133s4 = lb4Var.m7133s((ga5) mi5VarM1542S18);
                                if (mi5VarM7133s4 instanceof gc5) {
                                    gc5Var = (gc5) mi5VarM7133s4;
                                    String str7 = gc5Var.f5776b;
                                    if ("break".equals(str7)) {
                                        hj5Var = mi5.f10626n;
                                    } else if ("return".equals(str7)) {
                                        return gc5Var;
                                    }
                                }
                            }
                            hj5Var = mi5.f10626n;
                        } else {
                            hj5Var = mi5.f10626n;
                        }
                        return hj5Var;
                    case 27:
                        yk3.m11658u("FOR_IN_CONST", 3, arrayList);
                        if (arrayList.get(0) instanceof ej5) {
                            return m6848g(new kk5(lb4Var, ((mi5) arrayList.get(0)).zzc(), 0), ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)).zzf(), ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(2)));
                        }
                        C0522cg.m1952l("Variable name in FOR_IN_CONST must be a string");
                        return null;
                    case 28:
                        yk3.m11658u("FOR_IN_LET", 3, arrayList);
                        if (!(arrayList.get(0) instanceof ej5)) {
                            C0522cg.m1952l("Variable name in FOR_IN_LET must be a string");
                            return null;
                        }
                        String strZzc3 = ((mi5) arrayList.get(0)).zzc();
                        mi5 mi5VarM1542S19 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1));
                        mi5 mi5VarM1542S20 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(2));
                        Iterator itZzf2 = mi5VarM1542S19.zzf();
                        if (itZzf2 != null) {
                            while (itZzf2.hasNext()) {
                                mi5 mi5Var10 = (mi5) itZzf2.next();
                                lb4 lb4VarM7135u = lb4Var.m7135u();
                                lb4VarM7135u.m7140z(strZzc3, mi5Var10);
                                mi5 mi5VarM7133s5 = lb4VarM7135u.m7133s((ga5) mi5VarM1542S20);
                                if (mi5VarM7133s5 instanceof gc5) {
                                    gc5Var = (gc5) mi5VarM7133s5;
                                    String str8 = gc5Var.f5776b;
                                    if ("break".equals(str8)) {
                                        hj5Var = mi5.f10626n;
                                    } else if ("return".equals(str8)) {
                                        return gc5Var;
                                    }
                                }
                            }
                            hj5Var = mi5.f10626n;
                        } else {
                            hj5Var = mi5.f10626n;
                        }
                        return hj5Var;
                    case 29:
                        yk3.m11658u("FOR_LET", 4, arrayList);
                        mi5 mi5Var11 = (mi5) arrayList.get(0);
                        bm0 bm0Var11 = (bm0) lb4Var.f9771c;
                        bm0 bm0Var12 = (bm0) lb4Var.f9771c;
                        mi5 mi5VarM1542S21 = bm0Var11.m1542S(lb4Var, mi5Var11);
                        if (!(mi5VarM1542S21 instanceof ga5)) {
                            C0522cg.m1952l("Initializer variables in FOR_LET must be an ArrayList");
                            return null;
                        }
                        ga5 ga5Var4 = (ga5) mi5VarM1542S21;
                        mi5 mi5Var12 = (mi5) arrayList.get(1);
                        mi5 mi5Var13 = (mi5) arrayList.get(2);
                        mi5 mi5VarM1542S22 = bm0Var12.m1542S(lb4Var, (mi5) arrayList.get(3));
                        lb4 lb4VarM7135u2 = lb4Var.m7135u();
                        for (int i3 = 0; i3 < ga5Var4.m4090i(); i3++) {
                            String strZzc4 = ga5Var4.m4091j(i3).zzc();
                            lb4VarM7135u2.m7139y(strZzc4, lb4Var.m7120A(strZzc4));
                        }
                        while (bm0Var12.m1542S(lb4Var, mi5Var12).zze().booleanValue()) {
                            mi5 mi5VarM7133s6 = lb4Var.m7133s((ga5) mi5VarM1542S22);
                            if (mi5VarM7133s6 instanceof gc5) {
                                gc5 gc5Var4 = (gc5) mi5VarM7133s6;
                                String str9 = gc5Var4.f5776b;
                                if ("break".equals(str9)) {
                                    return mi5.f10626n;
                                }
                                if ("return".equals(str9)) {
                                    return gc5Var4;
                                }
                            }
                            lb4 lb4VarM7135u3 = lb4Var.m7135u();
                            for (int i4 = 0; i4 < ga5Var4.m4090i(); i4++) {
                                String strZzc5 = ga5Var4.m4091j(i4).zzc();
                                lb4VarM7135u3.m7139y(strZzc5, lb4VarM7135u2.m7120A(strZzc5));
                            }
                            lb4VarM7135u3.m7127l(mi5Var13);
                            lb4VarM7135u2 = lb4VarM7135u3;
                        }
                        return mi5.f10626n;
                    case 30:
                        yk3.m11658u("FOR_OF", 3, arrayList);
                        if (arrayList.get(0) instanceof ej5) {
                            return m6846e(new kk5(lb4Var, ((mi5) arrayList.get(0)).zzc(), 1), ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)), ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(2)));
                        }
                        C0522cg.m1952l("Variable name in FOR_OF must be a string");
                        return null;
                    case 31:
                        yk3.m11658u("FOR_OF_CONST", 3, arrayList);
                        if (arrayList.get(0) instanceof ej5) {
                            return m6846e(new kk5(lb4Var, ((mi5) arrayList.get(0)).zzc(), 0), ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)), ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(2)));
                        }
                        C0522cg.m1952l("Variable name in FOR_OF_CONST must be a string");
                        return null;
                    case 32:
                        yk3.m11658u("FOR_OF_LET", 3, arrayList);
                        if (arrayList.get(0) instanceof ej5) {
                            return m6846e(new bm0(lb4Var, ((mi5) arrayList.get(0)).zzc(), 22, false), ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)), ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(2)));
                        }
                        C0522cg.m1952l("Variable name in FOR_OF_LET must be a string");
                        return null;
                    default:
                        m6851b(str);
                        throw null;
                }
            case 5:
                tk5 tk5Var5 = tk5.ADD;
                int iOrdinal5 = yk3.m11662y(str).ordinal();
                if (iOrdinal5 == 0) {
                    yk3.m11658u("ADD", 2, arrayList);
                    mi5 mi5VarM1542S23 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0));
                    mi5 mi5VarM1542S24 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1));
                    ej5Var = ((mi5VarM1542S23 instanceof ug5) || (mi5VarM1542S23 instanceof ej5) || (mi5VarM1542S24 instanceof ug5) || (mi5VarM1542S24 instanceof ej5)) ? new ej5(String.valueOf(mi5VarM1542S23.zzc()).concat(String.valueOf(mi5VarM1542S24.zzc()))) : new jd5(Double.valueOf(mi5VarM1542S24.zzd().doubleValue() + mi5VarM1542S23.zzd().doubleValue()));
                } else if (iOrdinal5 == 21) {
                    yk3.m11658u("DIVIDE", 2, arrayList);
                    ej5Var = new jd5(Double.valueOf(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzd().doubleValue() / ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)).zzd().doubleValue()));
                } else {
                    if (iOrdinal5 == 59) {
                        yk3.m11658u("SUBTRACT", 2, arrayList);
                        return new jd5(Double.valueOf(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzd().doubleValue() + (-((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)).zzd().doubleValue())));
                    }
                    if (iOrdinal5 == 52 || iOrdinal5 == 53) {
                        yk3.m11658u(str, 2, arrayList);
                        mi5 mi5VarM1542S25 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0));
                        lb4Var.m7127l((mi5) arrayList.get(1));
                        return mi5VarM1542S25;
                    }
                    if (iOrdinal5 == 55 || iOrdinal5 == 56) {
                        yk3.m11658u(str, 1, arrayList);
                        return ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0));
                    }
                    switch (iOrdinal5) {
                        case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                            yk3.m11658u("MODULUS", 2, arrayList);
                            ej5Var = new jd5(Double.valueOf(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzd().doubleValue() % ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)).zzd().doubleValue()));
                            break;
                        case 45:
                            yk3.m11658u("MULTIPLY", 2, arrayList);
                            return new jd5(Double.valueOf(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1)).zzd().doubleValue() * ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzd().doubleValue()));
                        case 46:
                            yk3.m11658u("NEGATE", 1, arrayList);
                            return new jd5(Double.valueOf(-((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzd().doubleValue()));
                        default:
                            m6851b(str);
                            throw null;
                    }
                }
                return ej5Var;
            case 6:
                if (str == null || str.isEmpty() || !lb4Var.m7138x(str)) {
                    C0522cg.m1952l(n32.m7632h("Command not found: ", str));
                    return null;
                }
                mi5 mi5VarM7120A = lb4Var.m7120A(str);
                if (mi5VarM7120A instanceof se5) {
                    return ((se5) mi5VarM7120A).mo386g(lb4Var, arrayList);
                }
                C0522cg.m1952l(n32.m7633i("Function ", str, " is not defined"));
                return null;
            default:
                tk5 tk5Var6 = tk5.ADD;
                int iOrdinal6 = yk3.m11662y(str).ordinal();
                if (iOrdinal6 == 3) {
                    yk3.m11658u("ASSIGN", 2, arrayList);
                    mi5 mi5VarM1542S26 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0));
                    if (!(mi5VarM1542S26 instanceof ej5)) {
                        C0522cg.m1952l(n32.m7632h("Expected string for assign var. got ", mi5VarM1542S26.getClass().getCanonicalName()));
                        return null;
                    }
                    String str10 = ((ej5) mi5VarM1542S26).f4441a;
                    if (!lb4Var.m7138x(str10)) {
                        C0522cg.m1952l(n32.m7632h("Attempting to assign undefined value ", str10));
                        return null;
                    }
                    mi5 mi5VarM1542S27 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1));
                    lb4Var.m7139y(str10, mi5VarM1542S27);
                    return mi5VarM1542S27;
                }
                if (iOrdinal6 == 14) {
                    yk3.m11659v("CONST", 2, arrayList);
                    if (arrayList.size() % 2 != 0) {
                        C0522cg.m1952l(n32.m7629e(arrayList.size(), "CONST requires an even number of arguments, found "));
                        return null;
                    }
                    while (i < arrayList.size() - 1) {
                        mi5 mi5VarM1542S28 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(i));
                        if (!(mi5VarM1542S28 instanceof ej5)) {
                            C0522cg.m1952l(n32.m7632h("Expected string for const name. got ", mi5VarM1542S28.getClass().getCanonicalName()));
                            return null;
                        }
                        String str11 = ((ej5) mi5VarM1542S28).f4441a;
                        lb4Var.m7140z(str11, ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(i + 1)));
                        ((HashMap) lb4Var.f9773e).put(str11, Boolean.TRUE);
                        i += 2;
                    }
                    return mi5.f10626n;
                }
                if (iOrdinal6 == 24) {
                    yk3.m11659v("EXPRESSION_LIST", 1, arrayList);
                    ga5Var = mi5.f10626n;
                    while (i < arrayList.size()) {
                        mi5 mi5VarM1542S29 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(i));
                        if (mi5VarM1542S29 instanceof gc5) {
                            C0522cg.m1953m("ControlValue cannot be in an expression list");
                            return null;
                        }
                        i++;
                        ga5Var = mi5VarM1542S29;
                    }
                } else {
                    if (iOrdinal6 == 33) {
                        yk3.m11658u("GET", 1, arrayList);
                        mi5 mi5VarM1542S30 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0));
                        if (mi5VarM1542S30 instanceof ej5) {
                            return lb4Var.m7120A(((ej5) mi5VarM1542S30).f4441a);
                        }
                        C0522cg.m1952l(n32.m7632h("Expected string for get var. got ", mi5VarM1542S30.getClass().getCanonicalName()));
                        return null;
                    }
                    if (iOrdinal6 == 49) {
                        yk3.m11658u("NULL", 0, arrayList);
                        return mi5.f10627o;
                    }
                    if (iOrdinal6 == 58) {
                        yk3.m11658u("SET_PROPERTY", 3, arrayList);
                        mi5 mi5Var14 = (mi5) arrayList.get(0);
                        bm0 bm0Var13 = (bm0) lb4Var.f9771c;
                        bm0 bm0Var14 = (bm0) lb4Var.f9771c;
                        mi5 mi5VarM1542S31 = bm0Var13.m1542S(lb4Var, mi5Var14);
                        mi5 mi5VarM1542S32 = bm0Var14.m1542S(lb4Var, (mi5) arrayList.get(1));
                        mi5 mi5VarM1542S33 = bm0Var14.m1542S(lb4Var, (mi5) arrayList.get(2));
                        if (mi5VarM1542S31 == mi5.f10626n || mi5VarM1542S31 == mi5.f10627o) {
                            C0522cg.m1953m(n32.m7634j("Can't set property ", mi5VarM1542S32.zzc(), " of ", mi5VarM1542S31.zzc()));
                            return null;
                        }
                        if ((mi5VarM1542S31 instanceof ga5) && (mi5VarM1542S32 instanceof jd5)) {
                            ((ga5) mi5VarM1542S31).m4092k(((jd5) mi5VarM1542S32).f8364a.intValue(), mi5VarM1542S33);
                        } else if (mi5VarM1542S31 instanceof ug5) {
                            ((ug5) mi5VarM1542S31).mo3410c(mi5VarM1542S32.zzc(), mi5VarM1542S33);
                        }
                        return mi5VarM1542S33;
                    }
                    if (iOrdinal6 != 17) {
                        if (iOrdinal6 != 18) {
                            if (iOrdinal6 == 35 || iOrdinal6 == 36) {
                                yk3.m11658u("GET_PROPERTY", 2, arrayList);
                                mi5 mi5VarM1542S34 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0));
                                mi5 mi5VarM1542S35 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1));
                                if ((mi5VarM1542S34 instanceof ga5) && yk3.m11661x(mi5VarM1542S35)) {
                                    return ((ga5) mi5VarM1542S34).m4091j(mi5VarM1542S35.zzd().intValue());
                                }
                                if (mi5VarM1542S34 instanceof ug5) {
                                    return ((ug5) mi5VarM1542S34).mo3408a(mi5VarM1542S35.zzc());
                                }
                                if (mi5VarM1542S34 instanceof ej5) {
                                    if (SessionDescription.ATTR_LENGTH.equals(mi5VarM1542S35.zzc())) {
                                        return new jd5(Double.valueOf(((ej5) mi5VarM1542S34).f4441a.length()));
                                    }
                                    if (yk3.m11661x(mi5VarM1542S35)) {
                                        double dDoubleValue = mi5VarM1542S35.zzd().doubleValue();
                                        String str12 = ((ej5) mi5VarM1542S34).f4441a;
                                        if (dDoubleValue < str12.length()) {
                                            return new ej5(String.valueOf(str12.charAt(mi5VarM1542S35.zzd().intValue())));
                                        }
                                    }
                                }
                                return mi5.f10626n;
                            }
                            switch (iOrdinal6) {
                                case 62:
                                    yk3.m11658u("TYPEOF", 1, arrayList);
                                    mi5 mi5VarM1542S36 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0));
                                    if (mi5VarM1542S36 instanceof hj5) {
                                        str2 = "undefined";
                                    } else if (mi5VarM1542S36 instanceof fb5) {
                                        str2 = "boolean";
                                    } else if (mi5VarM1542S36 instanceof jd5) {
                                        str2 = "number";
                                    } else if (mi5VarM1542S36 instanceof ej5) {
                                        str2 = "string";
                                    } else if (mi5VarM1542S36 instanceof ai5) {
                                        str2 = "function";
                                    } else {
                                        if ((mi5VarM1542S36 instanceof xi5) || (mi5VarM1542S36 instanceof gc5)) {
                                            qg1.m9204l("Unsupported value type %s in typeof", new Object[]{mi5VarM1542S36});
                                            return null;
                                        }
                                        str2 = "object";
                                    }
                                    return new ej5(str2);
                                case 63:
                                    yk3.m11658u("UNDEFINED", 0, arrayList);
                                    return mi5.f10626n;
                                case 64:
                                    yk3.m11659v("VAR", 1, arrayList);
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        mi5 mi5VarM1542S37 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) it.next());
                                        if (!(mi5VarM1542S37 instanceof ej5)) {
                                            C0522cg.m1952l(n32.m7632h("Expected string for var name. got ", mi5VarM1542S37.getClass().getCanonicalName()));
                                            return null;
                                        }
                                        lb4Var.m7140z(((ej5) mi5VarM1542S37).f4441a, mi5.f10626n);
                                    }
                                    return mi5.f10626n;
                                default:
                                    m6851b(str);
                                    throw null;
                            }
                        }
                        if (arrayList.isEmpty()) {
                            return new eh5();
                        }
                        if (arrayList.size() % 2 != 0) {
                            C0522cg.m1952l(n32.m7629e(arrayList.size(), "CREATE_OBJECT requires an even number of arguments, found "));
                            return null;
                        }
                        ga5Var = new eh5();
                        while (i < arrayList.size() - 1) {
                            mi5 mi5VarM1542S38 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(i));
                            mi5 mi5VarM1542S39 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(i + 1));
                            if ((mi5VarM1542S38 instanceof gc5) || (mi5VarM1542S39 instanceof gc5)) {
                                C0522cg.m1953m("Failed to evaluate map entry");
                                return null;
                            }
                            ga5Var.mo3410c(mi5VarM1542S38.zzc(), mi5VarM1542S39);
                            i += 2;
                        }
                    } else {
                        if (arrayList.isEmpty()) {
                            return new ga5();
                        }
                        ga5Var = new ga5();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            mi5 mi5VarM1542S40 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) it2.next());
                            if (mi5VarM1542S40 instanceof gc5) {
                                C0522cg.m1953m("Failed to evaluate array element");
                                return null;
                            }
                            ga5Var.m4092k(i, mi5VarM1542S40);
                            i++;
                        }
                    }
                }
                return ga5Var;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6851b(String str) {
        if (!this.f9298a.contains(yk3.m11662y(str))) {
            throw new IllegalArgumentException("Command not supported");
        }
        throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
    }
}
