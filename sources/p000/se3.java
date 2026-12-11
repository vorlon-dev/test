package p000;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.widget.EditText;
import androidx.browser.customtabs.CustomTabsService;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.work.impl.WorkDatabase;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.Recaptcha;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.GenericIdpActivity;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.auth.AuthScheme;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;
import javax.crypto.Mac;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class se3 implements h93, sy1, fw0, OnCompleteListener, ic5, Continuation, oz5 {

    /* JADX INFO: renamed from: d */
    public static final Object f15400d = new Object();

    /* JADX INFO: renamed from: e */
    public static yw4 f15401e;

    /* JADX INFO: renamed from: f */
    public static se3 f15402f;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15403a;

    /* JADX INFO: renamed from: b */
    public Object f15404b;

    /* JADX INFO: renamed from: c */
    public Object f15405c;

    public se3(Context context, String str) {
        r55 r55VarM1293b;
        this.f15403a = 27;
        this.f15404b = str;
        try {
            sx5.m9921a();
            ay4 ay4Var = new ay4();
            String strConcat = "com.google.firebase.auth.api.crypto.".concat(str);
            if (context == null) {
                throw new IllegalArgumentException("need an Android context");
            }
            ay4Var.f1204a = context;
            ay4Var.f1205b = "GenericIdpKeyset";
            ay4Var.f1206c = strConcat;
            ay4Var.f1210g = cy5.f3327a;
            String strConcat2 = "android-keystore://firebear_master_key_id.".concat(str);
            if (!strConcat2.startsWith("android-keystore://")) {
                throw new IllegalArgumentException("key URI must start with android-keystore://");
            }
            ay4Var.f1207d = strConcat2;
            r55VarM1293b = ay4Var.m1293b();
            this.f15405c = r55VarM1293b;
        } catch (IOException e) {
            e = e;
            vc4.m10669v("Exception encountered during crypto setup:\n", e.getMessage(), "FirebearCryptoHelper");
            r55VarM1293b = null;
        } catch (GeneralSecurityException e2) {
            e = e2;
            vc4.m10669v("Exception encountered during crypto setup:\n", e.getMessage(), "FirebearCryptoHelper");
            r55VarM1293b = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static Task m9812f(Context context, Intent intent, boolean z) {
        yw4 yw4Var;
        int i = 3;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (f15400d) {
            try {
                if (f15401e == null) {
                    f15401e = new yw4(context);
                }
                yw4Var = f15401e;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            return yw4Var.m11800b(intent).continueWith(new ExecutorC2605od(1), new gu0(i));
        }
        if (by3.m1681k().m1697n(context)) {
            synchronized (jd1.f8347e) {
                try {
                    jd1.m6431i(context);
                    boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                    if (!booleanExtra) {
                        jd1.f8348f.m9402a();
                    }
                    yw4Var.m11800b(intent).addOnCompleteListener(new eh1(intent, 23));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            yw4Var.m11800b(intent);
        }
        return Tasks.forResult(-1);
    }

    /* JADX INFO: renamed from: q */
    public static se3 m9813q(Context context, String str) {
        se3 se3Var = f15402f;
        if (se3Var == null || !((String) se3Var.f15404b).equals(str)) {
            f15402f = new se3(context, str);
        }
        return f15402f;
    }

    /* JADX INFO: renamed from: r */
    public static se3 m9814r(vg6 vg6Var) throws GeneralSecurityException {
        int i = c06.f1934a[vg6Var.ordinal()];
        int i2 = 24;
        int i3 = 9;
        boolean z = false;
        if (i == 1) {
            return new se3(new qo5("HmacSha256", i3, z), vg6.f17676a, i2, z);
        }
        if (i == 2) {
            return new se3(new qo5("HmacSha384", i3, z), vg6.f17677b, i2, z);
        }
        if (i == 3) {
            return new se3(new qo5("HmacSha512", i3, z), vg6.f17678c, i2, z);
        }
        throw new GeneralSecurityException("invalid curve type: ".concat(String.valueOf(vg6Var)));
    }

    @Override // p000.oz5
    /* JADX INFO: renamed from: a */
    public byte[] mo6985a(byte[] bArr, bm0 bm0Var) throws GeneralSecurityException {
        vg6 vg6Var = (vg6) this.f15404b;
        byte[] bArrM3329b = ((e75) bm0Var.f1636b).m3329b();
        ECPrivateKeySpec eCPrivateKeySpec = new ECPrivateKeySpec(dc0.m3005u0(bArrM3329b), pd6.m8851X(vg6Var));
        wg6 wg6Var = wg6.f18314f;
        ECPrivateKey eCPrivateKey = (ECPrivateKey) ((KeyFactory) wg6Var.f18315a.zza("EC")).generatePrivate(eCPrivateKeySpec);
        ECParameterSpec eCParameterSpecM8851X = pd6.m8851X(vg6Var);
        byte[] bArrM8865f0 = pd6.m8865f0(eCPrivateKey, (ECPublicKey) ((KeyFactory) wg6Var.f18315a.zza("EC")).generatePublic(new ECPublicKeySpec(pd6.m8852Y(eCParameterSpecM8851X.getCurve(), ug6.f17012a, bArr), eCParameterSpecM8851X)));
        byte[] bArrM10754D = vx5.m10754D(bArr, ((e75) bm0Var.f1637c).m3329b());
        byte[] bArrM10754D2 = vx5.m10754D(yz5.f20175m, zza());
        qo5 qo5Var = (qo5) this.f15405c;
        int macLength = Mac.getInstance(qo5Var.f14300b).getMacLength();
        byte[] bArr2 = yz5.f20177o;
        Charset charset = m56.f10359a;
        return qo5Var.m9310a(macLength, qo5Var.m9311b(vx5.m10754D(bArr2, bArrM10754D2, "eae_prk".getBytes(charset), bArrM8865f0), null), vx5.m10754D(yz5.m11821b(2, macLength), bArr2, bArrM10754D2, "shared_secret".getBytes(charset), bArrM10754D));
    }

    @Override // p000.sy1
    /* JADX INFO: renamed from: b */
    public int mo6737b(char[] cArr, int i, int i2) throws EOFException {
        int i3;
        int iM10181i;
        i44 i44Var = (i44) this.f15405c;
        Character ch = (Character) this.f15404b;
        if (ch != null) {
            cArr[i] = ch.charValue();
            this.f15404b = null;
            i3 = 1;
        } else {
            i3 = 0;
        }
        while (i3 < i2 && !i44Var.mo4810e()) {
            if (i44Var instanceof C2757rs) {
                iM10181i = tx3.m10181i((C2757rs) i44Var);
            } else {
                i44Var.mo4809d(1L);
                byte bM9639i = i44Var.mo4808a().m9639i(0L);
                if ((bM9639i & 224) == 192) {
                    i44Var.mo4809d(2L);
                } else if ((bM9639i & 240) == 224) {
                    i44Var.mo4809d(3L);
                } else if ((bM9639i & 248) == 240) {
                    i44Var.mo4809d(4L);
                }
                iM10181i = tx3.m10181i(i44Var.mo4808a());
            }
            if (iM10181i <= 65535) {
                cArr[i + i3] = (char) iM10181i;
                i3++;
            } else {
                char c = (char) ((iM10181i >>> 10) + 55232);
                char c2 = (char) ((iM10181i & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320);
                cArr[i + i3] = c;
                int i4 = i3 + 1;
                if (i4 < i2) {
                    cArr[i4 + i] = c2;
                    i3 += 2;
                } else {
                    this.f15404b = Character.valueOf(c2);
                    i3 = i4;
                }
            }
        }
        if (i3 > 0) {
            return i3;
        }
        return -1;
    }

    @Override // p000.h93
    /* JADX INFO: renamed from: c */
    public Object mo3982c(d42 d42Var, ArrayList arrayList) {
        Object objM1370i;
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f15405c;
        Class clsM7202A = lh0.m7202A(d42Var);
        Object g93Var = concurrentHashMap.get(clsM7202A);
        if (g93Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsM7202A, (g93Var = new g93()))) != null) {
            g93Var = objPutIfAbsent;
        }
        g93 g93Var2 = (g93) g93Var;
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new w42((s42) it.next()));
        }
        ConcurrentHashMap concurrentHashMap2 = g93Var2.f5704a;
        Object obj = concurrentHashMap2.get(arrayList2);
        if (obj == null) {
            try {
                objM1370i = Result.m12273constructorimpl((r42) ((ba1) this.f15404b).invoke(d42Var, arrayList));
            } catch (Throwable th) {
                objM1370i = ba0.m1370i(th);
            }
            Result resultM12272boximpl = Result.m12272boximpl(objM1370i);
            Object objPutIfAbsent2 = concurrentHashMap2.putIfAbsent(arrayList2, resultM12272boximpl);
            obj = objPutIfAbsent2 == null ? resultM12272boximpl : objPutIfAbsent2;
        }
        obj.getClass();
        return ((Result) obj).m12282unboximpl();
    }

    /* JADX INFO: renamed from: d */
    public void m9815d(Object obj, String str) {
        int length = str.length();
        String strValueOf = String.valueOf(obj);
        ((ArrayList) this.f15404b).add(n32.m7636l(new StringBuilder(length + 1 + strValueOf.length()), str, "=", strValueOf));
    }

    /* JADX INFO: renamed from: e */
    public void m9816e(sl2 sl2Var) {
        ArrayList arrayList = (ArrayList) this.f15405c;
        jd1.m6448t(sl2Var, Constants.METHOD);
        arrayList.add(sl2Var);
    }

    /* JADX INFO: renamed from: g */
    public Object m9817g() {
        bs0 bs0Var = (bs0) this.f15404b;
        ArrayDeque arrayDeque = (ArrayDeque) ((SoftReference) bs0Var.get()).get();
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            bs0Var.set(new SoftReference(arrayDeque));
        }
        return !arrayDeque.isEmpty() ? arrayDeque.pop() : ((Supplier) this.f15405c).get();
    }

    @Override // p000.th3
    public Object get() {
        return new hl2((Context) ((gr3) this.f15404b).f6099b, (lx4) ((kl5) this.f15405c).get());
    }

    /* JADX INFO: renamed from: h */
    public C3045yf m9818h() {
        if (((IdentityHashMap) this.f15405c) != null) {
            for (Map.Entry entry : ((C3045yf) this.f15404b).f19636a.entrySet()) {
                if (!((IdentityHashMap) this.f15405c).containsKey(entry.getKey())) {
                    ((IdentityHashMap) this.f15405c).put((C2956wf) entry.getKey(), entry.getValue());
                }
            }
            this.f15404b = new C3045yf((IdentityHashMap) this.f15405c);
            this.f15405c = null;
        }
        return (C3045yf) this.f15404b;
    }

    /* JADX INFO: renamed from: i */
    public void m9819i() {
        String str = (String) this.f15404b;
        try {
            kz0 kz0Var = (kz0) this.f15405c;
            kz0Var.getClass();
            new File((File) kz0Var.f9546c, str).createNewFile();
        } catch (IOException e) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e);
        }
    }

    /* JADX INFO: renamed from: j */
    public Long m9820j(String str) {
        br3 br3Var = (br3) this.f15404b;
        fr3 fr3VarM3858o = fr3.m3858o(1, "SELECT long_value FROM Preference where `key`=?");
        fr3VarM3858o.mo3859B(1, str);
        br3Var.m1615b();
        Cursor cursorM1619k = br3Var.m1619k(fr3VarM3858o);
        try {
            Long lValueOf = null;
            if (cursorM1619k.moveToFirst() && !cursorM1619k.isNull(0)) {
                lValueOf = Long.valueOf(cursorM1619k.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorM1619k.close();
            fr3VarM3858o.m3866p();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m9821k(re3 re3Var) {
        br3 br3Var = (br3) this.f15404b;
        br3Var.m1615b();
        br3Var.m1616c();
        try {
            ((am0) this.f15405c).m403e(re3Var);
            br3Var.m1621m();
        } finally {
            br3Var.m1618j();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m9822l(k51 k51Var) {
        au0 au0Var = (au0) this.f15405c;
        r55 r55Var = (r55) this.f15404b;
        int i = k51Var.f8959b;
        if (i == 0) {
            au0Var.execute(new t45(r55Var, k51Var.f8958a, 6, false));
        } else {
            au0Var.execute(new RunnableC2539mv(r55Var, i));
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public void mo224m(pb5 pb5Var) {
        yd5 yd5Var = (yd5) pb5Var;
        ((m75) ((jf4) this.f15405c).f8405d).m7412w(new ue5(yd5Var.f19616b, yd5Var.f19615a, Long.valueOf(yk3.m11654q(yd5Var.f19615a)), AuthScheme.Bearer), null, null, Boolean.FALSE, null, (va5) this.f15404b, this);
    }

    /* JADX INFO: renamed from: n */
    public Task m9823n(final Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        final Context context = (Context) this.f15404b;
        ExecutorC2605od executorC2605od = (ExecutorC2605od) this.f15405c;
        boolean z = pd6.m8834A() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z2 = (intent.getFlags() & 268435456) != 0;
        return (!z || z2) ? Tasks.call(executorC2605od, new uf0(2, context, intent)).continueWithTask(executorC2605od, new Continuation() { // from class: qw0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return (pd6.m8834A() && ((Integer) task.getResult()).intValue() == 402) ? se3.m9812f(context, intent, z2).continueWith(new ExecutorC2605od(1), new gu0(2)) : task;
            }
        }) : m9812f(context, intent, z2);
    }

    /* JADX INFO: renamed from: o */
    public void m9824o(Object obj) {
        bs0 bs0Var = (bs0) this.f15404b;
        ArrayDeque arrayDeque = (ArrayDeque) ((SoftReference) bs0Var.get()).get();
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque();
            bs0Var.set(new SoftReference(arrayDeque));
        }
        if (arrayDeque.size() < 12) {
            arrayDeque.push(obj);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        switch (this.f15403a) {
            case 17:
                ((Map) ((wx4) this.f15405c).f18596c).remove((TaskCompletionSource) this.f15404b);
                break;
            default:
                GenericIdpActivity genericIdpActivity = (GenericIdpActivity) this.f15404b;
                String str = (String) this.f15405c;
                km5 km5Var = GenericIdpActivity.f2682c;
                if (genericIdpActivity.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW"), 0) == null) {
                    Log.e("GenericIdpActivity", "Device cannot resolve intent for: android.intent.action.VIEW");
                    genericIdpActivity.m2238k();
                } else {
                    List<ResolveInfo> listQueryIntentServices = genericIdpActivity.getPackageManager().queryIntentServices(new Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION), 0);
                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                        Intent intent = new Intent("android.intent.action.VIEW", (Uri) task.getResult());
                        intent.putExtra("com.android.browser.application_id", str);
                        Log.i("GenericIdpActivity", "Opening IDP Sign In link in a browser window.");
                        intent.addFlags(1073741824);
                        intent.addFlags(268435456);
                        genericIdpActivity.startActivity(intent);
                    } else {
                        ne0 ne0VarM7472a = new me0().m7472a();
                        Log.i("GenericIdpActivity", "Opening IDP Sign In link in a custom chrome tab.");
                        Uri uri = (Uri) task.getResult();
                        Intent intent2 = ne0VarM7472a.f11114a;
                        intent2.setData(uri);
                        genericIdpActivity.startActivity(intent2, ne0VarM7472a.f11115b);
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: p */
    public void m9825p(C2956wf c2956wf, Object obj) {
        if (((IdentityHashMap) this.f15405c) == null) {
            this.f15405c = new IdentityHashMap(1);
        }
        ((IdentityHashMap) this.f15405c).put(c2956wf, obj);
    }

    /* JADX INFO: renamed from: s */
    public String m9826s() {
        if (((r55) this.f15405c) == null) {
            Log.e("FirebearCryptoHelper", "KeysetManager failed to initialize - unable to get Public key");
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        l95 l95Var = new l95(byteArrayOutputStream, 2);
        try {
            synchronized (((r55) this.f15405c)) {
                ((r55) this.f15405c).m9465s().m1541R().m1539O(l95Var);
            }
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 8);
        } catch (IOException | GeneralSecurityException e) {
            vc4.m10669v("Exception encountered when attempting to get Public Key:\n", e.getMessage(), "FirebearCryptoHelper");
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public String m9827t(String str) {
        String str2;
        r55 r55Var = (r55) this.f15405c;
        if (r55Var == null) {
            Log.e("FirebearCryptoHelper", "KeysetManager failed to initialize - unable to decrypt payload");
            return null;
        }
        try {
            synchronized (r55Var) {
                bm0 bm0VarM9465s = ((r55) this.f15405c).m9465s();
                try {
                    if (jv5.m6603a()) {
                        throw new GeneralSecurityException("Cannot use non-FIPS-compliant HybridConfigurationV1 in FIPS mode");
                    }
                    str2 = new String(((gl5) bm0VarM9465s.m1532H(i15.f6919l, gl5.class)).mo3267a(Base64.decode(str, 8), null), StandardCharsets.UTF_8);
                } catch (GeneralSecurityException e) {
                    throw new IllegalStateException(e);
                }
            }
            return str2;
        } catch (GeneralSecurityException e2) {
            vc4.m10669v("Exception encountered while decrypting bytes:\n", e2.getMessage(), "FirebearCryptoHelper");
            return null;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        Bundle bundle;
        switch (this.f15403a) {
            case 19:
                hc1 hc1Var = (hc1) task.getResult();
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(((i95) ((m21) this.f15405c)).f7080c));
                C1508h5 c1508h5 = (C1508h5) this.f15404b;
                String str = hc1Var.f6497a;
                lh0.m7228k(str);
                return firebaseAuth.m2228n(c1508h5, str);
            case 21:
                if (!task.isSuccessful()) {
                    Exception exception = task.getException();
                    lh0.m7228k(exception);
                    String message = exception.getMessage();
                    lh0.m7228k(message);
                    return Tasks.forException(new ml5(message));
                }
                we5 we5Var = (we5) task.getResult();
                String str2 = we5Var.f18278a;
                if (lh0.m7219T(str2)) {
                    return Tasks.forException(new ml5(n32.m7632h("No Recaptcha Enterprise siteKey configured for tenant/project ", (String) this.f15404b)));
                }
                List listM3553d = f55.m3550f('/').m3553d(str2);
                String str3 = listM3553d.size() != 4 ? null : (String) listM3553d.get(3);
                if (TextUtils.isEmpty(str3)) {
                    return Tasks.forException(new Exception("Invalid siteKey format ".concat(str2)));
                }
                if (Log.isLoggable("RecaptchaHandler", 4)) {
                    Log.i("RecaptchaHandler", "Successfully obtained site key for tenant " + ((String) this.f15404b));
                }
                C0017ab c0017ab = (C0017ab) this.f15405c;
                jk4 jk4Var = (jk4) c0017ab.f184f;
                C0618a c0618a = (C0618a) c0017ab.f182d;
                c0618a.m2200a();
                Application application = (Application) c0618a.f2641a;
                jk4Var.getClass();
                Task<RecaptchaTasksClient> taskFetchTaskClient = Recaptcha.fetchTaskClient(application, str3);
                C0017ab c0017ab2 = (C0017ab) this.f15405c;
                String str4 = (String) this.f15404b;
                synchronized (c0017ab2.f179a) {
                    c0017ab2.f181c = we5Var;
                    ((HashMap) c0017ab2.f180b).put(str4, taskFetchTaskClient);
                    break;
                }
                return taskFetchTaskClient;
            case 23:
                boolean z = task.getException() instanceof vo4;
                dz5 dz5Var = (dz5) this.f15405c;
                tw5 tw5Var = (tw5) this.f15404b;
                if (z) {
                    return tw5Var.m10163c(dz5Var.m3253t());
                }
                if (!(task.getException() instanceof C2865u9)) {
                    return task;
                }
                C2865u9 c2865u9 = (C2865u9) task.getException();
                c2865u9.getClass();
                return c2865u9.getStatusCode() == 29514 ? tw5Var.m10163c(dz5Var.m3253t()) : task;
            case 28:
                FirebaseAuth firebaseAuth2 = (FirebaseAuth) this.f15405c;
                if (!task.isSuccessful()) {
                    Exception exception2 = task.getException();
                    lh0.m7228k(exception2);
                    return Tasks.forException(exception2);
                }
                kx4 kx4Var = firebaseAuth2.f2659e;
                String str5 = (String) this.f15404b;
                String str6 = ((hc1) task.getResult()).f6497a;
                lh0.m7228k(str6);
                String str7 = firebaseAuth2.f2665k;
                kx4Var.getClass();
                return kx4Var.m6982B(new k95(4, str5, str6, str7));
            default:
                qr3 qr3Var = (qr3) this.f15404b;
                Bundle bundle2 = (Bundle) this.f15405c;
                qr3Var.getClass();
                return (task.isSuccessful() && (bundle = (Bundle) task.getResult()) != null && bundle.containsKey("google.messenger")) ? qr3Var.m9323b(bundle2).onSuccessTask(wm0.f18454c, jk4.f8528b) : task;
        }
    }

    public String toString() {
        switch (this.f15403a) {
            case 11:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.f15405c.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.f15404b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            case 12:
            default:
                return super.toString();
            case 13:
                return "Request{url=" + ((mj1) this.f15404b) + '}';
        }
    }

    @Override // p000.oz5
    public byte[] zza() throws GeneralSecurityException {
        int i = c06.f1934a[((vg6) this.f15404b).ordinal()];
        if (i == 1) {
            return yz5.f20165c;
        }
        if (i == 2) {
            return yz5.f20166d;
        }
        if (i == 3) {
            return yz5.f20167e;
        }
        nl5.m7797e("Could not determine HPKE KEM ID");
        return null;
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public void mo12158zza(String str) {
        ((va5) this.f15404b).mo7394a(g36.m4036w(str));
    }

    public /* synthetic */ se3(int i, boolean z) {
        this.f15403a = i;
    }

    public /* synthetic */ se3(Object obj, Object obj2, int i, boolean z) {
        this.f15403a = i;
        this.f15404b = obj2;
        this.f15405c = obj;
    }

    public se3(wx4 wx4Var, TaskCompletionSource taskCompletionSource) {
        this.f15403a = 17;
        this.f15404b = taskCompletionSource;
        Objects.requireNonNull(wx4Var);
        this.f15405c = wx4Var;
    }

    public se3(IBinder iBinder) throws RemoteException {
        this.f15403a = 26;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f15404b = new Messenger(iBinder);
            this.f15405c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.f15405c = new on5(iBinder);
            this.f15404b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public /* synthetic */ se3(Object obj) {
        this.f15403a = 11;
        this.f15405c = obj;
        this.f15404b = new ArrayList();
    }

    public se3(f26 f26Var) {
        this.f15403a = 25;
        this.f15405c = f26Var;
    }

    public se3(WorkDatabase workDatabase) {
        this.f15403a = 0;
        this.f15404b = workDatabase;
        this.f15405c = new am0(workDatabase);
    }

    public se3(Supplier supplier) {
        this.f15403a = 15;
        this.f15405c = supplier;
        this.f15404b = new bs0(new C2134iy(4), 1);
    }

    public se3(bm0 bm0Var) {
        this.f15403a = 13;
        this.f15404b = (mj1) bm0Var.f1636b;
        eg1 eg1Var = (eg1) bm0Var.f1637c;
        eg1Var.getClass();
        this.f15405c = new r55(eg1Var);
    }

    public /* synthetic */ se3(int i, Object obj, Object obj2) {
        this.f15403a = i;
        this.f15404b = obj;
        this.f15405c = obj2;
    }

    public se3(i44 i44Var) {
        this.f15403a = 9;
        i44Var.getClass();
        this.f15405c = i44Var;
    }

    public se3(Context context) {
        this.f15403a = 1;
        this.f15404b = context;
        this.f15405c = new ExecutorC2605od(1);
    }

    public se3(ba1 ba1Var) {
        this.f15403a = 5;
        this.f15404b = ba1Var;
        this.f15405c = new ConcurrentHashMap();
    }

    public se3(ArrayList arrayList, ArrayList arrayList2) {
        this.f15403a = 8;
        int size = arrayList.size();
        this.f15404b = new int[size];
        this.f15405c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.f15404b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.f15405c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public se3(C3045yf c3045yf) {
        this.f15403a = 3;
        this.f15404b = c3045yf;
    }

    public se3(int i, int i2) {
        this.f15403a = 8;
        this.f15404b = new int[]{i, i2};
        this.f15405c = new float[]{0.0f, 1.0f};
    }

    public se3(int i, int i2, int i3) {
        this.f15403a = 8;
        this.f15404b = new int[]{i, i2, i3};
        this.f15405c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public se3(EditText editText) {
        this.f15403a = 7;
        this.f15404b = editText;
        fr0 fr0Var = new fr0(editText);
        this.f15405c = fr0Var;
        editText.addTextChangedListener(fr0Var);
        if (uq0.f17118b == null) {
            synchronized (uq0.f17117a) {
                try {
                    if (uq0.f17118b == null) {
                        uq0 uq0Var = new uq0();
                        try {
                            uq0.f17119c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, uq0.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        uq0.f17118b = uq0Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(uq0.f17118b);
    }

    public se3(int i) {
        this.f15403a = i;
        switch (i) {
            case 16:
                List list = Collections.EMPTY_LIST;
                this.f15404b = list;
                this.f15405c = list;
                break;
            default:
                this.f15404b = new AtomicLong();
                this.f15405c = new AtomicLong();
                break;
        }
    }
}
