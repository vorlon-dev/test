package p000;

import android.util.Log;
import com.google.android.gms.measurement.internal.C0538b;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j65 {

    /* JADX INFO: renamed from: a */
    public final String f8233a;

    /* JADX INFO: renamed from: b */
    public final int f8234b;

    /* JADX INFO: renamed from: c */
    public Boolean f8235c;

    /* JADX INFO: renamed from: d */
    public Boolean f8236d;

    /* JADX INFO: renamed from: e */
    public Long f8237e;

    /* JADX INFO: renamed from: f */
    public Long f8238f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f8239g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ g95 f8240h;

    /* JADX INFO: renamed from: i */
    public final aa5 f8241i;

    public j65(g95 g95Var, String str, int i, aa5 aa5Var, int i2) {
        this.f8239g = i2;
        this.f8240h = g95Var;
        this.f8233a = str;
        this.f8234b = i;
        this.f8241i = aa5Var;
    }

    /* JADX INFO: renamed from: c */
    public static Boolean m6335c(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: d */
    public static Boolean m6336d(String str, oq5 oq5Var, cs5 cs5Var) {
        List listM8624y;
        lh0.m7228k(oq5Var);
        if (str != null && oq5Var.m8619t() && oq5Var.m8618B() != 1 && (oq5Var.m8618B() != 7 ? oq5Var.m8620u() : oq5Var.m8625z() != 0)) {
            int iM8618B = oq5Var.m8618B();
            boolean zM8623x = oq5Var.m8623x();
            String strM8621v = (zM8623x || iM8618B == 2 || iM8618B == 7) ? oq5Var.m8621v() : oq5Var.m8621v().toUpperCase(Locale.ENGLISH);
            if (oq5Var.m8625z() == 0) {
                listM8624y = null;
            } else {
                listM8624y = oq5Var.m8624y();
                if (!zM8623x) {
                    ArrayList arrayList = new ArrayList(listM8624y.size());
                    Iterator it = listM8624y.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                    }
                    listM8624y = Collections.unmodifiableList(arrayList);
                }
            }
            String str2 = iM8618B == 2 ? strM8621v : null;
            if (iM8618B != 7 ? strM8621v != null : listM8624y != null && !listM8624y.isEmpty()) {
                if (!zM8623x && iM8618B != 2) {
                    str = str.toUpperCase(Locale.ENGLISH);
                }
                switch (iM8618B - 1) {
                    case 1:
                        if (str2 != null) {
                            try {
                                return Boolean.valueOf(Pattern.compile(str2, true != zM8623x ? 66 : 0).matcher(str).matches());
                            } catch (PatternSyntaxException unused) {
                                if (cs5Var != null) {
                                    cs5Var.f3251x.m12036b(str2, "Invalid regular expression in REGEXP audience filter. expression");
                                }
                            }
                        }
                        break;
                    case 2:
                        return Boolean.valueOf(str.startsWith(strM8621v));
                    case 3:
                        return Boolean.valueOf(str.endsWith(strM8621v));
                    case 4:
                        return Boolean.valueOf(str.contains(strM8621v));
                    case 5:
                        return Boolean.valueOf(str.equals(strM8621v));
                    case 6:
                        if (listM8624y != null) {
                            return Boolean.valueOf(listM8624y.contains(str));
                        }
                        break;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008a  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x0095 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x009d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:77:0x0102  */
    /* JADX WARN: Code duplicated, block: B:80:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x010b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0112  */
    /* JADX INFO: renamed from: e */
    public static Boolean m6337e(BigDecimal bigDecimal, jq5 jq5Var, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        int i;
        lh0.m7228k(jq5Var);
        if (jq5Var.m6566t()) {
            if (jq5Var.m6565D() != 1 && (jq5Var.m6565D() != 5 ? jq5Var.m6569w() : jq5Var.m6571y() && jq5Var.m6563A())) {
                int iM6565D = jq5Var.m6565D();
                try {
                    if (jq5Var.m6565D() == 5) {
                        if (d46.m2883s0(jq5Var.m6572z()) && d46.m2883s0(jq5Var.m6564B())) {
                            BigDecimal bigDecimal5 = new BigDecimal(jq5Var.m6572z());
                            bigDecimal4 = new BigDecimal(jq5Var.m6564B());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                            if (iM6565D == 5 ? bigDecimal2 != null : bigDecimal3 != null) {
                                i = iM6565D - 1;
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i == 4 && bigDecimal3 != null) {
                                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) < 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                                            }
                                        } else if (bigDecimal2 != null) {
                                            if (d != 0.0d) {
                                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) <= 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0);
                                            }
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                                }
                            }
                        }
                    } else if (d46.m2883s0(jq5Var.m6570x())) {
                        bigDecimal2 = new BigDecimal(jq5Var.m6570x());
                        bigDecimal3 = null;
                        bigDecimal4 = null;
                        if (iM6565D == 5) {
                            i = iM6565D - 1;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i == 4) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) < 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        if (d != 0.0d) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) <= 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0);
                                        }
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                            }
                        } else {
                            i = iM6565D - 1;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i == 4) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) < 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        if (d != 0.0d) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) <= 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0);
                                        }
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                            }
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0279  */
    /* JADX WARN: Code duplicated, block: B:105:0x0299  */
    /* JADX WARN: Code duplicated, block: B:111:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:120:0x02de  */
    /* JADX WARN: Code duplicated, block: B:126:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:131:0x030a  */
    /* JADX WARN: Code duplicated, block: B:133:0x0310  */
    /* JADX WARN: Code duplicated, block: B:135:0x0324  */
    /* JADX WARN: Code duplicated, block: B:137:0x032a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0332  */
    /* JADX WARN: Code duplicated, block: B:141:0x033c  */
    /* JADX WARN: Code duplicated, block: B:150:0x035f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0368  */
    /* JADX WARN: Code duplicated, block: B:158:0x039f A[EDGE_INSN: B:158:0x039f->B:161:0x03c9 BREAK  A[LOOP:1: B:59:0x0189->B:64:0x01ac]] */
    /* JADX WARN: Code duplicated, block: B:159:0x03b2 A[EDGE_INSN: B:159:0x03b2->B:161:0x03c9 BREAK  A[LOOP:1: B:59:0x0189->B:64:0x01ac]] */
    /* JADX WARN: Code duplicated, block: B:199:0x0343 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x023e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x01d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0216 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0228 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x03c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x026b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0287 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x02bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0306 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x02cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0399 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x0384 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x036f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x03c9 A[EDGE_INSN: B:234:0x03c9->B:161:0x03c9 BREAK  A[LOOP:1: B:59:0x0189->B:64:0x01ac], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x0365 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x0281 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x02c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x017c  */
    /* JADX WARN: Code duplicated, block: B:61:0x018f  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ac A[LOOP:1: B:59:0x0189->B:64:0x01ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x0207  */
    /* JADX WARN: Code duplicated, block: B:82:0x0210  */
    /* JADX WARN: Code duplicated, block: B:86:0x021c  */
    /* JADX WARN: Code duplicated, block: B:91:0x024c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0260  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public boolean m6338a(Long l, Long l2, ot5 ot5Var, long j, nk5 nk5Var, boolean z) {
        HashSet hashSet;
        Iterator it;
        C1478ge c1478ge;
        Iterator it2;
        Iterator it3;
        fq5 fq5Var;
        boolean z2;
        String strM3843A;
        Object obj;
        Boolean boolM6337e;
        Boolean boolM6337e2;
        String str;
        jq5 jq5VarM3848w;
        long j2;
        Boolean boolM6337e3;
        tt5 tt5Var;
        Long lValueOf;
        Double dValueOf;
        fq5 fq5Var2;
        Boolean boolM6337e4;
        int i;
        ee5.m3374a();
        g95 g95Var = this.f8240h;
        gu5 gu5Var = (gu5) g95Var.f19021a;
        fh5 fh5Var = gu5Var.f6168d;
        cs5 cs5Var = gu5Var.f6170f;
        sr5 sr5Var = gu5Var.f6174y;
        sq5 sq5Var = tq5.f16348F0;
        String str2 = this.f8233a;
        boolean zM3630Z = fh5Var.m3630Z(str2, sq5Var);
        dq5 dq5Var = (dq5) this.f8241i;
        long j3 = dq5Var.m3160E() ? nk5Var.f11238e : j;
        gu5.m4323m(cs5Var);
        zr5 zr5Var = cs5Var.f3244C;
        zr5 zr5Var2 = cs5Var.f3251x;
        boolean zIsLoggable = Log.isLoggable(cs5Var.m2786Y(), 2);
        int i2 = this.f8234b;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        Boolean bool = null;
        if (zIsLoggable) {
            gu5.m4323m(cs5Var);
            zr5Var.m12038d("Evaluating filter. audience, filter, event", Integer.valueOf(i2), dq5Var.m3163t() ? Integer.valueOf(dq5Var.m3164u()) : null, sr5Var.m9900a(dq5Var.m3165v()));
            gu5.m4323m(cs5Var);
            d46 d46Var = g95Var.f17438b.f2489v;
            C0538b.m2059U(d46Var);
            StringBuilder sb = new StringBuilder();
            sb.append("\nevent_filter {\n");
            if (dq5Var.m3163t()) {
                i = 0;
                d46.m2881j0(sb, 0, "filter_id", Integer.valueOf(dq5Var.m3164u()));
            } else {
                i = 0;
            }
            d46.m2881j0(sb, i, "event_name", ((gu5) d46Var.f19021a).f6174y.m9900a(dq5Var.m3165v()));
            String strM2877f0 = d46.m2877f0(dq5Var.m3157B(), dq5Var.m3158C(), dq5Var.m3160E());
            if (!strM2877f0.isEmpty()) {
                d46.m2881j0(sb, 0, "filter_type", strM2877f0);
            }
            if (dq5Var.m3169z()) {
                d46.m2882k0(sb, 1, "event_count_filter", dq5Var.m3156A());
            }
            if (dq5Var.m3167x() > 0) {
                sb.append("  filters {\n");
                Iterator it4 = dq5Var.m3166w().iterator();
                while (it4.hasNext()) {
                    d46Var.m2890c0(sb, 2, (fq5) it4.next());
                }
            }
            d46.m2875d0(1, sb);
            sb.append("}\n}\n");
            zr5Var.m12036b(sb.toString(), "Filter definition");
        }
        if (!dq5Var.m3163t() || dq5Var.m3164u() > 256) {
            gu5.m4323m(cs5Var);
            zr5Var2.m12037c(cs5.m2778W(str2), String.valueOf(dq5Var.m3163t() ? Integer.valueOf(dq5Var.m3164u()) : null), "Invalid event filter ID. appId, id");
            return false;
        }
        boolean z3 = dq5Var.m3157B() || dq5Var.m3158C() || dq5Var.m3160E();
        if (z && !z3) {
            gu5.m4323m(cs5Var);
            zr5Var.m12037c(Integer.valueOf(i2), dq5Var.m3163t() ? Integer.valueOf(dq5Var.m3164u()) : null, "Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID");
            return true;
        }
        String strM8676y = ot5Var.m8676y();
        if (!dq5Var.m3169z()) {
            hashSet = new HashSet();
            it = dq5Var.m3166w().iterator();
            while (true) {
                if (it.hasNext()) {
                    c1478ge = new C1478ge(0);
                    it2 = ot5Var.m8673v().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            it3 = dq5Var.m3166w().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    zM3630Z = zM3630Z;
                                    cs5Var = cs5Var;
                                    bool = Boolean.TRUE;
                                    break;
                                }
                                fq5Var = (fq5) it3.next();
                                if (fq5Var.m3849x()) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                strM3843A = fq5Var.m3843A();
                                if (strM3843A.isEmpty()) {
                                    obj = c1478ge.get(strM3843A);
                                    if (obj instanceof Long) {
                                        if (obj instanceof Double) {
                                            if (obj instanceof String) {
                                                zM3630Z = zM3630Z;
                                                cs5Var = cs5Var;
                                                if (obj == null) {
                                                    gu5.m4323m(cs5Var);
                                                    zr5Var2.m12037c(sr5Var.m9900a(strM8676y), sr5Var.m9901b(strM3843A), "Unknown param type. event, param");
                                                    break;
                                                }
                                                gu5.m4323m(cs5Var);
                                                zr5Var.m12037c(sr5Var.m9900a(strM8676y), sr5Var.m9901b(strM3843A), "Missing param for filter. event, param");
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            if (fq5Var.m3845t()) {
                                                if (fq5Var.m3847v()) {
                                                    zM3630Z = zM3630Z;
                                                    cs5Var = cs5Var;
                                                    gu5.m4323m(cs5Var);
                                                    zr5Var2.m12037c(sr5Var.m9900a(strM8676y), sr5Var.m9901b(strM3843A), "No filter for String param. event, param");
                                                    break;
                                                }
                                                str = (String) obj;
                                                if (d46.m2883s0(str)) {
                                                    zM3630Z = zM3630Z;
                                                    cs5Var = cs5Var;
                                                    gu5.m4323m(cs5Var);
                                                    zr5Var2.m12037c(sr5Var.m9900a(strM8676y), sr5Var.m9901b(strM3843A), "Invalid param value for number filter. event, param");
                                                    break;
                                                }
                                                jq5VarM3848w = fq5Var.m3848w();
                                                if (d46.m2883s0(str)) {
                                                    zM3630Z = zM3630Z;
                                                    cs5Var = cs5Var;
                                                    j2 = 0;
                                                    boolM6337e3 = m6337e(new BigDecimal(str), jq5VarM3848w, 0.0d);
                                                } else {
                                                    boolM6337e3 = null;
                                                }
                                                if (boolM6337e3 != null) {
                                                    break;
                                                    break;
                                                }
                                                if (boolM6337e3.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                                cs5Var = cs5Var;
                                                zM3630Z = zM3630Z;
                                            } else {
                                                oq5 oq5VarM3846u = fq5Var.m3846u();
                                                gu5.m4323m(cs5Var);
                                                boolM6337e3 = m6336d((String) obj, oq5VarM3846u, cs5Var);
                                            }
                                            j2 = 0;
                                            if (boolM6337e3 != null) {
                                                break;
                                                break;
                                            }
                                            if (boolM6337e3.booleanValue() == z2) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            cs5Var = cs5Var;
                                            zM3630Z = zM3630Z;
                                        } else if (fq5Var.m3847v()) {
                                            double dDoubleValue = ((Double) obj).doubleValue();
                                            boolM6337e2 = m6337e(new BigDecimal(dDoubleValue), fq5Var.m3848w(), Math.ulp(dDoubleValue));
                                            if (boolM6337e2 != null) {
                                                if (boolM6337e2.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                }
                                            }
                                        } else {
                                            gu5.m4323m(cs5Var);
                                            zr5Var2.m12037c(sr5Var.m9900a(strM8676y), sr5Var.m9901b(strM3843A), "No number filter for double param. event, param");
                                        }
                                    } else if (fq5Var.m3847v()) {
                                        boolM6337e = m6337e(new BigDecimal(((Long) obj).longValue()), fq5Var.m3848w(), 0.0d);
                                        if (boolM6337e != null) {
                                            if (boolM6337e.booleanValue() == z2) {
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    } else {
                                        gu5.m4323m(cs5Var);
                                        zr5Var2.m12037c(sr5Var.m9900a(strM8676y), sr5Var.m9901b(strM3843A), "No number filter for long param. event, param");
                                    }
                                } else {
                                    gu5.m4323m(cs5Var);
                                    zr5Var2.m12036b(sr5Var.m9900a(strM8676y), "Event has empty param name. event");
                                }
                            }
                        } else {
                            tt5Var = (tt5) it2.next();
                            if (!hashSet.contains(tt5Var.m10148u())) {
                                if (tt5Var.m10151x()) {
                                    String strM10148u = tt5Var.m10148u();
                                    if (tt5Var.m10151x()) {
                                        lValueOf = Long.valueOf(tt5Var.m10152y());
                                    } else {
                                        lValueOf = null;
                                    }
                                    c1478ge.put(strM10148u, lValueOf);
                                } else if (tt5Var.m10133B()) {
                                    String strM10148u2 = tt5Var.m10148u();
                                    if (tt5Var.m10133B()) {
                                        dValueOf = Double.valueOf(tt5Var.m10134C());
                                    } else {
                                        dValueOf = null;
                                    }
                                    c1478ge.put(strM10148u2, dValueOf);
                                } else if (tt5Var.m10149v()) {
                                    c1478ge.put(tt5Var.m10148u(), tt5Var.m10150w());
                                } else {
                                    gu5.m4323m(cs5Var);
                                    zr5Var2.m12037c(sr5Var.m9900a(strM8676y), sr5Var.m9901b(tt5Var.m10148u()), "Unknown value for param. event, param");
                                }
                            }
                        }
                    }
                } else {
                    fq5Var2 = (fq5) it.next();
                    if (fq5Var2.m3843A().isEmpty()) {
                        gu5.m4323m(cs5Var);
                        zr5Var2.m12036b(sr5Var.m9900a(strM8676y), "null or empty param name in filter. event");
                    } else {
                        hashSet.add(fq5Var2.m3843A());
                    }
                }
                zM3630Z = zM3630Z;
                cs5Var = cs5Var;
                break;
            }
        }
        try {
            boolM6337e4 = m6337e(new BigDecimal(j3), dq5Var.m3156A(), 0.0d);
        } catch (NumberFormatException unused) {
            boolM6337e4 = null;
        }
        if (boolM6337e4 != null) {
            if (boolM6337e4.booleanValue()) {
                hashSet = new HashSet();
                it = dq5Var.m3166w().iterator();
                while (true) {
                    if (it.hasNext()) {
                        c1478ge = new C1478ge(0);
                        it2 = ot5Var.m8673v().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                it3 = dq5Var.m3166w().iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        zM3630Z = zM3630Z;
                                        cs5Var = cs5Var;
                                        bool = Boolean.TRUE;
                                        break;
                                    }
                                    fq5Var = (fq5) it3.next();
                                    if (fq5Var.m3849x() || !fq5Var.m3850y()) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    strM3843A = fq5Var.m3843A();
                                    if (strM3843A.isEmpty()) {
                                        obj = c1478ge.get(strM3843A);
                                        if (obj instanceof Long) {
                                            if (obj instanceof Double) {
                                                if (obj instanceof String) {
                                                    zM3630Z = zM3630Z;
                                                    cs5Var = cs5Var;
                                                    if (obj == null) {
                                                        gu5.m4323m(cs5Var);
                                                        zr5Var2.m12037c(sr5Var.m9900a(strM8676y), sr5Var.m9901b(strM3843A), "Unknown param type. event, param");
                                                        break;
                                                    }
                                                    gu5.m4323m(cs5Var);
                                                    zr5Var.m12037c(sr5Var.m9900a(strM8676y), sr5Var.m9901b(strM3843A), "Missing param for filter. event, param");
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                                if (fq5Var.m3845t()) {
                                                    if (fq5Var.m3847v()) {
                                                        zM3630Z = zM3630Z;
                                                        cs5Var = cs5Var;
                                                        gu5.m4323m(cs5Var);
                                                        zr5Var2.m12037c(sr5Var.m9900a(strM8676y), sr5Var.m9901b(strM3843A), "No filter for String param. event, param");
                                                        break;
                                                    }
                                                    str = (String) obj;
                                                    if (d46.m2883s0(str)) {
                                                        zM3630Z = zM3630Z;
                                                        cs5Var = cs5Var;
                                                        gu5.m4323m(cs5Var);
                                                        zr5Var2.m12037c(sr5Var.m9900a(strM8676y), sr5Var.m9901b(strM3843A), "Invalid param value for number filter. event, param");
                                                        break;
                                                    }
                                                    jq5VarM3848w = fq5Var.m3848w();
                                                    if (d46.m2883s0(str)) {
                                                        boolM6337e3 = null;
                                                    } else {
                                                        try {
                                                            zM3630Z = zM3630Z;
                                                            cs5Var = cs5Var;
                                                            j2 = 0;
                                                            try {
                                                                boolM6337e3 = m6337e(new BigDecimal(str), jq5VarM3848w, 0.0d);
                                                            } catch (NumberFormatException unused2) {
                                                                boolM6337e3 = null;
                                                            }
                                                        } catch (NumberFormatException unused3) {
                                                            zM3630Z = zM3630Z;
                                                            cs5Var = cs5Var;
                                                            j2 = 0;
                                                        }
                                                    }
                                                    if (boolM6337e3 != null) {
                                                        break;
                                                    }
                                                    if (boolM6337e3.booleanValue() == z2) {
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                    cs5Var = cs5Var;
                                                    zM3630Z = zM3630Z;
                                                } else {
                                                    oq5 oq5VarM3846u2 = fq5Var.m3846u();
                                                    gu5.m4323m(cs5Var);
                                                    boolM6337e3 = m6336d((String) obj, oq5VarM3846u2, cs5Var);
                                                }
                                                j2 = 0;
                                                if (boolM6337e3 != null) {
                                                    break;
                                                    break;
                                                }
                                                if (boolM6337e3.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                                cs5Var = cs5Var;
                                                zM3630Z = zM3630Z;
                                            } else if (fq5Var.m3847v()) {
                                                gu5.m4323m(cs5Var);
                                                zr5Var2.m12037c(sr5Var.m9900a(strM8676y), sr5Var.m9901b(strM3843A), "No number filter for double param. event, param");
                                            } else {
                                                double dDoubleValue2 = ((Double) obj).doubleValue();
                                                try {
                                                    boolM6337e2 = m6337e(new BigDecimal(dDoubleValue2), fq5Var.m3848w(), Math.ulp(dDoubleValue2));
                                                } catch (NumberFormatException unused4) {
                                                    boolM6337e2 = null;
                                                }
                                                if (boolM6337e2 != null) {
                                                    if (boolM6337e2.booleanValue() == z2) {
                                                        bool = Boolean.FALSE;
                                                    }
                                                }
                                            }
                                        } else if (fq5Var.m3847v()) {
                                            gu5.m4323m(cs5Var);
                                            zr5Var2.m12037c(sr5Var.m9900a(strM8676y), sr5Var.m9901b(strM3843A), "No number filter for long param. event, param");
                                        } else {
                                            try {
                                                boolM6337e = m6337e(new BigDecimal(((Long) obj).longValue()), fq5Var.m3848w(), 0.0d);
                                            } catch (NumberFormatException unused5) {
                                                boolM6337e = null;
                                            }
                                            if (boolM6337e != null) {
                                                if (boolM6337e.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                }
                                            }
                                        }
                                    } else {
                                        gu5.m4323m(cs5Var);
                                        zr5Var2.m12036b(sr5Var.m9900a(strM8676y), "Event has empty param name. event");
                                    }
                                }
                            } else {
                                tt5Var = (tt5) it2.next();
                                if (!hashSet.contains(tt5Var.m10148u())) {
                                    if (tt5Var.m10151x()) {
                                        String strM10148u3 = tt5Var.m10148u();
                                        if (tt5Var.m10151x()) {
                                            lValueOf = Long.valueOf(tt5Var.m10152y());
                                        } else {
                                            lValueOf = null;
                                        }
                                        c1478ge.put(strM10148u3, lValueOf);
                                    } else if (tt5Var.m10133B()) {
                                        String strM10148u4 = tt5Var.m10148u();
                                        if (tt5Var.m10133B()) {
                                            dValueOf = Double.valueOf(tt5Var.m10134C());
                                        } else {
                                            dValueOf = null;
                                        }
                                        c1478ge.put(strM10148u4, dValueOf);
                                    } else if (tt5Var.m10149v()) {
                                        c1478ge.put(tt5Var.m10148u(), tt5Var.m10150w());
                                    } else {
                                        gu5.m4323m(cs5Var);
                                        zr5Var2.m12037c(sr5Var.m9900a(strM8676y), sr5Var.m9901b(tt5Var.m10148u()), "Unknown value for param. event, param");
                                    }
                                }
                            }
                        }
                    } else {
                        fq5Var2 = (fq5) it.next();
                        if (fq5Var2.m3843A().isEmpty()) {
                            gu5.m4323m(cs5Var);
                            zr5Var2.m12036b(sr5Var.m9900a(strM8676y), "null or empty param name in filter. event");
                        } else {
                            hashSet.add(fq5Var2.m3843A());
                        }
                    }
                }
            } else {
                bool = Boolean.FALSE;
            }
        }
        zM3630Z = zM3630Z;
        cs5Var = cs5Var;
        break;
        gu5.m4323m(cs5Var);
        zr5Var.m12036b(bool == null ? "null" : bool, "Event filter result");
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        this.f8235c = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.f8236d = bool2;
        if (!z3 || !ot5Var.m8677z()) {
            return true;
        }
        Long lValueOf2 = Long.valueOf(ot5Var.m8652A());
        if (dq5Var.m3158C()) {
            if (zM3630Z && dq5Var.m3169z()) {
                lValueOf2 = l;
            }
            this.f8238f = lValueOf2;
            return true;
        }
        if (zM3630Z && dq5Var.m3169z()) {
            lValueOf2 = l2;
        }
        this.f8237e = lValueOf2;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m6339b(Long l, Long l2, xu5 xu5Var, boolean z) {
        boolean z2;
        Boolean boolM6335c;
        Boolean boolM6337e;
        Boolean boolM6337e2;
        Boolean boolM6337e3;
        ee5.m3374a();
        gu5 gu5Var = (gu5) this.f8240h.f19021a;
        fh5 fh5Var = gu5Var.f6168d;
        sr5 sr5Var = gu5Var.f6174y;
        cs5 cs5Var = gu5Var.f6170f;
        boolean zM3630Z = fh5Var.m3630Z(this.f8233a, tq5.f16344D0);
        lq5 lq5Var = (lq5) this.f8241i;
        boolean zM7291x = lq5Var.m7291x();
        boolean zM7292y = lq5Var.m7292y();
        boolean zM7285A = lq5Var.m7285A();
        boolean z3 = zM7291x || zM7292y || zM7285A;
        if (z && !z3) {
            gu5.m4323m(cs5Var);
            cs5Var.f3244C.m12037c(Integer.valueOf(this.f8234b), lq5Var.m7287t() ? Integer.valueOf(lq5Var.m7288u()) : null, "Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID");
            return true;
        }
        fq5 fq5VarM7290w = lq5Var.m7290w();
        boolean zM3850y = fq5VarM7290w.m3850y();
        if (!xu5Var.m11412y()) {
            z2 = zM7285A;
            if (!xu5Var.m11397C()) {
                if (!xu5Var.m11410w()) {
                    gu5.m4323m(cs5Var);
                    cs5Var.f3251x.m12036b(sr5Var.m9902c(xu5Var.m11409v()), "User property has no value, property");
                } else if (fq5VarM7290w.m3845t()) {
                    String strM11411x = xu5Var.m11411x();
                    oq5 oq5VarM3846u = fq5VarM7290w.m3846u();
                    gu5.m4323m(cs5Var);
                    boolM6335c = m6335c(m6336d(strM11411x, oq5VarM3846u, cs5Var), zM3850y);
                } else if (!fq5VarM7290w.m3847v()) {
                    gu5.m4323m(cs5Var);
                    cs5Var.f3251x.m12036b(sr5Var.m9902c(xu5Var.m11409v()), "No string or number filter defined. property");
                } else if (d46.m2883s0(xu5Var.m11411x())) {
                    String strM11411x2 = xu5Var.m11411x();
                    jq5 jq5VarM3848w = fq5VarM7290w.m3848w();
                    if (d46.m2883s0(strM11411x2)) {
                        try {
                            boolM6337e = m6337e(new BigDecimal(strM11411x2), jq5VarM3848w, 0.0d);
                        } catch (NumberFormatException unused) {
                            boolM6337e = null;
                        }
                    } else {
                        boolM6337e = null;
                    }
                    boolM6335c = m6335c(boolM6337e, zM3850y);
                } else {
                    gu5.m4323m(cs5Var);
                    cs5Var.f3251x.m12037c(sr5Var.m9902c(xu5Var.m11409v()), xu5Var.m11411x(), "Invalid user property value for Numeric number filter. property, value");
                }
                boolM6335c = null;
            } else if (fq5VarM7290w.m3847v()) {
                double dM11398D = xu5Var.m11398D();
                try {
                    boolM6337e2 = m6337e(new BigDecimal(dM11398D), fq5VarM7290w.m3848w(), Math.ulp(dM11398D));
                } catch (NumberFormatException unused2) {
                    boolM6337e2 = null;
                }
                boolM6335c = m6335c(boolM6337e2, zM3850y);
            } else {
                gu5.m4323m(cs5Var);
                cs5Var.f3251x.m12036b(sr5Var.m9902c(xu5Var.m11409v()), "No number filter for double property. property");
                boolM6335c = null;
            }
        } else if (fq5VarM7290w.m3847v()) {
            z2 = zM7285A;
            try {
                boolM6337e3 = m6337e(new BigDecimal(xu5Var.m11413z()), fq5VarM7290w.m3848w(), 0.0d);
            } catch (NumberFormatException unused3) {
                boolM6337e3 = null;
            }
            boolM6335c = m6335c(boolM6337e3, zM3850y);
        } else {
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12036b(sr5Var.m9902c(xu5Var.m11409v()), "No number filter for long property. property");
            z2 = zM7285A;
            boolM6335c = null;
        }
        gu5.m4323m(cs5Var);
        cs5Var.f3244C.m12036b(boolM6335c == null ? "null" : boolM6335c, "Property filter result");
        if (boolM6335c == null) {
            return false;
        }
        this.f8235c = Boolean.TRUE;
        if (!z2 || boolM6335c.booleanValue()) {
            if (!z || lq5Var.m7291x()) {
                this.f8236d = boolM6335c;
            }
            if (boolM6335c.booleanValue() && z3 && xu5Var.m11407t()) {
                long jM11408u = xu5Var.m11408u();
                if (l != null) {
                    jM11408u = l.longValue();
                }
                if (zM3630Z && lq5Var.m7291x() && !lq5Var.m7292y() && l2 != null) {
                    jM11408u = l2.longValue();
                }
                if (lq5Var.m7292y()) {
                    this.f8238f = Long.valueOf(jM11408u);
                } else {
                    this.f8237e = Long.valueOf(jM11408u);
                }
            }
        }
        return true;
    }
}
