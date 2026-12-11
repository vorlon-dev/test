package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jr5 extends wq5 {

    /* JADX INFO: renamed from: A */
    public String f8644A;

    /* JADX INFO: renamed from: B */
    public final String f8645B;

    /* JADX INFO: renamed from: C */
    public int f8646C;

    /* JADX INFO: renamed from: D */
    public String f8647D;

    /* JADX INFO: renamed from: E */
    public String f8648E;

    /* JADX INFO: renamed from: F */
    public long f8649F;

    /* JADX INFO: renamed from: G */
    public String f8650G;

    /* JADX INFO: renamed from: c */
    public String f8651c;

    /* JADX INFO: renamed from: d */
    public String f8652d;

    /* JADX INFO: renamed from: e */
    public int f8653e;

    /* JADX INFO: renamed from: f */
    public String f8654f;

    /* JADX INFO: renamed from: v */
    public String f8655v;

    /* JADX INFO: renamed from: w */
    public long f8656w;

    /* JADX INFO: renamed from: x */
    public final long f8657x;

    /* JADX INFO: renamed from: y */
    public final long f8658y;

    /* JADX INFO: renamed from: z */
    public List f8659z;

    public jr5(gu5 gu5Var, long j, long j2, String str) {
        super(gu5Var);
        this.f8649F = 0L;
        this.f8650G = null;
        this.f8657x = j;
        this.f8658y = j2;
        this.f8645B = str;
    }

    @Override // p000.wq5
    /* JADX INFO: renamed from: R */
    public final boolean mo93R() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026e A[Catch: NameNotFoundException -> 0x0276, TRY_LEAVE, TryCatch #4 {NameNotFoundException -> 0x0276, blocks: (B:98:0x0268, B:100:0x026e), top: B:131:0x0268 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x0271 A[PHI: r5 r37
  0x0271: PHI (r5v16 int) = (r5v15 int), (r5v17 int) binds: [B:104:0x0276, B:99:0x026c] A[DONT_GENERATE, DONT_INLINE]
  0x0271: PHI (r37v2 boolean) = (r37v1 boolean), (r37v4 boolean) binds: [B:104:0x0276, B:99:0x026c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:108:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:109:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:112:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:116:0x0301  */
    /* JADX WARN: Code duplicated, block: B:122:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x025f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0108  */
    /* JADX WARN: Code duplicated, block: B:37:0x010d  */
    /* JADX WARN: Code duplicated, block: B:39:0x011d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0134  */
    /* JADX WARN: Code duplicated, block: B:44:0x0138  */
    /* JADX WARN: Code duplicated, block: B:57:0x018a  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:77:0x0205  */
    /* JADX WARN: Code duplicated, block: B:78:0x0208  */
    /* JADX WARN: Code duplicated, block: B:87:0x022f  */
    /* JADX WARN: Code duplicated, block: B:91:0x023c  */
    /* JADX WARN: Code duplicated, block: B:92:0x023e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0259  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: S */
    public final t56 m6577S(String str) {
        String str2;
        long j;
        boolean z;
        long j2;
        boolean zM4325f;
        boolean z2;
        boolean z3;
        String str3;
        Class<?> clsLoadClass;
        Object objInvoke;
        long jM11090a;
        long jMin;
        Boolean boolM3632b0;
        boolean z4;
        boolean z5;
        boolean z6;
        String str4;
        Boolean boolM3632b1;
        boolean zBooleanValue;
        gu5 gu5Var;
        String strM6579U;
        boolean z7;
        int i;
        int i2;
        long j3;
        ApplicationInfo applicationInfoM11531a;
        sq5 sq5Var;
        int iM6258l0;
        long jM6300m0;
        mo1242N();
        String strM6579U2 = m6579U();
        String strM6580V = m6580V();
        m11056P();
        String str5 = this.f8652d;
        m11056P();
        long j4 = this.f8653e;
        m11056P();
        lh0.m7228k(this.f8654f);
        String str6 = this.f8654f;
        gu5 gu5Var2 = (gu5) this.f19021a;
        fh5 fh5Var = gu5Var2.f6168d;
        cs5 cs5Var = gu5Var2.f6170f;
        fh5 fh5Var2 = gu5Var2.f6168d;
        Context context = gu5Var2.f6165a;
        j46 j46Var = gu5Var2.f6173x;
        bt5 bt5Var = gu5Var2.f6169e;
        fh5Var.m3625U();
        m11056P();
        mo1242N();
        long j5 = this.f8656w;
        if (j5 == 0) {
            gu5.m4321k(j46Var);
            gu5 gu5Var3 = (gu5) j46Var.f19021a;
            String packageName = context.getPackageName();
            j46Var.mo1242N();
            lh0.m7225h(packageName);
            PackageManager packageManager = context.getPackageManager();
            z = false;
            MessageDigest messageDigestM6255h0 = j46.m6255h0();
            long jM6256i0 = -1;
            if (messageDigestM6255h0 == null) {
                cs5 cs5Var2 = gu5Var3.f6170f;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3248f.m12035a("Could not get MD5 instance");
                str2 = str5;
                j = j4;
            } else {
                if (packageManager != null) {
                    try {
                        if (j46Var.m6307x0(context, packageName)) {
                            str2 = str5;
                            j = j4;
                            jM6256i0 = 0;
                        } else {
                            str2 = str5;
                            try {
                                j = j4;
                                try {
                                    Signature[] signatureArr = cy4.m2831a(context).m11532b(64, gu5Var3.f6165a.getPackageName()).signatures;
                                    if (signatureArr == null || signatureArr.length <= 0) {
                                        cs5 cs5Var3 = gu5Var3.f6170f;
                                        gu5.m4323m(cs5Var3);
                                        cs5Var3.f3251x.m12035a("Could not get signatures");
                                    } else {
                                        jM6256i0 = j46.m6256i0(messageDigestM6255h0.digest(signatureArr[0].toByteArray()));
                                    }
                                } catch (PackageManager.NameNotFoundException e) {
                                    e = e;
                                    cs5 cs5Var4 = gu5Var3.f6170f;
                                    gu5.m4323m(cs5Var4);
                                    cs5Var4.f3248f.m12036b(e, "Package name not found");
                                    j2 = 0;
                                }
                            } catch (PackageManager.NameNotFoundException e2) {
                                e = e2;
                                j = j4;
                                cs5 cs5Var5 = gu5Var3.f6170f;
                                gu5.m4323m(cs5Var5);
                                cs5Var5.f3248f.m12036b(e, "Package name not found");
                                j2 = 0;
                                this.f8656w = j2;
                                zM4325f = gu5Var2.m4325f();
                                gu5.m4321k(bt5Var);
                                z2 = !bt5Var.f1736G;
                                mo1242N();
                                if (gu5Var2.m4325f()) {
                                    if (fh5Var2.m3630Z(null, tq5.f16352H0)) {
                                        gu5.m4323m(cs5Var);
                                        cs5Var.f3244C.m12035a("Disabled IID for tests.");
                                        z3 = zM4325f;
                                        str3 = null;
                                    } else {
                                        try {
                                            clsLoadClass = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                                            if (clsLoadClass == null) {
                                                z3 = zM4325f;
                                            } else {
                                                z3 = zM4325f;
                                                try {
                                                    Object[] objArr = {context};
                                                    str3 = null;
                                                    objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, objArr);
                                                    if (objInvoke != null) {
                                                        try {
                                                            str3 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                                                        } catch (Exception unused) {
                                                            gu5.m4323m(cs5Var);
                                                            cs5Var.f3253z.m12035a("Failed to retrieve Firebase Instance Id");
                                                            str3 = null;
                                                        }
                                                    }
                                                } catch (Exception unused2) {
                                                    gu5.m4323m(cs5Var);
                                                    cs5Var.f3252y.m12035a("Failed to obtain Firebase Analytics instance");
                                                }
                                            }
                                        } catch (ClassNotFoundException unused3) {
                                        }
                                        str3 = null;
                                    }
                                } else {
                                    z3 = zM4325f;
                                    str3 = null;
                                }
                                gu5.m4321k(bt5Var);
                                jM11090a = bt5Var.f1747f.m11090a();
                                long j6 = j2;
                                jMin = gu5Var2.f6163S;
                                if (jM11090a != 0) {
                                    jMin = Math.min(jMin, jM11090a);
                                }
                                m11056P();
                                int i3 = this.f8646C;
                                boolM3632b0 = fh5Var2.m3632b0("google_analytics_adid_collection_enabled");
                                if (boolM3632b0 != null) {
                                    z4 = true;
                                } else {
                                    z4 = true;
                                }
                                gu5.m4321k(bt5Var);
                                bt5Var.mo1242N();
                                long j7 = jMin;
                                boolean z8 = bt5Var.m1640S().getBoolean("deferred_analytics_collection", z);
                                if (fh5Var2.m3635e0("google_analytics_default_allow_ad_personalization_signals", true) != pv5.GRANTED) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                Boolean boolValueOf = Boolean.valueOf(z5);
                                List list = this.f8659z;
                                String strM10745g = bt5Var.m1643V().m10745g();
                                if (this.f8644A == null) {
                                    gu5.m4321k(j46Var);
                                    this.f8644A = j46Var.m6273M0();
                                }
                                String str7 = this.f8644A;
                                if (bt5Var.m1643V().m10746i(tv5.ANALYTICS_STORAGE)) {
                                    mo1242N();
                                    if (this.f8649F == 0) {
                                        z6 = z2;
                                    } else {
                                        gu5Var2.f6175z.getClass();
                                        long jCurrentTimeMillis = System.currentTimeMillis() - this.f8649F;
                                        z6 = z2;
                                        if (this.f8648E != null) {
                                            m6578T();
                                        }
                                    }
                                    if (this.f8648E == null) {
                                        m6578T();
                                    }
                                    str4 = this.f8648E;
                                } else {
                                    z6 = z2;
                                    str4 = null;
                                }
                                boolM3632b1 = fh5Var2.m3632b0("google_analytics_sgtm_upload_enabled");
                                if (boolM3632b1 == null) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = boolM3632b1.booleanValue();
                                }
                                gu5.m4321k(j46Var);
                                gu5Var = (gu5) j46Var.f19021a;
                                String str8 = str4;
                                strM6579U = m6579U();
                                boolean z9 = zBooleanValue;
                                if (gu5Var.f6165a.getPackageManager() == null) {
                                    z7 = z4;
                                    j3 = 0;
                                } else {
                                    try {
                                        z7 = z4;
                                        i = 0;
                                        try {
                                            applicationInfoM11531a = cy4.m2831a(gu5Var.f6165a).m11531a(0, strM6579U);
                                            if (applicationInfoM11531a != null) {
                                                i2 = applicationInfoM11531a.targetSdkVersion;
                                            } else {
                                                i2 = i;
                                            }
                                        } catch (PackageManager.NameNotFoundException unused4) {
                                            cs5 cs5Var6 = gu5Var.f6170f;
                                            gu5.m4323m(cs5Var6);
                                            cs5Var6.f3242A.m12036b(strM6579U, "PackageManager failed to find running app: app_id");
                                        }
                                    } catch (PackageManager.NameNotFoundException unused5) {
                                        z7 = z4;
                                        i = 0;
                                    }
                                    j3 = i2;
                                }
                                gu5.m4321k(bt5Var);
                                int i4 = bt5Var.m1643V().f17898b;
                                gu5.m4321k(bt5Var);
                                bt5Var.mo1242N();
                                String str9 = ik5.m4953b(bt5Var.m1640S().getString("dma_consent_settings", null)).f7283b;
                                ze5.m11973a();
                                sq5Var = tq5.f16368P0;
                                if (fh5Var2.m3630Z(null, sq5Var)) {
                                    gu5.m4321k(j46Var);
                                    iM6258l0 = j46.m6258l0();
                                } else {
                                    iM6258l0 = 0;
                                }
                                ze5.m11973a();
                                if (fh5Var2.m3630Z(null, sq5Var)) {
                                    gu5.m4321k(j46Var);
                                    jM6300m0 = j46Var.m6300m0();
                                } else {
                                    jM6300m0 = 0;
                                }
                                String str10 = fh5Var2.f5057c;
                                String strValueOf = String.valueOf(vv5.m10742h(fh5Var2.m3635e0("google_analytics_default_allow_ad_personalization_signals", true)));
                                long j8 = j3;
                                long j9 = gu5Var2.f6163S;
                                gu5.m4320j(gu5Var2.f6154J);
                                return new t56(strM6579U2, strM6580V, str2, j, str6, 161000L, j6, str, z3, z6, str3, j7, i3, z7, z8, boolValueOf, this.f8657x, list, strM10745g, str7, str8, z9, j8, i4, str9, iM6258l0, jM6300m0, str10, strValueOf, j9, vc4.m10658k(gu5Var2.f6154J.m7352T()), fh5Var2.m3630Z(null, tq5.f16403e1) ? gu5Var2.f6164T : 0L);
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e3) {
                        e = e3;
                        str2 = str5;
                    }
                } else {
                    str2 = str5;
                    j = j4;
                }
                j2 = 0;
                this.f8656w = j2;
            }
            j2 = jM6256i0;
            this.f8656w = j2;
        } else {
            str2 = str5;
            j = j4;
            z = false;
            j2 = j5;
        }
        zM4325f = gu5Var2.m4325f();
        gu5.m4321k(bt5Var);
        z2 = !bt5Var.f1736G;
        mo1242N();
        if (gu5Var2.m4325f()) {
            z3 = zM4325f;
            str3 = null;
        } else {
            if (fh5Var2.m3630Z(null, tq5.f16352H0)) {
                gu5.m4323m(cs5Var);
                cs5Var.f3244C.m12035a("Disabled IID for tests.");
                z3 = zM4325f;
                str3 = null;
            } else {
                clsLoadClass = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                if (clsLoadClass == null) {
                    z3 = zM4325f;
                } else {
                    z3 = zM4325f;
                    Object[] objArr2 = {context};
                    str3 = null;
                    objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, objArr2);
                    if (objInvoke != null) {
                        str3 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                    }
                }
                str3 = null;
            }
        }
        gu5.m4321k(bt5Var);
        jM11090a = bt5Var.f1747f.m11090a();
        long j10 = j2;
        jMin = gu5Var2.f6163S;
        if (jM11090a != 0) {
            jMin = Math.min(jMin, jM11090a);
        }
        m11056P();
        int i5 = this.f8646C;
        boolM3632b0 = fh5Var2.m3632b0("google_analytics_adid_collection_enabled");
        if (boolM3632b0 != null || boolM3632b0.booleanValue()) {
            z4 = true;
        } else {
            z4 = z;
        }
        gu5.m4321k(bt5Var);
        bt5Var.mo1242N();
        long j11 = jMin;
        boolean z10 = bt5Var.m1640S().getBoolean("deferred_analytics_collection", z);
        if (fh5Var2.m3635e0("google_analytics_default_allow_ad_personalization_signals", true) != pv5.GRANTED) {
            z5 = true;
        } else {
            z5 = false;
        }
        Boolean boolValueOf2 = Boolean.valueOf(z5);
        List list2 = this.f8659z;
        String strM10745g2 = bt5Var.m1643V().m10745g();
        if (this.f8644A == null) {
            gu5.m4321k(j46Var);
            this.f8644A = j46Var.m6273M0();
        }
        String str11 = this.f8644A;
        if (bt5Var.m1643V().m10746i(tv5.ANALYTICS_STORAGE)) {
            z6 = z2;
            str4 = null;
        } else {
            mo1242N();
            if (this.f8649F == 0) {
                z6 = z2;
            } else {
                gu5Var2.f6175z.getClass();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f8649F;
                z6 = z2;
                if (this.f8648E != null && jCurrentTimeMillis2 > 86400000 && this.f8650G == null) {
                    m6578T();
                }
            }
            if (this.f8648E == null) {
                m6578T();
            }
            str4 = this.f8648E;
        }
        boolM3632b1 = fh5Var2.m3632b0("google_analytics_sgtm_upload_enabled");
        if (boolM3632b1 == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = boolM3632b1.booleanValue();
        }
        gu5.m4321k(j46Var);
        gu5Var = (gu5) j46Var.f19021a;
        String str12 = str4;
        strM6579U = m6579U();
        boolean z11 = zBooleanValue;
        if (gu5Var.f6165a.getPackageManager() == null) {
            z7 = z4;
            j3 = 0;
        } else {
            z7 = z4;
            i = 0;
            applicationInfoM11531a = cy4.m2831a(gu5Var.f6165a).m11531a(0, strM6579U);
            if (applicationInfoM11531a != null) {
                i2 = applicationInfoM11531a.targetSdkVersion;
            } else {
                i2 = i;
            }
            j3 = i2;
        }
        gu5.m4321k(bt5Var);
        int i6 = bt5Var.m1643V().f17898b;
        gu5.m4321k(bt5Var);
        bt5Var.mo1242N();
        String str13 = ik5.m4953b(bt5Var.m1640S().getString("dma_consent_settings", null)).f7283b;
        ze5.m11973a();
        sq5Var = tq5.f16368P0;
        if (fh5Var2.m3630Z(null, sq5Var)) {
            gu5.m4321k(j46Var);
            iM6258l0 = j46.m6258l0();
        } else {
            iM6258l0 = 0;
        }
        ze5.m11973a();
        if (fh5Var2.m3630Z(null, sq5Var)) {
            gu5.m4321k(j46Var);
            jM6300m0 = j46Var.m6300m0();
        } else {
            jM6300m0 = 0;
        }
        String str14 = fh5Var2.f5057c;
        String strValueOf2 = String.valueOf(vv5.m10742h(fh5Var2.m3635e0("google_analytics_default_allow_ad_personalization_signals", true)));
        long j12 = j3;
        long j13 = gu5Var2.f6163S;
        gu5.m4320j(gu5Var2.f6154J);
        return new t56(strM6579U2, strM6580V, str2, j, str6, 161000L, j10, str, z3, z6, str3, j11, i5, z7, z10, boolValueOf2, this.f8657x, list2, strM10745g2, str11, str12, z11, j12, i6, str13, iM6258l0, jM6300m0, str14, strValueOf2, j13, vc4.m10658k(gu5Var2.f6154J.m7352T()), fh5Var2.m3630Z(null, tq5.f16403e1) ? gu5Var2.f6164T : 0L);
    }

    /* JADX INFO: renamed from: T */
    public final void m6578T() {
        String str;
        mo1242N();
        gu5 gu5Var = (gu5) this.f19021a;
        bt5 bt5Var = gu5Var.f6169e;
        cs5 cs5Var = gu5Var.f6170f;
        gu5.m4321k(bt5Var);
        if (bt5Var.m1643V().m10746i(tv5.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            j46 j46Var = gu5Var.f6173x;
            gu5.m4321k(j46Var);
            j46Var.m6275O0().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            gu5.m4323m(cs5Var);
            cs5Var.f3243B.m12035a("Analytics Storage consent is not granted");
            str = null;
        }
        gu5.m4323m(cs5Var);
        cs5Var.f3243B.m12035a("Resetting session stitching token to ".concat(str == null ? "null" : "not null"));
        this.f8648E = str;
        gu5Var.f6175z.getClass();
        this.f8649F = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: U */
    public final String m6579U() {
        m11056P();
        lh0.m7228k(this.f8651c);
        return this.f8651c;
    }

    /* JADX INFO: renamed from: V */
    public final String m6580V() {
        mo1242N();
        m11056P();
        lh0.m7228k(this.f8647D);
        return this.f8647D;
    }
}
