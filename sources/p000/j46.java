package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.common.PlaybackException;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.webkit.ProxyConfig;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j46 extends lv5 {

    /* JADX INFO: renamed from: x */
    public static final String[] f8158x = {"firebase_", "google_", "ga_"};

    /* JADX INFO: renamed from: y */
    public static final String[] f8159y = {"_err"};

    /* JADX INFO: renamed from: c */
    public SecureRandom f8160c;

    /* JADX INFO: renamed from: d */
    public final AtomicLong f8161d;

    /* JADX INFO: renamed from: e */
    public int f8162e;

    /* JADX INFO: renamed from: f */
    public ii2 f8163f;

    /* JADX INFO: renamed from: v */
    public Boolean f8164v;

    /* JADX INFO: renamed from: w */
    public Integer f8165w;

    public j46(gu5 gu5Var) {
        super(gu5Var);
        this.f8165w = null;
        this.f8161d = new AtomicLong(0L);
    }

    /* JADX INFO: renamed from: J0 */
    public static ArrayList m6247J0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kd5 kd5Var = (kd5) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", kd5Var.f9119a);
            bundle.putString(TtmlNode.ATTR_TTS_ORIGIN, kd5Var.f9120b);
            bundle.putLong("creation_timestamp", kd5Var.f9122d);
            bundle.putString("name", kd5Var.f9121c.f4816b);
            Object objM3542i = kd5Var.f9121c.m3542i();
            lh0.m7228k(objM3542i);
            w95.m10910E(bundle, objM3542i);
            bundle.putBoolean("active", kd5Var.f9123e);
            String str = kd5Var.f9124f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            rk5 rk5Var = kd5Var.f9125v;
            if (rk5Var != null) {
                bundle.putString("timed_out_event_name", rk5Var.f14853a);
                pk5 pk5Var = rk5Var.f14854b;
                if (pk5Var != null) {
                    bundle.putBundle("timed_out_event_params", pk5Var.m8914l());
                }
            }
            bundle.putLong("trigger_timeout", kd5Var.f9126w);
            rk5 rk5Var2 = kd5Var.f9127x;
            if (rk5Var2 != null) {
                bundle.putString("triggered_event_name", rk5Var2.f14853a);
                pk5 pk5Var2 = rk5Var2.f14854b;
                if (pk5Var2 != null) {
                    bundle.putBundle("triggered_event_params", pk5Var2.m8914l());
                }
            }
            bundle.putLong("triggered_timestamp", kd5Var.f9121c.f4817c);
            bundle.putLong("time_to_live", kd5Var.f9128y);
            rk5 rk5Var3 = kd5Var.f9129z;
            if (rk5Var3 != null) {
                bundle.putString("expired_event_name", rk5Var3.f14853a);
                pk5 pk5Var3 = rk5Var3.f14854b;
                if (pk5Var3 != null) {
                    bundle.putBundle("expired_event_params", pk5Var3.m8914l());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K0 */
    public static boolean m6248K0(Context context) {
        ActivityInfo receiverInfo;
        lh0.m7228k(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: L0 */
    public static void m6249L0(oy5 oy5Var, Bundle bundle, boolean z) {
        if (bundle != null && oy5Var != null) {
            if (!bundle.containsKey("_sc") || z) {
                String str = oy5Var.f13026a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = oy5Var.f13027b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", oy5Var.f13028c);
                return;
            }
            z = false;
        }
        if (bundle != null && oy5Var == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    /* JADX INFO: renamed from: P0 */
    public static boolean m6250P0(String str) {
        lh0.m7225h(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    /* JADX INFO: renamed from: R0 */
    public static boolean m6251R0(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        if ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) {
            return true;
        }
        if (TextUtils.isEmpty(stringExtra)) {
            return false;
        }
        try {
            String host = new URL(stringExtra).getHost();
            if (TextUtils.isEmpty(host)) {
                return false;
            }
            return host.matches("^(www\\.)?google(\\.com?)?(\\.[a-z]{2}t?)?$");
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: V */
    public static String m6252V(int i, String str, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i) {
            return str;
        }
        if (z) {
            return str.substring(0, str.offsetByCodePoints(0, i)).concat("...");
        }
        return null;
    }

    /* JADX INFO: renamed from: b1 */
    public static boolean m6253b1(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    /* JADX INFO: renamed from: g0 */
    public static void m6254g0(l95 l95Var, String str, int i, String str2, String str3, int i2) {
        Bundle bundle = new Bundle();
        m6259n0(i, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i == 6 || i == 7 || i == 2) {
            bundle.putLong("_el", i2);
        }
        l95Var.m7113b(str, "_err", bundle);
    }

    /* JADX INFO: renamed from: h0 */
    public static MessageDigest m6255h0() {
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i0 */
    public static long m6256i0(byte[] bArr) {
        lh0.m7228k(bArr);
        int length = bArr.length;
        int i = 0;
        lh0.m7230m(length > 0);
        long j = 0;
        for (int i2 = length - 1; i2 >= 0 && i2 >= bArr.length - 8; i2--) {
            j += (((long) bArr[i2]) & 255) << i;
            i += 8;
        }
        return j;
    }

    /* JADX INFO: renamed from: j0 */
    public static boolean m6257j0(Context context) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService"), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: l0 */
    public static int m6258l0() {
        if (Build.VERSION.SDK_INT < 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
            return 0;
        }
        return SdkExtensions.getExtensionVersion(PlaybackException.CUSTOM_ERROR_CODE_BASE);
    }

    /* JADX INFO: renamed from: n0 */
    public static final boolean m6259n0(int i, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i);
        return true;
    }

    /* JADX INFO: renamed from: q0 */
    public static boolean m6260q0(String str, String[] strArr) {
        lh0.m7228k(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r0 */
    public static final boolean m6261r0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals(ProxyConfig.MATCH_ALL_SCHEMES) || Arrays.asList(str.split(",")).contains(str2);
    }

    /* JADX INFO: renamed from: t0 */
    public static boolean m6262t0(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    /* JADX INFO: renamed from: y0 */
    public static byte[] m6263y0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: A0 */
    public final int m6264A0() {
        if (this.f8165w == null) {
            gu5 gu5Var = (gu5) this.f19021a;
            de1 de1Var = de1.f3609b;
            Context context = gu5Var.f6165a;
            de1Var.getClass();
            int i = oe1.f11779e;
            int i2 = 0;
            try {
                i2 = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            }
            this.f8165w = Integer.valueOf(i2 / 1000);
        }
        return this.f8165w.intValue();
    }

    /* JADX INFO: renamed from: B0 */
    public final void m6265B0(Bundle bundle, long j) {
        long j2 = bundle.getLong("_et");
        if (j2 != 0) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12036b(Long.valueOf(j2), "Params already contained engagement");
        } else {
            j2 = 0;
        }
        bundle.putLong("_et", j + j2);
    }

    /* JADX INFO: renamed from: C0 */
    public final void m6266C0(String str, tm5 tm5Var) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            tm5Var.mo7538J(bundle);
        } catch (RemoteException e) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12036b(e, "Error returning string value to wrapper");
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m6267D0(tm5 tm5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            tm5Var.mo7538J(bundle);
        } catch (RemoteException e) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12036b(e, "Error returning long value to wrapper");
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m6268E0(tm5 tm5Var, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i);
        try {
            tm5Var.mo7538J(bundle);
        } catch (RemoteException e) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12036b(e, "Error returning int value to wrapper");
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m6269F0(tm5 tm5Var, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            tm5Var.mo7538J(bundle);
        } catch (RemoteException e) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12036b(e, "Error returning byte array to wrapper");
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final void m6270G0(tm5 tm5Var, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            tm5Var.mo7538J(bundle);
        } catch (RemoteException e) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12036b(e, "Error returning boolean value to wrapper");
        }
    }

    /* JADX INFO: renamed from: H0 */
    public final void m6271H0(tm5 tm5Var, Bundle bundle) {
        try {
            tm5Var.mo7538J(bundle);
        } catch (RemoteException e) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12036b(e, "Error returning bundle value to wrapper");
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final void m6272I0(tm5 tm5Var, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            tm5Var.mo7538J(bundle);
        } catch (RemoteException e) {
            cs5 cs5Var = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12036b(e, "Error returning bundle list to wrapper");
        }
    }

    /* JADX INFO: renamed from: M0 */
    public final String m6273M0() {
        byte[] bArr = new byte[16];
        m6275O0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* JADX INFO: renamed from: N0 */
    public final long m6274N0() {
        long andIncrement;
        long j;
        AtomicLong atomicLong = this.f8161d;
        if (atomicLong.get() != 0) {
            AtomicLong atomicLong2 = this.f8161d;
            synchronized (atomicLong2) {
                atomicLong2.compareAndSet(-1L, 1L);
                andIncrement = atomicLong2.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long jNanoTime = System.nanoTime();
            ((gu5) this.f19021a).f6175z.getClass();
            long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
            int i = this.f8162e + 1;
            this.f8162e = i;
            j = jNextLong + ((long) i);
        }
        return j;
    }

    /* JADX INFO: renamed from: O0 */
    public final SecureRandom m6275O0() {
        mo1242N();
        if (this.f8160c == null) {
            this.f8160c = new SecureRandom();
        }
        return this.f8160c;
    }

    @Override // p000.lv5
    /* JADX INFO: renamed from: P */
    public final boolean mo1243P() {
        return true;
    }

    /* JADX INFO: renamed from: Q0 */
    public final Bundle m6276Q0(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        gu5 gu5Var = (gu5) this.f19021a;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    queryParameter2 = uri.getQueryParameter("utm_campaign");
                    queryParameter3 = uri.getQueryParameter("utm_source");
                    queryParameter4 = uri.getQueryParameter("utm_medium");
                    queryParameter5 = uri.getQueryParameter("gclid");
                    queryParameter6 = uri.getQueryParameter("gbraid");
                    queryParameter7 = uri.getQueryParameter("utm_id");
                    queryParameter8 = uri.getQueryParameter("dclid");
                    queryParameter9 = uri.getQueryParameter("srsltid");
                    queryParameter = uri.getQueryParameter("sfmc_id");
                } else {
                    queryParameter = null;
                    queryParameter2 = null;
                    queryParameter3 = null;
                    queryParameter4 = null;
                    queryParameter5 = null;
                    queryParameter6 = null;
                    queryParameter7 = null;
                    queryParameter8 = null;
                    queryParameter9 = null;
                }
                if (!TextUtils.isEmpty(queryParameter2) || !TextUtils.isEmpty(queryParameter3) || !TextUtils.isEmpty(queryParameter4) || !TextUtils.isEmpty(queryParameter5) || !TextUtils.isEmpty(queryParameter6) || !TextUtils.isEmpty(queryParameter7) || !TextUtils.isEmpty(queryParameter8) || !TextUtils.isEmpty(queryParameter9) || !TextUtils.isEmpty(queryParameter)) {
                    Bundle bundle = new Bundle();
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        bundle.putString("campaign", queryParameter2);
                    }
                    if (!TextUtils.isEmpty(queryParameter3)) {
                        bundle.putString("source", queryParameter3);
                    }
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        bundle.putString("medium", queryParameter4);
                    }
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        bundle.putString("gclid", queryParameter5);
                    }
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        bundle.putString("gbraid", queryParameter6);
                    }
                    String queryParameter10 = uri.getQueryParameter("gad_source");
                    if (!TextUtils.isEmpty(queryParameter10)) {
                        bundle.putString("gad_source", queryParameter10);
                    }
                    String queryParameter11 = uri.getQueryParameter("utm_term");
                    if (!TextUtils.isEmpty(queryParameter11)) {
                        bundle.putString("term", queryParameter11);
                    }
                    String queryParameter12 = uri.getQueryParameter("utm_content");
                    if (!TextUtils.isEmpty(queryParameter12)) {
                        bundle.putString("content", queryParameter12);
                    }
                    String queryParameter13 = uri.getQueryParameter("aclid");
                    if (!TextUtils.isEmpty(queryParameter13)) {
                        bundle.putString("aclid", queryParameter13);
                    }
                    String queryParameter14 = uri.getQueryParameter("cp1");
                    if (!TextUtils.isEmpty(queryParameter14)) {
                        bundle.putString("cp1", queryParameter14);
                    }
                    String queryParameter15 = uri.getQueryParameter("anid");
                    if (!TextUtils.isEmpty(queryParameter15)) {
                        bundle.putString("anid", queryParameter15);
                    }
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        bundle.putString("campaign_id", queryParameter7);
                    }
                    if (!TextUtils.isEmpty(queryParameter8)) {
                        bundle.putString("dclid", queryParameter8);
                    }
                    String queryParameter16 = uri.getQueryParameter("utm_source_platform");
                    if (!TextUtils.isEmpty(queryParameter16)) {
                        bundle.putString("source_platform", queryParameter16);
                    }
                    String queryParameter17 = uri.getQueryParameter("utm_creative_format");
                    if (!TextUtils.isEmpty(queryParameter17)) {
                        bundle.putString("creative_format", queryParameter17);
                    }
                    String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
                    if (!TextUtils.isEmpty(queryParameter18)) {
                        bundle.putString("marketing_tactic", queryParameter18);
                    }
                    if (!TextUtils.isEmpty(queryParameter9)) {
                        bundle.putString("srsltid", queryParameter9);
                    }
                    if (!TextUtils.isEmpty(queryParameter)) {
                        bundle.putString("sfmc_id", queryParameter);
                    }
                    for (String str : uri.getQueryParameterNames()) {
                        if (str.startsWith("gad_")) {
                            String queryParameter19 = uri.getQueryParameter(str);
                            if (!TextUtils.isEmpty(queryParameter19)) {
                                bundle.putString(str, queryParameter19);
                            }
                        }
                    }
                    if (gu5Var.f6168d.m3630Z(null, tq5.f16391a1)) {
                        String string = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).build().toString();
                        gu5Var.f6168d.getClass();
                        int iMax = Math.max(500, 256);
                        if (string.length() > iMax) {
                            string = m6252V(iMax - 3, string, true);
                        }
                        if (!TextUtils.isEmpty(string)) {
                            bundle.putString("deep_link_url", string);
                        }
                    }
                    return bundle;
                }
            } catch (UnsupportedOperationException e) {
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3251x.m12036b(e, "Install referrer url isn't a hierarchical URI");
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m6277S(String str, String str2, int i, Object obj) {
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
            return false;
        }
        String string = obj.toString();
        if (string.codePointCount(0, string.length()) <= i) {
            return true;
        }
        cs5 cs5Var = ((gu5) this.f19021a).f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3253z.m12038d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(string.length()));
        return false;
    }

    /* JADX INFO: renamed from: S0 */
    public final boolean m6278S0(String str, String str2) {
        gu5 gu5Var = (gu5) this.f19021a;
        if (str2 == null) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3250w.m12036b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3250w.m12036b(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            cs5 cs5Var3 = gu5Var.f6170f;
            gu5.m4323m(cs5Var3);
            cs5Var3.f3250w.m12037c(str, str2, "Name must start with a letter. Type, name");
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                cs5 cs5Var4 = gu5Var.f6170f;
                gu5.m4323m(cs5Var4);
                cs5Var4.f3250w.m12037c(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    /* JADX INFO: renamed from: T */
    public final void m6279T(String str, String str2, Bundle bundle, List list, boolean z) {
        int iM6291Z0;
        int iM6284W;
        list = list;
        if (bundle == null) {
            return;
        }
        gu5 gu5Var = (gu5) this.f19021a;
        fh5 fh5Var = gu5Var.f6168d;
        cs5 cs5Var = gu5Var.f6170f;
        sr5 sr5Var = gu5Var.f6174y;
        j46 j46Var = ((gu5) fh5Var.f19021a).f6173x;
        gu5.m4321k(j46Var);
        int i = true != j46Var.m6308z0(231100000) ? 0 : 35;
        int i2 = 0;
        boolean z2 = false;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str3)) {
                iM6291Z0 = !z ? m6291Z0(str3) : 0;
                if (iM6291Z0 == 0) {
                    iM6291Z0 = m6293a1(str3);
                }
            } else {
                iM6291Z0 = 0;
            }
            if (iM6291Z0 != 0) {
                m6295c0(bundle, iM6291Z0, str3, iM6291Z0 == 3 ? str3 : null);
                bundle.remove(str3);
            } else {
                if (m6253b1(bundle.get(str3))) {
                    gu5.m4323m(cs5Var);
                    cs5Var.f3253z.m12038d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str, str2, str3);
                    iM6284W = 22;
                } else {
                    iM6284W = m6284W(str, str3, bundle.get(str3), bundle, list, z, false);
                }
                if (iM6284W != 0 && !"_ev".equals(str3)) {
                    m6295c0(bundle, iM6284W, str3, bundle.get(str3));
                    bundle.remove(str3);
                } else if (m6250P0(str3) && !m6260q0(str3, ym4.f19848w)) {
                    i2++;
                    if (!m6308z0(231100000)) {
                        gu5.m4323m(cs5Var);
                        cs5Var.f3250w.m12037c(sr5Var.m9900a(str), sr5Var.m9904e(bundle), "Item array not supported on client's version of Google Play Services (Android Only)");
                        m6259n0(23, bundle);
                        bundle.remove(str3);
                    } else if (i2 > i) {
                        if (!z2) {
                            gu5.m4323m(cs5Var);
                            zr5 zr5Var = cs5Var.f3250w;
                            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 55);
                            sb.append("Item can't contain more than ");
                            sb.append(i);
                            sb.append(" item-scoped custom params");
                            zr5Var.m12037c(sr5Var.m9900a(str), sr5Var.m9904e(bundle), sb.toString());
                        }
                        m6259n0(28, bundle);
                        bundle.remove(str3);
                        z2 = true;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: T0 */
    public final boolean m6280T0(String str, String str2) {
        gu5 gu5Var = (gu5) this.f19021a;
        if (str2 == null) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3250w.m12036b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.length() == 0) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3250w.m12036b(str, "Name is required and can't be empty. Type");
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                cs5 cs5Var3 = gu5Var.f6170f;
                gu5.m4323m(cs5Var3);
                cs5Var3.f3250w.m12037c(str, str2, "Name must start with a letter or _ (underscore). Type, name");
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                cs5 cs5Var4 = gu5Var.f6170f;
                gu5.m4323m(cs5Var4);
                cs5Var4.f3250w.m12037c(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m6281U(String str) {
        gu5 gu5Var = (gu5) this.f19021a;
        if (TextUtils.isEmpty(str)) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3250w.m12035a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            return false;
        }
        lh0.m7228k(str);
        if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
            return true;
        }
        cs5 cs5Var2 = gu5Var.f6170f;
        gu5.m4323m(cs5Var2);
        cs5Var2.f3250w.m12036b(cs5.m2778W(str), "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
        return false;
    }

    /* JADX INFO: renamed from: U0 */
    public final boolean m6282U0(String str, String[] strArr, String[] strArr2, String str2) {
        gu5 gu5Var = (gu5) this.f19021a;
        if (str2 == null) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3250w.m12036b(str, "Name is required and can't be null. Type");
            return false;
        }
        for (int i = 0; i < 3; i++) {
            if (str2.startsWith(f8158x[i])) {
                cs5 cs5Var2 = gu5Var.f6170f;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3250w.m12037c(str, str2, "Name starts with reserved prefix. Type, name");
                return false;
            }
        }
        if (strArr == null || !m6260q0(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && m6260q0(str2, strArr2)) {
            return true;
        }
        cs5 cs5Var3 = gu5Var.f6170f;
        gu5.m4323m(cs5Var3);
        cs5Var3.f3250w.m12037c(str, str2, "Name is reserved. Type, name");
        return false;
    }

    /* JADX INFO: renamed from: V0 */
    public final boolean m6283V0(int i, String str, String str2) {
        gu5 gu5Var = (gu5) this.f19021a;
        if (str2 == null) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3250w.m12036b(str, "Name is required and can't be null. Type");
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i) {
            return true;
        }
        cs5 cs5Var2 = gu5Var.f6170f;
        gu5.m4323m(cs5Var2);
        cs5Var2.f3250w.m12038d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i), str2);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009c  */
    /* JADX INFO: renamed from: W */
    public final int m6284W(String str, String str2, Object obj, Bundle bundle, List list, boolean z, boolean z2) {
        int i;
        int size;
        gu5 gu5Var = (gu5) this.f19021a;
        mo1242N();
        int i2 = 0;
        if (!m6253b1(obj)) {
            i = 0;
        } else {
            if (!z2) {
                return 21;
            }
            if (!m6260q0(str2, ym4.f19847v)) {
                return 20;
            }
            a16 a16VarM4331p = gu5Var.m4331p();
            a16VarM4331p.mo1242N();
            a16VarM4331p.m11056P();
            if (a16VarM4331p.m97V()) {
                j46 j46Var = ((gu5) a16VarM4331p.f19021a).f6173x;
                gu5.m4321k(j46Var);
                if (j46Var.m6264A0() < 200900) {
                    return 25;
                }
            }
            boolean z3 = obj instanceof Parcelable[];
            if (z3) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i = 0;
            }
            if (size > 200) {
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3253z.m12038d("Parameter array is too long; discarded. Value kind, name, array length", "param", str2, Integer.valueOf(size));
                i = 17;
                if (z3) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str2, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str2, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
            } else {
                i = 0;
            }
        }
        int iMax = 500;
        if (m6262t0(str) || m6262t0(str2)) {
            gu5Var.f6168d.getClass();
            iMax = Math.max(500, 256);
        } else {
            gu5Var.f6168d.getClass();
        }
        if (!m6277S("param", str2, iMax, obj)) {
            if (!z2) {
                return 4;
            }
            if (obj instanceof Bundle) {
                m6279T(str, str2, (Bundle) obj, list, z);
                return i;
            }
            if (obj instanceof Parcelable[]) {
                Parcelable[] parcelableArr2 = (Parcelable[]) obj;
                int length = parcelableArr2.length;
                while (i2 < length) {
                    Parcelable parcelable = parcelableArr2[i2];
                    if (!(parcelable instanceof Bundle)) {
                        cs5 cs5Var2 = gu5Var.f6170f;
                        gu5.m4323m(cs5Var2);
                        cs5Var2.f3253z.m12037c(parcelable.getClass(), str2, "All Parcelable[] elements must be of type Bundle. Value type, name");
                        return 4;
                    }
                    m6279T(str, str2, (Bundle) parcelable, list, z);
                    i2++;
                }
            } else {
                if (!(obj instanceof ArrayList)) {
                    return 4;
                }
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    if (!(obj2 instanceof Bundle)) {
                        cs5 cs5Var3 = gu5Var.f6170f;
                        gu5.m4323m(cs5Var3);
                        cs5Var3.f3253z.m12037c(obj2 != null ? obj2.getClass() : "null", str2, "All ArrayList elements must be of type Bundle. Value type, name");
                        return 4;
                    }
                    m6279T(str, str2, (Bundle) obj2, list, z);
                    i2++;
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: W0 */
    public final int m6285W0(String str) {
        if (!m6280T0("event", str)) {
            return 2;
        }
        if (m6282U0("event", tx3.f16552g, ((gu5) this.f19021a).f6168d.m3630Z(null, tq5.f16406f1) ? tx3.f16554i : tx3.f16553h, str)) {
            return !m6283V0(40, "event", str) ? 2 : 0;
        }
        return 13;
    }

    /* JADX INFO: renamed from: X */
    public final Object m6286X(Object obj, String str) {
        gu5 gu5Var = (gu5) this.f19021a;
        int iMax = 500;
        if ("_ev".equals(str)) {
            gu5Var.f6168d.getClass();
            return m6301o0(Math.max(500, 256), obj, true, true);
        }
        if (m6262t0(str)) {
            gu5Var.f6168d.getClass();
            iMax = Math.max(500, 256);
        } else {
            gu5Var.f6168d.getClass();
        }
        return m6301o0(iMax, obj, false, true);
    }

    /* JADX INFO: renamed from: X0 */
    public final boolean m6287X0(String str) {
        return ((gu5) this.f19021a).f6168d.m3630Z(null, tq5.f16406f1) ? m6260q0(str, tx3.f16556k) : m6260q0(str, tx3.f16555j);
    }

    /* JADX INFO: renamed from: Y */
    public final Bundle m6288Y(String str, Bundle bundle, List list, boolean z) {
        int iM6291Z0;
        boolean zM6260q0 = m6260q0(str, tx3.f16558m);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        gu5 gu5Var = (gu5) this.f19021a;
        fh5 fh5Var = gu5Var.f6168d;
        sr5 sr5Var = gu5Var.f6174y;
        j46 j46Var = ((gu5) fh5Var.f19021a).f6173x;
        gu5.m4321k(j46Var);
        int i = j46Var.m6308z0(201500000) ? 100 : 25;
        int i2 = 0;
        boolean z2 = false;
        for (String str2 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str2)) {
                iM6291Z0 = !z ? m6291Z0(str2) : 0;
                if (iM6291Z0 == 0) {
                    iM6291Z0 = m6293a1(str2);
                }
            } else {
                iM6291Z0 = 0;
            }
            if (iM6291Z0 != 0) {
                m6295c0(bundle2, iM6291Z0, str2, iM6291Z0 == 3 ? str2 : null);
                bundle2.remove(str2);
            } else {
                int iM6284W = m6284W(str, str2, bundle.get(str2), bundle2, list, z, zM6260q0);
                if (iM6284W == 17) {
                    m6295c0(bundle2, 17, str2, Boolean.FALSE);
                } else if (iM6284W != 0 && !"_ev".equals(str2)) {
                    m6295c0(bundle2, iM6284W, iM6284W == 21 ? str : str2, bundle.get(str2));
                    bundle2.remove(str2);
                }
                if (m6250P0(str2)) {
                    i2++;
                    if (i2 > i) {
                        if (!z2) {
                            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 37);
                            sb.append("Event can't contain more than ");
                            sb.append(i);
                            sb.append(" params");
                            String string = sb.toString();
                            cs5 cs5Var = gu5Var.f6170f;
                            gu5.m4323m(cs5Var);
                            cs5Var.f3250w.m12037c(sr5Var.m9900a(str), sr5Var.m9904e(bundle), string);
                        }
                        m6259n0(5, bundle2);
                        bundle2.remove(str2);
                        z2 = true;
                    }
                }
            }
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: Y0 */
    public final int m6289Y0(String str) {
        if (!m6280T0("user property", str)) {
            return 6;
        }
        if (!m6282U0("user property", oq4.f12858h, null, str)) {
            return 15;
        }
        ((gu5) this.f19021a).getClass();
        return !m6283V0(24, "user property", str) ? 6 : 0;
    }

    /* JADX INFO: renamed from: Z */
    public final void m6290Z(es5 es5Var, int i) {
        Bundle bundle = es5Var.f4567e;
        int i2 = 0;
        boolean z = false;
        for (String str : new TreeSet(bundle.keySet())) {
            if (m6250P0(str) && (i2 = i2 + 1) > i) {
                if (!z) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 37);
                    sb.append("Event can't contain more than ");
                    sb.append(i);
                    sb.append(" params");
                    String string = sb.toString();
                    gu5 gu5Var = (gu5) this.f19021a;
                    cs5 cs5Var = gu5Var.f6170f;
                    sr5 sr5Var = gu5Var.f6174y;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3250w.m12037c(sr5Var.m9900a(es5Var.f4563a), sr5Var.m9904e(bundle), string);
                    m6259n0(5, bundle);
                }
                bundle.remove(str);
                z = true;
            }
        }
    }

    /* JADX INFO: renamed from: Z0 */
    public final int m6291Z0(String str) {
        if (!m6278S0("event param", str)) {
            return 3;
        }
        if (!m6282U0("event param", null, null, str)) {
            return 14;
        }
        ((gu5) this.f19021a).getClass();
        return !m6283V0(40, "event param", str) ? 3 : 0;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m6292a0(Parcelable[] parcelableArr, int i) {
        lh0.m7228k(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i2 = 0;
            boolean z = false;
            for (String str : new TreeSet(bundle.keySet())) {
                if (m6250P0(str) && !m6260q0(str, ym4.f19848w) && (i2 = i2 + 1) > i) {
                    if (!z) {
                        gu5 gu5Var = (gu5) this.f19021a;
                        cs5 cs5Var = gu5Var.f6170f;
                        sr5 sr5Var = gu5Var.f6174y;
                        gu5.m4323m(cs5Var);
                        zr5 zr5Var = cs5Var.f3250w;
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 60);
                        sb.append("Param can't contain more than ");
                        sb.append(i);
                        sb.append(" item-scoped custom parameters");
                        zr5Var.m12037c(sr5Var.m9901b(str), sr5Var.m9904e(bundle), sb.toString());
                    }
                    m6259n0(28, bundle);
                    bundle.remove(str);
                    z = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a1 */
    public final int m6293a1(String str) {
        if (!m6280T0("event param", str)) {
            return 3;
        }
        if (!m6282U0("event param", null, null, str)) {
            return 14;
        }
        ((gu5) this.f19021a).getClass();
        return !m6283V0(40, "event param", str) ? 3 : 0;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m6294b0(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                j46 j46Var = ((gu5) this.f19021a).f6173x;
                gu5.m4321k(j46Var);
                j46Var.m6298f0(bundle, str, bundle2.get(str));
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m6295c0(Bundle bundle, int i, String str, Object obj) {
        if (m6259n0(i, bundle)) {
            ((gu5) this.f19021a).getClass();
            bundle.putString("_ev", m6252V(40, str, true));
            if (obj != null) {
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final int m6296d0(Object obj, String str) {
        return "_ldl".equals(str) ? m6277S("user property referrer", str, m6302p0(str), obj) : m6277S("user property", str, m6302p0(str), obj) ? 0 : 7;
    }

    /* JADX INFO: renamed from: e0 */
    public final Object m6297e0(Object obj, String str) {
        return "_ldl".equals(str) ? m6301o0(m6302p0(str), obj, true, false) : m6301o0(m6302p0(str), obj, false, false);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m6298f0(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
            return;
        }
        if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            gu5 gu5Var = (gu5) this.f19021a;
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3253z.m12037c(gu5Var.f6174y.m9901b(str), simpleName, "Not putting event parameter. Invalid value type. name, type");
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final ki2 m6299k0() {
        gi2 hi2Var;
        Object objInvoke;
        if (this.f8163f == null) {
            Context context = ((gu5) this.f19021a).f6165a;
            ki2.Companion.getClass();
            context.getClass();
            gi2.Companion.getClass();
            StringBuilder sb = new StringBuilder("AdServicesInfo.version=");
            int i = Build.VERSION.SDK_INT;
            C2947w6 c2947w6 = C2947w6.f18075a;
            sb.append(i >= 33 ? c2947w6.m10843a() : 0);
            Log.d("MeasurementManager", sb.toString());
            if ((i >= 33 ? c2947w6.m10843a() : 0) >= 5) {
                hi2Var = new hi2(context, 1);
            } else {
                C2906v6 c2906v6 = C2906v6.f17482a;
                if (((i == 31 || i == 32) ? c2906v6.m10587a() : 0) >= 9) {
                    try {
                        objInvoke = new bk0(context, 2).invoke(context);
                    } catch (NoClassDefFoundError unused) {
                        StringBuilder sb2 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                        int i2 = Build.VERSION.SDK_INT;
                        sb2.append((i2 == 31 || i2 == 32) ? c2906v6.m10587a() : 0);
                        Log.d("MeasurementManager", sb2.toString());
                        objInvoke = null;
                    }
                    hi2Var = (gi2) objInvoke;
                } else {
                    hi2Var = null;
                }
            }
            this.f8163f = hi2Var != null ? new ii2(hi2Var) : null;
        }
        return this.f8163f;
    }

    /* JADX INFO: renamed from: m0 */
    public final long m6300m0() {
        long j;
        boolean zBooleanValue;
        Integer num;
        Object e;
        mo1242N();
        gu5 gu5Var = (gu5) this.f19021a;
        jr5 jr5VarM4333r = gu5Var.m4333r();
        cs5 cs5Var = gu5Var.f6170f;
        if (!m6261r0((String) tq5.f16432q0.m9898a(null), jr5VarM4333r.m6579U())) {
            return 0L;
        }
        if (Build.VERSION.SDK_INT < 30) {
            j = 4;
        } else if (SdkExtensions.getExtensionVersion(30) < 4) {
            j = 8;
        } else {
            j = m6258l0() < ((Integer) tq5.f16420k0.m9898a(null)).intValue() ? 16L : 0L;
        }
        if (!m6303s0("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j |= 2;
        }
        if (j == 0) {
            if (this.f8164v == null) {
                ki2 ki2VarM6299k0 = m6299k0();
                zBooleanValue = false;
                if (ki2VarM6299k0 != null) {
                    try {
                        num = (Integer) ki2VarM6299k0.mo4944a().get(10000L, TimeUnit.MILLISECONDS);
                        if (num != null) {
                            try {
                                if (num.intValue() == 1) {
                                    zBooleanValue = true;
                                }
                            } catch (InterruptedException e2) {
                                e = e2;
                                gu5.m4323m(cs5Var);
                                cs5Var.f3251x.m12036b(e, "Measurement manager api exception");
                                this.f8164v = Boolean.FALSE;
                            } catch (CancellationException e3) {
                                e = e3;
                                gu5.m4323m(cs5Var);
                                cs5Var.f3251x.m12036b(e, "Measurement manager api exception");
                                this.f8164v = Boolean.FALSE;
                            } catch (ExecutionException e4) {
                                e = e4;
                                gu5.m4323m(cs5Var);
                                cs5Var.f3251x.m12036b(e, "Measurement manager api exception");
                                this.f8164v = Boolean.FALSE;
                            } catch (TimeoutException e5) {
                                e = e5;
                                gu5.m4323m(cs5Var);
                                cs5Var.f3251x.m12036b(e, "Measurement manager api exception");
                                this.f8164v = Boolean.FALSE;
                            }
                        }
                        this.f8164v = Boolean.valueOf(zBooleanValue);
                    } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e6) {
                        num = null;
                        e = e6;
                    }
                    gu5.m4323m(cs5Var);
                    cs5Var.f3244C.m12036b(num, "Measurement manager api status result");
                    zBooleanValue = this.f8164v.booleanValue();
                }
            } else {
                zBooleanValue = this.f8164v.booleanValue();
            }
            if (!zBooleanValue) {
                j = 64;
            }
        }
        if (j == 0) {
            return 1L;
        }
        return j;
    }

    /* JADX INFO: renamed from: o0 */
    public final Object m6301o0(int i, Object obj, boolean z, boolean z2) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return m6252V(i, obj.toString(), z);
        }
        if (!z2) {
            return null;
        }
        if (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[])) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleM6305v0 = m6305v0((Bundle) parcelable);
                if (!bundleM6305v0.isEmpty()) {
                    arrayList.add(bundleM6305v0);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    /* JADX INFO: renamed from: p0 */
    public final int m6302p0(String str) {
        gu5 gu5Var = (gu5) this.f19021a;
        if ("_ldl".equals(str)) {
            gu5Var.getClass();
            return 2048;
        }
        if ("_id".equals(str)) {
            gu5Var.getClass();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            gu5Var.getClass();
            return 100;
        }
        gu5Var.getClass();
        return 36;
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m6303s0(String str) {
        mo1242N();
        gu5 gu5Var = (gu5) this.f19021a;
        if (cy4.m2831a(gu5Var.f6165a).f19476a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        cs5 cs5Var = gu5Var.f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3243B.m12036b(str, "Permission not granted");
        return false;
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m6304u0(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return ((gu5) this.f19021a).f6168d.m3623S("debug.firebase.analytics.app").equals(str);
    }

    /* JADX INFO: renamed from: v0 */
    public final Bundle m6305v0(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objM6286X = m6286X(bundle.get(str), str);
                if (objM6286X == null) {
                    gu5 gu5Var = (gu5) this.f19021a;
                    cs5 cs5Var = gu5Var.f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3253z.m12036b(gu5Var.f6174y.m9901b(str), "Param value can't be null");
                } else {
                    m6298f0(bundle2, str, objM6286X);
                }
            }
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: w0 */
    public final rk5 m6306w0(String str, Bundle bundle, String str2, long j, long j2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (m6285W0(str) != 0) {
            gu5 gu5Var = (gu5) this.f19021a;
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12036b(gu5Var.f6174y.m9902c(str), "Invalid conditional property event name");
            a73.m203n();
            return null;
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str2);
        Bundle bundleM6288Y = m6288Y(str, bundle2, Collections.singletonList("_o"), true);
        if (z) {
            bundleM6288Y = m6305v0(bundleM6288Y);
        }
        lh0.m7228k(bundleM6288Y);
        return new rk5(str, new pk5(bundleM6288Y), str2, j, j2);
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m6307x0(Context context, String str) {
        Signature[] signatureArr;
        gu5 gu5Var = (gu5) this.f19021a;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoM11532b = cy4.m2831a(context).m11532b(64, str);
            if (packageInfoM11532b == null || (signatureArr = packageInfoM11532b.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12036b(e, "Package name not found");
            return true;
        } catch (CertificateException e2) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12036b(e2, "Error obtaining certificate");
            return true;
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final boolean m6308z0(int i) {
        Boolean bool = ((gu5) this.f19021a).m4331p().f30e;
        if (m6264A0() < i / 1000) {
            return (bool == null || bool.booleanValue()) ? false : true;
        }
        return true;
    }
}
