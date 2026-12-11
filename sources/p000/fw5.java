package p000;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fw5 extends xj5 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f5433e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ zx5 f5434f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw5(zx5 zx5Var, nv5 nv5Var, int i) {
        super(nv5Var);
        this.f5433e = i;
        switch (i) {
            case 1:
                Objects.requireNonNull(zx5Var);
                this.f5434f = zx5Var;
                super(nv5Var);
                break;
            case 2:
                Objects.requireNonNull(zx5Var);
                this.f5434f = zx5Var;
                super(nv5Var);
                break;
            case 3:
                this.f5434f = zx5Var;
                super(nv5Var);
                break;
            default:
                Objects.requireNonNull(zx5Var);
                this.f5434f = zx5Var;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:49:0x0145  */
    /* JADX WARN: Code duplicated, block: B:51:0x0156  */
    /* JADX WARN: Code duplicated, block: B:57:0x0172  */
    /* JADX WARN: Code duplicated, block: B:58:0x0175  */
    /* JADX WARN: Code duplicated, block: B:61:0x0179  */
    /* JADX WARN: Code duplicated, block: B:63:0x0183  */
    /* JADX WARN: Code duplicated, block: B:66:0x0197  */
    /* JADX WARN: Code duplicated, block: B:67:0x019a  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:71:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:82:0x0288 A[Catch: IllegalArgumentException -> 0x028f, MalformedURLException -> 0x0291, TryCatch #5 {IllegalArgumentException -> 0x028f, MalformedURLException -> 0x0291, blocks: (B:80:0x0240, B:82:0x0288, B:87:0x0293, B:89:0x0299, B:91:0x02a1, B:92:0x02a7, B:93:0x02ab), top: B:116:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0299 A[Catch: IllegalArgumentException -> 0x028f, MalformedURLException -> 0x0291, TryCatch #5 {IllegalArgumentException -> 0x028f, MalformedURLException -> 0x0291, blocks: (B:80:0x0240, B:82:0x0288, B:87:0x0293, B:89:0x0299, B:91:0x02a1, B:92:0x02a7, B:93:0x02ab), top: B:116:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x02a1 A[Catch: IllegalArgumentException -> 0x028f, MalformedURLException -> 0x0291, TryCatch #5 {IllegalArgumentException -> 0x028f, MalformedURLException -> 0x0291, blocks: (B:80:0x0240, B:82:0x0288, B:87:0x0293, B:89:0x0299, B:91:0x02a1, B:92:0x02a7, B:93:0x02ab), top: B:116:0x0240 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x02c5  */
    @Override // p000.xj5
    /* JADX INFO: renamed from: a */
    public final void mo3971a() {
        Pair pair;
        NetworkInfo activeNetworkInfo;
        a16 a16VarM4331p;
        gu5 gu5Var;
        zq5 zq5Var;
        ni5 ni5VarMo5759E;
        Bundle bundle;
        String str;
        Boolean bool;
        int iOrdinal;
        int i;
        String str2;
        String string;
        gu5 gu5Var2;
        URL url;
        String strConcat;
        int i2 = this.f5433e;
        int i3 = 0;
        zx5 zx5Var = this.f5434f;
        switch (i2) {
            case 0:
                zx5 zx5Var2 = ((gu5) zx5Var.f19021a).f6146B;
                gu5.m4322l(zx5Var2);
                new Thread(new ew5(zx5Var2, i3)).start();
                break;
            case 1:
                zx5Var.m12116n0();
                break;
            case 2:
                zx5Var.m12097U();
                break;
            default:
                gu5 gu5Var3 = (gu5) zx5Var.f19021a;
                bt5 bt5Var = gu5Var3.f6169e;
                cs5 cs5Var = gu5Var3.f6170f;
                au5 au5Var = gu5Var3.f6171v;
                gu5.m4323m(au5Var);
                au5Var.mo1242N();
                iy5 iy5Var = gu5Var3.f6148D;
                gu5.m4323m(iy5Var);
                gu5 gu5Var4 = (gu5) iy5Var.f19021a;
                gu5.m4323m(iy5Var);
                String strM6579U = gu5Var3.m4333r().m6579U();
                Boolean boolM3632b0 = gu5Var3.f6168d.m3632b0("google_analytics_adid_collection_enabled");
                if (boolM3632b0 == null || boolM3632b0.booleanValue()) {
                    gu5.m4321k(bt5Var);
                    gu5 gu5Var5 = (gu5) bt5Var.f19021a;
                    bt5Var.mo1242N();
                    if (bt5Var.m1643V().m10746i(tv5.AD_STORAGE)) {
                        gu5Var5.f6175z.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        String str3 = bt5Var.f1749w;
                        if (str3 == null || jElapsedRealtime >= bt5Var.f1751y) {
                            bt5Var.f1751y = gu5Var5.f6168d.m3627W(strM6579U, tq5.f16392b) + jElapsedRealtime;
                            try {
                                C1469g7 c1469g7M4436a = C1511h7.m4436a(gu5Var5.f6165a);
                                bt5Var.f1749w = "";
                                String str4 = c1469g7M4436a.f5666c;
                                if (str4 != null) {
                                    bt5Var.f1749w = str4;
                                }
                                bt5Var.f1750x = c1469g7M4436a.f5665b;
                            } catch (Exception e) {
                                cs5 cs5Var2 = gu5Var5.f6170f;
                                gu5.m4323m(cs5Var2);
                                cs5Var2.f3243B.m12036b(e, "Unable to get advertising id");
                                bt5Var.f1749w = "";
                            }
                            pair = new Pair(bt5Var.f1749w, Boolean.valueOf(bt5Var.f1750x));
                        } else {
                            pair = new Pair(str3, Boolean.valueOf(bt5Var.f1750x));
                        }
                    } else {
                        pair = new Pair("", Boolean.FALSE);
                    }
                    if (!((Boolean) pair.second).booleanValue() && !TextUtils.isEmpty((CharSequence) pair.first)) {
                        gu5.m4323m(iy5Var);
                        iy5Var.m7308Q();
                        ConnectivityManager connectivityManager = (ConnectivityManager) gu5Var4.f6165a.getSystemService("connectivity");
                        if (connectivityManager != null) {
                            try {
                                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                            } catch (SecurityException unused) {
                                activeNetworkInfo = null;
                            }
                        } else {
                            activeNetworkInfo = null;
                        }
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            StringBuilder sb = new StringBuilder();
                            a16 a16VarM4331p2 = gu5Var3.m4331p();
                            a16VarM4331p2.mo1242N();
                            a16VarM4331p2.m11056P();
                            if (!a16VarM4331p2.m97V()) {
                                zx5 zx5Var3 = gu5Var3.f6146B;
                                gu5.m4322l(zx5Var3);
                                gu5 gu5Var6 = (gu5) zx5Var3.f19021a;
                                zx5Var3.mo1242N();
                                a16VarM4331p = gu5Var6.m4331p();
                                gu5Var = (gu5) a16VarM4331p.f19021a;
                                a16VarM4331p.mo1242N();
                                a16VarM4331p.m11056P();
                                zq5Var = a16VarM4331p.f29d;
                                if (zq5Var == null) {
                                    a16VarM4331p.m96U();
                                    cs5 cs5Var3 = gu5Var.f6170f;
                                    gu5.m4323m(cs5Var3);
                                    cs5Var3.f3243B.m12035a("Failed to get consents; not connected to service yet.");
                                } else {
                                    try {
                                        ni5VarMo5759E = zq5Var.mo5759E(a16VarM4331p.m106e0(false));
                                        a16VarM4331p.m103b0();
                                    } catch (RemoteException e2) {
                                        cs5 cs5Var4 = gu5Var.f6170f;
                                        gu5.m4323m(cs5Var4);
                                        cs5Var4.f3248f.m12036b(e2, "Failed to get consents; remote exception");
                                        ni5VarMo5759E = null;
                                    }
                                    if (ni5VarMo5759E != null) {
                                        bundle = ni5VarMo5759E.f11180a;
                                    } else {
                                        bundle = null;
                                    }
                                    if (bundle == null) {
                                        i = gu5Var3.f6161Q;
                                        gu5Var3.f6161Q = i + 1;
                                        i3 = i < 10 ? 1 : 0;
                                        gu5.m4323m(cs5Var);
                                        zr5 zr5Var = cs5Var.f3243B;
                                        StringBuilder sb2 = new StringBuilder(69);
                                        sb2.append("Failed to retrieve DMA consent from the service, ");
                                        if (i < 10) {
                                            str2 = "Retrying.";
                                        } else {
                                            str2 = "Skipping.";
                                        }
                                        zr5Var.m12036b(Integer.valueOf(gu5Var3.f6161Q), vc4.m10665r(sb2, str2, " retryCount"));
                                    } else {
                                        vv5 vv5VarM10738b = vv5.m10738b(100, bundle);
                                        sb.append("&gcs=");
                                        sb.append(vv5VarM10738b.m10744f());
                                        ik5 ik5VarM4954c = ik5.m4954c(100, bundle);
                                        str = ik5VarM4954c.f7285d;
                                        sb.append("&dma=");
                                        Boolean bool2 = ik5VarM4954c.f7284c;
                                        bool = Boolean.FALSE;
                                        sb.append(!Objects.equals(bool2, bool) ? 1 : 0);
                                        if (!TextUtils.isEmpty(str)) {
                                            sb.append("&dma_cps=");
                                            sb.append(str);
                                        }
                                        iOrdinal = vv5.m10740d(bundle.getString("ad_personalization")).ordinal();
                                        if (iOrdinal != 2) {
                                            if (iOrdinal != 3) {
                                                bool = null;
                                            } else {
                                                bool = Boolean.TRUE;
                                            }
                                        }
                                        int i4 = !Objects.equals(bool, Boolean.TRUE) ? 1 : 0;
                                        sb.append("&npa=");
                                        sb.append(i4);
                                        gu5.m4323m(cs5Var);
                                        cs5Var.f3244C.m12036b(sb, "Consent query parameters to Bow");
                                        j46 j46Var = gu5Var3.f6173x;
                                        gu5.m4321k(j46Var);
                                        ((gu5) gu5Var3.m4333r().f19021a).f6168d.m3625U();
                                        String str5 = (String) pair.first;
                                        long jM11090a = bt5Var.f1739J.m11090a() - 1;
                                        string = sb.toString();
                                        gu5Var2 = (gu5) j46Var.f19021a;
                                        try {
                                            lh0.m7225h(str5);
                                            lh0.m7225h(strM6579U);
                                            strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v161000." + j46Var.m6264A0()) + "&rdid=" + str5 + "&bundleid=" + strM6579U + "&retry=" + jM11090a;
                                            if (strM6579U.equals(gu5Var2.f6168d.m3623S("debug.deferred.deeplink"))) {
                                                strConcat = strConcat.concat("&ddl_test=1");
                                            }
                                            if (!string.isEmpty()) {
                                                if (string.charAt(0) != '&') {
                                                    strConcat = strConcat.concat("&");
                                                }
                                                strConcat = strConcat.concat(string);
                                            }
                                            url = new URL(strConcat);
                                        } catch (IllegalArgumentException e3) {
                                            e = e3;
                                            cs5 cs5Var5 = gu5Var2.f6170f;
                                            gu5.m4323m(cs5Var5);
                                            cs5Var5.f3248f.m12036b(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                                            url = null;
                                        } catch (MalformedURLException e4) {
                                            e = e4;
                                            cs5 cs5Var6 = gu5Var2.f6170f;
                                            gu5.m4323m(cs5Var6);
                                            cs5Var6.f3248f.m12036b(e.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                                            url = null;
                                        }
                                        if (url != null) {
                                            gu5.m4323m(iy5Var);
                                            m75 m75Var = new m75(gu5Var3, 8);
                                            iy5Var.m7308Q();
                                            au5 au5Var2 = gu5Var4.f6171v;
                                            gu5.m4323m(au5Var2);
                                            au5Var2.m1252a0(new js5(iy5Var, strM6579U, url, (byte[]) null, (HashMap) null, m75Var));
                                        }
                                    }
                                }
                                ni5VarMo5759E = null;
                                if (ni5VarMo5759E != null) {
                                    bundle = ni5VarMo5759E.f11180a;
                                } else {
                                    bundle = null;
                                }
                                if (bundle == null) {
                                    i = gu5Var3.f6161Q;
                                    gu5Var3.f6161Q = i + 1;
                                    if (i < 10) {
                                    }
                                    gu5.m4323m(cs5Var);
                                    zr5 zr5Var2 = cs5Var.f3243B;
                                    StringBuilder sb3 = new StringBuilder(69);
                                    sb3.append("Failed to retrieve DMA consent from the service, ");
                                    if (i < 10) {
                                        str2 = "Retrying.";
                                    } else {
                                        str2 = "Skipping.";
                                    }
                                    zr5Var2.m12036b(Integer.valueOf(gu5Var3.f6161Q), vc4.m10665r(sb3, str2, " retryCount"));
                                } else {
                                    vv5 vv5VarM10738b2 = vv5.m10738b(100, bundle);
                                    sb.append("&gcs=");
                                    sb.append(vv5VarM10738b2.m10744f());
                                    ik5 ik5VarM4954c2 = ik5.m4954c(100, bundle);
                                    str = ik5VarM4954c2.f7285d;
                                    sb.append("&dma=");
                                    Boolean bool3 = ik5VarM4954c2.f7284c;
                                    bool = Boolean.FALSE;
                                    sb.append(!Objects.equals(bool3, bool) ? 1 : 0);
                                    if (!TextUtils.isEmpty(str)) {
                                        sb.append("&dma_cps=");
                                        sb.append(str);
                                    }
                                    iOrdinal = vv5.m10740d(bundle.getString("ad_personalization")).ordinal();
                                    if (iOrdinal != 2) {
                                        if (iOrdinal != 3) {
                                            bool = null;
                                        } else {
                                            bool = Boolean.TRUE;
                                        }
                                    }
                                    int i5 = !Objects.equals(bool, Boolean.TRUE) ? 1 : 0;
                                    sb.append("&npa=");
                                    sb.append(i5);
                                    gu5.m4323m(cs5Var);
                                    cs5Var.f3244C.m12036b(sb, "Consent query parameters to Bow");
                                    j46 j46Var2 = gu5Var3.f6173x;
                                    gu5.m4321k(j46Var2);
                                    ((gu5) gu5Var3.m4333r().f19021a).f6168d.m3625U();
                                    String str6 = (String) pair.first;
                                    long jM11090a2 = bt5Var.f1739J.m11090a() - 1;
                                    string = sb.toString();
                                    gu5Var2 = (gu5) j46Var2.f19021a;
                                    lh0.m7225h(str6);
                                    lh0.m7225h(strM6579U);
                                    strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v161000." + j46Var2.m6264A0()) + "&rdid=" + str6 + "&bundleid=" + strM6579U + "&retry=" + jM11090a2;
                                    if (strM6579U.equals(gu5Var2.f6168d.m3623S("debug.deferred.deeplink"))) {
                                        strConcat = strConcat.concat("&ddl_test=1");
                                    }
                                    if (!string.isEmpty()) {
                                        if (string.charAt(0) != '&') {
                                            strConcat = strConcat.concat("&");
                                        }
                                        strConcat = strConcat.concat(string);
                                    }
                                    url = new URL(strConcat);
                                    if (url != null) {
                                        gu5.m4323m(iy5Var);
                                        m75 m75Var2 = new m75(gu5Var3, 8);
                                        iy5Var.m7308Q();
                                        au5 au5Var3 = gu5Var4.f6171v;
                                        gu5.m4323m(au5Var3);
                                        au5Var3.m1252a0(new js5(iy5Var, strM6579U, url, (byte[]) null, (HashMap) null, m75Var2));
                                    }
                                }
                                break;
                            } else {
                                j46 j46Var3 = ((gu5) a16VarM4331p2.f19021a).f6173x;
                                gu5.m4321k(j46Var3);
                                if (j46Var3.m6264A0() >= 234200) {
                                    zx5 zx5Var4 = gu5Var3.f6146B;
                                    gu5.m4322l(zx5Var4);
                                    gu5 gu5Var7 = (gu5) zx5Var4.f19021a;
                                    zx5Var4.mo1242N();
                                    a16VarM4331p = gu5Var7.m4331p();
                                    gu5Var = (gu5) a16VarM4331p.f19021a;
                                    a16VarM4331p.mo1242N();
                                    a16VarM4331p.m11056P();
                                    zq5Var = a16VarM4331p.f29d;
                                    if (zq5Var == null) {
                                        a16VarM4331p.m96U();
                                        cs5 cs5Var7 = gu5Var.f6170f;
                                        gu5.m4323m(cs5Var7);
                                        cs5Var7.f3243B.m12035a("Failed to get consents; not connected to service yet.");
                                    } else {
                                        ni5VarMo5759E = zq5Var.mo5759E(a16VarM4331p.m106e0(false));
                                        a16VarM4331p.m103b0();
                                        if (ni5VarMo5759E != null) {
                                            bundle = ni5VarMo5759E.f11180a;
                                        } else {
                                            bundle = null;
                                        }
                                        if (bundle == null) {
                                            i = gu5Var3.f6161Q;
                                            gu5Var3.f6161Q = i + 1;
                                            if (i < 10) {
                                            }
                                            gu5.m4323m(cs5Var);
                                            zr5 zr5Var3 = cs5Var.f3243B;
                                            StringBuilder sb4 = new StringBuilder(69);
                                            sb4.append("Failed to retrieve DMA consent from the service, ");
                                            if (i < 10) {
                                                str2 = "Retrying.";
                                            } else {
                                                str2 = "Skipping.";
                                            }
                                            zr5Var3.m12036b(Integer.valueOf(gu5Var3.f6161Q), vc4.m10665r(sb4, str2, " retryCount"));
                                        } else {
                                            vv5 vv5VarM10738b3 = vv5.m10738b(100, bundle);
                                            sb.append("&gcs=");
                                            sb.append(vv5VarM10738b3.m10744f());
                                            ik5 ik5VarM4954c3 = ik5.m4954c(100, bundle);
                                            str = ik5VarM4954c3.f7285d;
                                            sb.append("&dma=");
                                            Boolean bool4 = ik5VarM4954c3.f7284c;
                                            bool = Boolean.FALSE;
                                            sb.append(!Objects.equals(bool4, bool) ? 1 : 0);
                                            if (!TextUtils.isEmpty(str)) {
                                                sb.append("&dma_cps=");
                                                sb.append(str);
                                            }
                                            iOrdinal = vv5.m10740d(bundle.getString("ad_personalization")).ordinal();
                                            if (iOrdinal != 2) {
                                                if (iOrdinal != 3) {
                                                    bool = null;
                                                } else {
                                                    bool = Boolean.TRUE;
                                                }
                                            }
                                            int i6 = !Objects.equals(bool, Boolean.TRUE) ? 1 : 0;
                                            sb.append("&npa=");
                                            sb.append(i6);
                                            gu5.m4323m(cs5Var);
                                            cs5Var.f3244C.m12036b(sb, "Consent query parameters to Bow");
                                            j46 j46Var4 = gu5Var3.f6173x;
                                            gu5.m4321k(j46Var4);
                                            ((gu5) gu5Var3.m4333r().f19021a).f6168d.m3625U();
                                            String str7 = (String) pair.first;
                                            long jM11090a3 = bt5Var.f1739J.m11090a() - 1;
                                            string = sb.toString();
                                            gu5Var2 = (gu5) j46Var4.f19021a;
                                            lh0.m7225h(str7);
                                            lh0.m7225h(strM6579U);
                                            strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v161000." + j46Var4.m6264A0()) + "&rdid=" + str7 + "&bundleid=" + strM6579U + "&retry=" + jM11090a3;
                                            if (strM6579U.equals(gu5Var2.f6168d.m3623S("debug.deferred.deeplink"))) {
                                                strConcat = strConcat.concat("&ddl_test=1");
                                            }
                                            if (!string.isEmpty()) {
                                                if (string.charAt(0) != '&') {
                                                    strConcat = strConcat.concat("&");
                                                }
                                                strConcat = strConcat.concat(string);
                                            }
                                            url = new URL(strConcat);
                                            if (url != null) {
                                                gu5.m4323m(iy5Var);
                                                m75 m75Var3 = new m75(gu5Var3, 8);
                                                iy5Var.m7308Q();
                                                au5 au5Var4 = gu5Var4.f6171v;
                                                gu5.m4323m(au5Var4);
                                                au5Var4.m1252a0(new js5(iy5Var, strM6579U, url, (byte[]) null, (HashMap) null, m75Var3));
                                            }
                                        }
                                    }
                                    ni5VarMo5759E = null;
                                    if (ni5VarMo5759E != null) {
                                        bundle = ni5VarMo5759E.f11180a;
                                    } else {
                                        bundle = null;
                                    }
                                    if (bundle == null) {
                                        i = gu5Var3.f6161Q;
                                        gu5Var3.f6161Q = i + 1;
                                        if (i < 10) {
                                        }
                                        gu5.m4323m(cs5Var);
                                        zr5 zr5Var4 = cs5Var.f3243B;
                                        StringBuilder sb5 = new StringBuilder(69);
                                        sb5.append("Failed to retrieve DMA consent from the service, ");
                                        if (i < 10) {
                                            str2 = "Retrying.";
                                        } else {
                                            str2 = "Skipping.";
                                        }
                                        zr5Var4.m12036b(Integer.valueOf(gu5Var3.f6161Q), vc4.m10665r(sb5, str2, " retryCount"));
                                    } else {
                                        vv5 vv5VarM10738b4 = vv5.m10738b(100, bundle);
                                        sb.append("&gcs=");
                                        sb.append(vv5VarM10738b4.m10744f());
                                        ik5 ik5VarM4954c4 = ik5.m4954c(100, bundle);
                                        str = ik5VarM4954c4.f7285d;
                                        sb.append("&dma=");
                                        Boolean bool5 = ik5VarM4954c4.f7284c;
                                        bool = Boolean.FALSE;
                                        sb.append(!Objects.equals(bool5, bool) ? 1 : 0);
                                        if (!TextUtils.isEmpty(str)) {
                                            sb.append("&dma_cps=");
                                            sb.append(str);
                                        }
                                        iOrdinal = vv5.m10740d(bundle.getString("ad_personalization")).ordinal();
                                        if (iOrdinal != 2) {
                                            if (iOrdinal != 3) {
                                                bool = null;
                                            } else {
                                                bool = Boolean.TRUE;
                                            }
                                        }
                                        int i7 = !Objects.equals(bool, Boolean.TRUE) ? 1 : 0;
                                        sb.append("&npa=");
                                        sb.append(i7);
                                        gu5.m4323m(cs5Var);
                                        cs5Var.f3244C.m12036b(sb, "Consent query parameters to Bow");
                                        j46 j46Var5 = gu5Var3.f6173x;
                                        gu5.m4321k(j46Var5);
                                        ((gu5) gu5Var3.m4333r().f19021a).f6168d.m3625U();
                                        String str8 = (String) pair.first;
                                        long jM11090a4 = bt5Var.f1739J.m11090a() - 1;
                                        string = sb.toString();
                                        gu5Var2 = (gu5) j46Var5.f19021a;
                                        lh0.m7225h(str8);
                                        lh0.m7225h(strM6579U);
                                        strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v161000." + j46Var5.m6264A0()) + "&rdid=" + str8 + "&bundleid=" + strM6579U + "&retry=" + jM11090a4;
                                        if (strM6579U.equals(gu5Var2.f6168d.m3623S("debug.deferred.deeplink"))) {
                                            strConcat = strConcat.concat("&ddl_test=1");
                                        }
                                        if (!string.isEmpty()) {
                                            if (string.charAt(0) != '&') {
                                                strConcat = strConcat.concat("&");
                                            }
                                            strConcat = strConcat.concat(string);
                                        }
                                        url = new URL(strConcat);
                                        if (url != null) {
                                            gu5.m4323m(iy5Var);
                                            m75 m75Var4 = new m75(gu5Var3, 8);
                                            iy5Var.m7308Q();
                                            au5 au5Var5 = gu5Var4.f6171v;
                                            gu5.m4323m(au5Var5);
                                            au5Var5.m1252a0(new js5(iy5Var, strM6579U, url, (byte[]) null, (HashMap) null, m75Var4));
                                        }
                                    }
                                } else {
                                    j46 j46Var6 = gu5Var3.f6173x;
                                    gu5.m4321k(j46Var6);
                                    ((gu5) gu5Var3.m4333r().f19021a).f6168d.m3625U();
                                    String str9 = (String) pair.first;
                                    long jM11090a5 = bt5Var.f1739J.m11090a() - 1;
                                    string = sb.toString();
                                    gu5Var2 = (gu5) j46Var6.f19021a;
                                    lh0.m7225h(str9);
                                    lh0.m7225h(strM6579U);
                                    strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v161000." + j46Var6.m6264A0()) + "&rdid=" + str9 + "&bundleid=" + strM6579U + "&retry=" + jM11090a5;
                                    if (strM6579U.equals(gu5Var2.f6168d.m3623S("debug.deferred.deeplink"))) {
                                        strConcat = strConcat.concat("&ddl_test=1");
                                    }
                                    if (!string.isEmpty()) {
                                        if (string.charAt(0) != '&') {
                                            strConcat = strConcat.concat("&");
                                        }
                                        strConcat = strConcat.concat(string);
                                    }
                                    url = new URL(strConcat);
                                    if (url != null) {
                                        gu5.m4323m(iy5Var);
                                        m75 m75Var5 = new m75(gu5Var3, 8);
                                        iy5Var.m7308Q();
                                        au5 au5Var6 = gu5Var4.f6171v;
                                        gu5.m4323m(au5Var6);
                                        au5Var6.m1252a0(new js5(iy5Var, strM6579U, url, (byte[]) null, (HashMap) null, m75Var5));
                                    }
                                }
                            }
                        } else {
                            gu5.m4323m(cs5Var);
                            cs5Var.f3251x.m12035a("Network is not available for Deferred Deep Link request. Skipping");
                        }
                    } else {
                        gu5.m4323m(cs5Var);
                        cs5Var.f3244C.m12035a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
                    }
                } else {
                    gu5.m4323m(cs5Var);
                    cs5Var.f3244C.m12035a("ADID collection is disabled from Manifest. Skipping");
                }
                if (i3 != 0) {
                    zx5Var.f20819H.m11325b(2000L);
                }
                break;
        }
    }
}
