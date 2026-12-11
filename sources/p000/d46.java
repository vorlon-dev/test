package p000;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.google.android.gms.measurement.internal.C0538b;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.sse.ServerSentEventKt;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPOutputStream;
import p008j$.time.ZonedDateTime;
import p008j$.time.format.DateTimeFormatter;
import p008j$.time.format.DateTimeParseException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class d46 extends i36 {

    /* JADX INFO: renamed from: d */
    public long f3437d;

    /* JADX INFO: renamed from: e */
    public long f3438e;

    /* JADX INFO: renamed from: A0 */
    public static int m2865A0(String str, fu5 fu5Var) {
        for (int i = 0; i < ((hu5) fu5Var.f18811b).m4647a2(); i++) {
            if (str.equals(((hu5) fu5Var.f18811b).m4650b2(i).m11409v())) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: B0 */
    public static Bundle[] m2866B0(ma5 ma5Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ma5Var.iterator();
        while (it.hasNext()) {
            tt5 tt5Var = (tt5) it.next();
            if (tt5Var != null) {
                Bundle bundle = new Bundle();
                for (tt5 tt5Var2 : tt5Var.m10135D()) {
                    if (tt5Var2.m10149v()) {
                        bundle.putString(tt5Var2.m10148u(), tt5Var2.m10150w());
                    } else if (tt5Var2.m10151x()) {
                        bundle.putLong(tt5Var2.m10148u(), tt5Var2.m10152y());
                    } else if (tt5Var2.m10133B()) {
                        bundle.putDouble(tt5Var2.m10148u(), tt5Var2.m10134C());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    /* JADX INFO: renamed from: C0 */
    public static HashMap m2867C0(boolean z, Bundle bundle) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z2 = obj instanceof Parcelable[];
            if (z2 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    if (z2) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(m2867C0(false, (Bundle) parcelable));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i = 0; i < size; i++) {
                            Object obj2 = arrayList2.get(i);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(m2867C0(false, (Bundle) obj2));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(m2867C0(false, (Bundle) obj));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: S */
    public static rk5 m2868S(i65 i65Var) {
        Object obj;
        Bundle bundleM2869T = m2869T(i65Var.f7015c, true);
        String string = (!bundleM2869T.containsKey("_o") || (obj = bundleM2869T.get("_o")) == null) ? "app" : obj.toString();
        String strM10758H = vx5.m10758H(i65Var.f7013a, tx3.f16552g, tx3.f16557l);
        if (strM10758H == null) {
            strM10758H = i65Var.f7013a;
        }
        return new rk5(strM10758H, new pk5(bundleM2869T), string, i65Var.f7014b, 0L);
    }

    /* JADX INFO: renamed from: T */
    public static Bundle m2869T(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add(m2869T((Map) arrayList.get(i), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: W */
    public static final void m2870W(nt5 nt5Var, String str, Long l) {
        List listM7828h = nt5Var.m7828h();
        int i = 0;
        while (true) {
            if (i >= listM7828h.size()) {
                i = -1;
                break;
            } else if (str.equals(((tt5) listM7828h.get(i)).m10148u())) {
                break;
            } else {
                i++;
            }
        }
        rt5 rt5VarM10131F = tt5.m10131F();
        rt5VarM10131F.m9655h(str);
        rt5VarM10131F.m9657j(l.longValue());
        if (i < 0) {
            nt5Var.m7832l(rt5VarM10131F);
        } else {
            nt5Var.m11220c();
            ((ot5) nt5Var.f18811b).m8661K(i, (tt5) rt5VarM10131F.m11222e());
        }
    }

    /* JADX INFO: renamed from: X */
    public static final Bundle m2871X(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            tt5 tt5Var = (tt5) it.next();
            String strM10148u = tt5Var.m10148u();
            if (tt5Var.m10133B()) {
                bundle.putDouble(strM10148u, tt5Var.m10134C());
            } else if (tt5Var.m10153z()) {
                bundle.putFloat(strM10148u, tt5Var.m10132A());
            } else if (tt5Var.m10149v()) {
                bundle.putString(strM10148u, tt5Var.m10150w());
            } else if (tt5Var.m10151x()) {
                bundle.putLong(strM10148u, tt5Var.m10152y());
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: Y */
    public static final tt5 m2872Y(String str, ot5 ot5Var) {
        for (tt5 tt5Var : ot5Var.m8673v()) {
            if (tt5Var.m10148u().equals(str)) {
                return tt5Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Z */
    public static final String m2873Z(String str, Map map) {
        if (map == null) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                if (entry.getValue() == null || ((List) entry.getValue()).isEmpty()) {
                    return null;
                }
                return (String) ((List) entry.getValue()).get(0);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a0 */
    public static final Serializable m2874a0(String str, ot5 ot5Var) {
        tt5 tt5VarM2872Y = m2872Y(str, ot5Var);
        if (tt5VarM2872Y == null) {
            return null;
        }
        return m2878g0(tt5VarM2872Y);
    }

    /* JADX INFO: renamed from: d0 */
    public static final void m2875d0(int i, StringBuilder sb) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    /* JADX INFO: renamed from: e0 */
    public static final void m2876e0(Uri.Builder builder, String str, String str2, HashSet hashSet) {
        if (hashSet.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    /* JADX INFO: renamed from: f0 */
    public static final String m2877f0(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [android.os.Bundle[], java.io.Serializable] */
    /* JADX INFO: renamed from: g0 */
    public static final Serializable m2878g0(tt5 tt5Var) {
        if (tt5Var.m10149v()) {
            return tt5Var.m10150w();
        }
        if (tt5Var.m10151x()) {
            return Long.valueOf(tt5Var.m10152y());
        }
        if (tt5Var.m10133B()) {
            return Double.valueOf(tt5Var.m10134C());
        }
        if (tt5Var.m10136E() > 0) {
            return m2866B0(tt5Var.m10135D());
        }
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public static final void m2879h0(Uri.Builder builder, String[] strArr, Bundle bundle, HashSet hashSet) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                m2876e0(builder, str3, string, hashSet);
            }
        }
    }

    /* JADX INFO: renamed from: i0 */
    public static final void m2880i0(StringBuilder sb, String str, ou5 ou5Var) {
        if (ou5Var == null) {
            return;
        }
        m2875d0(3, sb);
        sb.append(str);
        sb.append(" {\n");
        if (ou5Var.m8694w() != 0) {
            m2875d0(4, sb);
            sb.append("results: ");
            int i = 0;
            for (Long l : ou5Var.m8693v()) {
                int i2 = i + 1;
                if (i != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i = i2;
            }
            sb.append('\n');
        }
        if (ou5Var.m8692u() != 0) {
            m2875d0(4, sb);
            sb.append("status: ");
            int i3 = 0;
            for (Long l2 : ou5Var.m8691t()) {
                int i4 = i3 + 1;
                if (i3 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i3 = i4;
            }
            sb.append('\n');
        }
        if (ou5Var.m8696y() != 0) {
            m2875d0(4, sb);
            sb.append("dynamic_filter_timestamps: {");
            int i5 = 0;
            for (mt5 mt5Var : ou5Var.m8695x()) {
                int i6 = i5 + 1;
                if (i5 != 0) {
                    sb.append(", ");
                }
                sb.append(mt5Var.m7562t() ? Integer.valueOf(mt5Var.m7563u()) : null);
                sb.append(ServerSentEventKt.COLON);
                sb.append(mt5Var.m7564v() ? Long.valueOf(mt5Var.m7565w()) : null);
                i5 = i6;
            }
            sb.append("}\n");
        }
        if (ou5Var.m8682A() != 0) {
            m2875d0(4, sb);
            sb.append("sequence_filter_timestamps: {");
            int i7 = 0;
            for (ru5 ru5Var : ou5Var.m8697z()) {
                int i8 = i7 + 1;
                if (i7 != 0) {
                    sb.append(", ");
                }
                sb.append(ru5Var.m9662t() ? Integer.valueOf(ru5Var.m9663u()) : null);
                sb.append(": [");
                Iterator it = ru5Var.m9664v().iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i10 = i9 + 1;
                    if (i9 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i9 = i10;
                }
                sb.append("]");
                i7 = i8;
            }
            sb.append("}\n");
        }
        m2875d0(3, sb);
        sb.append("}\n");
    }

    /* JADX INFO: renamed from: j0 */
    public static final void m2881j0(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        m2875d0(i + 1, sb);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    /* JADX INFO: renamed from: k0 */
    public static final void m2882k0(StringBuilder sb, int i, String str, jq5 jq5Var) {
        String str2;
        if (jq5Var == null) {
            return;
        }
        m2875d0(i, sb);
        sb.append(str);
        sb.append(" {\n");
        if (jq5Var.m6566t()) {
            int iM6565D = jq5Var.m6565D();
            if (iM6565D == 1) {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            } else if (iM6565D == 2) {
                str2 = "LESS_THAN";
            } else if (iM6565D != 3) {
                str2 = iM6565D != 4 ? "BETWEEN" : "EQUAL";
            } else {
                str2 = "GREATER_THAN";
            }
            m2881j0(sb, i, "comparison_type", str2);
        }
        if (jq5Var.m6567u()) {
            m2881j0(sb, i, "match_as_float", Boolean.valueOf(jq5Var.m6568v()));
        }
        if (jq5Var.m6569w()) {
            m2881j0(sb, i, "comparison_value", jq5Var.m6570x());
        }
        if (jq5Var.m6571y()) {
            m2881j0(sb, i, "min_comparison_value", jq5Var.m6572z());
        }
        if (jq5Var.m6563A()) {
            m2881j0(sb, i, "max_comparison_value", jq5Var.m6564B());
        }
        m2875d0(i, sb);
        sb.append("}\n");
    }

    /* JADX INFO: renamed from: s0 */
    public static boolean m2883s0(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    /* JADX INFO: renamed from: t0 */
    public static boolean m2884t0(la5 la5Var, int i) {
        if (i < ((sa5) la5Var).f15310c * 64) {
            return ((1 << (i % 64)) & ((Long) ((sa5) la5Var).get(i / 64)).longValue()) != 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: u0 */
    public static ArrayList m2885u0(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i * 64) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: z0 */
    public static x95 m2886z0(x95 x95Var, byte[] bArr) throws pa5 {
        o95 o95VarM8016a = o95.m8016a();
        if (o95VarM8016a != null) {
            x95Var.getClass();
            x95Var.m11224g(bArr, bArr.length, o95VarM8016a);
            return x95Var;
        }
        x95Var.getClass();
        int length = bArr.length;
        int i = q85.f13994a;
        x95Var.m11224g(bArr, length, o95.f11677b);
        return x95Var;
    }

    /* JADX INFO: renamed from: U */
    public final void m2887U(Map map) {
        long epochMilli;
        gu5 gu5Var = (gu5) this.f19021a;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            String strM2873Z = m2873Z(RtspHeaders.DATE, map);
            if (TextUtils.isEmpty(strM2873Z)) {
                return;
            }
            if (i >= 26) {
                try {
                    epochMilli = ZonedDateTime.parse(strM2873Z, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant().toEpochMilli();
                } catch (DateTimeParseException unused) {
                    cs5 cs5Var = gu5Var.f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3251x.m12036b(strM2873Z, "Unable to parse header time, time");
                    epochMilli = 0;
                }
            } else {
                epochMilli = 0;
            }
            if (epochMilli > 0) {
                gu5Var.f6175z.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                mo1242N();
                if (this.f3438e == 0) {
                    this.f3437d = jElapsedRealtime;
                    this.f3438e = epochMilli;
                }
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public final long m2888V(long j) {
        mo1242N();
        long j2 = this.f3438e;
        if (j2 == 0 || j == 0) {
            return 0L;
        }
        return (j2 - this.f3437d) + j;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m2889b0(StringBuilder sb, int i, ma5 ma5Var) {
        if (ma5Var == null) {
            return;
        }
        int i2 = i + 1;
        Iterator it = ma5Var.iterator();
        while (it.hasNext()) {
            tt5 tt5Var = (tt5) it.next();
            if (tt5Var != null) {
                m2875d0(i2, sb);
                sb.append("param {\n");
                m2881j0(sb, i2, "name", tt5Var.m10147t() ? ((gu5) this.f19021a).f6174y.m9901b(tt5Var.m10148u()) : null);
                m2881j0(sb, i2, "string_value", tt5Var.m10149v() ? tt5Var.m10150w() : null);
                m2881j0(sb, i2, "int_value", tt5Var.m10151x() ? Long.valueOf(tt5Var.m10152y()) : null);
                m2881j0(sb, i2, "double_value", tt5Var.m10133B() ? Double.valueOf(tt5Var.m10134C()) : null);
                if (tt5Var.m10136E() > 0) {
                    m2889b0(sb, i2, tt5Var.m10135D());
                }
                m2875d0(i2, sb);
                sb.append("}\n");
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m2890c0(StringBuilder sb, int i, fq5 fq5Var) {
        String str;
        if (fq5Var == null) {
            return;
        }
        m2875d0(i, sb);
        sb.append("filter {\n");
        if (fq5Var.m3849x()) {
            m2881j0(sb, i, "complement", Boolean.valueOf(fq5Var.m3850y()));
        }
        if (fq5Var.m3851z()) {
            m2881j0(sb, i, "param_name", ((gu5) this.f19021a).f6174y.m9901b(fq5Var.m3843A()));
        }
        if (fq5Var.m3845t()) {
            int i2 = i + 1;
            oq5 oq5VarM3846u = fq5Var.m3846u();
            if (oq5VarM3846u != null) {
                m2875d0(i2, sb);
                sb.append("string_filter {\n");
                if (oq5VarM3846u.m8619t()) {
                    switch (oq5VarM3846u.m8618B()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    m2881j0(sb, i2, "match_type", str);
                }
                if (oq5VarM3846u.m8620u()) {
                    m2881j0(sb, i2, "expression", oq5VarM3846u.m8621v());
                }
                if (oq5VarM3846u.m8622w()) {
                    m2881j0(sb, i2, "case_sensitive", Boolean.valueOf(oq5VarM3846u.m8623x()));
                }
                if (oq5VarM3846u.m8625z() > 0) {
                    m2875d0(i + 2, sb);
                    sb.append("expression_list {\n");
                    for (String str2 : oq5VarM3846u.m8624y()) {
                        m2875d0(i + 3, sb);
                        sb.append(str2);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                m2875d0(i2, sb);
                sb.append("}\n");
            }
        }
        if (fq5Var.m3847v()) {
            m2882k0(sb, i + 1, "number_filter", fq5Var.m3848w());
        }
        m2875d0(i, sb);
        sb.append("}\n");
    }

    /* JADX INFO: renamed from: l0 */
    public final void m2891l0(wu5 wu5Var, Object obj) {
        lh0.m7228k(obj);
        wu5Var.m11220c();
        ((xu5) wu5Var.f18811b).m11402I();
        wu5Var.m11220c();
        ((xu5) wu5Var.f18811b).m11404K();
        wu5Var.m11220c();
        ((xu5) wu5Var.f18811b).m11406M();
        if (obj instanceof String) {
            wu5Var.m11220c();
            ((xu5) wu5Var.f18811b).m11401H((String) obj);
        } else if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            wu5Var.m11220c();
            ((xu5) wu5Var.f18811b).m11403J(jLongValue);
        } else if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            wu5Var.m11220c();
            ((xu5) wu5Var.f18811b).m11405L(dDoubleValue);
        } else {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12036b(obj, "Ignoring invalid (type) user attribute value");
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final void m2892m0(rt5 rt5Var, Object obj) {
        rt5Var.m11220c();
        ((tt5) rt5Var.f18811b).m10139I();
        rt5Var.m11220c();
        ((tt5) rt5Var.f18811b).m10141K();
        rt5Var.m11220c();
        ((tt5) rt5Var.f18811b).m10143M();
        rt5Var.m11220c();
        ((tt5) rt5Var.f18811b).m10146P();
        if (obj instanceof String) {
            rt5Var.m9656i((String) obj);
            return;
        }
        if (obj instanceof Long) {
            rt5Var.m9657j(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            rt5Var.m11220c();
            ((tt5) rt5Var.f18811b).m10142L(dDoubleValue);
            return;
        }
        if (!(obj instanceof Bundle[])) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12036b(obj, "Ignoring invalid (type) event param value");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                rt5 rt5VarM10131F = tt5.m10131F();
                for (String str : bundle.keySet()) {
                    rt5 rt5VarM10131F2 = tt5.m10131F();
                    rt5VarM10131F2.m9655h(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        rt5VarM10131F2.m9657j(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        rt5VarM10131F2.m9656i((String) obj2);
                    } else if (obj2 instanceof Double) {
                        double dDoubleValue2 = ((Double) obj2).doubleValue();
                        rt5VarM10131F2.m11220c();
                        ((tt5) rt5VarM10131F2.f18811b).m10142L(dDoubleValue2);
                    }
                    rt5VarM10131F.m11220c();
                    ((tt5) rt5VarM10131F.f18811b).m10144N((tt5) rt5VarM10131F2.m11222e());
                }
                if (((tt5) rt5VarM10131F.f18811b).m10136E() > 0) {
                    arrayList.add((tt5) rt5VarM10131F.m11222e());
                }
            }
        }
        rt5Var.m11220c();
        ((tt5) rt5Var.f18811b).m10145O(arrayList);
    }

    /* JADX INFO: renamed from: n0 */
    public final o26 m2893n0(String str, fu5 fu5Var, nt5 nt5Var, String str2) {
        int iIndexOf;
        ze5.m11973a();
        gu5 gu5Var = (gu5) this.f19021a;
        fh5 fh5Var = gu5Var.f6168d;
        if (!fh5Var.m3630Z(str, tq5.f16366O0)) {
            return null;
        }
        gu5Var.f6175z.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashSet hashSet = new HashSet(Arrays.asList(fh5Var.m3626V(str, tq5.f16438t0).split(",")));
        C0538b c0538b = this.f17438b;
        m36 m36Var = c0538b.f2492y;
        pt5 pt5Var = c0538b.f2483a;
        pt5 pt5Var2 = m36Var.f17438b.f2483a;
        C0538b.m2059U(pt5Var2);
        String strM8997b0 = pt5Var2.m8997b0(str);
        Uri.Builder builder = new Uri.Builder();
        fh5 fh5Var2 = ((gu5) m36Var.f19021a).f6168d;
        builder.scheme(fh5Var2.m3626V(str, tq5.f16424m0));
        if (TextUtils.isEmpty(strM8997b0)) {
            builder.authority(fh5Var2.m3626V(str, tq5.f16426n0));
        } else {
            String strM3626V = fh5Var2.m3626V(str, tq5.f16426n0);
            StringBuilder sb = new StringBuilder(String.valueOf(strM8997b0).length() + 1 + String.valueOf(strM3626V).length());
            sb.append(strM8997b0);
            sb.append(".");
            sb.append(strM3626V);
            builder.authority(sb.toString());
        }
        builder.path(fh5Var2.m3626V(str, tq5.f16428o0));
        m2876e0(builder, "gmp_app_id", ((hu5) fu5Var.f18811b).m4593I(), hashSet);
        fh5Var.m3625U();
        m2876e0(builder, "gmp_version", String.valueOf(161000L), hashSet);
        String strM4575C = ((hu5) fu5Var.f18811b).m4575C();
        sq5 sq5Var = tq5.f16372R0;
        if (fh5Var.m3630Z(str, sq5Var)) {
            C0538b.m2059U(pt5Var);
            if (pt5Var.m9005i0(str)) {
                strM4575C = "";
            }
        }
        m2876e0(builder, "app_instance_id", strM4575C, hashSet);
        m2876e0(builder, "rdid", ((hu5) fu5Var.f18811b).m4720z(), hashSet);
        m2876e0(builder, "bundle_id", fu5Var.m3936o(), hashSet);
        String strM7834n = nt5Var.m7834n();
        String strM10758H = vx5.m10758H(strM7834n, tx3.f16557l, tx3.f16552g);
        if (true != TextUtils.isEmpty(strM10758H)) {
            strM7834n = strM10758H;
        }
        m2876e0(builder, "app_event_name", strM7834n, hashSet);
        m2876e0(builder, "app_version", String.valueOf(((hu5) fu5Var.f18811b).m4611O()), hashSet);
        String strM4686n2 = ((hu5) fu5Var.f18811b).m4686n2();
        if (fh5Var.m3630Z(str, sq5Var)) {
            C0538b.m2059U(pt5Var);
            if (pt5Var.m9004h0(str) && !TextUtils.isEmpty(strM4686n2) && (iIndexOf = strM4686n2.indexOf(".")) != -1) {
                strM4686n2 = strM4686n2.substring(0, iIndexOf);
            }
        }
        m2876e0(builder, "os_version", strM4686n2, hashSet);
        m2876e0(builder, Constants.TIMESTAMP, String.valueOf(nt5Var.m7836p()), hashSet);
        boolean zM4572B = ((hu5) fu5Var.f18811b).m4572B();
        String str3 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        if (zM4572B) {
            m2876e0(builder, "lat", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, hashSet);
        }
        m2876e0(builder, "privacy_sandbox_version", String.valueOf(((hu5) fu5Var.f18811b).m4600K0()), hashSet);
        m2876e0(builder, "trigger_uri_source", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, hashSet);
        m2876e0(builder, "trigger_uri_timestamp", String.valueOf(jCurrentTimeMillis), hashSet);
        m2876e0(builder, "request_uuid", str2, hashSet);
        List<tt5> listM7828h = nt5Var.m7828h();
        Bundle bundle = new Bundle();
        for (tt5 tt5Var : listM7828h) {
            String strM10148u = tt5Var.m10148u();
            if (tt5Var.m10133B()) {
                bundle.putString(strM10148u, String.valueOf(tt5Var.m10134C()));
            } else if (tt5Var.m10153z()) {
                bundle.putString(strM10148u, String.valueOf(tt5Var.m10132A()));
            } else if (tt5Var.m10149v()) {
                bundle.putString(strM10148u, tt5Var.m10150w());
            } else if (tt5Var.m10151x()) {
                bundle.putString(strM10148u, String.valueOf(tt5Var.m10152y()));
            }
        }
        m2879h0(builder, fh5Var.m3626V(str, tq5.f16436s0).split("\\|"), bundle, hashSet);
        List<xu5> listUnmodifiableList = Collections.unmodifiableList(((hu5) fu5Var.f18811b).m4644Z1());
        Bundle bundle2 = new Bundle();
        for (xu5 xu5Var : listUnmodifiableList) {
            String strM11409v = xu5Var.m11409v();
            if (xu5Var.m11397C()) {
                bundle2.putString(strM11409v, String.valueOf(xu5Var.m11398D()));
            } else if (xu5Var.m11395A()) {
                bundle2.putString(strM11409v, String.valueOf(xu5Var.m11396B()));
            } else if (xu5Var.m11410w()) {
                bundle2.putString(strM11409v, xu5Var.m11411x());
            } else if (xu5Var.m11412y()) {
                bundle2.putString(strM11409v, String.valueOf(xu5Var.m11413z()));
            }
        }
        m2879h0(builder, fh5Var.m3626V(str, tq5.f16434r0).split("\\|"), bundle2, hashSet);
        if (true != ((hu5) fu5Var.f18811b).m4591H0()) {
            str3 = SessionDescription.SUPPORTED_SDP_VERSION;
        }
        m2876e0(builder, "dma", str3, hashSet);
        if (!((hu5) fu5Var.f18811b).m4597J0().isEmpty()) {
            m2876e0(builder, "dma_cps", ((hu5) fu5Var.f18811b).m4597J0(), hashSet);
        }
        if (((hu5) fu5Var.f18811b).m4615P0()) {
            qs5 qs5VarM4618Q0 = ((hu5) fu5Var.f18811b).m4618Q0();
            if (!qs5VarM4618Q0.m9369H().isEmpty()) {
                m2876e0(builder, "dl_gclid", qs5VarM4618Q0.m9369H(), hashSet);
            }
            if (!qs5VarM4618Q0.m9371J().isEmpty()) {
                m2876e0(builder, "dl_gbraid", qs5VarM4618Q0.m9371J(), hashSet);
            }
            if (!qs5VarM4618Q0.m9373L().isEmpty()) {
                m2876e0(builder, "dl_gs", qs5VarM4618Q0.m9373L(), hashSet);
            }
            if (qs5VarM4618Q0.m9375N() > 0) {
                m2876e0(builder, "dl_ss_ts", String.valueOf(qs5VarM4618Q0.m9375N()), hashSet);
            }
            if (!qs5VarM4618Q0.m9377P().isEmpty()) {
                m2876e0(builder, "mr_gclid", qs5VarM4618Q0.m9377P(), hashSet);
            }
            if (!qs5VarM4618Q0.m9379R().isEmpty()) {
                m2876e0(builder, "mr_gbraid", qs5VarM4618Q0.m9379R(), hashSet);
            }
            if (!qs5VarM4618Q0.m9381T().isEmpty()) {
                m2876e0(builder, "mr_gs", qs5VarM4618Q0.m9381T(), hashSet);
            }
            if (qs5VarM4618Q0.m9383V() > 0) {
                m2876e0(builder, "mr_click_ts", String.valueOf(qs5VarM4618Q0.m9383V()), hashSet);
            }
        }
        return new o26(builder.build().toString(), jCurrentTimeMillis, 1);
    }

    /* JADX INFO: renamed from: o0 */
    public final ot5 m2894o0(lk5 lk5Var) {
        nt5 nt5VarM8651J = ot5.m8651J();
        long j = lk5Var.f10036f;
        nt5VarM8651J.m11220c();
        ((ot5) nt5VarM8651J.f18811b).m8668R(j);
        long j2 = lk5Var.f10035e;
        nt5VarM8651J.m11220c();
        ((ot5) nt5VarM8651J.f18811b).m8671t(j2);
        pk5 pk5Var = lk5Var.f10037g;
        Objects.requireNonNull(pk5Var);
        Bundle bundle = pk5Var.f13517a;
        for (String str : bundle.keySet()) {
            rt5 rt5VarM10131F = tt5.m10131F();
            rt5VarM10131F.m9655h(str);
            Object obj = bundle.get(str);
            lh0.m7228k(obj);
            m2892m0(rt5VarM10131F, obj);
            nt5VarM8651J.m7832l(rt5VarM10131F);
        }
        String str2 = lk5Var.f10033c;
        if (!TextUtils.isEmpty(str2) && bundle.get("_o") == null) {
            rt5 rt5VarM10131F2 = tt5.m10131F();
            rt5VarM10131F2.m9655h("_o");
            rt5VarM10131F2.m9656i(str2);
            nt5VarM8651J.m7831k((tt5) rt5VarM10131F2.m11222e());
        }
        return (ot5) nt5VarM8651J.m11222e();
    }

    /* JADX INFO: renamed from: p0 */
    public final String m2895p0(eu5 eu5Var) {
        String str;
        String str2;
        String str3;
        vs5 vs5VarM4606M0;
        StringBuilder sbM1381t = ba0.m1381t("\nbatch {\n");
        if (eu5Var.m3465y()) {
            m2881j0(sbM1381t, 0, "upload_subdomain", eu5Var.m3466z());
        }
        if (eu5Var.m3463w()) {
            m2881j0(sbM1381t, 0, "sgtm_join_id", eu5Var.m3464x());
        }
        for (hu5 hu5Var : eu5Var.m3460t()) {
            if (hu5Var != null) {
                m2875d0(1, sbM1381t);
                sbM1381t.append("bundle {\n");
                if (hu5Var.m4626T()) {
                    m2881j0(sbM1381t, 1, "protocol_version", Integer.valueOf(hu5Var.m4627T0()));
                }
                gu5 gu5Var = (gu5) this.f19021a;
                fh5 fh5Var = gu5Var.f6168d;
                sr5 sr5Var = gu5Var.f6174y;
                if (fh5Var.m3630Z(hu5Var.m4702t(), tq5.f16362M0) && hu5Var.m4721z0()) {
                    m2881j0(sbM1381t, 1, "session_stitching_token", hu5Var.m4570A0());
                }
                m2881j0(sbM1381t, 1, "platform", hu5Var.m4683m2());
                if (hu5Var.m4708v()) {
                    m2881j0(sbM1381t, 1, "gmp_version", Long.valueOf(hu5Var.m4711w()));
                }
                if (hu5Var.m4714x()) {
                    m2881j0(sbM1381t, 1, "uploading_gmp_version", Long.valueOf(hu5Var.m4717y()));
                }
                if (hu5Var.m4709v0()) {
                    m2881j0(sbM1381t, 1, "dynamite_version", Long.valueOf(hu5Var.m4712w0()));
                }
                if (hu5Var.m4614P()) {
                    m2881j0(sbM1381t, 1, "config_version", Long.valueOf(hu5Var.m4617Q()));
                }
                m2881j0(sbM1381t, 1, "gmp_app_id", hu5Var.m4593I());
                m2881j0(sbM1381t, 1, "app_id", hu5Var.m4702t());
                m2881j0(sbM1381t, 1, "app_version", hu5Var.m4705u());
                if (hu5Var.m4608N()) {
                    m2881j0(sbM1381t, 1, "app_version_major", Integer.valueOf(hu5Var.m4611O()));
                }
                m2881j0(sbM1381t, 1, "firebase_instance_id", hu5Var.m4605M());
                if (hu5Var.m4578D()) {
                    m2881j0(sbM1381t, 1, "dev_cert_hash", Long.valueOf(hu5Var.m4581E()));
                }
                m2881j0(sbM1381t, 1, "app_store", hu5Var.m4701s2());
                if (hu5Var.m4653c2()) {
                    m2881j0(sbM1381t, 1, "upload_timestamp_millis", Long.valueOf(hu5Var.m4656d2()));
                }
                if (hu5Var.m4659e2()) {
                    m2881j0(sbM1381t, 1, "start_timestamp_millis", Long.valueOf(hu5Var.m4662f2()));
                }
                if (hu5Var.m4665g2()) {
                    m2881j0(sbM1381t, 1, "end_timestamp_millis", Long.valueOf(hu5Var.m4668h2()));
                }
                if (hu5Var.m4671i2()) {
                    m2881j0(sbM1381t, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(hu5Var.m4674j2()));
                }
                if (hu5Var.m4677k2()) {
                    m2881j0(sbM1381t, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(hu5Var.m4680l2()));
                }
                m2881j0(sbM1381t, 1, "app_instance_id", hu5Var.m4575C());
                m2881j0(sbM1381t, 1, "resettable_device_id", hu5Var.m4720z());
                m2881j0(sbM1381t, 1, "ds_id", hu5Var.m4623S());
                if (hu5Var.m4569A()) {
                    m2881j0(sbM1381t, 1, "limited_ad_tracking", Boolean.valueOf(hu5Var.m4572B()));
                }
                m2881j0(sbM1381t, 1, "os_version", hu5Var.m4686n2());
                m2881j0(sbM1381t, 1, "device_model", hu5Var.m4689o2());
                m2881j0(sbM1381t, 1, "user_default_language", hu5Var.m4692p2());
                if (hu5Var.m4695q2()) {
                    m2881j0(sbM1381t, 1, "time_zone_offset_minutes", Integer.valueOf(hu5Var.m4698r2()));
                }
                if (hu5Var.m4584F()) {
                    m2881j0(sbM1381t, 1, "bundle_sequential_index", Integer.valueOf(hu5Var.m4587G()));
                }
                if (hu5Var.m4609N0()) {
                    m2881j0(sbM1381t, 1, "delivery_index", Integer.valueOf(hu5Var.m4612O0()));
                }
                if (hu5Var.m4596J()) {
                    m2881j0(sbM1381t, 1, "service_upload", Boolean.valueOf(hu5Var.m4599K()));
                }
                m2881j0(sbM1381t, 1, "health_monitor", hu5Var.m4590H());
                if (hu5Var.m4703t0()) {
                    m2881j0(sbM1381t, 1, "retry_counter", Integer.valueOf(hu5Var.m4706u0()));
                }
                if (hu5Var.m4715x0()) {
                    m2881j0(sbM1381t, 1, "consent_signals", hu5Var.m4718y0());
                }
                if (hu5Var.m4588G0()) {
                    m2881j0(sbM1381t, 1, "is_dma_region", Boolean.valueOf(hu5Var.m4591H0()));
                }
                if (hu5Var.m4594I0()) {
                    m2881j0(sbM1381t, 1, "core_platform_services", hu5Var.m4597J0());
                }
                if (hu5Var.m4582E0()) {
                    m2881j0(sbM1381t, 1, "consent_diagnostics", hu5Var.m4585F0());
                }
                if (hu5Var.m4573B0()) {
                    m2881j0(sbM1381t, 1, "target_os_version", Long.valueOf(hu5Var.m4576C0()));
                }
                ze5.m11973a();
                if (fh5Var.m3630Z(hu5Var.m4702t(), tq5.f16366O0)) {
                    m2881j0(sbM1381t, 1, "ad_services_version", Integer.valueOf(hu5Var.m4600K0()));
                    if (hu5Var.m4603L0() && (vs5VarM4606M0 = hu5Var.m4606M0()) != null) {
                        m2875d0(2, sbM1381t);
                        sbM1381t.append("attribution_eligibility_status {\n");
                        m2881j0(sbM1381t, 2, "eligible", Boolean.valueOf(vs5VarM4606M0.m10728t()));
                        m2881j0(sbM1381t, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(vs5VarM4606M0.m10729u()));
                        m2881j0(sbM1381t, 2, "pre_r", Boolean.valueOf(vs5VarM4606M0.m10730v()));
                        m2881j0(sbM1381t, 2, "r_extensions_too_old", Boolean.valueOf(vs5VarM4606M0.m10731w()));
                        m2881j0(sbM1381t, 2, "adservices_extension_too_old", Boolean.valueOf(vs5VarM4606M0.m10732x()));
                        m2881j0(sbM1381t, 2, "ad_storage_not_allowed", Boolean.valueOf(vs5VarM4606M0.m10733y()));
                        m2881j0(sbM1381t, 2, "measurement_manager_disabled", Boolean.valueOf(vs5VarM4606M0.m10734z()));
                        m2875d0(2, sbM1381t);
                        sbM1381t.append("}\n");
                    }
                }
                if (hu5Var.m4615P0()) {
                    qs5 qs5VarM4618Q0 = hu5Var.m4618Q0();
                    m2875d0(2, sbM1381t);
                    sbM1381t.append("ad_campaign_info {\n");
                    if (qs5VarM4618Q0.m9368G()) {
                        m2881j0(sbM1381t, 2, "deep_link_gclid", qs5VarM4618Q0.m9369H());
                    }
                    if (qs5VarM4618Q0.m9370I()) {
                        m2881j0(sbM1381t, 2, "deep_link_gbraid", qs5VarM4618Q0.m9371J());
                    }
                    if (qs5VarM4618Q0.m9372K()) {
                        m2881j0(sbM1381t, 2, "deep_link_gad_source", qs5VarM4618Q0.m9373L());
                    }
                    if (qs5VarM4618Q0.m9384W()) {
                        m2881j0(sbM1381t, 2, "deep_link_url", qs5VarM4618Q0.m9385X());
                    }
                    if (qs5VarM4618Q0.m9374M()) {
                        m2881j0(sbM1381t, 2, "deep_link_session_millis", Long.valueOf(qs5VarM4618Q0.m9375N()));
                    }
                    if (qs5VarM4618Q0.m9376O()) {
                        m2881j0(sbM1381t, 2, "market_referrer_gclid", qs5VarM4618Q0.m9377P());
                    }
                    if (qs5VarM4618Q0.m9378Q()) {
                        m2881j0(sbM1381t, 2, "market_referrer_gbraid", qs5VarM4618Q0.m9379R());
                    }
                    if (qs5VarM4618Q0.m9380S()) {
                        m2881j0(sbM1381t, 2, "market_referrer_gad_source", qs5VarM4618Q0.m9381T());
                    }
                    if (qs5VarM4618Q0.m9382U()) {
                        m2881j0(sbM1381t, 2, "market_referrer_click_millis", Long.valueOf(qs5VarM4618Q0.m9383V()));
                    }
                    m2875d0(2, sbM1381t);
                    sbM1381t.append("}\n");
                }
                if (hu5Var.m4629U()) {
                    m2881j0(sbM1381t, 1, "batching_timestamp_millis", Long.valueOf(hu5Var.m4632V()));
                }
                if (hu5Var.m4621R0()) {
                    uu5 uu5VarM4624S0 = hu5Var.m4624S0();
                    m2875d0(2, sbM1381t);
                    sbM1381t.append("sgtm_diagnostics {\n");
                    int iM10465x = uu5VarM4624S0.m10465x();
                    if (iM10465x == 1) {
                        str2 = "UPLOAD_TYPE_UNKNOWN";
                    } else if (iM10465x == 2) {
                        str2 = "GA_UPLOAD";
                    } else if (iM10465x != 3) {
                        str2 = iM10465x != 4 ? "SDK_SERVICE_UPLOAD" : "PACKAGE_SERVICE_UPLOAD";
                    } else {
                        str2 = "SDK_CLIENT_UPLOAD";
                    }
                    m2881j0(sbM1381t, 2, "upload_type", str2);
                    m2881j0(sbM1381t, 2, "client_upload_eligibility", vc4.m10672y(uu5VarM4624S0.m10463t()));
                    int iM10466y = uu5VarM4624S0.m10466y();
                    if (iM10466y == 1) {
                        str3 = "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN";
                    } else if (iM10466y == 2) {
                        str3 = "SERVICE_UPLOAD_ELIGIBLE";
                    } else if (iM10466y == 3) {
                        str3 = "NOT_IN_ROLLOUT";
                    } else if (iM10466y != 4) {
                        str3 = iM10466y != 5 ? "NON_PLAY_MISSING_SGTM_SERVER_URL" : "MISSING_SGTM_PROXY_INFO";
                    } else {
                        str3 = "MISSING_SGTM_SETTINGS";
                    }
                    m2881j0(sbM1381t, 2, "service_upload_eligibility", str3);
                    m2875d0(2, sbM1381t);
                    sbM1381t.append("}\n");
                }
                if (hu5Var.m4635W()) {
                    it5 it5VarM4638X = hu5Var.m4638X();
                    m2875d0(2, sbM1381t);
                    sbM1381t.append("consent_info_extra {\n");
                    for (ft5 ft5Var : it5VarM4638X.m5748t()) {
                        m2875d0(3, sbM1381t);
                        sbM1381t.append("limited_data_modes {\n");
                        int iM3889u = ft5Var.m3889u();
                        if (iM3889u == 1) {
                            str = "CONSENT_TYPE_UNSPECIFIED";
                        } else if (iM3889u == 2) {
                            str = "AD_STORAGE";
                        } else if (iM3889u != 3) {
                            str = iM3889u != 4 ? "AD_PERSONALIZATION" : "AD_USER_DATA";
                        } else {
                            str = "ANALYTICS_STORAGE";
                        }
                        m2881j0(sbM1381t, 3, "type", str);
                        int iM3890v = ft5Var.m3890v();
                        m2881j0(sbM1381t, 3, "mode", iM3890v != 1 ? iM3890v != 2 ? "NO_DATA_MODE" : "LIMITED_MODE" : "NOT_LIMITED");
                        m2875d0(3, sbM1381t);
                        sbM1381t.append("}\n");
                    }
                    m2875d0(2, sbM1381t);
                    sbM1381t.append("}\n");
                }
                ma5<xu5> ma5VarM4644Z1 = hu5Var.m4644Z1();
                if (ma5VarM4644Z1 != null) {
                    for (xu5 xu5Var : ma5VarM4644Z1) {
                        if (xu5Var != null) {
                            m2875d0(2, sbM1381t);
                            sbM1381t.append("user_property {\n");
                            m2881j0(sbM1381t, 2, "set_timestamp_millis", xu5Var.m11407t() ? Long.valueOf(xu5Var.m11408u()) : null);
                            m2881j0(sbM1381t, 2, "name", sr5Var.m9902c(xu5Var.m11409v()));
                            m2881j0(sbM1381t, 2, "string_value", xu5Var.m11411x());
                            m2881j0(sbM1381t, 2, "int_value", xu5Var.m11412y() ? Long.valueOf(xu5Var.m11413z()) : null);
                            m2881j0(sbM1381t, 2, "double_value", xu5Var.m11397C() ? Double.valueOf(xu5Var.m11398D()) : null);
                            m2875d0(2, sbM1381t);
                            sbM1381t.append("}\n");
                        }
                    }
                }
                ma5<zs5> ma5VarM4602L = hu5Var.m4602L();
                if (ma5VarM4602L != null) {
                    for (zs5 zs5Var : ma5VarM4602L) {
                        if (zs5Var != null) {
                            m2875d0(2, sbM1381t);
                            sbM1381t.append("audience_membership {\n");
                            if (zs5Var.m12047t()) {
                                m2881j0(sbM1381t, 2, "audience_id", Integer.valueOf(zs5Var.m12048u()));
                            }
                            if (zs5Var.m12052y()) {
                                m2881j0(sbM1381t, 2, "new_audience", Boolean.valueOf(zs5Var.m12053z()));
                            }
                            m2880i0(sbM1381t, "current_data", zs5Var.m12049v());
                            if (zs5Var.m12050w()) {
                                m2880i0(sbM1381t, "previous_data", zs5Var.m12051x());
                            }
                            m2875d0(2, sbM1381t);
                            sbM1381t.append("}\n");
                        }
                    }
                }
                List<ot5> listM4628T1 = hu5Var.m4628T1();
                if (listM4628T1 != null) {
                    for (ot5 ot5Var : listM4628T1) {
                        if (ot5Var != null) {
                            m2875d0(2, sbM1381t);
                            sbM1381t.append("event {\n");
                            m2881j0(sbM1381t, 2, "name", sr5Var.m9900a(ot5Var.m8676y()));
                            if (ot5Var.m8677z()) {
                                m2881j0(sbM1381t, 2, "timestamp_millis", Long.valueOf(ot5Var.m8652A()));
                            }
                            if (fh5Var.m3630Z(null, tq5.f16403e1) && ot5Var.m8657F()) {
                                m2881j0(sbM1381t, 2, "corrected_timestamp_millis", Long.valueOf(ot5Var.m8658G()));
                            }
                            if (ot5Var.m8653B()) {
                                m2881j0(sbM1381t, 2, "previous_timestamp_millis", Long.valueOf(ot5Var.m8654C()));
                            }
                            if (ot5Var.m8655D()) {
                                m2881j0(sbM1381t, 2, "count", Integer.valueOf(ot5Var.m8656E()));
                            }
                            if (ot5Var.m8674w() != 0) {
                                m2889b0(sbM1381t, 2, (ma5) ot5Var.m8673v());
                            }
                            m2875d0(2, sbM1381t);
                            sbM1381t.append("}\n");
                        }
                    }
                }
                m2875d0(1, sbM1381t);
                sbM1381t.append("}\n");
            }
        }
        sbM1381t.append("} // End-of-batch\n");
        return sbM1381t.toString();
    }

    /* JADX INFO: renamed from: q0 */
    public final String m2896q0(lq5 lq5Var) {
        StringBuilder sbM1381t = ba0.m1381t("\nproperty_filter {\n");
        if (lq5Var.m7287t()) {
            m2881j0(sbM1381t, 0, "filter_id", Integer.valueOf(lq5Var.m7288u()));
        }
        m2881j0(sbM1381t, 0, "property_name", ((gu5) this.f19021a).f6174y.m9902c(lq5Var.m7289v()));
        String strM2877f0 = m2877f0(lq5Var.m7291x(), lq5Var.m7292y(), lq5Var.m7285A());
        if (!strM2877f0.isEmpty()) {
            m2881j0(sbM1381t, 0, "filter_type", strM2877f0);
        }
        m2890c0(sbM1381t, 1, lq5Var.m7290w());
        sbM1381t.append("}\n");
        return sbM1381t.toString();
    }

    /* JADX INFO: renamed from: r0 */
    public final Parcelable m2897r0(byte[] bArr, Parcelable.Creator creator) {
        Parcelable parcelable = null;
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            parcelable = (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (ts3 unused) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12035a("Failed to load parcelable from buffer");
        } finally {
            parcelObtain.recycle();
        }
        return parcelable;
    }

    /* JADX INFO: renamed from: v0 */
    public final List m2898v0(la5 la5Var, List list) {
        int i;
        gu5 gu5Var = (gu5) this.f19021a;
        ArrayList arrayList = new ArrayList(la5Var);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3251x.m12036b(num, "Ignoring negative bit index to be cleared");
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    cs5 cs5Var2 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3251x.m12037c(num, Integer.valueOf(arrayList.size()), "Ignoring bit index greater than bitSet size");
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    /* JADX INFO: renamed from: w0 */
    public final boolean m2899w0(long j, long j2) {
        if (j == 0 || j2 <= 0) {
            return true;
        }
        ((gu5) this.f19021a).f6175z.getClass();
        return Math.abs(System.currentTimeMillis() - j) > j2;
    }

    /* JADX INFO: renamed from: x0 */
    public final long m2900x0(byte[] bArr) {
        lh0.m7228k(bArr);
        gu5 gu5Var = (gu5) this.f19021a;
        j46 j46Var = gu5Var.f6173x;
        gu5.m4321k(j46Var);
        j46Var.mo1242N();
        MessageDigest messageDigestM6255h0 = j46.m6255h0();
        if (messageDigestM6255h0 != null) {
            return j46.m6256i0(messageDigestM6255h0.digest(bArr));
        }
        cs5 cs5Var = gu5Var.f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3248f.m12035a("Failed to get MD5");
        return 0L;
    }

    /* JADX INFO: renamed from: y0 */
    public final byte[] m2901y0(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12036b(e, "Failed to gzip content");
            throw e;
        }
    }

    @Override // p000.i36
    /* JADX INFO: renamed from: R */
    public final void mo2853R() {
    }
}
