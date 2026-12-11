package p000;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.common.util.concurrent.ListenableFuture;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zx5 extends wq5 {

    /* JADX INFO: renamed from: A */
    public fw5 f20812A;

    /* JADX INFO: renamed from: B */
    public PriorityQueue f20813B;

    /* JADX INFO: renamed from: C */
    public vv5 f20814C;

    /* JADX INFO: renamed from: D */
    public final AtomicLong f20815D;

    /* JADX INFO: renamed from: E */
    public long f20816E;

    /* JADX INFO: renamed from: F */
    public final v45 f20817F;

    /* JADX INFO: renamed from: G */
    public boolean f20818G;

    /* JADX INFO: renamed from: H */
    public fw5 f20819H;

    /* JADX INFO: renamed from: I */
    public ux5 f20820I;

    /* JADX INFO: renamed from: J */
    public fw5 f20821J;

    /* JADX INFO: renamed from: K */
    public final l95 f20822K;

    /* JADX INFO: renamed from: c */
    public rw0 f20823c;

    /* JADX INFO: renamed from: d */
    public wx4 f20824d;

    /* JADX INFO: renamed from: e */
    public final CopyOnWriteArraySet f20825e;

    /* JADX INFO: renamed from: f */
    public boolean f20826f;

    /* JADX INFO: renamed from: v */
    public final AtomicReference f20827v;

    /* JADX INFO: renamed from: w */
    public final Object f20828w;

    /* JADX INFO: renamed from: x */
    public boolean f20829x;

    /* JADX INFO: renamed from: y */
    public int f20830y;

    /* JADX INFO: renamed from: z */
    public fw5 f20831z;

    public zx5(gu5 gu5Var) {
        super(gu5Var);
        this.f20825e = new CopyOnWriteArraySet();
        this.f20828w = new Object();
        this.f20829x = false;
        this.f20830y = 1;
        this.f20818G = true;
        this.f20822K = new l95(this, 6);
        this.f20827v = new AtomicReference();
        this.f20814C = vv5.f17896c;
        this.f20816E = -1L;
        this.f20815D = new AtomicLong(0L);
        this.f20817F = new v45(gu5Var, 16);
    }

    @Override // p000.wq5
    /* JADX INFO: renamed from: R */
    public final boolean mo93R() {
        return false;
    }

    /* JADX INFO: renamed from: S */
    public final void m12095S(String str, String str2, Bundle bundle) {
        long jElapsedRealtime;
        gu5 gu5Var = (gu5) this.f19021a;
        gu5Var.f6175z.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (gu5Var.f6168d.m3630Z(null, tq5.f16403e1)) {
            gu5Var.f6175z.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jElapsedRealtime = 0;
        }
        m12096T(str, str2, bundle, true, true, jCurrentTimeMillis, jElapsedRealtime);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        if (r3 > 500) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a3, code lost:
    
        if (r5 > 500) goto L36;
     */
    /* JADX INFO: renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m12096T(java.lang.String r20, java.lang.String r21, android.os.Bundle r22, boolean r23, boolean r24, long r25, long r27) {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zx5.m12096T(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long, long):void");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0268  */
    /* JADX WARN: Code duplicated, block: B:102:0x026d  */
    /* JADX WARN: Code duplicated, block: B:105:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:107:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:110:0x0318  */
    /* JADX WARN: Code duplicated, block: B:112:0x0333  */
    /* JADX WARN: Code duplicated, block: B:115:0x0352  */
    /* JADX WARN: Code duplicated, block: B:117:0x0364  */
    /* JADX WARN: Code duplicated, block: B:120:0x036f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0372  */
    /* JADX WARN: Code duplicated, block: B:125:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:126:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:128:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:137:0x0414  */
    /* JADX WARN: Code duplicated, block: B:139:0x0434  */
    /* JADX WARN: Code duplicated, block: B:140:0x0447  */
    /* JADX WARN: Code duplicated, block: B:146:0x0460  */
    /* JADX WARN: Code duplicated, block: B:158:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:162:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:166:0x04da A[Catch: NumberFormatException -> 0x04df, TRY_LEAVE, TryCatch #3 {NumberFormatException -> 0x04df, blocks: (B:164:0x04ce, B:166:0x04da), top: B:198:0x04ce }] */
    /* JADX WARN: Code duplicated, block: B:168:0x04df  */
    /* JADX WARN: Code duplicated, block: B:174:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:180:0x0513  */
    /* JADX WARN: Code duplicated, block: B:183:0x0522  */
    /* JADX WARN: Code duplicated, block: B:185:0x0527  */
    /* JADX WARN: Code duplicated, block: B:188:0x0535  */
    /* JADX WARN: Code duplicated, block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:69:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:81:0x0201  */
    /* JADX WARN: Code duplicated, block: B:82:0x0204  */
    /* JADX WARN: Code duplicated, block: B:85:0x021b  */
    /* JADX WARN: Code duplicated, block: B:86:0x021e  */
    /* JADX WARN: Code duplicated, block: B:89:0x022c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0231  */
    /* JADX WARN: Code duplicated, block: B:93:0x0240  */
    /* JADX WARN: Code duplicated, block: B:94:0x0245  */
    /* JADX WARN: Code duplicated, block: B:97:0x0254  */
    /* JADX WARN: Code duplicated, block: B:98:0x0259  */
    /* JADX WARN: Instruction removed from duplicated block: B:126:0x03cc, please report this as an issue */
    /* JADX INFO: renamed from: U */
    public final void m12097U() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        mr1 mr1VarM7815a;
        mo4 it;
        i85 i85Var;
        gu5 gu5Var;
        boolean z;
        g26 g26Var;
        i85 i85Var2;
        i85 i85Var3;
        i85 i85Var4;
        i85 i85Var5;
        Object obj;
        boolean z2;
        Object obj2;
        boolean z3;
        Object obj3;
        Object obj4;
        Object obj5;
        int iZza;
        int iZza2;
        int iZza3;
        int iZza4;
        int i6;
        String str;
        String str2;
        int i7;
        String str3;
        int i8;
        String str4;
        String str5;
        String str6;
        zm3 zm3VarM7545a;
        String string;
        HashMap map;
        int i9;
        int i10;
        g26 g26Var2;
        String[] strArrSplit;
        String string2;
        String strM4008a;
        Bundle bundleM4009b;
        zx5 zx5Var;
        HashMap map2;
        String str7;
        Bundle bundleM4009b2;
        Bundle bundleM4009b3;
        String str8;
        HashMap map3;
        String str9;
        StringBuilder sb;
        int i11;
        int iM4010c;
        int i12;
        boolean zEquals;
        int i13;
        String str10;
        i85 i85Var6;
        mo1242N();
        gu5 gu5Var2 = (gu5) this.f19021a;
        cs5 cs5Var = gu5Var2.f6170f;
        cs5 cs5Var2 = gu5Var2.f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3243B.m12035a("Handle tcf update.");
        bt5 bt5Var = gu5Var2.f6169e;
        gu5.m4321k(bt5Var);
        SharedPreferences sharedPreferencesM1641T = bt5Var.m1641T();
        um3 um3Var = l26.f9624a;
        h85 h85Var = h85.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        i26 i26Var = i26.f6936a;
        h85 h85Var2 = h85.IAB_TCF_PURPOSE_SELECT_BASIC_ADS;
        i26 i26Var2 = i26.f6937b;
        h85 h85Var3 = h85.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
        h85 h85Var4 = h85.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
        h85 h85Var5 = h85.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
        zm3 zm3VarM12015f = zm3.m12015f(7, new Object[]{h85Var, i26Var, h85Var2, i26Var2, h85Var3, i26Var, h85Var4, i26Var, h85Var5, i26Var2, h85.IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS, i26Var2, h85.IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS, i26Var2}, null);
        int i14 = xr1.f19133c;
        s34 s34Var = new s34("CH");
        char[] cArr = new char[5];
        boolean zContains = sharedPreferencesM1641T.contains("IABTCF_TCString");
        try {
            i = sharedPreferencesM1641T.getInt("IABTCF_CmpSdkID", -1);
        } catch (ClassCastException unused) {
            i = -1;
        }
        try {
            try {
                try {
                    try {
                        i2 = sharedPreferencesM1641T.getInt("IABTCF_PolicyVersion", -1);
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            i85Var = i85.PURPOSE_RESTRICTION_UNDEFINED;
                            if (!zHasNext) {
                                break;
                            }
                            h85 h85Var6 = (h85) it.next();
                            boolean z4 = zContains;
                            int iZza5 = h85Var6.zza();
                            int i15 = i;
                            s34 s34Var2 = s34Var;
                            StringBuilder sb2 = new StringBuilder(String.valueOf(iZza5).length() + 28);
                            sb2.append("IABTCF_PublisherRestrictions");
                            sb2.append(iZza5);
                            String strM7052a = l26.m7052a(sharedPreferencesM1641T, sb2.toString());
                            if (TextUtils.isEmpty(strM7052a) || strM7052a.length() < 755) {
                                i85Var6 = i85Var;
                            } else {
                                int iDigit = Character.digit(strM7052a.charAt(754), 10);
                                i85Var6 = i85.PURPOSE_RESTRICTION_NOT_ALLOWED;
                                if (iDigit >= 0 && iDigit <= i85.values().length && iDigit != 0) {
                                    if (iDigit == 1) {
                                        i85Var = i85.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                                    } else if (iDigit == 2) {
                                        i85Var = i85.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                                    }
                                    i85Var6 = i85Var;
                                }
                            }
                            mr1VarM7815a.m7546b(h85Var6, i85Var6);
                            zContains = z4;
                            i = i15;
                            s34Var = s34Var2;
                        }
                    } catch (ClassCastException unused2) {
                        i2 = -1;
                    }
                    i5 = sharedPreferencesM1641T.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
                } catch (ClassCastException unused3) {
                    i5 = -1;
                }
                i3 = sharedPreferencesM1641T.getInt("IABTCF_gdprApplies", -1);
            } catch (ClassCastException unused4) {
                i3 = -1;
            }
            i4 = sharedPreferencesM1641T.getInt("IABTCF_PurposeOneTreatment", -1);
        } catch (ClassCastException unused5) {
            i4 = -1;
        }
        int i16 = i2;
        String strM7052a2 = l26.m7052a(sharedPreferencesM1641T, "IABTCF_PublisherCC");
        mr1VarM7815a = nr1.m7815a();
        it = zm3VarM12015f.keySet().iterator();
        boolean z5 = zContains;
        int i17 = i;
        s34 s34Var3 = s34Var;
        zm3 zm3VarM7545a2 = mr1VarM7815a.m7545a(true);
        String strM7052a3 = l26.m7052a(sharedPreferencesM1641T, "IABTCF_PurposeConsents");
        String strM7052a4 = l26.m7052a(sharedPreferencesM1641T, "IABTCF_VendorConsents");
        boolean z6 = !TextUtils.isEmpty(strM7052a4) && strM7052a4.length() >= 755 && strM7052a4.charAt(754) == '1';
        String strM7052a5 = l26.m7052a(sharedPreferencesM1641T, "IABTCF_PurposeLegitimateInterests");
        String strM7052a6 = l26.m7052a(sharedPreferencesM1641T, "IABTCF_VendorLegitimateInterests");
        if (!TextUtils.isEmpty(strM7052a6)) {
            gu5Var = gu5Var2;
            if (strM7052a6.length() >= 755 && strM7052a6.charAt(754) == '1') {
                z = true;
            }
            cArr[0] = '2';
            if (z5) {
                i85Var2 = (i85) zm3VarM7545a2.get(h85Var);
                i85Var3 = (i85) zm3VarM7545a2.get(h85Var3);
                i85Var4 = (i85) zm3VarM7545a2.get(h85Var4);
                i85Var5 = (i85) zm3VarM7545a2.get(h85Var5);
                mr1 mr1VarM7815a2 = nr1.m7815a();
                mr1VarM7815a2.m7546b("Version", "2");
                if (true != z6) {
                    obj = SessionDescription.SUPPORTED_SDP_VERSION;
                } else {
                    obj = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                }
                z2 = z6;
                mr1VarM7815a2.m7546b("VendorConsent", obj);
                if (true != z) {
                    obj2 = SessionDescription.SUPPORTED_SDP_VERSION;
                } else {
                    obj2 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                }
                z3 = z;
                mr1VarM7815a2.m7546b("VendorLegitimateInterest", obj2);
                if (i3 != 1) {
                    obj3 = SessionDescription.SUPPORTED_SDP_VERSION;
                } else {
                    obj3 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                }
                mr1VarM7815a2.m7546b("gdprApplies", obj3);
                if (i5 != 1) {
                    obj4 = SessionDescription.SUPPORTED_SDP_VERSION;
                } else {
                    obj4 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                }
                mr1VarM7815a2.m7546b("EnableAdvertiserConsentMode", obj4);
                mr1VarM7815a2.m7546b("PolicyVersion", String.valueOf(i16));
                mr1VarM7815a2.m7546b("CmpSdkID", String.valueOf(i17));
                if (i4 != 1) {
                    obj5 = SessionDescription.SUPPORTED_SDP_VERSION;
                } else {
                    obj5 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                }
                mr1VarM7815a2.m7546b("PurposeOneTreatment", obj5);
                mr1VarM7815a2.m7546b("PublisherCC", strM7052a2);
                if (i85Var2 != null) {
                    iZza = i85Var2.zza();
                } else {
                    iZza = i85Var.zza();
                }
                mr1VarM7815a2.m7546b("PublisherRestrictions1", String.valueOf(iZza));
                if (i85Var3 != null) {
                    iZza2 = i85Var3.zza();
                } else {
                    iZza2 = i85Var.zza();
                }
                mr1VarM7815a2.m7546b("PublisherRestrictions3", String.valueOf(iZza2));
                if (i85Var4 != null) {
                    iZza3 = i85Var4.zza();
                } else {
                    iZza3 = i85Var.zza();
                }
                mr1VarM7815a2.m7546b("PublisherRestrictions4", String.valueOf(iZza3));
                if (i85Var5 != null) {
                    iZza4 = i85Var5.zza();
                } else {
                    iZza4 = i85Var.zza();
                }
                mr1VarM7815a2.m7546b("PublisherRestrictions7", String.valueOf(iZza4));
                i6 = i3;
                mr1VarM7815a2.m7547c(zm3.m12015f(4, new Object[]{"Purpose1", l26.m7055d(h85Var, strM7052a3, strM7052a5), "Purpose3", l26.m7055d(h85Var3, strM7052a3, strM7052a5), "Purpose4", l26.m7055d(h85Var4, strM7052a3, strM7052a5), "Purpose7", l26.m7055d(h85Var5, strM7052a3, strM7052a5)}, null).entrySet());
                str = SessionDescription.SUPPORTED_SDP_VERSION;
                str2 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                i7 = i4;
                if (true != l26.m7053b(h85Var, zm3VarM12015f, zm3VarM7545a2, s34Var3, cArr, i5, i6, i7, strM7052a2, strM7052a3, strM7052a5, z2, z3)) {
                    str3 = str;
                } else {
                    str3 = str2;
                }
                i8 = i5;
                if (true != l26.m7053b(h85Var3, zm3VarM12015f, zm3VarM7545a2, s34Var3, cArr, i8, i6, i7, strM7052a2, strM7052a3, strM7052a5, z2, z3)) {
                    str4 = str;
                } else {
                    str4 = str2;
                }
                if (true != l26.m7053b(h85Var4, zm3VarM12015f, zm3VarM7545a2, s34Var3, cArr, i8, i6, i7, strM7052a2, strM7052a3, strM7052a5, z2, z3)) {
                    str5 = str;
                } else {
                    str5 = str2;
                }
                if (true != l26.m7053b(h85Var5, zm3VarM12015f, zm3VarM7545a2, s34Var3, cArr, i8, i6, i7, strM7052a2, strM7052a3, strM7052a5, z2, z3)) {
                    str6 = str;
                } else {
                    str6 = str2;
                }
                mr1VarM7815a2.m7547c(zm3.m12015f(5, new Object[]{"AuthorizePurpose1", str3, "AuthorizePurpose3", str4, "AuthorizePurpose4", str5, "AuthorizePurpose7", str6, "PurposeDiagnostics", new String(cArr)}, null).entrySet());
                zm3VarM7545a = mr1VarM7815a2.m7545a(true);
            } else {
                zm3VarM7545a = zm3.f20622v;
                str2 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                str = SessionDescription.SUPPORTED_SDP_VERSION;
            }
            g26Var = new g26(zm3VarM7545a);
            gu5.m4323m(cs5Var2);
            cs5Var2.f3244C.m12036b(g26Var, "Tcf preferences read");
            bt5Var.mo1242N();
            string = bt5Var.m1640S().getString("stored_tcf_param", "");
            map = new HashMap();
            if (TextUtils.isEmpty(string)) {
                g26Var2 = new g26(map);
                i10 = 2;
            } else {
                for (String str11 : string.split(";")) {
                    strArrSplit = str11.split("=");
                    if (strArrSplit.length < 2 && l26.f9624a.contains(strArrSplit[0])) {
                        map.put(strArrSplit[0], strArrSplit[1]);
                    }
                }
                i10 = 2;
                g26Var2 = new g26(map);
            }
            bt5Var.mo1242N();
            string2 = bt5Var.m1640S().getString("stored_tcf_param", "");
            strM4008a = g26Var.m4008a();
            if (strM4008a.equals(string2)) {
            }
            SharedPreferences.Editor editorEdit = bt5Var.m1640S().edit();
            editorEdit.putString("stored_tcf_param", strM4008a);
            editorEdit.apply();
            bundleM4009b = g26Var.m4009b();
            gu5.m4323m(cs5Var2);
            cs5Var2.f3244C.m12036b(bundleM4009b, "Consent generated from Tcf");
            if (bundleM4009b != Bundle.EMPTY) {
                gu5Var.f6175z.getClass();
                zx5Var = this;
                zx5Var.m12111i0(bundleM4009b, -30, System.currentTimeMillis());
            } else {
                zx5Var = this;
            }
            Bundle bundle = new Bundle();
            map2 = g26Var2.f5565a;
            if (map2.isEmpty() && ((String) map2.get("Version")) == null) {
                str7 = str2;
            } else {
                str7 = str;
            }
            bundleM4009b2 = g26Var.m4009b();
            bundleM4009b3 = g26Var2.m4009b();
            if (bundleM4009b2.size() != bundleM4009b3.size() && Objects.equals(bundleM4009b2.getString("ad_storage"), bundleM4009b3.getString("ad_storage")) && Objects.equals(bundleM4009b2.getString("ad_personalization"), bundleM4009b3.getString("ad_personalization")) && Objects.equals(bundleM4009b2.getString("ad_user_data"), bundleM4009b3.getString("ad_user_data"))) {
                str8 = str;
            } else {
                str8 = str2;
            }
            bundle.putString("_tcfm", str7.concat(str8));
            map3 = g26Var.f5565a;
            str9 = (String) map3.get("PurposeDiagnostics");
            if (TextUtils.isEmpty(str9)) {
                str9 = "200000";
            }
            bundle.putString("_tcfd2", str9);
            sb = new StringBuilder(str2);
            try {
                str10 = (String) map3.get("CmpSdkID");
                if (TextUtils.isEmpty(str10)) {
                    i11 = -1;
                } else {
                    i11 = Integer.parseInt(str10);
                }
            } catch (NumberFormatException unused6) {
            }
            if (i11 >= 0 || i11 > 4095) {
                sb.append("00");
            } else {
                sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i11 >> 6));
                sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i11 & 63));
            }
            iM4010c = g26Var.m4010c();
            if (iM4010c >= 0 || iM4010c > 63) {
                sb.append(str);
            } else {
                sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(iM4010c));
            }
            if (true != str2.equals(map3.get("gdprApplies"))) {
                i12 = 0;
            } else {
                i12 = i10;
            }
            zEquals = str2.equals(map3.get("EnableAdvertiserConsentMode"));
            i13 = i12 | 4;
            if (zEquals) {
                i13 = i12 | 12;
            }
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i13));
            bundle.putString("_tcfd", sb.toString());
            zx5Var.m12098V(TtmlNode.TEXT_EMPHASIS_AUTO, "_tcf", bundle);
        }
        gu5Var = gu5Var2;
        z = false;
        cArr[0] = '2';
        if (z5) {
            zm3VarM7545a = zm3.f20622v;
            str2 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            str = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            i85Var2 = (i85) zm3VarM7545a2.get(h85Var);
            i85Var3 = (i85) zm3VarM7545a2.get(h85Var3);
            i85Var4 = (i85) zm3VarM7545a2.get(h85Var4);
            i85Var5 = (i85) zm3VarM7545a2.get(h85Var5);
            mr1 mr1VarM7815a3 = nr1.m7815a();
            mr1VarM7815a3.m7546b("Version", "2");
            if (true != z6) {
                obj = SessionDescription.SUPPORTED_SDP_VERSION;
            } else {
                obj = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            }
            z2 = z6;
            mr1VarM7815a3.m7546b("VendorConsent", obj);
            if (true != z) {
                obj2 = SessionDescription.SUPPORTED_SDP_VERSION;
            } else {
                obj2 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            }
            z3 = z;
            mr1VarM7815a3.m7546b("VendorLegitimateInterest", obj2);
            if (i3 != 1) {
                obj3 = SessionDescription.SUPPORTED_SDP_VERSION;
            } else {
                obj3 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            }
            mr1VarM7815a3.m7546b("gdprApplies", obj3);
            if (i5 != 1) {
                obj4 = SessionDescription.SUPPORTED_SDP_VERSION;
            } else {
                obj4 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            }
            mr1VarM7815a3.m7546b("EnableAdvertiserConsentMode", obj4);
            mr1VarM7815a3.m7546b("PolicyVersion", String.valueOf(i16));
            mr1VarM7815a3.m7546b("CmpSdkID", String.valueOf(i17));
            if (i4 != 1) {
                obj5 = SessionDescription.SUPPORTED_SDP_VERSION;
            } else {
                obj5 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            }
            mr1VarM7815a3.m7546b("PurposeOneTreatment", obj5);
            mr1VarM7815a3.m7546b("PublisherCC", strM7052a2);
            if (i85Var2 != null) {
                iZza = i85Var2.zza();
            } else {
                iZza = i85Var.zza();
            }
            mr1VarM7815a3.m7546b("PublisherRestrictions1", String.valueOf(iZza));
            if (i85Var3 != null) {
                iZza2 = i85Var3.zza();
            } else {
                iZza2 = i85Var.zza();
            }
            mr1VarM7815a3.m7546b("PublisherRestrictions3", String.valueOf(iZza2));
            if (i85Var4 != null) {
                iZza3 = i85Var4.zza();
            } else {
                iZza3 = i85Var.zza();
            }
            mr1VarM7815a3.m7546b("PublisherRestrictions4", String.valueOf(iZza3));
            if (i85Var5 != null) {
                iZza4 = i85Var5.zza();
            } else {
                iZza4 = i85Var.zza();
            }
            mr1VarM7815a3.m7546b("PublisherRestrictions7", String.valueOf(iZza4));
            i6 = i3;
            mr1VarM7815a3.m7547c(zm3.m12015f(4, new Object[]{"Purpose1", l26.m7055d(h85Var, strM7052a3, strM7052a5), "Purpose3", l26.m7055d(h85Var3, strM7052a3, strM7052a5), "Purpose4", l26.m7055d(h85Var4, strM7052a3, strM7052a5), "Purpose7", l26.m7055d(h85Var5, strM7052a3, strM7052a5)}, null).entrySet());
            str = SessionDescription.SUPPORTED_SDP_VERSION;
            str2 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            i7 = i4;
            if (true != l26.m7053b(h85Var, zm3VarM12015f, zm3VarM7545a2, s34Var3, cArr, i5, i6, i7, strM7052a2, strM7052a3, strM7052a5, z2, z3)) {
                str3 = str;
            } else {
                str3 = str2;
            }
            i8 = i5;
            if (true != l26.m7053b(h85Var3, zm3VarM12015f, zm3VarM7545a2, s34Var3, cArr, i8, i6, i7, strM7052a2, strM7052a3, strM7052a5, z2, z3)) {
                str4 = str;
            } else {
                str4 = str2;
            }
            if (true != l26.m7053b(h85Var4, zm3VarM12015f, zm3VarM7545a2, s34Var3, cArr, i8, i6, i7, strM7052a2, strM7052a3, strM7052a5, z2, z3)) {
                str5 = str;
            } else {
                str5 = str2;
            }
            if (true != l26.m7053b(h85Var5, zm3VarM12015f, zm3VarM7545a2, s34Var3, cArr, i8, i6, i7, strM7052a2, strM7052a3, strM7052a5, z2, z3)) {
                str6 = str;
            } else {
                str6 = str2;
            }
            mr1VarM7815a3.m7547c(zm3.m12015f(5, new Object[]{"AuthorizePurpose1", str3, "AuthorizePurpose3", str4, "AuthorizePurpose4", str5, "AuthorizePurpose7", str6, "PurposeDiagnostics", new String(cArr)}, null).entrySet());
            zm3VarM7545a = mr1VarM7815a3.m7545a(true);
        }
        g26Var = new g26(zm3VarM7545a);
        gu5.m4323m(cs5Var2);
        cs5Var2.f3244C.m12036b(g26Var, "Tcf preferences read");
        bt5Var.mo1242N();
        string = bt5Var.m1640S().getString("stored_tcf_param", "");
        map = new HashMap();
        if (TextUtils.isEmpty(string)) {
            g26Var2 = new g26(map);
            i10 = 2;
        } else {
            while (i9 < r10) {
                strArrSplit = str11.split("=");
                if (strArrSplit.length < 2) {
                }
            }
            i10 = 2;
            g26Var2 = new g26(map);
        }
        bt5Var.mo1242N();
        string2 = bt5Var.m1640S().getString("stored_tcf_param", "");
        strM4008a = g26Var.m4008a();
        if (strM4008a.equals(string2)) {
            SharedPreferences.Editor editorEdit2 = bt5Var.m1640S().edit();
            editorEdit2.putString("stored_tcf_param", strM4008a);
            editorEdit2.apply();
            bundleM4009b = g26Var.m4009b();
            gu5.m4323m(cs5Var2);
            cs5Var2.f3244C.m12036b(bundleM4009b, "Consent generated from Tcf");
            if (bundleM4009b != Bundle.EMPTY) {
                gu5Var.f6175z.getClass();
                zx5Var = this;
                zx5Var.m12111i0(bundleM4009b, -30, System.currentTimeMillis());
            } else {
                zx5Var = this;
            }
            Bundle bundle2 = new Bundle();
            map2 = g26Var2.f5565a;
            if (map2.isEmpty()) {
                str7 = str;
            } else {
                str7 = str;
            }
            bundleM4009b2 = g26Var.m4009b();
            bundleM4009b3 = g26Var2.m4009b();
            if (bundleM4009b2.size() != bundleM4009b3.size()) {
                str8 = str2;
            } else {
                str8 = str;
            }
            bundle2.putString("_tcfm", str7.concat(str8));
            map3 = g26Var.f5565a;
            str9 = (String) map3.get("PurposeDiagnostics");
            if (TextUtils.isEmpty(str9)) {
                str9 = "200000";
            }
            bundle2.putString("_tcfd2", str9);
            sb = new StringBuilder(str2);
            str10 = (String) map3.get("CmpSdkID");
            if (TextUtils.isEmpty(str10)) {
                i11 = Integer.parseInt(str10);
            } else {
                i11 = -1;
            }
            if (i11 >= 0) {
                sb.append("00");
            } else {
                sb.append("00");
            }
            iM4010c = g26Var.m4010c();
            if (iM4010c >= 0) {
                sb.append(str);
            } else {
                sb.append(str);
            }
            if (true != str2.equals(map3.get("gdprApplies"))) {
                i12 = 0;
            } else {
                i12 = i10;
            }
            zEquals = str2.equals(map3.get("EnableAdvertiserConsentMode"));
            i13 = i12 | 4;
            if (zEquals) {
                i13 = i12 | 12;
            }
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i13));
            bundle2.putString("_tcfd", sb.toString());
            zx5Var.m12098V(TtmlNode.TEXT_EMPHASIS_AUTO, "_tcf", bundle2);
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m12098V(String str, String str2, Bundle bundle) {
        long jElapsedRealtime;
        mo1242N();
        gu5 gu5Var = (gu5) this.f19021a;
        gu5Var.f6175z.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (gu5Var.f6168d.m3630Z(null, tq5.f16403e1)) {
            gu5Var.f6175z.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jElapsedRealtime = 0;
        }
        m12099W(jCurrentTimeMillis, jElapsedRealtime, bundle, str, str2);
    }

    /* JADX INFO: renamed from: W */
    public final void m12099W(long j, long j2, Bundle bundle, String str, String str2) {
        mo1242N();
        boolean z = true;
        if (this.f20824d != null && !j46.m6262t0(str2)) {
            z = false;
        }
        m12100X(str, str2, j, j2, bundle, true, z, true);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x013a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0152  */
    /* JADX WARN: Code duplicated, block: B:61:0x0157  */
    /* JADX INFO: renamed from: X */
    public final void m12100X(String str, String str2, long j, long j2, Bundle bundle, boolean z, boolean z2, boolean z3) {
        String str3;
        bt5 bt5Var;
        l95 l95Var;
        boolean z4;
        zy5 zy5Var;
        long j3;
        boolean zM10123a;
        int i;
        f26 f26Var;
        long j4;
        int i2;
        long j5;
        f26 f26Var2;
        boolean zM8936V;
        ArrayList arrayList;
        Bundle[] bundleArr;
        int i3;
        int length;
        String str4 = str;
        lh0.m7225h(str4);
        lh0.m7228k(bundle);
        mo1242N();
        m11056P();
        gu5 gu5Var = (gu5) this.f19021a;
        boolean zM4325f = gu5Var.m4325f();
        f26 f26Var3 = gu5Var.f6172w;
        fh5 fh5Var = gu5Var.f6168d;
        Context context = gu5Var.f6165a;
        j46 j46Var = gu5Var.f6173x;
        cs5 cs5Var = gu5Var.f6170f;
        if (!zM4325f) {
            gu5.m4323m(cs5Var);
            cs5Var.f3243B.m12035a("Event not sent since app measurement is disabled");
            return;
        }
        List list = gu5Var.m4333r().f8659z;
        if (list != null && !list.contains(str2)) {
            gu5.m4323m(cs5Var);
            cs5Var.f3243B.m12037c(str2, str4, "Dropping non-safelisted event. event name, origin");
            return;
        }
        if (!this.f20826f) {
            this.f20826f = true;
            try {
                try {
                    (!gu5Var.f6166b ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, context.getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, context);
                } catch (Exception e) {
                    gu5.m4323m(cs5Var);
                    cs5Var.f3251x.m12036b(e, "Failed to invoke Tag Manager's initialize() method");
                }
            } catch (ClassNotFoundException unused) {
                gu5.m4323m(cs5Var);
                cs5Var.f3242A.m12035a("Tag Manager is not found and thus will not be used");
            }
        }
        sr5 sr5Var = gu5Var.f6174y;
        bt5 bt5Var2 = gu5Var.f6169e;
        jc4 jc4Var = gu5Var.f6175z;
        if (!fh5Var.m3630Z(null, tq5.f16388Z0) && "_cmp".equals(str2) && bundle.containsKey("gclid")) {
            String string = bundle.getString("gclid");
            jc4Var.getClass();
            str3 = null;
            m12102Z(System.currentTimeMillis(), string, TtmlNode.TEXT_EMPHASIS_AUTO, "_lgclid");
        } else {
            str3 = null;
        }
        if (!z || j46.f8159y[0].equals(str2)) {
            bt5Var = bt5Var2;
        } else {
            gu5.m4321k(j46Var);
            gu5.m4321k(bt5Var2);
            bt5Var = bt5Var2;
            j46Var.m6294b0(bundle, bt5Var.f1743N.m1703t());
        }
        l95 l95Var2 = this.f20822K;
        if (z3 || "_iap".equals(str2)) {
            l95Var = l95Var2;
        } else {
            gu5.m4321k(j46Var);
            int i4 = 2;
            if (j46Var.m6278S0("event", str2)) {
                l95Var = l95Var2;
                if (j46Var.m6282U0("event", tx3.f16552g, ((gu5) j46Var.f19021a).f6168d.m3630Z(str3, tq5.f16406f1) ? tx3.f16554i : tx3.f16553h, str2)) {
                    i3 = 40;
                    if (j46Var.m6283V0(40, "event", str2)) {
                        i4 = 0;
                    }
                } else {
                    i4 = 13;
                }
                if (i4 != 0) {
                    gu5.m4323m(cs5Var);
                    cs5Var.f3250w.m12036b(sr5Var.m9900a(str2), "Invalid public event name. Event will not be logged (FE)");
                    gu5.m4321k(j46Var);
                    String strM6252V = j46.m6252V(i3, str2, true);
                    if (str2 != null) {
                        length = str2.length();
                    } else {
                        length = 0;
                    }
                    j46.m6254g0(l95Var, null, i4, "_ev", strM6252V, length);
                    return;
                }
            } else {
                l95Var = l95Var2;
            }
            i3 = 40;
            if (i4 != 0) {
                gu5.m4323m(cs5Var);
                cs5Var.f3250w.m12036b(sr5Var.m9900a(str2), "Invalid public event name. Event will not be logged (FE)");
                gu5.m4321k(j46Var);
                String strM6252V2 = j46.m6252V(i3, str2, true);
                if (str2 != null) {
                    length = str2.length();
                } else {
                    length = 0;
                }
                j46.m6254g0(l95Var, null, i4, "_ev", strM6252V2, length);
                return;
            }
        }
        zy5 zy5Var2 = gu5Var.f6145A;
        gu5.m4322l(zy5Var2);
        oy5 oy5VarM12122S = zy5Var2.m12122S(false);
        if (oy5VarM12122S != null && !bundle.containsKey("_sc")) {
            oy5VarM12122S.f13029d = true;
        }
        j46.m6249L0(oy5VarM12122S, bundle, z && !z3);
        boolean zEquals = "am".equals(str4);
        boolean zM6262t0 = j46.m6262t0(str2);
        if (!z || this.f20824d == null || zM6262t0) {
            z4 = zEquals;
        } else {
            if (!zEquals) {
                gu5.m4323m(cs5Var);
                cs5Var.f3243B.m12037c(sr5Var.m9900a(str2), sr5Var.m9904e(bundle), "Passing event to registered event handler (FE)");
                lh0.m7228k(this.f20824d);
                wx4 wx4Var = this.f20824d;
                wx4Var.getClass();
                try {
                    ((an5) wx4Var.f18595b).mo427d(str4, str2, bundle, j);
                    return;
                } catch (RemoteException e2) {
                    gu5 gu5Var2 = ((AppMeasurementDynamiteService) wx4Var.f18596c).f2453a;
                    if (gu5Var2 != null) {
                        cs5 cs5Var2 = gu5Var2.f6170f;
                        gu5.m4323m(cs5Var2);
                        cs5Var2.f3251x.m12036b(e2, "Event interceptor threw exception");
                        return;
                    }
                    return;
                }
            }
            z4 = true;
        }
        if (gu5Var.m4327h()) {
            gu5.m4321k(j46Var);
            gu5 gu5Var3 = (gu5) j46Var.f19021a;
            int iM6285W0 = j46Var.m6285W0(str2);
            if (iM6285W0 != 0) {
                gu5.m4323m(cs5Var);
                cs5Var.f3250w.m12036b(sr5Var.m9900a(str2), "Invalid event name. Event will not be logged (FE)");
                String strM6252V3 = j46.m6252V(40, str2, true);
                int length2 = str2 != null ? str2.length() : 0;
                gu5.m4321k(j46Var);
                j46.m6254g0(l95Var, null, iM6285W0, "_ev", strM6252V3, length2);
                return;
            }
            Bundle bundleM6288Y = j46Var.m6288Y(str2, bundle, lh0.m7210I("_o", "_sn", "_sc", "_si"), z3);
            lh0.m7228k(bundleM6288Y);
            gu5.m4322l(zy5Var2);
            String str5 = "_o";
            if (zy5Var2.m12122S(false) == null || !Constants.FIREBASE_APPLICATION_EXCEPTION.equals(str2)) {
                zy5Var = zy5Var2;
                j3 = 0;
            } else {
                gu5.m4322l(f26Var3);
                d26 d26Var = f26Var3.f4751f;
                ((gu5) d26Var.f3411d.f19021a).f6175z.getClass();
                j3 = 0;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                zy5Var = zy5Var2;
                long j6 = jElapsedRealtime - d26Var.f3409b;
                d26Var.f3409b = jElapsedRealtime;
                if (j6 > 0) {
                    j46Var.m6265B0(bundleM6288Y, j6);
                }
            }
            if (!TtmlNode.TEXT_EMPHASIS_AUTO.equals(str4) && "_ssr".equals(str2)) {
                String string2 = bundleM6288Y.getString("_ffr");
                int i5 = n74.f11013a;
                if (string2 == null || string2.trim().isEmpty()) {
                    string2 = null;
                } else if (string2 != null) {
                    string2 = string2.trim();
                }
                bt5 bt5Var3 = gu5Var3.f6169e;
                gu5.m4321k(bt5Var3);
                if (Objects.equals(string2, bt5Var3.f1740K.m10237i())) {
                    cs5 cs5Var3 = gu5Var3.f6170f;
                    gu5.m4323m(cs5Var3);
                    cs5Var3.f3243B.m12035a("Not logging duplicate session_start_with_rollout event");
                    return;
                } else {
                    bt5 bt5Var4 = gu5Var3.f6169e;
                    gu5.m4321k(bt5Var4);
                    bt5Var4.f1740K.m10238j(string2);
                }
            } else if (Constants.FIREBASE_APPLICATION_EXCEPTION.equals(str2)) {
                bt5 bt5Var5 = gu5Var3.f6169e;
                gu5.m4321k(bt5Var5);
                String strM10237i = bt5Var5.f1740K.m10237i();
                if (!TextUtils.isEmpty(strM10237i)) {
                    bundleM6288Y.putString("_ffr", strM10237i);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(bundleM6288Y);
            if (fh5Var.m3630Z(null, tq5.f16374S0)) {
                gu5.m4322l(f26Var3);
                f26Var3.mo1242N();
                zM10123a = f26Var3.f4749d;
            } else {
                gu5.m4321k(bt5Var);
                zM10123a = bt5Var.f1737H.m10123a();
            }
            gu5.m4321k(bt5Var);
            if (bt5Var.f1734E.m11090a() > j3) {
                f26Var = f26Var3;
                j5 = j;
                if (bt5Var.m1645X(j5) && zM10123a) {
                    gu5.m4323m(cs5Var);
                    cs5Var.f3244C.m12035a("Current session is expired, remove the session number, ID, and engagement time");
                    jc4Var.getClass();
                    i = 1;
                    i2 = 0;
                    m12102Z(System.currentTimeMillis(), null, TtmlNode.TEXT_EMPHASIS_AUTO, "_sid");
                    m12102Z(System.currentTimeMillis(), null, TtmlNode.TEXT_EMPHASIS_AUTO, "_sno");
                    m12102Z(System.currentTimeMillis(), null, TtmlNode.TEXT_EMPHASIS_AUTO, "_se");
                    j4 = j3;
                    bt5Var.f1735F.m11091b(j4);
                } else {
                    i = 1;
                    j4 = j3;
                    i2 = 0;
                }
            } else {
                i = 1;
                f26Var = f26Var3;
                j4 = j3;
                i2 = 0;
                j5 = j;
            }
            if (bundleM6288Y.getLong("extend_session", j4) == 1) {
                gu5.m4323m(cs5Var);
                cs5Var.f3244C.m12035a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                gu5.m4322l(f26Var);
                f26Var2 = f26Var;
                f26Var2.f4750e.m10576e(j5, j2);
            } else {
                f26Var2 = f26Var;
            }
            ArrayList arrayList3 = new ArrayList(bundleM6288Y.keySet());
            Collections.sort(arrayList3);
            int size = arrayList3.size();
            int i6 = i2;
            while (i6 < size) {
                String str6 = (String) arrayList3.get(i6);
                if (str6 != null) {
                    gu5.m4321k(j46Var);
                    Object obj = bundleM6288Y.get(str6);
                    arrayList = arrayList3;
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[i];
                        bundleArr[i2] = (Bundle) obj;
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList4 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList4.toArray(new Bundle[arrayList4.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleM6288Y.putParcelableArray(str6, bundleArr);
                    }
                } else {
                    arrayList = arrayList3;
                }
                i6++;
                arrayList3 = arrayList;
                i = 1;
            }
            int i7 = i2;
            while (i7 < arrayList2.size()) {
                Bundle bundleM6305v0 = (Bundle) arrayList2.get(i7);
                String str7 = i7 != 0 ? "_ep" : str2;
                String str8 = str5;
                bundleM6305v0.putString(str8, str4);
                if (z2) {
                    bundleM6305v0 = j46Var.m6305v0(bundleM6305v0);
                }
                Bundle bundle2 = bundleM6305v0;
                rk5 rk5Var = new rk5(str7, new pk5(bundleM6305v0), str4, j5, j2);
                a16 a16VarM4331p = gu5Var.m4331p();
                a16VarM4331p.getClass();
                a16VarM4331p.mo1242N();
                a16VarM4331p.m11056P();
                a16VarM4331p.m102a0();
                pr5 pr5VarM4330o = ((gu5) a16VarM4331p.f19021a).m4330o();
                pr5VarM4330o.getClass();
                Parcel parcelObtain = Parcel.obtain();
                wg5.m11015a(rk5Var, parcelObtain, i2);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                if (bArrMarshall.length > 131072) {
                    cs5 cs5Var4 = ((gu5) pr5VarM4330o.f19021a).f6170f;
                    gu5.m4323m(cs5Var4);
                    cs5Var4.f3249v.m12035a("Event is too long for local database. Sending event directly to service");
                    zM8936V = false;
                } else {
                    zM8936V = pr5VarM4330o.m8936V(0, bArrMarshall);
                }
                a16VarM4331p.m104c0(new j23(a16VarM4331p, a16VarM4331p.m106e0(true), zM8936V, rk5Var, 2));
                if (!z4) {
                    Iterator it = this.f20825e.iterator();
                    while (it.hasNext()) {
                        ((zv5) it.next()).mo3705a(str, str2, new Bundle(bundle2), j);
                    }
                }
                i7++;
                str4 = str;
                j5 = j;
                str5 = str8;
                i2 = 0;
            }
            gu5.m4322l(zy5Var);
            if (zy5Var.m12122S(false) == null || !Constants.FIREBASE_APPLICATION_EXCEPTION.equals(str2)) {
                return;
            }
            gu5.m4322l(f26Var2);
            jc4Var.getClass();
            f26Var2.f4751f.m2864a(SystemClock.elapsedRealtime(), true, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX INFO: renamed from: Y */
    public final void m12101Y(String str, String str2, Object obj, boolean z, long j) {
        int iM6289Y0;
        int length;
        gu5 gu5Var = (gu5) this.f19021a;
        if (z) {
            j46 j46Var = gu5Var.f6173x;
            gu5.m4321k(j46Var);
            iM6289Y0 = j46Var.m6289Y0(str2);
        } else {
            j46 j46Var2 = gu5Var.f6173x;
            gu5.m4321k(j46Var2);
            if (!j46Var2.m6278S0("user property", str2)) {
                iM6289Y0 = 6;
            } else if (j46Var2.m6282U0("user property", oq4.f12858h, null, str2)) {
                ((gu5) j46Var2.f19021a).getClass();
                if (j46Var2.m6283V0(24, "user property", str2)) {
                    iM6289Y0 = 0;
                } else {
                    iM6289Y0 = 6;
                }
            } else {
                iM6289Y0 = 15;
            }
        }
        l95 l95Var = this.f20822K;
        if (iM6289Y0 != 0) {
            gu5.m4321k(gu5Var.f6173x);
            String strM6252V = j46.m6252V(24, str2, true);
            length = str2 != null ? str2.length() : 0;
            gu5.m4321k(gu5Var.f6173x);
            j46.m6254g0(l95Var, null, iM6289Y0, "_ev", strM6252V, length);
            return;
        }
        String str3 = str == null ? "app" : str;
        if (obj == null) {
            au5 au5Var = gu5Var.f6171v;
            gu5.m4323m(au5Var);
            au5Var.m1249X(new lu5(this, str3, str2, null, j, 1));
            return;
        }
        j46 j46Var3 = gu5Var.f6173x;
        j46 j46Var4 = gu5Var.f6173x;
        gu5.m4321k(j46Var3);
        int iM6296d0 = j46Var3.m6296d0(obj, str2);
        if (iM6296d0 != 0) {
            gu5.m4321k(j46Var4);
            String strM6252V2 = j46.m6252V(24, str2, true);
            length = ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0;
            gu5.m4321k(j46Var4);
            j46.m6254g0(l95Var, null, iM6296d0, "_ev", strM6252V2, length);
            return;
        }
        gu5.m4321k(j46Var4);
        Object objM6297e0 = j46Var4.m6297e0(obj, str2);
        if (objM6297e0 != null) {
            au5 au5Var2 = gu5Var.f6171v;
            gu5.m4323m(au5Var2);
            au5Var2.m1249X(new lu5(this, str3, str2, objM6297e0, j, 1));
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX INFO: renamed from: Z */
    public final void m12102Z(long j, Object obj, String str, String str2) {
        String str3;
        boolean zM8936V;
        Object objValueOf = obj;
        gu5 gu5Var = (gu5) this.f19021a;
        lh0.m7225h(str);
        lh0.m7225h(str2);
        mo1242N();
        m11056P();
        if ("allow_personalized_ads".equals(str2)) {
            String str4 = "_npa";
            if (objValueOf instanceof String) {
                String str5 = (String) objValueOf;
                if (!TextUtils.isEmpty(str5)) {
                    long j2 = true != "false".equals(str5.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                    objValueOf = Long.valueOf(j2);
                    bt5 bt5Var = gu5Var.f6169e;
                    gu5.m4321k(bt5Var);
                    bt5Var.f1731B.m10238j(j2 == 1 ? "true" : "false");
                } else if (objValueOf == null) {
                    bt5 bt5Var2 = gu5Var.f6169e;
                    gu5.m4321k(bt5Var2);
                    bt5Var2.f1731B.m10238j("unset");
                } else {
                    str4 = str2;
                }
            } else if (objValueOf == null) {
                bt5 bt5Var3 = gu5Var.f6169e;
                gu5.m4321k(bt5Var3);
                bt5Var3.f1731B.m10238j("unset");
            } else {
                str4 = str2;
            }
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3244C.m12037c("non_personalized_ads(_npa)", objValueOf, "Setting user property(FE)");
            str3 = str4;
        } else {
            str3 = str2;
        }
        Object obj2 = objValueOf;
        if (!gu5Var.m4325f()) {
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3244C.m12035a("User property not set since app measurement is disabled");
            return;
        }
        if (gu5Var.m4327h()) {
            f46 f46Var = new f46(j, obj2, str3, str);
            a16 a16VarM4331p = gu5Var.m4331p();
            a16VarM4331p.mo1242N();
            a16VarM4331p.m11056P();
            a16VarM4331p.m102a0();
            pr5 pr5VarM4330o = ((gu5) a16VarM4331p.f19021a).m4330o();
            pr5VarM4330o.getClass();
            Parcel parcelObtain = Parcel.obtain();
            gn5.m4238b(f46Var, parcelObtain);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            if (bArrMarshall.length > 131072) {
                cs5 cs5Var3 = ((gu5) pr5VarM4330o.f19021a).f6170f;
                gu5.m4323m(cs5Var3);
                cs5Var3.f3249v.m12035a("User property too long for local database. Sending directly to service");
                zM8936V = false;
            } else {
                zM8936V = pr5VarM4330o.m8936V(1, bArrMarshall);
            }
            a16VarM4331p.m104c0(new j23(a16VarM4331p, a16VarM4331p.m106e0(true), zM8936V, f46Var, 1));
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m12103a0() {
        mo1242N();
        m11056P();
        gu5 gu5Var = (gu5) this.f19021a;
        if (gu5Var.m4327h()) {
            fh5 fh5Var = gu5Var.f6168d;
            ((gu5) fh5Var.f19021a).getClass();
            Boolean boolM3632b0 = fh5Var.m3632b0("google_analytics_deferred_deep_link_enabled");
            if (boolM3632b0 != null && boolM3632b0.booleanValue()) {
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3243B.m12035a("Deferred Deep Link feature enabled.");
                au5 au5Var = gu5Var.f6171v;
                gu5.m4323m(au5Var);
                au5Var.m1249X(new ew5(this, 2));
            }
            a16 a16VarM4331p = gu5Var.m4331p();
            a16VarM4331p.mo1242N();
            a16VarM4331p.m11056P();
            t56 t56VarM106e0 = a16VarM4331p.m106e0(true);
            a16VarM4331p.m102a0();
            gu5 gu5Var2 = (gu5) a16VarM4331p.f19021a;
            gu5Var2.f6168d.m3630Z(null, tq5.f16382W0);
            gu5Var2.m4330o().m8936V(3, new byte[0]);
            a16VarM4331p.m104c0(new lz5(a16VarM4331p, t56VarM106e0, 1));
            this.f20818G = false;
            bt5 bt5Var = gu5Var.f6169e;
            gu5.m4321k(bt5Var);
            bt5Var.mo1242N();
            String string = bt5Var.m1640S().getString("previous_os_version", null);
            ((gu5) bt5Var.f19021a).m4332q().m7308Q();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = bt5Var.m1640S().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            gu5Var.m4332q().m7308Q();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            m12098V(TtmlNode.TEXT_EMPHASIS_AUTO, "_ou", bundle);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m12104b0(Bundle bundle, long j) {
        gu5 gu5Var = (gu5) this.f19021a;
        lh0.m7228k(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12035a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        w95.m10916K(bundle2, "app_id", String.class, null);
        w95.m10916K(bundle2, TtmlNode.ATTR_TTS_ORIGIN, String.class, null);
        w95.m10916K(bundle2, "name", String.class, null);
        w95.m10916K(bundle2, "value", Object.class, null);
        w95.m10916K(bundle2, "trigger_event_name", String.class, null);
        w95.m10916K(bundle2, "trigger_timeout", Long.class, 0L);
        w95.m10916K(bundle2, "timed_out_event_name", String.class, null);
        w95.m10916K(bundle2, "timed_out_event_params", Bundle.class, null);
        w95.m10916K(bundle2, "triggered_event_name", String.class, null);
        w95.m10916K(bundle2, "triggered_event_params", Bundle.class, null);
        w95.m10916K(bundle2, "time_to_live", Long.class, 0L);
        w95.m10916K(bundle2, "expired_event_name", String.class, null);
        w95.m10916K(bundle2, "expired_event_params", Bundle.class, null);
        lh0.m7225h(bundle2.getString("name"));
        lh0.m7225h(bundle2.getString(TtmlNode.ATTR_TTS_ORIGIN));
        lh0.m7228k(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        j46 j46Var = gu5Var.f6173x;
        sr5 sr5Var = gu5Var.f6174y;
        cs5 cs5Var2 = gu5Var.f6170f;
        gu5.m4321k(j46Var);
        if (j46Var.m6289Y0(string) != 0) {
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12036b(sr5Var.m9902c(string), "Invalid conditional user property name");
            return;
        }
        gu5.m4321k(j46Var);
        if (j46Var.m6296d0(obj, string) != 0) {
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12037c(sr5Var.m9902c(string), obj, "Invalid conditional user property value");
            return;
        }
        Object objM6297e0 = j46Var.m6297e0(obj, string);
        if (objM6297e0 == null) {
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12037c(sr5Var.m9902c(string), obj, "Unable to normalize conditional user property value");
            return;
        }
        w95.m10910E(bundle2, objM6297e0);
        long j2 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j2 > 15552000000L || j2 < 1)) {
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12037c(sr5Var.m9902c(string), Long.valueOf(j2), "Invalid conditional user property timeout");
            return;
        }
        long j3 = bundle2.getLong("time_to_live");
        if (j3 > 15552000000L || j3 < 1) {
            gu5.m4323m(cs5Var2);
            cs5Var2.f3248f.m12037c(sr5Var.m9902c(string), Long.valueOf(j3), "Invalid conditional user property time to live");
        } else {
            au5 au5Var = gu5Var.f6171v;
            gu5.m4323m(au5Var);
            au5Var.m1249X(new sw5(this, bundle2, 0));
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m12105c0(String str, String str2, Bundle bundle) {
        gu5 gu5Var = (gu5) this.f19021a;
        gu5Var.f6175z.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        lh0.m7225h(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        au5 au5Var = gu5Var.f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new sw5(this, bundle2, 1));
    }

    /* JADX INFO: renamed from: d0 */
    public final String m12106d0() {
        gu5 gu5Var = (gu5) this.f19021a;
        try {
            return vx5.m10781v(gu5Var.f6165a, gu5Var.f6149E);
        } catch (IllegalStateException e) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3248f.m12036b(e, "getGoogleAppId failed with exception");
            return null;
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m12107e0(vv5 vv5Var, long j, boolean z) {
        int i = vv5Var.f17898b;
        mo1242N();
        m11056P();
        gu5 gu5Var = (gu5) this.f19021a;
        bt5 bt5Var = gu5Var.f6169e;
        cs5 cs5Var = gu5Var.f6170f;
        gu5.m4321k(bt5Var);
        vv5 vv5VarM1643V = bt5Var.m1643V();
        if (j <= this.f20816E && vv5.m10743l(vv5VarM1643V.f17898b, i)) {
            gu5.m4323m(cs5Var);
            cs5Var.f3242A.m12036b(vv5Var, "Dropped out-of-date consent setting, proposed settings");
            return;
        }
        bt5 bt5Var2 = gu5Var.f6169e;
        gu5.m4321k(bt5Var2);
        bt5Var2.mo1242N();
        if (!vv5.m10743l(i, bt5Var2.m1640S().getInt("consent_source", 100))) {
            gu5.m4323m(cs5Var);
            cs5Var.f3242A.m12036b(Integer.valueOf(i), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor editorEdit = bt5Var2.m1640S().edit();
        editorEdit.putString("consent_settings", vv5Var.m10745g());
        editorEdit.putInt("consent_source", i);
        editorEdit.apply();
        gu5.m4323m(cs5Var);
        cs5Var.f3244C.m12036b(vv5Var, "Setting storage consent(FE)");
        this.f20816E = j;
        if (gu5Var.m4331p().m100Y()) {
            a16 a16VarM4331p = gu5Var.m4331p();
            a16VarM4331p.mo1242N();
            a16VarM4331p.m11056P();
            a16VarM4331p.m104c0(new o06(a16VarM4331p, 2));
        } else {
            a16 a16VarM4331p2 = gu5Var.m4331p();
            a16VarM4331p2.mo1242N();
            a16VarM4331p2.m11056P();
            if (a16VarM4331p2.m99X()) {
                a16VarM4331p2.m104c0(new lz5(a16VarM4331p2, a16VarM4331p2.m106e0(false)));
            }
        }
        if (z) {
            gu5Var.m4331p().m94S(new AtomicReference());
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m12108f0(Boolean bool, boolean z) {
        mo1242N();
        m11056P();
        gu5 gu5Var = (gu5) this.f19021a;
        cs5 cs5Var = gu5Var.f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3243B.m12036b(bool, "Setting app measurement enabled (FE)");
        bt5 bt5Var = gu5Var.f6169e;
        gu5.m4321k(bt5Var);
        bt5Var.mo1242N();
        SharedPreferences.Editor editorEdit = bt5Var.m1640S().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
        if (z) {
            bt5Var.mo1242N();
            SharedPreferences.Editor editorEdit2 = bt5Var.m1640S().edit();
            if (bool != null) {
                editorEdit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit2.remove("measurement_enabled_from_api");
            }
            editorEdit2.apply();
        }
        au5 au5Var = gu5Var.f6171v;
        gu5.m4323m(au5Var);
        au5Var.mo1242N();
        if (gu5Var.f6159O || !(bool == null || bool.booleanValue())) {
            m12109g0();
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m12109g0() {
        mo1242N();
        gu5 gu5Var = (gu5) this.f19021a;
        bt5 bt5Var = gu5Var.f6169e;
        cs5 cs5Var = gu5Var.f6170f;
        jc4 jc4Var = gu5Var.f6175z;
        gu5.m4321k(bt5Var);
        String strM10237i = bt5Var.f1731B.m10237i();
        int i = 1;
        if (strM10237i != null) {
            if ("unset".equals(strM10237i)) {
                jc4Var.getClass();
                m12102Z(System.currentTimeMillis(), null, "app", "_npa");
            } else {
                Long lValueOf = Long.valueOf(true != "true".equals(strM10237i) ? 0L : 1L);
                jc4Var.getClass();
                m12102Z(System.currentTimeMillis(), lValueOf, "app", "_npa");
            }
        }
        if (!gu5Var.m4325f() || !this.f20818G) {
            gu5.m4323m(cs5Var);
            cs5Var.f3243B.m12035a("Updating Scion state (FE)");
            a16 a16VarM4331p = gu5Var.m4331p();
            a16VarM4331p.mo1242N();
            a16VarM4331p.m11056P();
            a16VarM4331p.m104c0(new lz5(a16VarM4331p, a16VarM4331p.m106e0(true), 3));
            return;
        }
        gu5.m4323m(cs5Var);
        cs5Var.f3243B.m12035a("Recording app launch after enabling measurement for the first time (FE)");
        m12103a0();
        f26 f26Var = gu5Var.f6172w;
        gu5.m4322l(f26Var);
        f26Var.f4750e.m10574b();
        au5 au5Var = gu5Var.f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new ew5(this, i));
    }

    /* JADX INFO: renamed from: h0 */
    public final void m12110h0() {
        gu5 gu5Var = (gu5) this.f19021a;
        if (!(gu5Var.f6165a.getApplicationContext() instanceof Application) || this.f20823c == null) {
            return;
        }
        ((Application) gu5Var.f6165a.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f20823c);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m12111i0(Bundle bundle, int i, long j) {
        Boolean bool;
        String string;
        pv5 pv5Var;
        Boolean bool2;
        gu5 gu5Var = (gu5) this.f19021a;
        m11056P();
        vv5 vv5Var = vv5.f17896c;
        tv5[] tv5VarArr = rv5.STORAGE.f15043a;
        int length = tv5VarArr.length;
        int i2 = 0;
        while (true) {
            bool = null;
            if (i2 >= length) {
                string = null;
                break;
            }
            String str = tv5VarArr[i2].f16534a;
            if (bundle.containsKey(str) && (string = bundle.getString(str)) != null) {
                if (string.equals("granted")) {
                    bool2 = Boolean.TRUE;
                } else {
                    bool2 = string.equals("denied") ? Boolean.FALSE : null;
                }
                if (bool2 == null) {
                    break;
                }
            }
            i2++;
        }
        if (string != null) {
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3253z.m12036b(string, "Ignoring invalid consent setting");
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3253z.m12035a("Valid consent values are 'granted', 'denied'");
        }
        au5 au5Var = gu5Var.f6171v;
        gu5.m4323m(au5Var);
        boolean zM1246U = au5Var.m1246U();
        vv5 vv5VarM10738b = vv5.m10738b(i, bundle);
        Iterator it = vv5VarM10738b.f17897a.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            pv5Var = pv5.UNINITIALIZED;
            if (!zHasNext) {
                break;
            } else if (((pv5) it.next()) != pv5Var) {
                m12113k0(vv5VarM10738b, zM1246U);
                break;
            }
        }
        ik5 ik5VarM4954c = ik5.m4954c(i, bundle);
        Iterator it2 = ik5VarM4954c.f7286e.values().iterator();
        while (it2.hasNext()) {
            if (((pv5) it2.next()) != pv5Var) {
                m12112j0(ik5VarM4954c, zM1246U);
                break;
            }
        }
        if (bundle != null) {
            int iOrdinal = vv5.m10740d(bundle.getString("ad_personalization")).ordinal();
            if (iOrdinal == 2) {
                bool = Boolean.FALSE;
            } else if (iOrdinal == 3) {
                bool = Boolean.TRUE;
            }
        }
        if (bool != null) {
            String str2 = i == -30 ? "tcf" : "app";
            if (zM1246U) {
                m12102Z(j, bool.toString(), str2, "allow_personalized_ads");
            } else {
                m12101Y(str2, "allow_personalized_ads", bool.toString(), false, j);
            }
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m12112j0(ik5 ik5Var, boolean z) {
        eo3 eo3Var = new eo3(this, ik5Var, 28, false);
        if (z) {
            mo1242N();
            eo3Var.run();
        } else {
            au5 au5Var = ((gu5) this.f19021a).f6171v;
            gu5.m4323m(au5Var);
            au5Var.m1249X(eo3Var);
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m12113k0(vv5 vv5Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        vv5 vv5Var2;
        m11056P();
        int i = vv5Var.f17898b;
        if (i != -10) {
            pv5 pv5Var = (pv5) vv5Var.f17897a.get(tv5.AD_STORAGE);
            if (pv5Var == null) {
                pv5Var = pv5.UNINITIALIZED;
            }
            pv5 pv5Var2 = pv5.UNINITIALIZED;
            if (pv5Var == pv5Var2) {
                pv5 pv5Var3 = (pv5) vv5Var.f17897a.get(tv5.ANALYTICS_STORAGE);
                if (pv5Var3 == null) {
                    pv5Var3 = pv5Var2;
                }
                if (pv5Var3 == pv5Var2) {
                    cs5 cs5Var = ((gu5) this.f19021a).f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3253z.m12035a("Ignoring empty consent settings");
                    return;
                }
            }
        }
        synchronized (this.f20828w) {
            try {
                z2 = false;
                if (vv5.m10743l(i, this.f20814C.f17898b)) {
                    vv5 vv5Var3 = this.f20814C;
                    EnumMap enumMap = vv5Var.f17897a;
                    tv5[] tv5VarArr = (tv5[]) enumMap.keySet().toArray(new tv5[0]);
                    int length = tv5VarArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            z3 = false;
                            break;
                        }
                        tv5 tv5Var = tv5VarArr[i2];
                        pv5 pv5Var4 = (pv5) enumMap.get(tv5Var);
                        pv5 pv5Var5 = (pv5) vv5Var3.f17897a.get(tv5Var);
                        pv5 pv5Var6 = pv5.DENIED;
                        if (pv5Var4 == pv5Var6 && pv5Var5 != pv5Var6) {
                            z3 = true;
                            break;
                        }
                        i2++;
                    }
                    tv5 tv5Var2 = tv5.ANALYTICS_STORAGE;
                    if (vv5Var.m10746i(tv5Var2) && !this.f20814C.m10746i(tv5Var2)) {
                        z2 = true;
                    }
                    vv5Var = vv5Var.m10748k(this.f20814C);
                    this.f20814C = vv5Var;
                    z4 = z2;
                    z2 = true;
                } else {
                    z3 = false;
                    z4 = false;
                }
                vv5Var2 = vv5Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            cs5 cs5Var2 = ((gu5) this.f19021a).f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3242A.m12036b(vv5Var2, "Ignoring lower-priority consent settings, proposed settings");
            return;
        }
        long andIncrement = this.f20815D.getAndIncrement();
        if (z3) {
            this.f20827v.set(null);
            hx5 hx5Var = new hx5(this, vv5Var2, andIncrement, z4, 0);
            if (z) {
                mo1242N();
                hx5Var.run();
                return;
            } else {
                au5 au5Var = ((gu5) this.f19021a).f6171v;
                gu5.m4323m(au5Var);
                au5Var.m1251Z(hx5Var);
                return;
            }
        }
        hx5 hx5Var2 = new hx5(this, vv5Var2, andIncrement, z4, 1);
        if (z) {
            mo1242N();
            hx5Var2.run();
        } else if (i == 30 || i == -10) {
            au5 au5Var2 = ((gu5) this.f19021a).f6171v;
            gu5.m4323m(au5Var2);
            au5Var2.m1251Z(hx5Var2);
        } else {
            au5 au5Var3 = ((gu5) this.f19021a).f6171v;
            gu5.m4323m(au5Var3);
            au5Var3.m1249X(hx5Var2);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m12114l0() {
        ze5.m11973a();
        gu5 gu5Var = (gu5) this.f19021a;
        fh5 fh5Var = gu5Var.f6168d;
        au5 au5Var = gu5Var.f6171v;
        cs5 cs5Var = gu5Var.f6170f;
        if (fh5Var.m3630Z(null, tq5.f16368P0)) {
            gu5.m4323m(au5Var);
            if (au5Var.m1246U()) {
                gu5.m4323m(cs5Var);
                cs5Var.f3248f.m12035a("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (sl4.m9864e()) {
                gu5.m4323m(cs5Var);
                cs5Var.f3248f.m12035a("Cannot get trigger URIs from main thread");
                return;
            }
            m11056P();
            gu5.m4323m(cs5Var);
            cs5Var.f3244C.m12035a("Getting trigger URIs (FE)");
            AtomicReference atomicReference = new AtomicReference();
            gu5.m4323m(au5Var);
            au5Var.m1250Y(atomicReference, 10000L, "get trigger URIs", new pw5(this, atomicReference, 5, false));
            final List list = (List) atomicReference.get();
            if (list == null) {
                gu5.m4323m(cs5Var);
                cs5Var.f3250w.m12035a("Timed out waiting for get trigger URIs");
            } else {
                gu5.m4323m(au5Var);
                au5Var.m1249X(new Runnable() { // from class: ox5
                    @Override // java.lang.Runnable
                    public final void run() {
                        zx5 zx5Var = this.f12997a;
                        zx5Var.mo1242N();
                        if (Build.VERSION.SDK_INT < 30) {
                            return;
                        }
                        bt5 bt5Var = ((gu5) zx5Var.f19021a).f6169e;
                        gu5.m4321k(bt5Var);
                        SparseArray sparseArrayM1642U = bt5Var.m1642U();
                        for (o26 o26Var : list) {
                            int i = o26Var.f11561c;
                            if (!sparseArrayM1642U.contains(i) || ((Long) sparseArrayM1642U.get(i)).longValue() < o26Var.f11560b) {
                                zx5Var.m12115m0().add(o26Var);
                            }
                        }
                        zx5Var.m12116n0();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final PriorityQueue m12115m0() {
        if (this.f20813B == null) {
            this.f20813B = new PriorityQueue(Comparator.comparing(qx5.f14448a, h15.f6288c));
        }
        return this.f20813B;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m12116n0() {
        o26 o26Var;
        mo1242N();
        if (m12115m0().isEmpty() || this.f20829x || (o26Var = (o26) m12115m0().poll()) == null) {
            return;
        }
        gu5 gu5Var = (gu5) this.f19021a;
        j46 j46Var = gu5Var.f6173x;
        gu5.m4321k(j46Var);
        ki2 ki2VarM6299k0 = j46Var.m6299k0();
        if (ki2VarM6299k0 != null) {
            this.f20829x = true;
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            zr5 zr5Var = cs5Var.f3244C;
            String str = o26Var.f11559a;
            zr5Var.m12036b(str, "Registering trigger URI");
            ListenableFuture listenableFutureMo4945b = ki2VarM6299k0.mo4945b(Uri.parse(str));
            boolean z = false;
            if (listenableFutureMo4945b != null) {
                listenableFutureMo4945b.mo2193a(new t45(listenableFutureMo4945b, new bm0(25, this, o26Var), 22, z), new rf1(this, 3));
            } else {
                this.f20829x = false;
                m12115m0().add(o26Var);
            }
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m12117o0(vv5 vv5Var) {
        mo1242N();
        boolean z = (vv5Var.m10746i(tv5.ANALYTICS_STORAGE) && vv5Var.m10746i(tv5.AD_STORAGE)) || ((gu5) this.f19021a).m4331p().m99X();
        gu5 gu5Var = (gu5) this.f19021a;
        au5 au5Var = gu5Var.f6171v;
        gu5.m4323m(au5Var);
        au5Var.mo1242N();
        if (z != gu5Var.f6159O) {
            au5 au5Var2 = gu5Var.f6171v;
            gu5.m4323m(au5Var2);
            au5Var2.mo1242N();
            gu5Var.f6159O = z;
            bt5 bt5Var = ((gu5) this.f19021a).f6169e;
            gu5.m4321k(bt5Var);
            bt5Var.mo1242N();
            Boolean boolValueOf = bt5Var.m1640S().contains("measurement_enabled_from_api") ? Boolean.valueOf(bt5Var.m1640S().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                m12108f0(Boolean.valueOf(z), false);
            }
        }
    }
}
