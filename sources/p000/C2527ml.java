package p000;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import io.flutter.plugins.firebase.auth.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ml */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2527ml implements mb5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10670a;

    /* JADX INFO: renamed from: b */
    public Object f10671b;

    /* JADX INFO: renamed from: c */
    public Object f10672c;

    /* JADX INFO: renamed from: d */
    public Object f10673d;

    /* JADX INFO: renamed from: e */
    public Object f10674e;

    /* JADX INFO: renamed from: f */
    public Object f10675f;

    /* JADX INFO: renamed from: v */
    public Object f10676v;

    /* JADX INFO: renamed from: w */
    public Object f10677w;

    /* JADX INFO: renamed from: x */
    public Object f10678x;

    /* JADX INFO: renamed from: y */
    public Object f10679y;

    public C2527ml(Context context, j04 j04Var, sn5 sn5Var, gr3 gr3Var, kl5 kl5Var, ll5 ll5Var, C1466g5 c1466g5) {
        this.f10670a = 2;
        AtomicReference atomicReference = new AtomicReference();
        this.f10678x = atomicReference;
        this.f10679y = new AtomicReference(new TaskCompletionSource());
        this.f10673d = context;
        this.f10674e = j04Var;
        this.f10672c = sn5Var;
        this.f10675f = gr3Var;
        this.f10676v = kl5Var;
        this.f10677w = ll5Var;
        this.f10671b = c1466g5;
        atomicReference.set(sn5.m9883k(sn5Var));
    }

    /* JADX INFO: renamed from: d */
    public static void m7521d(String str, JSONObject jSONObject) {
        StringBuilder sbM1381t = ba0.m1381t(str);
        sbM1381t.append(jSONObject.toString());
        String string = sbM1381t.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", string, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public d04 m7522a(int i) throws Throwable {
        d04 d04Var = null;
        try {
            if (!ba0.m1364c(2, i)) {
                JSONObject jSONObjectM6878y = ((kl5) this.f10676v).m6878y();
                if (jSONObjectM6878y != null) {
                    d04 d04VarM4295x = ((gr3) this.f10675f).m4295x(jSONObjectM6878y);
                    m7521d("Loaded cached settings: ", jSONObjectM6878y);
                    ((sn5) this.f10672c).getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (ba0.m1364c(3, i) || d04VarM4295x.f3353c >= jCurrentTimeMillis) {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return d04VarM4295x;
                        } catch (Exception e) {
                            e = e;
                            d04Var = d04VarM4295x;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return d04Var;
                        }
                    }
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                        return null;
                    }
                } else if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "No cached settings data found.", null);
                }
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: b */
    public d04 m7523b() {
        return (d04) ((AtomicReference) this.f10678x).get();
    }

    /* JADX INFO: renamed from: c */
    public void m7524c(C1393em c1393em, int i) {
        byte[] bArr;
        long j;
        C1532hj c1532hj;
        String str;
        int i2;
        C0496bw c0496bwM8123c;
        String str2;
        Integer numValueOf;
        C2527ml c2527ml;
        long jMax;
        final C2527ml c2527ml2 = this;
        final C1393em c1393em2 = c1393em;
        byte[] bArr2 = c1393em2.f4465b;
        gs3 gs3Var = (gs3) c2527ml2.f10677w;
        xk4 xk4VarM4526a = ((hl2) c2527ml2.f10674e).m4526a(c1393em2.f4464a);
        long j2 = 0;
        while (true) {
            final int i3 = 0;
            if (!((Boolean) gs3Var.m4303L(new ab4(c2527ml2) { // from class: fp4

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C2527ml f5306b;

                {
                    this.f5306b = c2527ml2;
                }

                @Override // p000.ab4
                /* JADX INFO: renamed from: a */
                public final Object mo311a() {
                    Boolean bool;
                    int i4 = i3;
                    C1393em c1393em3 = c1393em2;
                    C2527ml c2527ml3 = this.f5306b;
                    switch (i4) {
                        case 0:
                            gs3 gs3Var2 = (gs3) c2527ml3.f10675f;
                            SQLiteDatabase sQLiteDatabaseM4304b = gs3Var2.m4304b();
                            sQLiteDatabaseM4304b.beginTransaction();
                            try {
                                Long lM4302i = gs3.m4302i(sQLiteDatabaseM4304b, c1393em3);
                                if (lM4302i == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = gs3Var2.m4304b().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM4302i.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseM4304b.setTransactionSuccessful();
                                sQLiteDatabaseM4304b.endTransaction();
                                return bool;
                            } catch (Throwable th2) {
                                sQLiteDatabaseM4304b.endTransaction();
                                throw th2;
                            }
                        default:
                            gs3 gs3Var3 = (gs3) c2527ml3.f10675f;
                            gs3Var3.getClass();
                            return (Iterable) gs3Var3.m4305o(new C2511m7(29, gs3Var3, c1393em3));
                    }
                }
            })).booleanValue()) {
                gs3Var.m4303L(new ub0(c2527ml2, j2, c1393em2));
                return;
            }
            final int i4 = 1;
            Iterable iterable = (Iterable) gs3Var.m4303L(new ab4(c2527ml2) { // from class: fp4

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C2527ml f5306b;

                {
                    this.f5306b = c2527ml2;
                }

                @Override // p000.ab4
                /* JADX INFO: renamed from: a */
                public final Object mo311a() {
                    Boolean bool;
                    int i5 = i4;
                    C1393em c1393em3 = c1393em2;
                    C2527ml c2527ml3 = this.f5306b;
                    switch (i5) {
                        case 0:
                            gs3 gs3Var2 = (gs3) c2527ml3.f10675f;
                            SQLiteDatabase sQLiteDatabaseM4304b = gs3Var2.m4304b();
                            sQLiteDatabaseM4304b.beginTransaction();
                            try {
                                Long lM4302i = gs3.m4302i(sQLiteDatabaseM4304b, c1393em3);
                                if (lM4302i == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = gs3Var2.m4304b().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM4302i.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseM4304b.setTransactionSuccessful();
                                sQLiteDatabaseM4304b.endTransaction();
                                return bool;
                            } catch (Throwable th2) {
                                sQLiteDatabaseM4304b.endTransaction();
                                throw th2;
                            }
                        default:
                            gs3 gs3Var3 = (gs3) c2527ml3.f10675f;
                            gs3Var3.getClass();
                            return (Iterable) gs3Var3.m4305o(new C2511m7(29, gs3Var3, c1393em3));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (xk4VarM4526a == null) {
                u30.m10304v("Uploader", "Unknown backend for %s, deleting event batch for it...", c1393em2);
                c1532hj = new C1532hj(3, -1L);
                bArr = bArr2;
                j = j2;
            } else {
                ArrayList<C0527cl> arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C2750rl) it.next()).f14860c);
                }
                if (bArr2 != null) {
                    gs3 gs3Var2 = (gs3) c2527ml2.f10679y;
                    Objects.requireNonNull(gs3Var2);
                    i00 i00Var = (i00) gs3Var.m4303L(new ep4(gs3Var2, i3));
                    C0483bl c0483bl = new C0483bl();
                    c0483bl.f1614h = new HashMap();
                    c0483bl.f1612f = Long.valueOf(((dl4) c2527ml2.f10671b).m3129a());
                    c0483bl.f1613g = Long.valueOf(((dl4) c2527ml2.f10678x).m3129a());
                    c0483bl.f1607a = "GDT_CLIENT_METRICS";
                    wr0 wr0Var = new wr0("proto");
                    i00Var.getClass();
                    lx4 lx4Var = fh3.f5055a;
                    lx4Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        lx4Var.m7346x(byteArrayOutputStream, i00Var);
                    } catch (IOException unused) {
                    }
                    c0483bl.f1611e = new sr0(wr0Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((C1288cw) xk4VarM4526a).m2800a(c0483bl.m1512b()));
                }
                C1288cw c1288cw = (C1288cw) xk4VarM4526a;
                HashMap map = new HashMap();
                for (C0527cl c0527cl : arrayList) {
                    String str3 = c0527cl.f2328a;
                    if (map.containsKey(str3)) {
                        ((List) map.get(str3)).add(c0527cl);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(c0527cl);
                        map.put(str3, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    C0527cl c0527cl2 = (C0527cl) ((List) entry.getValue()).get(0);
                    kj3 kj3Var = kj3.f9294a;
                    long jM3129a = c1288cw.f3278f.m3129a();
                    long jM3129a2 = c1288cw.f3277e.m3129a();
                    C2368jj c2368jj = new C2368jj(new C1483gj(Integer.valueOf(c0527cl2.m1992b("sdk-version")), c0527cl2.m1991a("model"), c0527cl2.m1991a("hardware"), c0527cl2.m1991a("device"), c0527cl2.m1991a("product"), c0527cl2.m1991a("os-uild"), c0527cl2.m1991a("manufacturer"), c0527cl2.m1991a("fingerprint"), c0527cl2.m1991a("locale"), c0527cl2.m1991a("country"), c0527cl2.m1991a("mcc_mnc"), c0527cl2.m1991a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (C0527cl c0527cl3 : (List) entry.getValue()) {
                        byte[] bArr3 = bArr2;
                        sr0 sr0Var = c0527cl3.f2330c;
                        byte[] bArr4 = c0527cl3.f2337j;
                        wr0 wr0Var2 = sr0Var.f15654a;
                        byte[] bArr5 = sr0Var.f15655b;
                        long j3 = j2;
                        if (wr0Var2.equals(new wr0("proto"))) {
                            c2527ml = new C2527ml(0);
                            c2527ml.f10677w = bArr5;
                        } else {
                            if (wr0Var2.equals(new wr0("json"))) {
                                String str4 = new String(bArr5, Charset.forName("UTF-8"));
                                C2527ml c2527ml3 = new C2527ml(0);
                                c2527ml3.f10671b = str4;
                                c2527ml = c2527ml3;
                            } else {
                                String strM10245C = u30.m10245C("CctTransportBackend");
                                if (Log.isLoggable(strM10245C, 5)) {
                                    Log.w(strM10245C, "Received event of unsupported encoding " + wr0Var2 + ". Skipping...");
                                }
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                        c2527ml.f10673d = Long.valueOf(c0527cl3.f2331d);
                        c2527ml.f10674e = Long.valueOf(c0527cl3.f2332e);
                        String str5 = (String) c0527cl3.f2333f.get("tz-offset");
                        c2527ml.f10675f = Long.valueOf(str5 == null ? 0L : Long.valueOf(str5).longValue());
                        c2527ml.f10678x = new C2707ql((js2) js2.f8671a.get(c0527cl3.m1992b("net-type")), (is2) is2.f7513a.get(c0527cl3.m1992b("mobile-subtype")));
                        Integer num = c0527cl3.f2329b;
                        if (num != null) {
                            c2527ml.f10672c = num;
                        }
                        Integer num2 = c0527cl3.f2334g;
                        if (num2 != null) {
                            C1485gl c1485gl = new C1485gl(new C1445fl(num2));
                            k40 k40Var = k40.f8938a;
                            c2527ml.f10676v = new C2417kj(c1485gl);
                        }
                        byte[] bArr6 = c0527cl3.f2336i;
                        if (bArr6 != null || bArr4 != null) {
                            if (bArr6 == null) {
                                bArr6 = null;
                            }
                            c2527ml.f10679y = new C1392el(bArr6, bArr4 != null ? bArr4 : null);
                        }
                        String strConcat = ((Long) c2527ml.f10673d) == null ? " eventTimeMs" : "";
                        if (((Long) c2527ml.f10674e) == null) {
                            strConcat = strConcat.concat(" eventUptimeMs");
                        }
                        if (((Long) c2527ml.f10675f) == null) {
                            strConcat = strConcat.concat(" timezoneOffsetSeconds");
                        }
                        if (!strConcat.isEmpty()) {
                            C0522cg.m1953m("Missing required properties:".concat(strConcat));
                            return;
                        } else {
                            arrayList4.add(new C2568nl(((Long) c2527ml.f10673d).longValue(), (Integer) c2527ml.f10672c, (C2417kj) c2527ml.f10676v, ((Long) c2527ml.f10674e).longValue(), (byte[]) c2527ml.f10677w, (String) c2527ml.f10671b, ((Long) c2527ml.f10675f).longValue(), (C2707ql) c2527ml.f10678x, (C1392el) c2527ml.f10679y));
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                    }
                    arrayList3.add(new C2618ol(jM3129a, jM3129a2, c2368jj, numValueOf, str2, arrayList4));
                }
                bArr = bArr2;
                j = j2;
                C1572ij c1572ij = new C1572ij(arrayList3);
                URL urlM2799b = c1288cw.f3276d;
                if (bArr != null) {
                    try {
                        C2383ju c2383juM6582a = C2383ju.m6582a(bArr);
                        str = c2383juM6582a.f8703b;
                        if (str == null) {
                            str = null;
                        }
                        String str6 = c2383juM6582a.f8702a;
                        if (str6 != null) {
                            urlM2799b = C1288cw.m2799b(str6);
                        }
                    } catch (IllegalArgumentException unused3) {
                        c1532hj = new C1532hj(3, -1L);
                    }
                } else {
                    str = null;
                }
                int i5 = 3;
                try {
                    int i6 = 6;
                    lx4 lx4Var2 = new lx4(urlM2799b, c1572ij, str, i6);
                    C2608og c2608og = new C2608og(c1288cw, i5);
                    int i7 = 5;
                    do {
                        c0496bwM8123c = c2608og.m8123c(lx4Var2);
                        URL url = (URL) c0496bwM8123c.f1798c;
                        if (url != null) {
                            u30.m10304v("CctTransportBackend", "Following redirect to: %s", url);
                            lx4Var2 = new lx4(url, (C1572ij) lx4Var2.f10256c, (String) lx4Var2.f10257d, i6);
                        } else {
                            lx4Var2 = null;
                        }
                        if (lx4Var2 == null) {
                            break;
                        } else {
                            i7--;
                        }
                    } while (i7 >= 1);
                    int i8 = c0496bwM8123c.f1797b;
                    if (i8 == 200) {
                        c1532hj = new C1532hj(1, c0496bwM8123c.f1796a);
                    } else if (i8 >= 500 || i8 == 404) {
                        c1532hj = new C1532hj(2, -1L);
                    } else if (i8 == 400) {
                        try {
                            c1532hj = new C1532hj(4, -1L);
                        } catch (IOException e) {
                            e = e;
                            u30.m10306w(e, "CctTransportBackend", "Could not make request to the backend");
                            i2 = 2;
                            c1532hj = new C1532hj(2, -1L);
                        }
                    } else {
                        c1532hj = new C1532hj(3, -1L);
                    }
                } catch (IOException e2) {
                    e = e2;
                }
            }
            i2 = 2;
            int i9 = c1532hj.f6629a;
            if (i9 == i2) {
                gs3Var.m4303L(new kl0(this, iterable, c1393em, j));
                ((lx4) this.f10672c).m7334M(c1393em, i + 1, true);
                return;
            }
            long j4 = j;
            gs3Var.m4303L(new ck4(i2, this, iterable));
            if (i9 == 1) {
                jMax = Math.max(j4, c1532hj.f6630b);
                if (bArr != null) {
                    gs3Var.m4303L(new eh1(this, 20));
                }
            } else {
                if (i9 == 4) {
                    HashMap map2 = new HashMap();
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        String str7 = ((C2750rl) it2.next()).f14860c.f2328a;
                        if (map2.containsKey(str7)) {
                            map2.put(str7, Integer.valueOf(((Integer) map2.get(str7)).intValue() + 1));
                        } else {
                            map2.put(str7, 1);
                        }
                    }
                    gs3Var.m4303L(new ck4(3, this, map2));
                }
                jMax = j4;
            }
            c1393em2 = c1393em;
            j2 = jMax;
            c2527ml2 = this;
            bArr2 = bArr;
        }
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public String mo12156zza() throws JSONException {
        switch (this.f10670a) {
            case 4:
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("returnSecureToken", true);
                v45 v45Var = (v45) this.f10678x;
                if (!((List) v45Var.f17465b).isEmpty()) {
                    List list = (List) v45Var.f17465b;
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < list.size(); i++) {
                        jSONArray.put(list.get(i));
                    }
                    jSONObject.put("deleteProvider", jSONArray);
                }
                List list2 = (List) ((v45) this.f10677w).f17465b;
                int size = list2.size();
                int[] iArr = new int[size];
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    String str = (String) list2.get(i2);
                    str.getClass();
                    int i3 = 2;
                    switch (str) {
                        case "DISPLAY_NAME":
                            break;
                        case "EMAIL":
                            i3 = 1;
                            break;
                        case "PHOTO_URL":
                            i3 = 4;
                            break;
                        case "PASSWORD":
                            i3 = 5;
                            break;
                        default:
                            i3 = 0;
                            break;
                    }
                    iArr[i2] = i3;
                }
                if (size > 0) {
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i4 = 0; i4 < size; i4++) {
                        jSONArray2.put(iArr[i4]);
                    }
                    jSONObject.put("deleteAttribute", jSONArray2);
                }
                String str2 = (String) this.f10671b;
                if (str2 != null) {
                    jSONObject.put(Constants.ID_TOKEN, str2);
                }
                String str3 = (String) this.f10674e;
                if (str3 != null) {
                    jSONObject.put(Constants.EMAIL, str3);
                }
                String str4 = (String) this.f10675f;
                if (str4 != null) {
                    jSONObject.put("password", str4);
                }
                String str5 = (String) this.f10673d;
                if (str5 != null) {
                    jSONObject.put("displayName", str5);
                }
                String str6 = (String) this.f10676v;
                if (str6 != null) {
                    jSONObject.put("photoUrl", str6);
                }
                String str7 = (String) this.f10672c;
                if (str7 != null) {
                    jSONObject.put("oobCode", str7);
                }
                String str8 = (String) this.f10679y;
                if (str8 != null) {
                    jSONObject.put("tenantId", str8);
                }
                return jSONObject.toString();
            default:
                String str9 = (String) this.f10677w;
                String str10 = (String) this.f10676v;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("mfaPendingCredential", (String) this.f10673d);
                jSONObject2.put("mfaEnrollmentId", (String) this.f10674e);
                ((String) this.f10671b).getClass();
                jSONObject2.put("mfaProvider", 1);
                String str11 = (String) this.f10672c;
                if (str11 != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("phoneNumber", str11);
                    if (!TextUtils.isEmpty(str10)) {
                        jSONObject3.put("recaptchaToken", str10);
                    }
                    if (!TextUtils.isEmpty(str9)) {
                        jSONObject3.put("playIntegrityToken", str9);
                    }
                    String str12 = (String) this.f10678x;
                    if (str12 != null) {
                        tx3.m10174L(jSONObject3, "captchaResponse", str12);
                    } else {
                        jSONObject3.put("clientType", "CLIENT_TYPE_ANDROID");
                    }
                    qo5 qo5Var = (qo5) this.f10679y;
                    if (qo5Var != null) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("appSignatureHash", qo5Var.f14300b);
                        jSONObject3.put("autoRetrievalInfo", jSONObject4);
                    }
                    jSONObject2.put("phoneSignInInfo", jSONObject3);
                }
                return jSONObject2.toString();
        }
    }

    public C2527ml(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f10670a = 5;
        lh0.m7225h(Constants.SIGN_IN_METHOD_PHONE);
        this.f10671b = Constants.SIGN_IN_METHOD_PHONE;
        lh0.m7225h(str);
        this.f10673d = str;
        lh0.m7225h(str2);
        this.f10674e = str2;
        this.f10672c = str3;
        this.f10675f = str4;
        this.f10676v = str5;
        this.f10677w = str6;
        this.f10678x = str7;
    }

    public /* synthetic */ C2527ml(int i) {
        this.f10670a = i;
    }

    public C2527ml(Context context, hl2 hl2Var, gs3 gs3Var, lx4 lx4Var, Executor executor, gs3 gs3Var2, dl4 dl4Var, dl4 dl4Var2, gs3 gs3Var3) {
        this.f10670a = 3;
        this.f10673d = context;
        this.f10674e = hl2Var;
        this.f10675f = gs3Var;
        this.f10672c = lx4Var;
        this.f10676v = executor;
        this.f10677w = gs3Var2;
        this.f10671b = dl4Var;
        this.f10678x = dl4Var2;
        this.f10679y = gs3Var3;
    }

    public C2527ml() {
        this.f10670a = 4;
        this.f10677w = new v45(0);
        this.f10678x = new v45(0);
    }
}
