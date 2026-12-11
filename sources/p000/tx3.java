package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Process;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.media3.exoplayer.rtsp.RtspMediaSource;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.media3.extractor.p003ts.PsExtractor;
import androidx.media3.extractor.p003ts.TsExtractor;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.zen.music.zenmusic.C1261R;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.AbstractC2425a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class tx3 {

    /* JADX INFO: renamed from: a */
    public static final String[] f16546a = new String[0];

    /* JADX INFO: renamed from: b */
    public static final ww3[] f16547b = new ww3[0];

    /* JADX INFO: renamed from: c */
    public static final sw0 f16548c;

    /* JADX INFO: renamed from: d */
    public static final sw0 f16549d;

    /* JADX INFO: renamed from: e */
    public static final sw0 f16550e;

    /* JADX INFO: renamed from: f */
    public static final sw0[] f16551f;

    /* JADX INFO: renamed from: g */
    public static final String[] f16552g;

    /* JADX INFO: renamed from: h */
    public static final String[] f16553h;

    /* JADX INFO: renamed from: i */
    public static final String[] f16554i;

    /* JADX INFO: renamed from: j */
    public static final String[] f16555j;

    /* JADX INFO: renamed from: k */
    public static final String[] f16556k;

    /* JADX INFO: renamed from: l */
    public static final String[] f16557l;

    /* JADX INFO: renamed from: m */
    public static final String[] f16558m;

    static {
        sw0 sw0Var = new sw0("auth_api_credentials_begin_sign_in", 8L);
        f16548c = sw0Var;
        sw0 sw0Var2 = new sw0("auth_api_credentials_sign_out", 2L);
        sw0 sw0Var3 = new sw0("auth_api_credentials_authorize", 1L);
        sw0 sw0Var4 = new sw0("auth_api_credentials_revoke_access", 1L);
        sw0 sw0Var5 = new sw0("auth_api_credentials_save_password", 4L);
        f16549d = sw0Var5;
        sw0 sw0Var6 = new sw0("auth_api_credentials_get_sign_in_intent", 6L);
        f16550e = sw0Var6;
        f16551f = new sw0[]{sw0Var, sw0Var2, sw0Var3, sw0Var4, sw0Var5, sw0Var6, new sw0("auth_api_credentials_save_account_linking_token", 3L), new sw0("auth_api_credentials_get_phone_number_hint_intent", 3L)};
        f16552g = new String[]{"ad_activeview", "ad_click", "ad_exposure", "ad_query", "ad_reward", "adunit_exposure", "app_clear_data", "app_exception", "app_remove", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "app_upgrade", "app_update", "ga_campaign", "error", "first_open", "first_visit", "in_app_purchase", "notification_dismiss", "notification_foreground", "notification_open", "notification_receive", "os_update", "session_start", "session_start_with_rollout", "user_engagement", "ad_impression", "screen_view", "ga_extra_parameter", "app_background", "firebase_campaign"};
        f16553h = new String[]{"ad_impression"};
        f16554i = new String[]{"ad_impression", "in_app_purchase"};
        f16555j = new String[]{"ad_impression"};
        f16556k = new String[]{"ad_impression", "in_app_purchase"};
        f16557l = new String[]{"_aa", "_ac", "_xa", "_aq", "_ar", "_xu", "_cd", Constants.FIREBASE_APPLICATION_EXCEPTION, "_ui", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "_ug", "_au", "_cmp", "_err", "_f", "_v", "_iap", "_nd", "_nf", "_no", "_nr", "_ou", "_s", "_ssr", "_e", "_ai", "_vs", "_ep", "_ab", "_cmp"};
        f16558m = new String[]{"purchase", "refund", "add_payment_info", "add_shipping_info", "add_to_cart", "add_to_wishlist", "begin_checkout", "remove_from_cart", "select_item", "select_promotion", "view_cart", "view_item", "view_item_list", "view_promotion", "ecommerce_purchase", "purchase_refund", "set_checkout_option", "checkout_progress", "select_content", "view_search_results"};
    }

    /* JADX INFO: renamed from: C */
    public static jr2 m10165C(List list, q92 q92Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rx3 rx3Var = (rx3) it.next();
            String str = rx3Var.f15073a;
            p92 p92VarM9170b = q92Var.m9170b(str);
            if (p92VarM9170b != null) {
                if (!arrayList.isEmpty()) {
                    Logger.getLogger(tx3.class.getName()).log(Level.FINEST, "{0} specified by Service Config are not available", arrayList);
                }
                jr2 jr2VarMo4728c = p92VarM9170b.mo4728c(rx3Var.f15074b);
                return jr2VarMo4728c.f8631a != null ? jr2VarMo4728c : new jr2(new sx3(p92VarM9170b, jr2VarMo4728c.f8632b));
            }
            arrayList.add(str);
        }
        return new jr2(j64.f8219g.m6334h("None of " + arrayList + " specified by Service Config are available."));
    }

    /* JADX INFO: renamed from: D */
    public static void m10166D(Status status, Object obj, TaskCompletionSource taskCompletionSource) {
        if (status.f2424a <= 0) {
            taskCompletionSource.setResult(obj);
        } else {
            taskCompletionSource.setException(status.f2426c != null ? new to3(status) : new C2865u9(status));
        }
    }

    /* JADX INFO: renamed from: E */
    public static List m10167E(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            if (map.size() != 1) {
                throw new RuntimeException("There are " + map.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + map);
            }
            String str = (String) ((Map.Entry) map.entrySet().iterator().next()).getKey();
            arrayList.add(new rx3(str, dc0.m2986b0(str, map)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: F */
    public static final Exception m10168F(String str, FileNotFoundException fileNotFoundException) {
        int i;
        boolean zEquals = false;
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            method.getClass();
            try {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.getClass();
                Process.myUserHandle().writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                i = parcelObtain.readInt();
            } catch (Throwable unused) {
                Log.d("DirectBootExceptionUtil", "Error when reading current user id. Selected default user id `0`.");
                i = 0;
            }
            Object objInvoke = method.invoke(null, "sys.user." + i + ".ce_available", "false");
            objInvoke.getClass();
            zEquals = ((String) objInvoke).equals("true");
        } catch (Throwable th) {
            dc0.m2966G(fileNotFoundException, th);
        }
        if (zEquals || str == null) {
            return fileNotFoundException;
        }
        File file = new File(str, "siblingTestFile.txt");
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            return fileNotFoundException;
        } catch (IOException unused2) {
            return new tm0(fileNotFoundException);
        } finally {
            file.delete();
        }
    }

    /* JADX INFO: renamed from: G */
    public static final void m10169G(C2757rs c2757rs, int i) {
        String strM10594H0;
        if (i < 0 || i > 1114111) {
            StringBuilder sb = new StringBuilder("Code point value is out of Unicode codespace 0..0x10ffff: 0x");
            if (i != 0) {
                char[] cArr = nz1.f11481d;
                int i2 = 0;
                char c = cArr[0];
                char[] cArr2 = {c, c, c, c, c, c, cArr[(i >> 4) & 15], cArr[i & 15]};
                while (i2 < 8 && cArr2[i2] == '0') {
                    i2++;
                }
                strM10594H0 = v74.m10594H0(cArr2, i2, 8);
            } else {
                strM10594H0 = SessionDescription.SUPPORTED_SDP_VERSION;
            }
            sb.append(strM10594H0);
            sb.append(" (");
            sb.append(i);
            sb.append(')');
            throw new IllegalArgumentException(sb.toString());
        }
        if (i < 128) {
            c2757rs.mo7526F((byte) i);
            return;
        }
        if (i < 2048) {
            xv3 xv3VarM9637L = c2757rs.m9637L(2);
            byte[] bArr = xv3VarM9637L.f19216a;
            byte b = (byte) ((i >> 6) | PsExtractor.AUDIO_STREAM);
            int i3 = xv3VarM9637L.f19218c;
            bArr[i3] = b;
            bArr[i3 + 1] = (byte) ((i & 63) | 128);
            xv3VarM9637L.f19218c = i3 + 2;
            c2757rs.f14975c += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            c2757rs.mo7526F((byte) 63);
            return;
        }
        if (i < 65536) {
            xv3 xv3VarM9637L2 = c2757rs.m9637L(3);
            byte[] bArr2 = xv3VarM9637L2.f19216a;
            int i4 = xv3VarM9637L2.f19218c;
            bArr2[i4] = -32;
            bArr2[i4 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i4 + 2] = (byte) ((i & 63) | 128);
            xv3VarM9637L2.f19218c = i4 + 3;
            c2757rs.f14975c += 3;
            return;
        }
        xv3 xv3VarM9637L3 = c2757rs.m9637L(4);
        byte[] bArr3 = xv3VarM9637L3.f19216a;
        int i5 = xv3VarM9637L3.f19218c;
        bArr3[i5] = -16;
        bArr3[i5 + 1] = -128;
        bArr3[i5 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i5 + 3] = (byte) ((i & 63) | 128);
        xv3VarM9637L3.f19218c = i5 + 4;
        c2757rs.f14975c += 4;
    }

    /* JADX INFO: renamed from: H */
    public static final void m10170H(y34 y34Var, String str, int i, int i2) {
        char cCharAt;
        long j;
        long j2;
        str.getClass();
        nz1.m7906e(str.length(), i, i2);
        C2757rs c2757rsMo7528a = y34Var.mo7528a();
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                xv3 xv3VarM9637L = c2757rsMo7528a.m9637L(1);
                byte[] bArr = xv3VarM9637L.f19216a;
                int i3 = -i;
                int iMin = Math.min(i2, xv3VarM9637L.m11418a() + i);
                int i4 = i + 1;
                bArr[xv3VarM9637L.f19218c + i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[xv3VarM9637L.f19218c + i + i3] = (byte) cCharAt;
                }
                int i5 = i3 + i;
                if (i5 == 1) {
                    xv3VarM9637L.f19218c += i5;
                    c2757rsMo7528a.f14975c += (long) i5;
                } else if (i5 < 0 || i5 > xv3VarM9637L.m11418a()) {
                    a34.m134g(xv3VarM9637L.m11418a(), n32.m7639o(i5, "Invalid number of bytes written: ", ". Should be in 0.."));
                    return;
                } else if (i5 != 0) {
                    xv3VarM9637L.f19218c += i5;
                    c2757rsMo7528a.f14975c += (long) i5;
                } else if (lh0.m7206E(xv3VarM9637L)) {
                    c2757rsMo7528a.m9641p();
                }
            } else {
                if (cCharAt2 < 2048) {
                    xv3 xv3VarM9637L2 = c2757rsMo7528a.m9637L(2);
                    byte b = (byte) ((cCharAt2 >> 6) | PsExtractor.AUDIO_STREAM);
                    byte[] bArr2 = xv3VarM9637L2.f19216a;
                    int i6 = xv3VarM9637L2.f19218c;
                    bArr2[i6] = b;
                    bArr2[i6 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    xv3VarM9637L2.f19218c = i6 + 2;
                    j = c2757rsMo7528a.f14975c;
                    j2 = 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    xv3 xv3VarM9637L3 = c2757rsMo7528a.m9637L(3);
                    byte[] bArr3 = xv3VarM9637L3.f19216a;
                    int i7 = xv3VarM9637L3.f19218c;
                    bArr3[i7] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i7 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i7 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    xv3VarM9637L3.f19218c = i7 + 3;
                    j = c2757rsMo7528a.f14975c;
                    j2 = 3;
                } else {
                    int i8 = i + 1;
                    char cCharAt3 = i8 < i2 ? str.charAt(i8) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        c2757rsMo7528a.mo7526F((byte) 63);
                        i = i8;
                    } else {
                        int i9 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        xv3 xv3VarM9637L4 = c2757rsMo7528a.m9637L(4);
                        byte b2 = (byte) ((i9 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        byte[] bArr4 = xv3VarM9637L4.f19216a;
                        int i10 = xv3VarM9637L4.f19218c;
                        bArr4[i10] = b2;
                        bArr4[i10 + 1] = (byte) (((i9 >> 12) & 63) | 128);
                        bArr4[i10 + 2] = (byte) (((i9 >> 6) & 63) | 128);
                        bArr4[i10 + 3] = (byte) ((i9 & 63) | 128);
                        xv3VarM9637L4.f19218c = i10 + 4;
                        c2757rsMo7528a.f14975c += 4;
                        i += 2;
                    }
                }
                c2757rsMo7528a.f14975c = j + j2;
                i++;
            }
        }
        y34Var.mo7529q();
    }

    /* JADX INFO: renamed from: I */
    public static String m10171I(Context context) {
        try {
            return context.getResources().getResourcePackageName(C1261R.string.common_google_play_services_unknown_issue);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    /* JADX INFO: renamed from: J */
    public static ArrayList m10172J(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && jSONArray.length() != 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K */
    public static z85 m10173K(Exception exc, String str, String str2) {
        String message = exc.getMessage();
        StringBuilder sbM10666s = vc4.m10666s("Failed to parse ", str, " for string [", str2, "] with exception: ");
        sbM10666s.append(message);
        Log.e(str, sbM10666s.toString());
        return new z85(vc4.m10664q("Failed to parse ", str, " for string [", str2, "]"), exc);
    }

    /* JADX INFO: renamed from: L */
    public static void m10174L(JSONObject jSONObject, String str, String str2) throws JSONException {
        jSONObject.put(str, str2);
        jSONObject.put("recaptchaVersion", "RECAPTCHA_ENTERPRISE");
        jSONObject.put("clientType", "CLIENT_TYPE_ANDROID");
    }

    /* JADX INFO: renamed from: M */
    public static byte[] m10175M(byte[] bArr) {
        if (bArr.length != 16) {
            C0522cg.m1952l("value must be a block.");
            return null;
        }
        byte[] bArr2 = new byte[16];
        for (int i = 0; i < 16; i++) {
            byte b = (byte) ((bArr[i] << 1) & 254);
            bArr2[i] = b;
            if (i < 15) {
                bArr2[i] = (byte) (((byte) ((bArr[i + 1] >> 7) & 1)) | b);
            }
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & TsExtractor.TS_STREAM_TYPE_E_AC3)) ^ bArr2[15]);
        return bArr2;
    }

    /* JADX INFO: renamed from: a */
    public static e40 m10176a() {
        e40 e40Var = new e40(true);
        e40Var.m1799w(null);
        return e40Var;
    }

    /* JADX INFO: renamed from: b */
    public static final ArrayList m10177b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            z15 z15Var = (z15) it.next();
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", z15Var.f20214a);
            bundle.putLong("event_timestamp", z15Var.f20215b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m10178c(File file, n91 n91Var, z80 z80Var) throws IOException {
        iz0 iz0Var;
        if (z80Var instanceof iz0) {
            iz0Var = (iz0) z80Var;
            int i = iz0Var.f7643c;
            if ((i & Integer.MIN_VALUE) != 0) {
                iz0Var.f7643c = i - Integer.MIN_VALUE;
            } else {
                iz0Var = new iz0(z80Var);
            }
        } else {
            iz0Var = new iz0(z80Var);
        }
        Object obj = iz0Var.f7642b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = iz0Var.f7643c;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                iz0Var.f7641a = file;
                iz0Var.f7643c = 1;
                Object objInvoke = n91Var.invoke(iz0Var);
                return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
            }
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            File file2 = iz0Var.f7641a;
            AbstractC2425a.m6890b(obj);
            return obj;
        } catch (IOException e) {
            if (e instanceof va0) {
                throw e;
            }
            file.getClass();
            if (!file.exists()) {
                throw yk3.m11644e(file, e);
            }
            if (file.isFile()) {
                if (file.canRead()) {
                    if (file.canWrite()) {
                        throw yk3.m11644e(file, e);
                    }
                    throw yk3.m11644e(file, e);
                }
                if (file.canWrite()) {
                    throw yk3.m11644e(file, e);
                }
                throw yk3.m11644e(file, e);
            }
            if (file.canRead()) {
                if (file.canWrite()) {
                    throw yk3.m11644e(file, e);
                }
                throw yk3.m11644e(file, e);
            }
            if (file.canWrite()) {
                throw yk3.m11644e(file, e);
            }
            throw yk3.m11644e(file, e);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final Set m10179d(ww3 ww3Var) {
        ww3Var.getClass();
        if (ww3Var instanceof InterfaceC2716qu) {
            return ((InterfaceC2716qu) ww3Var).mo9407a();
        }
        HashSet hashSet = new HashSet(ww3Var.mo352d());
        int iMo352d = ww3Var.mo352d();
        for (int i = 0; i < iMo352d; i++) {
            hashSet.add(ww3Var.mo353e(i));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: h */
    public static final String m10180h(C2757rs c2757rs, long j) {
        if (j == 0) {
            return "";
        }
        xv3 xv3Var = c2757rs.f14973a;
        if (xv3Var == null) {
            C0522cg.m1953m("Unreacheable");
            return null;
        }
        if (xv3Var.m11419b() < j) {
            byte[] bArrM4029o = g36.m4029o(c2757rs, (int) j);
            return nz1.m7910i(bArrM4029o, 0, bArrM4029o.length);
        }
        byte[] bArr = xv3Var.f19216a;
        int i = xv3Var.f19217b;
        String strM7910i = nz1.m7910i(bArr, i, Math.min(xv3Var.f19218c, ((int) j) + i));
        c2757rs.skip(j);
        return strM7910i;
    }

    /* JADX INFO: renamed from: i */
    public static final int m10181i(C2757rs c2757rs) throws EOFException {
        int i;
        int i2;
        int i3;
        c2757rs.mo4809d(1L);
        byte bM9639i = c2757rs.m9639i(0L);
        if ((bM9639i & 128) == 0) {
            i = bM9639i & 127;
            i3 = 0;
            i2 = 1;
        } else if ((bM9639i & 224) == 192) {
            i = bM9639i & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bM9639i & 240) == 224) {
            i = bM9639i & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bM9639i & 248) != 240) {
                c2757rs.skip(1L);
                return 65533;
            }
            i = bM9639i & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (c2757rs.f14975c < j) {
            StringBuilder sbM7639o = n32.m7639o(i2, "size < ", ": ");
            sbM7639o.append(c2757rs.f14975c);
            sbM7639o.append(" (to read code point prefixed 0x");
            char[] cArr = nz1.f11481d;
            sbM7639o.append(new String(new char[]{cArr[(bM9639i >> 4) & 15], cArr[bM9639i & 15]}));
            sbM7639o.append(')');
            throw new EOFException(sbM7639o.toString());
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bM9639i2 = c2757rs.m9639i(j2);
            if ((bM9639i2 & 192) != 128) {
                c2757rs.skip(j2);
                return 65533;
            }
            i = (i << 6) | (bM9639i2 & 63);
        }
        c2757rs.skip(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((55296 > i || i >= 57344) && i >= i3) {
            return i;
        }
        return 65533;
    }

    /* JADX INFO: renamed from: j */
    public static final ww3[] m10182j(List list) {
        ww3[] ww3VarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (ww3VarArr = (ww3[]) list.toArray(new ww3[0])) == null) ? f16547b : ww3VarArr;
    }

    /* JADX INFO: renamed from: k */
    public static final Object m10183k(vf0 vf0Var, ba1 ba1Var, z80 z80Var) {
        return vf0Var.mo10020a(new te3(ba1Var, null, 1), z80Var);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m10184l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static int m10185m(View view, int i) {
        Context context = view.getContext();
        Context context2 = view.getContext();
        String canonicalName = view.getClass().getCanonicalName();
        TypedValue typedValueM11651n = yk3.m11651n(context2, i);
        if (typedValueM11651n != null) {
            int i2 = typedValueM11651n.resourceId;
            return i2 != 0 ? context.getColor(i2) : typedValueM11651n.data;
        }
        qg1.m9204l("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", new Object[]{canonicalName, context2.getResources().getResourceName(i)});
        return 0;
    }

    /* JADX INFO: renamed from: n */
    public static Set m10186n(String str, Map map) {
        i64 i64VarValueOf;
        List listM2982X = dc0.m2982X(str, map);
        if (listM2982X == null) {
            return null;
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(i64.class);
        for (Object obj : listM2982X) {
            if (obj instanceof Double) {
                Double d = (Double) obj;
                int iIntValue = d.intValue();
                oq4.m8579S(obj, "Status code %s is not integral", ((double) iIntValue) == d.doubleValue());
                i64VarValueOf = j64.m6328d(iIntValue).f8230a;
                oq4.m8579S(obj, "Status code %s is not valid", i64VarValueOf.f7010a == d.intValue());
            } else {
                int i = 10;
                if (!(obj instanceof String)) {
                    StringBuilder sb = new StringBuilder("Can not convert status code ");
                    sb.append(obj);
                    Class<?> cls = obj.getClass();
                    sb.append(" to Status.Code, because its type is ");
                    sb.append(cls);
                    throw new j40(sb.toString(), i);
                }
                try {
                    i64VarValueOf = i64.valueOf((String) obj);
                } catch (IllegalArgumentException e) {
                    throw new j40("Status code " + obj + " is not valid", e, i);
                }
            }
            enumSetNoneOf.add(i64VarValueOf);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }

    /* JADX INFO: renamed from: o */
    public static List m10187o(Map map) {
        String strM2988d0;
        ArrayList arrayList = new ArrayList();
        if (map.containsKey("loadBalancingConfig")) {
            List listM2982X = dc0.m2982X("loadBalancingConfig", map);
            if (listM2982X == null) {
                listM2982X = null;
            } else {
                dc0.m2971L(listM2982X);
            }
            arrayList.addAll(listM2982X);
        }
        if (arrayList.isEmpty() && (strM2988d0 = dc0.m2988d0("loadBalancingPolicy", map)) != null) {
            arrayList.add(Collections.singletonMap(strM2988d0.toLowerCase(Locale.ROOT), Collections.EMPTY_MAP));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: p */
    public static final d42 m10188p(s42 s42Var) {
        e42 e42VarMo7534b = s42Var.mo7534b();
        if (e42VarMo7534b instanceof d42) {
            return (d42) e42VarMo7534b;
        }
        if (!(e42VarMo7534b instanceof km4)) {
            a73.m208s(e42VarMo7534b, "Only KClass supported as classifier, got ");
            return null;
        }
        throw new IllegalArgumentException("Captured type parameter " + e42VarMo7534b + " from generic non-reified function. Such functionality cannot be supported because " + e42VarMo7534b + " is erased, either specify serializer explicitly or make calling function inline with reified " + e42VarMo7534b + '.');
    }

    /* JADX INFO: renamed from: q */
    public static int m10189q(int i, int i2, float f) {
        return n10.m7609b(n10.m7611d(i2, Math.round(Color.alpha(i2) * f)), i);
    }

    /* JADX INFO: renamed from: r */
    public static w52 m10190r(i62 i62Var, l91 l91Var) {
        jg1 jg1Var = jg1.f8427f;
        int iOrdinal = i62Var.ordinal();
        if (iOrdinal == 0) {
            return new bb4(l91Var);
        }
        if (iOrdinal == 1) {
            ws3 ws3Var = new ws3();
            ws3Var.f18534a = l91Var;
            ws3Var.f18535b = jg1Var;
            return ws3Var;
        }
        if (iOrdinal != 2) {
            C0522cg.m1945e();
            return null;
        }
        po4 po4Var = new po4();
        po4Var.f13564a = l91Var;
        po4Var.f13565b = jg1Var;
        return po4Var;
    }

    /* JADX INFO: renamed from: s */
    public static bb4 m10191s(l91 l91Var) {
        l91Var.getClass();
        return new bb4(l91Var);
    }

    /* JADX INFO: renamed from: t */
    public static final String m10192t(d42 d42Var) {
        String strM3239f = ((C1337dz) d42Var).m3239f();
        if (strM3239f == null) {
            strM3239f = "<local class name not available>";
        }
        return n32.m7633i("Serializer for class '", strM3239f, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n");
    }

    /* JADX INFO: renamed from: u */
    public static final Object m10193u(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    /* JADX INFO: renamed from: x */
    public static final String m10194x(i44 i44Var) {
        i44Var.request(Long.MAX_VALUE);
        return m10180h(i44Var.mo4808a(), i44Var.mo4808a().f14975c);
    }

    /* JADX INFO: renamed from: y */
    public static final void m10195y(BroadcastReceiver broadcastReceiver, Context context, String str, n91 n91Var) {
        m10196z(broadcastReceiver, context, str, new C2431kq(n91Var, null));
    }

    /* JADX INFO: renamed from: z */
    public static final void m10196z(BroadcastReceiver broadcastReceiver, Context context, String str, da1 da1Var) {
        b43.f1297a.getClass();
        b43.m1329f(context);
        boolean zIsOrderedBroadcast = broadcastReceiver.isOrderedBroadcast();
        BroadcastReceiver.PendingResult pendingResultGoAsync = broadcastReceiver.goAsync();
        C2378jq c2378jq = new C2378jq(str, pendingResultGoAsync, Long.valueOf(RtspMediaSource.DEFAULT_TIMEOUT_MS));
        C2483lq c2483lq = new C2483lq(da1Var, zIsOrderedBroadcast, pendingResultGoAsync, null);
        C2533mq c2533mq = new C2533mq(c2378jq);
        AtomicBoolean atomicBoolean = xd4.f18916a;
        ym4.m11704s(b43.m1324a().mo3148d(), null, new y33(new pd4(c2483lq, c2533mq, null), null), 3);
    }

    /* JADX INFO: renamed from: A */
    public abstract boolean mo7317A(nx3 nx3Var);

    /* JADX INFO: renamed from: B */
    public abstract void mo7318B(nx3 nx3Var);

    /* JADX INFO: renamed from: e */
    public abstract boolean mo3278e(AbstractC1505h2 abstractC1505h2, C1297d2 c1297d2, C1297d2 c1297d3);

    /* JADX INFO: renamed from: f */
    public abstract boolean mo3279f(AbstractC1505h2 abstractC1505h2, Object obj, Object obj2);

    /* JADX INFO: renamed from: g */
    public abstract boolean mo3280g(AbstractC1505h2 abstractC1505h2, C1463g2 c1463g2, C1463g2 c1463g3);

    /* JADX INFO: renamed from: v */
    public abstract void mo3281v(C1463g2 c1463g2, C1463g2 c1463g3);

    /* JADX INFO: renamed from: w */
    public abstract void mo3282w(C1463g2 c1463g2, Thread thread);
}
