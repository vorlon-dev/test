package p000;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.google.android.gms.measurement.internal.C0538b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pt5 extends i36 implements vg5 {

    /* JADX INFO: renamed from: A */
    public final v45 f13670A;

    /* JADX INFO: renamed from: B */
    public final C1478ge f13671B;

    /* JADX INFO: renamed from: C */
    public final C1478ge f13672C;

    /* JADX INFO: renamed from: D */
    public final C1478ge f13673D;

    /* JADX INFO: renamed from: d */
    public final C1478ge f13674d;

    /* JADX INFO: renamed from: e */
    public final C1478ge f13675e;

    /* JADX INFO: renamed from: f */
    public final C1478ge f13676f;

    /* JADX INFO: renamed from: v */
    public final C1478ge f13677v;

    /* JADX INFO: renamed from: w */
    public final C1478ge f13678w;

    /* JADX INFO: renamed from: x */
    public final C1478ge f13679x;

    /* JADX INFO: renamed from: y */
    public final C1478ge f13680y;

    /* JADX INFO: renamed from: z */
    public final ht5 f13681z;

    public pt5(C0538b c0538b) {
        super(c0538b);
        this.f13674d = new C1478ge(0);
        this.f13675e = new C1478ge(0);
        this.f13676f = new C1478ge(0);
        this.f13677v = new C1478ge(0);
        this.f13678w = new C1478ge(0);
        this.f13679x = new C1478ge(0);
        this.f13671B = new C1478ge(0);
        this.f13672C = new C1478ge(0);
        this.f13673D = new C1478ge(0);
        this.f13680y = new C1478ge(0);
        this.f13681z = new ht5(this);
        this.f13670A = new v45(this, 10);
    }

    /* JADX INFO: renamed from: Y */
    public static final C1478ge m8988Y(or5 or5Var) {
        C1478ge c1478ge = new C1478ge(0);
        for (as5 as5Var : or5Var.m8645x()) {
            c1478ge.put(as5Var.m1216t(), as5Var.m1217u());
        }
        return c1478ge;
    }

    /* JADX INFO: renamed from: Z */
    public static final tv5 m8989Z(int i) {
        int i2 = i - 1;
        if (i2 == 1) {
            return tv5.AD_STORAGE;
        }
        if (i2 == 2) {
            return tv5.ANALYTICS_STORAGE;
        }
        if (i2 == 3) {
            return tv5.AD_USER_DATA;
        }
        if (i2 != 4) {
            return null;
        }
        return tv5.AD_PERSONALIZATION;
    }

    /* JADX INFO: renamed from: S */
    public final pv5 m8990S(String str, tv5 tv5Var) {
        mo1242N();
        m8992U(str);
        dr5 dr5VarM9007k0 = m9007k0(str);
        if (dr5VarM9007k0 != null) {
            for (pq5 pq5Var : dr5VarM9007k0.m3181y()) {
                if (m8989Z(pq5Var.m8929t()) == tv5Var) {
                    int iM8930u = pq5Var.m8930u() - 1;
                    if (iM8930u == 1) {
                        return pv5.GRANTED;
                    }
                    if (iM8930u != 2) {
                        break;
                    }
                    return pv5.DENIED;
                }
            }
        }
        return pv5.UNINITIALIZED;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m8991T(String str) {
        mo1242N();
        m8992U(str);
        dr5 dr5VarM9007k0 = m9007k0(str);
        if (dr5VarM9007k0 == null) {
            return false;
        }
        for (pq5 pq5Var : dr5VarM9007k0.m3176t()) {
            if (pq5Var.m8929t() == 3 && pq5Var.m8931v() == 3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: U */
    public final void m8992U(String str) {
        m4804P();
        mo1242N();
        lh0.m7225h(str);
        C1478ge c1478ge = this.f13679x;
        if (c1478ge.get(str) == null) {
            qj5 qj5Var = this.f17438b.f2485c;
            C0538b.m2059U(qj5Var);
            jf4 jf4VarM9257W0 = qj5Var.m9257W0(str);
            C1478ge c1478ge2 = this.f13673D;
            C1478ge c1478ge3 = this.f13672C;
            C1478ge c1478ge4 = this.f13671B;
            C1478ge c1478ge5 = this.f13674d;
            if (jf4VarM9257W0 != null) {
                mr5 mr5Var = (mr5) m8995X(str, (byte[]) jf4VarM9257W0.f8403b).m282k();
                m8993V(str, mr5Var);
                c1478ge5.put(str, m8988Y((or5) mr5Var.m11222e()));
                c1478ge.put(str, (or5) mr5Var.m11222e());
                m8994W(str, (or5) mr5Var.m11222e());
                c1478ge4.put(str, ((or5) mr5Var.f18811b).m8632E());
                c1478ge3.put(str, (String) jf4VarM9257W0.f8404c);
                c1478ge2.put(str, (String) jf4VarM9257W0.f8405d);
                return;
            }
            c1478ge5.put(str, null);
            this.f13676f.put(str, null);
            this.f13675e.put(str, null);
            this.f13677v.put(str, null);
            this.f13678w.put(str, null);
            c1478ge.put(str, null);
            c1478ge4.put(str, null);
            c1478ge3.put(str, null);
            c1478ge2.put(str, null);
            this.f13680y.put(str, null);
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m8993V(String str, mr5 mr5Var) {
        ArrayList arrayList;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        C1478ge c1478ge = new C1478ge(0);
        C1478ge c1478ge2 = new C1478ge(0);
        C1478ge c1478ge3 = new C1478ge(0);
        Iterator it = Collections.unmodifiableList(((or5) mr5Var.f18811b).m8631D()).iterator();
        while (it.hasNext()) {
            hashSet.add(((gr5) it.next()).m4298t());
        }
        gu5 gu5Var = (gu5) this.f19021a;
        fh5 fh5Var = gu5Var.f6168d;
        cs5 cs5Var = gu5Var.f6170f;
        sq5 sq5Var = tq5.f16380V0;
        if (fh5Var.m3630Z(null, sq5Var)) {
            arrayList2.addAll(Collections.unmodifiableList(((or5) mr5Var.f18811b).m8637J()));
        }
        while (i < ((or5) mr5Var.f18811b).m8646y()) {
            ir5 ir5Var = (ir5) ((or5) mr5Var.f18811b).m8647z(i).m282k();
            if (ir5Var.m5744h().isEmpty()) {
                gu5.m4323m(cs5Var);
                cs5Var.f3251x.m12035a("EventConfig contained null event name");
                arrayList = arrayList2;
            } else {
                String strM5744h = ir5Var.m5744h();
                arrayList = arrayList2;
                String strM10758H = vx5.m10758H(ir5Var.m5744h(), tx3.f16552g, tx3.f16557l);
                if (!TextUtils.isEmpty(strM10758H)) {
                    ir5Var.m11220c();
                    ((kr5) ir5Var.f18811b).m6908A(strM10758H);
                    mr5Var.m11220c();
                    ((or5) mr5Var.f18811b).m8638M(i, (kr5) ir5Var.m11222e());
                }
                if (((kr5) ir5Var.f18811b).m6910u() && ((kr5) ir5Var.f18811b).m6911v()) {
                    c1478ge.put(strM5744h, Boolean.TRUE);
                }
                if (((kr5) ir5Var.f18811b).m6912w() && ((kr5) ir5Var.f18811b).m6913x()) {
                    c1478ge2.put(ir5Var.m5744h(), Boolean.TRUE);
                }
                if (((kr5) ir5Var.f18811b).m6914y()) {
                    if (((kr5) ir5Var.f18811b).m6915z() < 2 || ((kr5) ir5Var.f18811b).m6915z() > 65535) {
                        gu5.m4323m(cs5Var);
                        cs5Var.f3251x.m12037c(ir5Var.m5744h(), Integer.valueOf(((kr5) ir5Var.f18811b).m6915z()), "Invalid sampling rate. Event name, sample rate");
                    } else {
                        c1478ge3.put(ir5Var.m5744h(), Integer.valueOf(((kr5) ir5Var.f18811b).m6915z()));
                    }
                }
            }
            i++;
            arrayList2 = arrayList;
        }
        ArrayList arrayList3 = arrayList2;
        this.f13675e.put(str, hashSet);
        if (gu5Var.f6168d.m3630Z(null, sq5Var)) {
            this.f13678w.put(str, arrayList3);
        }
        this.f13676f.put(str, c1478ge);
        this.f13677v.put(str, c1478ge2);
        this.f13680y.put(str, c1478ge3);
    }

    /* JADX INFO: renamed from: W */
    public final void m8994W(String str, or5 or5Var) {
        if (or5Var.m8630C() == 0) {
            ht5 ht5Var = this.f13681z;
            ht5Var.getClass();
            str.getClass();
            synchronized (ht5Var.f262c) {
                try {
                    kd1 kd1Var = ht5Var.f261b;
                    kd1Var.getClass();
                    if (((LinkedHashMap) kd1Var.f9110b).remove(str) != null) {
                        ht5Var.f263d--;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        gu5 gu5Var = (gu5) this.f19021a;
        cs5 cs5Var = gu5Var.f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3244C.m12036b(Integer.valueOf(or5Var.m8630C()), "EES programs found");
        int i = 0;
        hv5 hv5Var = (hv5) or5Var.m8629B().get(0);
        try {
            sl5 sl5Var = new sl5();
            ((gf0) sl5Var.f15552a.f1866d).f5838a.put("internal.remoteConfig", new kt5(this, str, 2));
            ((gf0) sl5Var.f15552a.f1866d).f5838a.put("internal.appMetadata", new kt5(this, str, i));
            ((gf0) sl5Var.f15552a.f1866d).f5838a.put("internal.logger", new ta1(this, 2));
            sl5Var.m9868b(hv5Var);
            this.f13681z.m347c(str, sl5Var);
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3244C.m12037c(str, Integer.valueOf(hv5Var.m4730u().m12085u()), "EES program loaded for appId, activities");
            for (av5 av5Var : hv5Var.m4730u().m12084t()) {
                cs5 cs5Var3 = gu5Var.f6170f;
                gu5.m4323m(cs5Var3);
                cs5Var3.f3244C.m12036b(av5Var.m1263t(), "EES program activity");
            }
        } catch (nn5 unused) {
            cs5 cs5Var4 = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var4);
            cs5Var4.f3248f.m12036b(str, "Failed to load EES program. appId");
        }
    }

    /* JADX INFO: renamed from: X */
    public final or5 m8995X(String str, byte[] bArr) {
        gu5 gu5Var = (gu5) this.f19021a;
        if (bArr == null) {
            return or5.m8627L();
        }
        try {
            or5 or5Var = (or5) ((mr5) d46.m2886z0(or5.m8626K(), bArr)).m11222e();
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3244C.m12037c(or5Var.m8641t() ? Long.valueOf(or5Var.m8642u()) : null, or5Var.m8643v() ? or5Var.m8644w() : null, "Parsed config. version, gmp_app_id");
            return or5Var;
        } catch (RuntimeException e) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3251x.m12037c(cs5.m2778W(str), e, "Unable to merge remote config. appId");
            return or5.m8627L();
        } catch (pa5 e2) {
            cs5 cs5Var3 = gu5Var.f6170f;
            gu5.m4323m(cs5Var3);
            cs5Var3.f3251x.m12037c(cs5.m2778W(str), e2, "Unable to merge remote config. appId");
            return or5.m8627L();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final or5 m8996a0(String str) {
        m4804P();
        mo1242N();
        lh0.m7225h(str);
        m8992U(str);
        return (or5) this.f13679x.get(str);
    }

    /* JADX INFO: renamed from: b0 */
    public final String m8997b0(String str) {
        mo1242N();
        m8992U(str);
        return (String) this.f13671B.get(str);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m8998c0(String str, String str2, String str3, byte[] bArr) throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        mr5 mr5Var;
        byte[] bArrM8008a;
        Iterator it;
        int i;
        boolean z;
        m4804P();
        mo1242N();
        lh0.m7225h(str);
        mr5 mr5Var2 = (mr5) m8995X(str, bArr).m282k();
        m8993V(str, mr5Var2);
        m8994W(str, (or5) mr5Var2.m11222e());
        or5 or5Var = (or5) mr5Var2.m11222e();
        C1478ge c1478ge = this.f13679x;
        c1478ge.put(str, or5Var);
        this.f13671B.put(str, ((or5) mr5Var2.f18811b).m8632E());
        this.f13672C.put(str, str2);
        this.f13673D.put(str, str3);
        this.f13674d.put(str, m8988Y((or5) mr5Var2.m11222e()));
        C0538b c0538b = this.f17438b;
        qj5 qj5Var = c0538b.f2485c;
        C0538b.m2059U(qj5Var);
        ArrayList<zp5> arrayList = new ArrayList(Collections.unmodifiableList(((or5) mr5Var2.f18811b).m8628A()));
        gu5 gu5Var = (gu5) qj5Var.f19021a;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            yp5 yp5Var = (yp5) ((zp5) arrayList.get(i2)).m282k();
            C1478ge c1478ge2 = c1478ge;
            if (((zp5) yp5Var.f18811b).m12026z() != 0) {
                int i3 = 0;
                while (i3 < ((zp5) yp5Var.f18811b).m12026z()) {
                    bq5 bq5Var = (bq5) ((zp5) yp5Var.f18811b).m12017A(i3).m282k();
                    bq5 bq5Var2 = (bq5) bq5Var.clone();
                    C0538b c0538b2 = c0538b;
                    mr5 mr5Var3 = mr5Var2;
                    String strM10758H = vx5.m10758H(((dq5) bq5Var.f18811b).m3165v(), tx3.f16552g, tx3.f16557l);
                    if (strM10758H != null) {
                        bq5Var2.m11220c();
                        ((dq5) bq5Var2.f18811b).m3161G(strM10758H);
                        z = true;
                    } else {
                        z = false;
                    }
                    int i4 = 0;
                    while (i4 < ((dq5) bq5Var.f18811b).m3167x()) {
                        fq5 fq5VarM3168y = ((dq5) bq5Var.f18811b).m3168y(i4);
                        boolean z2 = z;
                        bq5 bq5Var3 = bq5Var;
                        String strM10758H2 = vx5.m10758H(fq5VarM3168y.m3843A(), ym4.f19845e, ym4.f19846f);
                        if (strM10758H2 != null) {
                            eq5 eq5Var = (eq5) fq5VarM3168y.m282k();
                            eq5Var.m11220c();
                            ((fq5) eq5Var.f18811b).m3844C(strM10758H2);
                            fq5 fq5Var = (fq5) eq5Var.m11222e();
                            bq5Var2.m11220c();
                            ((dq5) bq5Var2.f18811b).m3162H(i4, fq5Var);
                            z = true;
                        } else {
                            z = z2;
                        }
                        i4++;
                        bq5Var = bq5Var3;
                    }
                    if (z) {
                        yp5Var.m11220c();
                        ((zp5) yp5Var.f18811b).m12019C(i3, (dq5) bq5Var2.m11222e());
                        arrayList.set(i2, (zp5) yp5Var.m11222e());
                    }
                    i3++;
                    c0538b = c0538b2;
                    mr5Var2 = mr5Var3;
                }
            }
            mr5 mr5Var4 = mr5Var2;
            C0538b c0538b3 = c0538b;
            if (((zp5) yp5Var.f18811b).m12023w() != 0) {
                for (int i5 = 0; i5 < ((zp5) yp5Var.f18811b).m12023w(); i5++) {
                    lq5 lq5VarM12024x = ((zp5) yp5Var.f18811b).m12024x(i5);
                    String strM10758H3 = vx5.m10758H(lq5VarM12024x.m7289v(), oq4.f12858h, oq4.f12859i);
                    if (strM10758H3 != null) {
                        kq5 kq5Var = (kq5) lq5VarM12024x.m282k();
                        kq5Var.m11220c();
                        ((lq5) kq5Var.f18811b).m7286C(strM10758H3);
                        yp5Var.m11220c();
                        ((zp5) yp5Var.f18811b).m12018B(i5, (lq5) kq5Var.m11222e());
                        arrayList.set(i2, (zp5) yp5Var.m11222e());
                    }
                }
            }
            i2++;
            c1478ge = c1478ge2;
            c0538b = c0538b3;
            mr5Var2 = mr5Var4;
        }
        mr5 mr5Var5 = mr5Var2;
        C1478ge c1478ge3 = c1478ge;
        C0538b c0538b4 = c0538b;
        qj5Var.m4804P();
        qj5Var.mo1242N();
        lh0.m7225h(str);
        SQLiteDatabase sQLiteDatabaseM9235F0 = qj5Var.m9235F0();
        sQLiteDatabaseM9235F0.beginTransaction();
        try {
            qj5Var.m4804P();
            qj5Var.mo1242N();
            lh0.m7225h(str);
            SQLiteDatabase sQLiteDatabaseM9235F1 = qj5Var.m9235F0();
            sQLiteDatabaseM9235F1.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseM9235F1.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                zp5 zp5Var = (zp5) it2.next();
                qj5Var.m4804P();
                qj5Var.mo1242N();
                lh0.m7225h(str);
                lh0.m7228k(zp5Var);
                if (zp5Var.m12020t()) {
                    int iM12021u = zp5Var.m12021u();
                    Iterator it3 = zp5Var.m12025y().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (!((dq5) it3.next()).m3163t()) {
                                cs5 cs5Var = gu5Var.f6170f;
                                gu5.m4323m(cs5Var);
                                cs5Var.f3251x.m12037c(cs5.m2778W(str), Integer.valueOf(iM12021u), "Event filter with no ID. Audience definition ignored. appId, audienceId");
                                break;
                            }
                        } else {
                            Iterator it4 = zp5Var.m12022v().iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    Iterator it5 = zp5Var.m12025y().iterator();
                                    while (true) {
                                        zp5 zp5Var2 = zp5Var;
                                        String str4 = "audience_id";
                                        sQLiteDatabase = sQLiteDatabaseM9235F0;
                                        String str5 = "app_id";
                                        if (!it5.hasNext()) {
                                            it = it2;
                                            i = iM12021u;
                                            for (lq5 lq5Var : zp5Var2.m12022v()) {
                                                qj5Var.m4804P();
                                                qj5Var.mo1242N();
                                                lh0.m7225h(str);
                                                lh0.m7228k(lq5Var);
                                                if (lq5Var.m7289v().isEmpty()) {
                                                    cs5 cs5Var2 = gu5Var.f6170f;
                                                    gu5.m4323m(cs5Var2);
                                                    cs5Var2.f3251x.m12038d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", cs5.m2778W(str), Integer.valueOf(i), String.valueOf(lq5Var.m7287t() ? Integer.valueOf(lq5Var.m7288u()) : null));
                                                } else {
                                                    byte[] bArrM8008a2 = lq5Var.m8008a();
                                                    ContentValues contentValues = new ContentValues();
                                                    contentValues.put(str5, str);
                                                    String str6 = str5;
                                                    contentValues.put(str4, Integer.valueOf(i));
                                                    contentValues.put("filter_id", lq5Var.m7287t() ? Integer.valueOf(lq5Var.m7288u()) : null);
                                                    String str7 = str4;
                                                    contentValues.put("property_name", lq5Var.m7289v());
                                                    contentValues.put("session_scoped", lq5Var.m7293z() ? Boolean.valueOf(lq5Var.m7285A()) : null);
                                                    contentValues.put("data", bArrM8008a2);
                                                    try {
                                                        if (qj5Var.m9235F0().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                                                            cs5 cs5Var3 = gu5Var.f6170f;
                                                            gu5.m4323m(cs5Var3);
                                                            cs5Var3.f3248f.m12036b(cs5.m2778W(str), "Failed to insert property filter (got -1). appId");
                                                        } else {
                                                            str5 = str6;
                                                            str4 = str7;
                                                        }
                                                    } catch (SQLiteException e) {
                                                        cs5 cs5Var4 = gu5Var.f6170f;
                                                        gu5.m4323m(cs5Var4);
                                                        cs5Var4.f3248f.m12037c(cs5.m2778W(str), e, "Error storing property filter. appId");
                                                    }
                                                }
                                            }
                                            break;
                                        }
                                        try {
                                            dq5 dq5Var = (dq5) it5.next();
                                            qj5Var.m4804P();
                                            qj5Var.mo1242N();
                                            lh0.m7225h(str);
                                            lh0.m7228k(dq5Var);
                                            if (dq5Var.m3165v().isEmpty()) {
                                                cs5 cs5Var5 = gu5Var.f6170f;
                                                gu5.m4323m(cs5Var5);
                                                cs5Var5.f3251x.m12038d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", cs5.m2778W(str), Integer.valueOf(iM12021u), String.valueOf(dq5Var.m3163t() ? Integer.valueOf(dq5Var.m3164u()) : null));
                                                it = it2;
                                                i = iM12021u;
                                            } else {
                                                it = it2;
                                                byte[] bArrM8008a3 = dq5Var.m8008a();
                                                i = iM12021u;
                                                ContentValues contentValues2 = new ContentValues();
                                                contentValues2.put("app_id", str);
                                                contentValues2.put("audience_id", Integer.valueOf(i));
                                                contentValues2.put("filter_id", dq5Var.m3163t() ? Integer.valueOf(dq5Var.m3164u()) : null);
                                                contentValues2.put("event_name", dq5Var.m3165v());
                                                contentValues2.put("session_scoped", dq5Var.m3159D() ? Boolean.valueOf(dq5Var.m3160E()) : null);
                                                contentValues2.put("data", bArrM8008a3);
                                                try {
                                                    if (qj5Var.m9235F0().insertWithOnConflict("event_filters", null, contentValues2, 5) == -1) {
                                                        cs5 cs5Var6 = gu5Var.f6170f;
                                                        gu5.m4323m(cs5Var6);
                                                        cs5Var6.f3248f.m12036b(cs5.m2778W(str), "Failed to insert event filter (got -1). appId");
                                                    }
                                                    zp5Var = zp5Var2;
                                                    sQLiteDatabaseM9235F0 = sQLiteDatabase;
                                                    it2 = it;
                                                    iM12021u = i;
                                                } catch (SQLiteException e2) {
                                                    cs5 cs5Var7 = gu5Var.f6170f;
                                                    gu5.m4323m(cs5Var7);
                                                    cs5Var7.f3248f.m12037c(cs5.m2778W(str), e2, "Error storing event filter. appId");
                                                }
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            sQLiteDatabase.endTransaction();
                                            throw th;
                                        }
                                        qj5Var.m4804P();
                                        qj5Var.mo1242N();
                                        lh0.m7225h(str);
                                        SQLiteDatabase sQLiteDatabaseM9235F2 = qj5Var.m9235F0();
                                        sQLiteDatabaseM9235F2.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(i)});
                                        sQLiteDatabaseM9235F2.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(i)});
                                        break;
                                    }
                                    sQLiteDatabaseM9235F0 = sQLiteDatabase;
                                    it2 = it;
                                    break;
                                }
                                if (!((lq5) it4.next()).m7287t()) {
                                    cs5 cs5Var8 = gu5Var.f6170f;
                                    gu5.m4323m(cs5Var8);
                                    cs5Var8.f3251x.m12037c(cs5.m2778W(str), Integer.valueOf(iM12021u), "Property filter with no ID. Audience definition ignored. appId, audienceId");
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    cs5 cs5Var9 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var9);
                    cs5Var9.f3251x.m12036b(cs5.m2778W(str), "Audience with no ID. appId");
                }
            }
            sQLiteDatabase = sQLiteDatabaseM9235F0;
            ArrayList arrayList2 = new ArrayList();
            for (zp5 zp5Var3 : arrayList) {
                arrayList2.add(zp5Var3.m12020t() ? Integer.valueOf(zp5Var3.m12021u()) : null);
            }
            lh0.m7225h(str);
            qj5Var.m4804P();
            qj5Var.mo1242N();
            SQLiteDatabase sQLiteDatabaseM9235F3 = qj5Var.m9235F0();
            try {
                long jM9272k0 = qj5Var.m9272k0("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int iMax = Math.max(0, Math.min(2000, gu5Var.f6168d.m3628X(str, tq5.f16377U)));
                if (jM9272k0 > iMax) {
                    ArrayList arrayList3 = new ArrayList();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList2.size()) {
                            String strJoin = TextUtils.join(",", arrayList3);
                            StringBuilder sb = new StringBuilder(String.valueOf(strJoin).length() + 2);
                            sb.append("(");
                            sb.append(strJoin);
                            sb.append(")");
                            String string = sb.toString();
                            StringBuilder sb2 = new StringBuilder(string.length() + 140);
                            sb2.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
                            sb2.append(string);
                            sb2.append(" order by rowid desc limit -1 offset ?)");
                            sQLiteDatabaseM9235F3.delete("audience_filter_values", sb2.toString(), new String[]{str, Integer.toString(iMax)});
                            break;
                        }
                        Integer num = (Integer) arrayList2.get(i6);
                        if (num == null) {
                            break;
                        }
                        arrayList3.add(Integer.toString(num.intValue()));
                        i6++;
                    }
                }
            } catch (SQLiteException e3) {
                cs5 cs5Var10 = gu5Var.f6170f;
                gu5.m4323m(cs5Var10);
                cs5Var10.f3248f.m12037c(cs5.m2778W(str), e3, "Database error querying filters. appId");
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
            try {
                mr5Var5.m11220c();
                mr5Var = mr5Var5;
                try {
                    ((or5) mr5Var.f18811b).m8639N();
                    bArrM8008a = ((or5) mr5Var.m11222e()).m8008a();
                } catch (RuntimeException e4) {
                    e = e4;
                    cs5 cs5Var11 = ((gu5) this.f19021a).f6170f;
                    gu5.m4323m(cs5Var11);
                    cs5Var11.f3251x.m12037c(cs5.m2778W(str), e, "Unable to serialize reduced-size config. Storing full config instead. appId");
                    bArrM8008a = bArr;
                }
            } catch (RuntimeException e5) {
                e = e5;
                mr5Var = mr5Var5;
            }
            qj5 qj5Var2 = c0538b4.f2485c;
            C0538b.m2059U(qj5Var2);
            gu5 gu5Var2 = (gu5) qj5Var2.f19021a;
            lh0.m7225h(str);
            qj5Var2.mo1242N();
            qj5Var2.m4804P();
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("remote_config", bArrM8008a);
            contentValues3.put("config_last_modified_time", str2);
            contentValues3.put("e_tag", str3);
            try {
                if (qj5Var2.m9235F0().update("apps", contentValues3, "app_id = ?", new String[]{str}) == 0) {
                    cs5 cs5Var12 = gu5Var2.f6170f;
                    gu5.m4323m(cs5Var12);
                    cs5Var12.f3248f.m12036b(cs5.m2778W(str), "Failed to update remote config (got 0). appId");
                }
            } catch (SQLiteException e6) {
                cs5 cs5Var13 = gu5Var2.f6170f;
                gu5.m4323m(cs5Var13);
                cs5Var13.f3248f.m12037c(cs5.m2778W(str), e6, "Error storing remote config. appId");
            }
            mr5Var.m11220c();
            ((or5) mr5Var.f18811b).m8640O();
            c1478ge3.put(str, (or5) mr5Var.m11222e());
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase = sQLiteDatabaseM9235F0;
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m8999d0(String str, String str2) {
        Boolean bool;
        mo1242N();
        m8992U(str);
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(mo9001f(str, "measurement.upload.blacklist_internal")) && j46.m6262t0(str2)) {
            return true;
        }
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(mo9001f(str, "measurement.upload.blacklist_public")) && j46.m6250P0(str2)) {
            return true;
        }
        Map map = (Map) this.f13676f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m9000e0(String str, String str2) {
        Boolean bool;
        mo1242N();
        m8992U(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f13677v.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // p000.vg5
    /* JADX INFO: renamed from: f */
    public final String mo9001f(String str, String str2) {
        mo1242N();
        m8992U(str);
        Map map = (Map) this.f13674d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public final List m9002f0(String str) {
        mo1242N();
        m8992U(str);
        return (List) this.f13678w.get(str);
    }

    /* JADX INFO: renamed from: g0 */
    public final int m9003g0(String str, String str2) {
        Integer num;
        mo1242N();
        m8992U(str);
        Map map = (Map) this.f13680y.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m9004h0(String str) {
        mo1242N();
        m8992U(str);
        C1478ge c1478ge = this.f13675e;
        if (c1478ge.get(str) != null) {
            return ((Set) c1478ge.get(str)).contains("os_version") || ((Set) c1478ge.get(str)).contains("device_info");
        }
        return false;
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m9005i0(String str) {
        mo1242N();
        m8992U(str);
        C1478ge c1478ge = this.f13675e;
        return c1478ge.get(str) != null && ((Set) c1478ge.get(str)).contains("app_instance_id");
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m9006j0(String str, tv5 tv5Var) {
        mo1242N();
        m8992U(str);
        dr5 dr5VarM9007k0 = m9007k0(str);
        if (dr5VarM9007k0 == null) {
            return false;
        }
        for (pq5 pq5Var : dr5VarM9007k0.m3176t()) {
            if (tv5Var == m8989Z(pq5Var.m8929t())) {
                return pq5Var.m8930u() == 2;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k0 */
    public final dr5 m9007k0(String str) {
        mo1242N();
        m8992U(str);
        or5 or5VarM8996a0 = m8996a0(str);
        if (or5VarM8996a0 == null || !or5VarM8996a0.m8633F()) {
            return null;
        }
        return or5VarM8996a0.m8634G();
    }

    @Override // p000.i36
    /* JADX INFO: renamed from: R */
    public final void mo2853R() {
    }
}
