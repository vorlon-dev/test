package p000;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import io.flutter.embedding.android.KeyboardMap;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.math.RoundingMode;
import java.net.Socket;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import javax.crypto.Mac;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ym4 implements i76, j66 {

    /* JADX INFO: renamed from: a */
    public static final ExecutorC2605od f19841a = new ExecutorC2605od(1);

    /* JADX INFO: renamed from: b */
    public static final jc4 f19842b = new jc4(23);

    /* JADX INFO: renamed from: c */
    public static final sw0 f19843c;

    /* JADX INFO: renamed from: d */
    public static final sw0[] f19844d;

    /* JADX INFO: renamed from: e */
    public static final String[] f19845e;

    /* JADX INFO: renamed from: f */
    public static final String[] f19846f;

    /* JADX INFO: renamed from: v */
    public static final String[] f19847v;

    /* JADX INFO: renamed from: w */
    public static final String[] f19848w;

    static {
        sw0 sw0Var = new sw0("sms_code_autofill", 2L);
        sw0 sw0Var2 = new sw0("sms_code_browser", 2L);
        sw0 sw0Var3 = new sw0("sms_retrieve", 1L);
        f19843c = sw0Var3;
        f19844d = new sw0[]{sw0Var, sw0Var2, sw0Var3, new sw0("user_consent", 3L)};
        f19845e = new String[]{"ga_conversion", "engagement_time_msec", "exposure_time", "ad_event_id", "ad_unit_id", "ga_error", "ga_error_value", "ga_error_length", "ga_event_origin", "ga_screen", "ga_screen_class", "ga_screen_id", "ga_previous_screen", "ga_previous_class", "ga_previous_id", "manual_tracking", "message_device_time", "message_id", "message_name", "message_time", "message_tracking_id", "message_type", "previous_app_version", "previous_os_version", "topic", "update_with_analytics", "previous_first_open_count", "system_app", "system_app_update", "previous_install_count", "ga_event_id", "ga_extra_params_ct", "ga_group_name", "ga_list_length", "ga_index", "ga_event_name", "campaign_info_source", "cached_campaign", "deferred_analytics_collection", "ga_session_number", "ga_session_id", "campaign_extra_referrer", "app_in_background", "firebase_feature_rollouts", "customer_type", "firebase_conversion", "firebase_error", "firebase_error_value", "firebase_error_length", "firebase_event_origin", "firebase_screen", "firebase_screen_class", "firebase_screen_id", "firebase_previous_screen", "firebase_previous_class", "firebase_previous_id", "session_number", "session_id"};
        f19846f = new String[]{"_c", "_et", "_xt", "_aeid", "_ai", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_mst", "_ndt", "_nmid", "_nmn", "_nmt", "_nmtid", "_nmc", "_pv", "_po", "_nt", "_uwa", "_pfo", "_sys", "_sysu", "_pin", "_eid", "_epc", "_gn", "_ll", "_i", "_en", "_cis", "_cc", "_dac", "_sno", "_sid", "_cer", "_aib", "_ffr", "_ct", "_c", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_sno", "_sid"};
        f19847v = new String[]{"items"};
        f19848w = new String[]{"affiliation", "coupon", "creative_name", "creative_slot", "currency", "_ct", "discount", "index", "item_id", "item_brand", "item_category", "item_category2", "item_category3", "item_category4", "item_category5", "item_list_name", "item_list_id", "item_name", "item_variant", "location_id", "payment_type", "price", "promotion_id", "promotion_name", "quantity", "shipping", "shipping_tier", "tax", "transaction_id", "value", "item_list", "checkout_step", "checkout_option", "item_location_id"};
    }

    /* JADX INFO: renamed from: A */
    public static void m11668A(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            rx1.m9696i(context, broadcastReceiver, intentFilter);
        } else if (i >= 26) {
            rx1.m9695h(context, broadcastReceiver, intentFilter);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, null, null);
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m11669B(Activity activity, String[] strArr, int i) {
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (TextUtils.isEmpty(strArr[i2])) {
                C0522cg.m1952l(vc4.m10665r(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
                return;
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i2], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i2));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < strArr.length; i4++) {
                if (!hashSet.contains(Integer.valueOf(i4))) {
                    strArr2[i3] = strArr[i4];
                    i3++;
                }
            }
        }
        if (activity instanceof y61) {
            ((y61) activity).validateRequestPermissionsRequestCode(i);
        }
        activity.requestPermissions(strArr, i);
    }

    /* JADX INFO: renamed from: C */
    public static Object m11670C(ba1 ba1Var) {
        return m11671D(jr0.f8629a, ba1Var);
    }

    /* JADX INFO: renamed from: D */
    public static final Object m11671D(fa0 fa0Var, ba1 ba1Var) throws Throwable {
        ht0 ht0VarM1922a;
        fa0 fa0VarM10763b;
        long jMo4557U;
        ea0 ea0Var = jg1.f8423b;
        ha0 ha0Var = (ha0) fa0Var.get(ea0Var);
        jr0 jr0Var = jr0.f8629a;
        if (ha0Var == null) {
            ht0VarM1922a = cd4.m1922a();
            fa0VarM10763b = vx5.m10763b(jr0Var, fa0Var.plus(ht0VarM1922a), true);
            kj0 kj0Var = in0.f7320a;
            if (fa0VarM10763b != kj0Var && fa0VarM10763b.get(ea0Var) == null) {
                fa0VarM10763b = fa0VarM10763b.plus(kj0Var);
            }
        } else {
            ht0VarM1922a = (ht0) cd4.f2185a.get();
            fa0VarM10763b = vx5.m10763b(jr0Var, fa0Var, true);
            kj0 kj0Var2 = in0.f7320a;
            if (fa0VarM10763b != kj0Var2 && fa0VarM10763b.get(ea0Var) == null) {
                fa0VarM10763b = fa0VarM10763b.plus(kj0Var2);
            }
        }
        C2927vp c2927vp = new C2927vp(fa0VarM10763b, Thread.currentThread(), ht0VarM1922a);
        c2927vp.m10544Q(sa0.f15290a, c2927vp, ba1Var);
        ht0 ht0Var = c2927vp.f17793e;
        if (ht0Var != null) {
            int i = ht0.f6780e;
            ht0Var.m4556T(false);
        }
        while (true) {
            if (ht0Var != null) {
                try {
                    jMo4557U = ht0Var.mo4557U();
                } catch (Throwable th) {
                    if (ht0Var != null) {
                        int i2 = ht0.f6780e;
                        ht0Var.m4554Q(false);
                    }
                    throw th;
                }
            } else {
                jMo4557U = Long.MAX_VALUE;
            }
            if (c2927vp.isCompleted()) {
                break;
            }
            LockSupport.parkNanos(c2927vp, jMo4557U);
            if (Thread.interrupted()) {
                c2927vp.m1784h(new InterruptedException());
            }
        }
        if (ht0Var != null) {
            int i3 = ht0.f6780e;
            ht0Var.m4554Q(false);
        }
        Object objM11767A = AbstractC3062yw.m11767A(c22.f1977a.get(c2927vp));
        i40 i40Var = objM11767A instanceof i40 ? (i40) objM11767A : null;
        if (i40Var == null) {
            return objM11767A;
        }
        throw i40Var.f6952a;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m11672E(Activity activity, String str) {
        int i = Build.VERSION.SDK_INT;
        if (i < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return false;
        }
        if (i >= 32) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        if (i != 31) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        try {
            return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* JADX INFO: renamed from: F */
    public static final C1528hf m11673F(Socket socket) throws IOException {
        e44 e44Var = new e44(socket);
        OutputStream outputStream = socket.getOutputStream();
        outputStream.getClass();
        return new C1528hf(0, e44Var, new C1528hf(1, outputStream, e44Var));
    }

    /* JADX INFO: renamed from: G */
    public static final C2363jf m11674G(InputStream inputStream) {
        inputStream.getClass();
        return new C2363jf(inputStream, new ze4());
    }

    /* JADX INFO: renamed from: H */
    public static final C2363jf m11675H(Socket socket) throws IOException {
        e44 e44Var = new e44(socket);
        InputStream inputStream = socket.getInputStream();
        inputStream.getClass();
        return new C2363jf(e44Var, new C2363jf(inputStream, e44Var));
    }

    /* JADX INFO: renamed from: I */
    public static final sy0 m11676I(File file) {
        List list;
        String path = file.getPath();
        path.getClass();
        int iM11702q = m11702q(path);
        String strSubstring = path.substring(0, iM11702q);
        String strSubstring2 = path.substring(iM11702q);
        if (strSubstring2.length() == 0) {
            list = mr0.f10746a;
        } else {
            List listM8002w1 = o74.m8002w1(strSubstring2, new char[]{File.separatorChar});
            ArrayList arrayList = new ArrayList(j10.m6215t0(listM8002w1, 10));
            Iterator it = listM8002w1.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            list = arrayList;
        }
        return new sy0(new File(strSubstring), list);
    }

    /* JADX INFO: renamed from: J */
    public static final void m11677J(int i, String str, String str2) {
        throw new IllegalArgumentException("Expected " + str2 + " at index " + i + ", but was '" + str.charAt(i) + '\'');
    }

    /* JADX INFO: renamed from: K */
    public static final Object m11678K(fa0 fa0Var, ba1 ba1Var, Continuation continuation) throws Throwable {
        Object objM11767A;
        fa0 context = continuation.getContext();
        fa0 fa0VarPlus = !((Boolean) fa0Var.fold(Boolean.FALSE, new C2996xd(11))).booleanValue() ? context.plus(fa0Var) : vx5.m10763b(context, fa0Var, false);
        g36.m4019e(fa0VarPlus);
        if (fa0VarPlus == context) {
            au3 au3Var = new au3(fa0VarPlus, continuation);
            objM11767A = lh0.m7212M(au3Var, true, au3Var, ba1Var);
        } else {
            jg1 jg1Var = jg1.f8423b;
            if (nz1.m7903b(fa0VarPlus.get(jg1Var), context.get(jg1Var))) {
                do4 do4Var = new do4(fa0VarPlus, continuation);
                fa0 fa0Var2 = do4Var.f17379c;
                Object objM8083f0 = AbstractC2606oe.m8083f0(fa0Var2, null);
                try {
                    Object objM7212M = lh0.m7212M(do4Var, true, do4Var, ba1Var);
                    AbstractC2606oe.m8067V(fa0Var2, objM8083f0);
                    objM11767A = objM7212M;
                } catch (Throwable th) {
                    AbstractC2606oe.m8067V(fa0Var2, objM8083f0);
                    throw th;
                }
            } else {
                bn0 bn0Var = new bn0(fa0VarPlus, continuation);
                rl5.m9601y(ba1Var, bn0Var, bn0Var);
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = bn0.f1641e;
                do {
                    int i = atomicIntegerFieldUpdater.get(bn0Var);
                    if (i != 0) {
                        if (i != 2) {
                            C0522cg.m1953m("Already suspended");
                            return null;
                        }
                        objM11767A = AbstractC3062yw.m11767A(c22.f1977a.get(bn0Var));
                        if (objM11767A instanceof i40) {
                            throw ((i40) objM11767A).f6952a;
                        }
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(bn0Var, 0, 1));
                objM11767A = vz1.getCOROUTINE_SUSPENDED();
            }
        }
        vz1.getCOROUTINE_SUSPENDED();
        return objM11767A;
    }

    /* JADX INFO: renamed from: L */
    public static void m11679L(File file, nz0 nz0Var) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                if (!((Boolean) nz0Var.invoke(fileOutputStream)).booleanValue()) {
                    throw new IOException("Unable to write compressed image.");
                }
                fileOutputStream.flush();
                Unit unit = Unit.INSTANCE;
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC3062yw.m11776e(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            file.delete();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m11680M(File file, byte[] bArr) throws IOException {
        bArr.getClass();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            Unit unit = Unit.INSTANCE;
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3062yw.m11776e(fileOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0199 A[Catch: all -> 0x01af, TRY_LEAVE, TryCatch #9 {all -> 0x01af, blocks: (B:103:0x018d, B:105:0x0199, B:116:0x01b2, B:117:0x01b7), top: B:280:0x018d }] */
    /* JADX WARN: Code duplicated, block: B:116:0x01b2 A[Catch: all -> 0x01af, TRY_ENTER, TryCatch #9 {all -> 0x01af, blocks: (B:103:0x018d, B:105:0x0199, B:116:0x01b2, B:117:0x01b7), top: B:280:0x018d }] */
    /* JADX WARN: Code duplicated, block: B:123:0x01c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x01c3 A[Catch: IllegalStateException -> 0x01a8, IOException -> 0x01ab, FileNotFoundException -> 0x01ad, TRY_LEAVE, TryCatch #37 {FileNotFoundException -> 0x01ad, IOException -> 0x01ab, IllegalStateException -> 0x01a8, blocks: (B:101:0x0185, B:106:0x01a3, B:124:0x01c3, B:122:0x01c0, B:121:0x01bd), top: B:317:0x0185 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:141:0x0203 A[Catch: all -> 0x0212, TRY_LEAVE, TryCatch #31 {all -> 0x0212, blocks: (B:139:0x01f7, B:141:0x0203, B:150:0x0215), top: B:307:0x01f7, outer: #38 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0215 A[Catch: all -> 0x0212, TRY_ENTER, TRY_LEAVE, TryCatch #31 {all -> 0x0212, blocks: (B:139:0x01f7, B:141:0x0203, B:150:0x0215), top: B:307:0x01f7, outer: #38 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0234  */
    /* JADX WARN: Code duplicated, block: B:165:0x023e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0242  */
    /* JADX WARN: Code duplicated, block: B:176:0x0264 A[Catch: all -> 0x02a5, TryCatch #5 {all -> 0x02a5, blocks: (B:174:0x025e, B:176:0x0264, B:177:0x0268, B:179:0x026e), top: B:274:0x025e }] */
    /* JADX WARN: Code duplicated, block: B:179:0x026e A[Catch: all -> 0x02a5, TRY_LEAVE, TryCatch #5 {all -> 0x02a5, blocks: (B:174:0x025e, B:176:0x0264, B:177:0x0268, B:179:0x026e), top: B:274:0x025e }] */
    /* JADX WARN: Code duplicated, block: B:248:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:253:0x0306  */
    /* JADX WARN: Code duplicated, block: B:260:0x0314  */
    /* JADX WARN: Code duplicated, block: B:274:0x025e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x018d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x012a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x0246 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:0x01f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:318:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0101  */
    /* JADX WARN: Code duplicated, block: B:64:0x0134 A[Catch: all -> 0x0147, IllegalStateException -> 0x014a, IOException -> 0x014c, TRY_LEAVE, TryCatch #28 {IOException -> 0x014c, blocks: (B:62:0x012a, B:64:0x0134, B:75:0x014e, B:76:0x0153), top: B:302:0x012a, outer: #22 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x014e A[Catch: all -> 0x0147, IllegalStateException -> 0x014a, IOException -> 0x014c, TRY_ENTER, TryCatch #28 {IOException -> 0x014c, blocks: (B:62:0x012a, B:64:0x0134, B:75:0x014e, B:76:0x0153), top: B:302:0x012a, outer: #22 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX INFO: renamed from: N */
    public static void m11681N(Context context, Executor executor, qg3 qg3Var, boolean z) throws Throwable {
        byte[] bArr;
        boolean z2;
        FileInputStream fileInputStreamM3673a;
        lm0[] lm0VarArrM8568H;
        lm0[] lm0VarArr;
        qg3 qg3Var2;
        lm0[] lm0VarArr2;
        byte[] bArr2;
        byte[] bArr3;
        Object obj;
        ?? r14;
        int i;
        ?? r15;
        boolean z3;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        FileChannel channel;
        FileLock fileLockTryLock;
        byte[] bArr4;
        int i2;
        ?? r16;
        boolean z4;
        ByteArrayOutputStream byteArrayOutputStream;
        int i3;
        fm0 fm0Var;
        FileInputStream fileInputStreamM3673a2;
        ?? r17;
        ?? r7;
        boolean z5;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j = dataInputStream.readLong();
                            dataInputStream.close();
                            z5 = j == packageInfo.lastUpdateTime;
                            if (z5) {
                                qg3Var.mo6386g(2, null);
                            }
                        } catch (Throwable th3) {
                            try {
                                dataInputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException unused) {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                if (z5) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    tg3.m10037c(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            byte[] bArr5 = oq4.f12853c;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            fm0 fm0Var2 = new fm0();
            fm0Var2.f5127b = false;
            fm0Var2.f5128c = executor;
            fm0Var2.f5129d = qg3Var;
            fm0Var2.f5126a = name;
            fm0Var2.f5132v = file2;
            int i4 = Build.VERSION.SDK_INT;
            if (i4 < 31) {
                switch (i4) {
                    case 24:
                    case 25:
                        bArr = i15.f6915h;
                        break;
                    case 26:
                        bArr = i15.f6914g;
                        break;
                    case 27:
                        bArr = i15.f6913f;
                        break;
                    case 28:
                    case 29:
                    case 30:
                        bArr = i15.f6912e;
                        break;
                    default:
                        bArr = null;
                        break;
                }
            } else {
                bArr = i15.f6911d;
            }
            fm0Var2.f5130e = bArr;
            byte[] bArr6 = (byte[]) fm0Var2.f5130e;
            if (bArr6 != null) {
                if (!file2.exists()) {
                    try {
                        if (file2.createNewFile()) {
                            fm0Var2.f5127b = true;
                            fileInputStreamM3673a = fm0Var2.m3673a(assets, "dexopt/baseline.prof");
                            ?? r18 = "Invalid magic";
                            if (fileInputStreamM3673a != null) {
                                if (Arrays.equals(bArr5, u30.m10254L(fileInputStreamM3673a, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                lm0VarArrM8568H = oq4.m8568H(fileInputStreamM3673a, u30.m10254L(fileInputStreamM3673a, 4), fm0Var2.f5126a);
                                fileInputStreamM3673a.close();
                                fm0Var2.f5133w = lm0VarArrM8568H;
                            }
                            lm0VarArr = (lm0[]) fm0Var2.f5133w;
                            if (lm0VarArr != null) {
                                fileInputStreamM3673a2 = fm0Var2.m3673a(assets, "dexopt/baseline.profm");
                                if (fileInputStreamM3673a2 == null) {
                                    if (fileInputStreamM3673a2 != null) {
                                        fileInputStreamM3673a2.close();
                                    }
                                    fm0Var = null;
                                } else {
                                    if (Arrays.equals(oq4.f12854d, u30.m10254L(fileInputStreamM3673a2, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    fm0Var2.f5133w = oq4.m8565E(fileInputStreamM3673a2, u30.m10254L(fileInputStreamM3673a2, 4), bArr6, lm0VarArr);
                                    fileInputStreamM3673a2.close();
                                    fm0Var = fm0Var2;
                                }
                                if (fm0Var != null) {
                                    fm0Var2 = fm0Var;
                                }
                            }
                            qg3Var2 = (qg3) fm0Var2.f5129d;
                            lm0VarArr2 = (lm0[]) fm0Var2.f5133w;
                            bArr2 = (byte[]) fm0Var2.f5130e;
                            if (lm0VarArr2 != null) {
                                if (fm0Var2.f5127b) {
                                    C0522cg.m1953m("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                byteArrayOutputStream.write(bArr5);
                                byteArrayOutputStream.write(bArr2);
                                if (oq4.m8577Q(byteArrayOutputStream, bArr2, lm0VarArr2)) {
                                    fm0Var2.f5131f = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    fm0Var2.f5133w = null;
                                } else {
                                    qg3Var2.mo6386g(5, null);
                                    fm0Var2.f5133w = null;
                                    byteArrayOutputStream.close();
                                }
                            }
                            bArr3 = (byte[]) fm0Var2.f5131f;
                            if (bArr3 != null) {
                                if (fm0Var2.f5127b) {
                                    C0522cg.m1953m("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                fileOutputStream = new FileOutputStream((File) fm0Var2.f5132v);
                                channel = fileOutputStream.getChannel();
                                fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null) {
                                    if (fileLockTryLock.isValid()) {
                                        bArr4 = new byte[512];
                                        while (true) {
                                            i2 = byteArrayInputStream.read(bArr4);
                                            if (i2 > 0) {
                                                fileOutputStream.write(bArr4, 0, i2);
                                            } else {
                                                r16 = 1;
                                                fm0Var2.m3674b(1, null);
                                                fileLockTryLock.close();
                                                channel.close();
                                                fileOutputStream.close();
                                                byteArrayInputStream.close();
                                                fm0Var2.f5131f = null;
                                                fm0Var2.f5133w = null;
                                                z3 = true;
                                            }
                                        }
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            }
                            z3 = false;
                            r16 = 1;
                            if (z3) {
                                m11709x(packageInfo, filesDir);
                            }
                            z4 = z3;
                            r17 = r16;
                        } else {
                            fm0Var2.m3674b(4, null);
                        }
                    } catch (IOException unused2) {
                        z2 = true;
                        fm0Var2.m3674b(4, null);
                    }
                } else if (file2.canWrite()) {
                    fm0Var2.f5127b = true;
                    try {
                        fileInputStreamM3673a = fm0Var2.m3673a(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e) {
                        qg3Var.mo6386g(6, e);
                        fileInputStreamM3673a = null;
                    } catch (IOException e2) {
                        qg3Var.mo6386g(7, e2);
                        fileInputStreamM3673a = null;
                    }
                    ?? r19 = "Invalid magic";
                    try {
                        if (fileInputStreamM3673a != null) {
                            try {
                                try {
                                    if (Arrays.equals(bArr5, u30.m10254L(fileInputStreamM3673a, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    lm0VarArrM8568H = oq4.m8568H(fileInputStreamM3673a, u30.m10254L(fileInputStreamM3673a, 4), fm0Var2.f5126a);
                                    try {
                                        fileInputStreamM3673a.close();
                                    } catch (IOException e3) {
                                        qg3Var.mo6386g(7, e3);
                                    }
                                    fm0Var2.f5133w = lm0VarArrM8568H;
                                } catch (IOException e4) {
                                    qg3Var.mo6386g(7, e4);
                                    try {
                                        fileInputStreamM3673a.close();
                                    } catch (IOException e5) {
                                        qg3Var.mo6386g(7, e5);
                                    }
                                    lm0VarArrM8568H = null;
                                }
                            } catch (IllegalStateException e6) {
                                qg3Var.mo6386g(8, e6);
                                fileInputStreamM3673a.close();
                                lm0VarArrM8568H = null;
                            }
                        }
                        lm0VarArr = (lm0[]) fm0Var2.f5133w;
                        if (lm0VarArr != null && ((i3 = Build.VERSION.SDK_INT) >= 31 || i3 == 24 || i3 == 25)) {
                            try {
                                fileInputStreamM3673a2 = fm0Var2.m3673a(assets, "dexopt/baseline.profm");
                                if (fileInputStreamM3673a2 == null) {
                                    try {
                                        if (Arrays.equals(oq4.f12854d, u30.m10254L(fileInputStreamM3673a2, 4))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        fm0Var2.f5133w = oq4.m8565E(fileInputStreamM3673a2, u30.m10254L(fileInputStreamM3673a2, 4), bArr6, lm0VarArr);
                                        fileInputStreamM3673a2.close();
                                        fm0Var = fm0Var2;
                                    } catch (Throwable th5) {
                                        try {
                                            fileInputStreamM3673a2.close();
                                            throw th5;
                                        } catch (Throwable th6) {
                                            th5.addSuppressed(th6);
                                            throw th5;
                                        }
                                    }
                                } else {
                                    if (fileInputStreamM3673a2 != null) {
                                        fileInputStreamM3673a2.close();
                                    }
                                    fm0Var = null;
                                }
                            } catch (FileNotFoundException e7) {
                                qg3Var.mo6386g(9, e7);
                            } catch (IOException e8) {
                                qg3Var.mo6386g(7, e8);
                            } catch (IllegalStateException e9) {
                                fm0Var2.f5133w = null;
                                qg3Var.mo6386g(8, e9);
                            }
                            if (fm0Var != null) {
                                fm0Var2 = fm0Var;
                            }
                        }
                        qg3Var2 = (qg3) fm0Var2.f5129d;
                        lm0VarArr2 = (lm0[]) fm0Var2.f5133w;
                        bArr2 = (byte[]) fm0Var2.f5130e;
                        if (lm0VarArr2 != null && bArr2 != null) {
                            if (fm0Var2.f5127b) {
                                C0522cg.m1953m("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                return;
                            }
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byteArrayOutputStream.write(bArr5);
                                    byteArrayOutputStream.write(bArr2);
                                    if (oq4.m8577Q(byteArrayOutputStream, bArr2, lm0VarArr2)) {
                                        qg3Var2.mo6386g(5, null);
                                        fm0Var2.f5133w = null;
                                        byteArrayOutputStream.close();
                                    } else {
                                        fm0Var2.f5131f = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.close();
                                        fm0Var2.f5133w = null;
                                    }
                                } catch (Throwable th7) {
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th7;
                                    } catch (Throwable th8) {
                                        th7.addSuppressed(th8);
                                        throw th7;
                                    }
                                }
                            } catch (IOException e10) {
                                qg3Var2.mo6386g(7, e10);
                            } catch (IllegalStateException e11) {
                                qg3Var2.mo6386g(8, e11);
                            }
                        }
                        bArr3 = (byte[]) fm0Var2.f5131f;
                        if (bArr3 != null) {
                            z3 = false;
                            r16 = 1;
                        } else {
                            try {
                                if (fm0Var2.f5127b) {
                                    C0522cg.m1953m("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                                try {
                                                    try {
                                                        fileOutputStream = new FileOutputStream((File) fm0Var2.f5132v);
                                                        try {
                                                            try {
                                                                channel = fileOutputStream.getChannel();
                                                                try {
                                                                    fileLockTryLock = channel.tryLock();
                                                                    try {
                                                                        try {
                                                                            if (fileLockTryLock != null) {
                                                                                try {
                                                                                    if (fileLockTryLock.isValid()) {
                                                                                        bArr4 = new byte[512];
                                                                                        while (true) {
                                                                                            i2 = byteArrayInputStream.read(bArr4);
                                                                                            if (i2 > 0) {
                                                                                                fileOutputStream.write(bArr4, 0, i2);
                                                                                            } else {
                                                                                                r16 = 1;
                                                                                                fm0Var2.m3674b(1, null);
                                                                                                fileLockTryLock.close();
                                                                                                channel.close();
                                                                                                fileOutputStream.close();
                                                                                                byteArrayInputStream.close();
                                                                                                fm0Var2.f5131f = null;
                                                                                                fm0Var2.f5133w = null;
                                                                                                z3 = true;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th9) {
                                                                                    th = th9;
                                                                                    Throwable th10 = th;
                                                                                    if (fileLockTryLock == null) {
                                                                                        throw th10;
                                                                                    }
                                                                                    try {
                                                                                        fileLockTryLock.close();
                                                                                        throw th10;
                                                                                    } catch (Throwable th11) {
                                                                                        th10.addSuppressed(th11);
                                                                                        throw th10;
                                                                                    }
                                                                                }
                                                                            }
                                                                            throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                        } catch (Throwable th12) {
                                                                            th = th12;
                                                                        }
                                                                    } catch (Throwable th13) {
                                                                        th = th13;
                                                                        Throwable th14 = th;
                                                                        if (channel == null) {
                                                                            throw th14;
                                                                        }
                                                                        try {
                                                                            channel.close();
                                                                            throw th14;
                                                                        } catch (Throwable th15) {
                                                                            th14.addSuppressed(th15);
                                                                            throw th14;
                                                                        }
                                                                    }
                                                                } catch (Throwable th16) {
                                                                    th = th16;
                                                                }
                                                            } catch (Throwable th17) {
                                                                th = th17;
                                                                th2 = th;
                                                                try {
                                                                    fileOutputStream.close();
                                                                    throw th2;
                                                                } catch (Throwable th18) {
                                                                    th2.addSuppressed(th18);
                                                                    throw th2;
                                                                }
                                                            }
                                                        } catch (Throwable th19) {
                                                            th = th19;
                                                            th2 = th;
                                                            fileOutputStream.close();
                                                            throw th2;
                                                        }
                                                    } catch (Throwable th20) {
                                                        th = th20;
                                                        th = th;
                                                        try {
                                                            byteArrayInputStream.close();
                                                            throw th;
                                                        } catch (Throwable th21) {
                                                            th.addSuppressed(th21);
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th22) {
                                                    th = th22;
                                                    th = th;
                                                    byteArrayInputStream.close();
                                                    throw th;
                                                }
                                            } catch (FileNotFoundException e12) {
                                                e = e12;
                                                r19 = 1;
                                                i = 6;
                                                obj = null;
                                                r14 = r19;
                                                try {
                                                    fm0Var2.m3674b(i, e);
                                                    r15 = r14;
                                                    fm0Var2.f5131f = obj;
                                                    fm0Var2.f5133w = obj;
                                                    z3 = false;
                                                    r16 = r15;
                                                } catch (Throwable th23) {
                                                    th = th23;
                                                    fm0Var2.f5131f = obj;
                                                    fm0Var2.f5133w = obj;
                                                    throw th;
                                                }
                                            }
                                        } catch (FileNotFoundException e13) {
                                            e = e13;
                                            i = 6;
                                            obj = null;
                                            r14 = r19;
                                            fm0Var2.m3674b(i, e);
                                            r15 = r14;
                                            fm0Var2.f5131f = obj;
                                            fm0Var2.f5133w = obj;
                                            z3 = false;
                                            r16 = r15;
                                        } catch (IOException e14) {
                                            e = e14;
                                            fm0Var2.m3674b(7, e);
                                            obj = null;
                                            r15 = r19;
                                            fm0Var2.f5131f = obj;
                                            fm0Var2.f5133w = obj;
                                            z3 = false;
                                            r16 = r15;
                                        }
                                    } catch (FileNotFoundException e15) {
                                        e = e15;
                                        obj = null;
                                        r14 = 1;
                                        i = 6;
                                    }
                                } catch (IOException e16) {
                                    e = e16;
                                    r19 = 1;
                                }
                            } catch (Throwable th24) {
                                th = th24;
                                obj = null;
                            }
                        }
                        if (z3) {
                            m11709x(packageInfo, filesDir);
                        }
                        z4 = z3;
                        r17 = r16;
                    } catch (Throwable th25) {
                        try {
                            fileInputStreamM3673a.close();
                            throw th25;
                        } catch (IOException e17) {
                            qg3Var.mo6386g(7, e17);
                            throw th25;
                        }
                    }
                } else {
                    fm0Var2.m3674b(4, null);
                }
                if (z4 || !z) {
                    r7 = 0;
                } else {
                    r7 = r17;
                }
                tg3.m10037c(context, r7);
            }
            fm0Var2.m3674b(3, Integer.valueOf(Build.VERSION.SDK_INT));
            z2 = true;
            z4 = false;
            r17 = z2;
            if (z4) {
                r7 = 0;
            } else {
                r7 = 0;
            }
            tg3.m10037c(context, r7);
        } catch (PackageManager.NameNotFoundException e18) {
            qg3Var.mo6386g(7, e18);
            tg3.m10037c(context, false);
        }
    }

    /* JADX INFO: renamed from: O */
    public static long m11682O(int i, byte[] bArr) {
        return ((long) (((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16))) & KeyboardMap.kValueMask;
    }

    /* JADX INFO: renamed from: P */
    public static ph5 m11683P(long j, Object obj) {
        ph5 ph5Var = (ph5) ti5.m10058l(j, obj);
        if (((ei5) ph5Var).f4423a) {
            return ph5Var;
        }
        ei5 ei5Var = (ei5) ph5Var;
        int i = ei5Var.f4425c;
        ei5 ei5VarM3415b = ei5Var.m3415b(i == 0 ? 10 : i << 1);
        ti5.m10050d(obj, j, ei5VarM3415b);
        return ei5VarM3415b;
    }

    /* JADX INFO: renamed from: Q */
    public static i76 m11684Q(h76 h76Var) {
        v45 v45Var = h76Var.f6413k;
        n76 n76Var = new n76(((e75) v45Var.f17465b).m3329b());
        try {
            Provider providerM4202Q = gk5.m4202Q();
            if (providerM4202Q == null) {
                throw new GeneralSecurityException("Conscrypt not available");
            }
            Mac.getInstance("AESCMAC", providerM4202Q);
            return new kx4(n76Var, new o76(((e75) v45Var.f17465b).m3329b(), providerM4202Q), false);
        } catch (GeneralSecurityException unused) {
            return n76Var;
        }
    }

    /* JADX INFO: renamed from: R */
    public static void m11685R(byte[] bArr, long j, int i) {
        int i2 = 0;
        while (i2 < 4) {
            bArr[i + i2] = (byte) (255 & j);
            i2++;
            j >>= 8;
        }
    }

    /* JADX INFO: renamed from: S */
    public static byte[] m11686S(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            C0522cg.m1952l("The key length in bytes must be 32.");
            return null;
        }
        long jM11682O = m11682O(0, bArr) & 67108863;
        int i = 3;
        long jM11682O2 = (m11682O(3, bArr) >> 2) & 67108611;
        long jM11682O3 = (m11682O(6, bArr) >> 4) & 67092735;
        long jM11682O4 = (m11682O(9, bArr) >> 6) & 66076671;
        long jM11682O5 = (m11682O(12, bArr) >> 8) & 1048575;
        long j = jM11682O2 * 5;
        long j2 = jM11682O3 * 5;
        long j3 = jM11682O4 * 5;
        long j4 = jM11682O5 * 5;
        byte[] bArr3 = new byte[17];
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        int i2 = 0;
        while (i2 < bArr2.length) {
            int iMin = Math.min(16, bArr2.length - i2);
            System.arraycopy(bArr2, i2, bArr3, 0, iMin);
            bArr3[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr3, iMin + 1, 17, (byte) 0);
            }
            long jM11682O6 = j9 + (m11682O(0, bArr3) & 67108863);
            long jM11682O7 = j5 + ((m11682O(i, bArr3) >> 2) & 67108863);
            long jM11682O8 = j6 + ((m11682O(6, bArr3) >> 4) & 67108863);
            long jM11682O9 = j7 + ((m11682O(9, bArr3) >> 6) & 67108863);
            long j10 = jM11682O2;
            long jM11682O10 = j8 + (((m11682O(12, bArr3) >> 8) & 67108863) | ((long) (bArr3[16] << 24)));
            long j11 = (jM11682O10 * j) + (jM11682O9 * j2) + (jM11682O8 * j3) + (jM11682O7 * j4) + (jM11682O6 * jM11682O);
            long j12 = (jM11682O10 * j2) + (jM11682O9 * j3) + (jM11682O8 * j4) + (jM11682O7 * jM11682O) + (jM11682O6 * j10);
            long j13 = (jM11682O10 * j3) + (jM11682O9 * j4) + (jM11682O8 * jM11682O) + (jM11682O7 * j10) + (jM11682O6 * jM11682O3);
            long j14 = (jM11682O10 * j4) + (jM11682O9 * jM11682O) + (jM11682O8 * j10) + (jM11682O7 * jM11682O3) + (jM11682O6 * jM11682O4);
            long j15 = jM11682O9 * j10;
            long j16 = jM11682O10 * jM11682O;
            long j17 = j12 + (j11 >> 26);
            long j18 = j13 + (j17 >> 26);
            long j19 = j14 + (j18 >> 26);
            long j20 = j16 + j15 + (jM11682O8 * jM11682O3) + (jM11682O7 * jM11682O4) + (jM11682O6 * jM11682O5) + (j19 >> 26);
            long j21 = j20 >> 26;
            j8 = j20 & 67108863;
            long j22 = (j21 * 5) + (j11 & 67108863);
            i2 += 16;
            j6 = j18 & 67108863;
            j7 = j19 & 67108863;
            j9 = j22 & 67108863;
            j5 = (j17 & 67108863) + (j22 >> 26);
            jM11682O2 = j10;
            i = 3;
        }
        long j23 = j6 + (j5 >> 26);
        long j24 = j23 & 67108863;
        long j25 = j7 + (j23 >> 26);
        long j26 = j25 & 67108863;
        long j27 = j8 + (j25 >> 26);
        long j28 = j27 & 67108863;
        long j29 = ((j27 >> 26) * 5) + j9;
        long j30 = j29 >> 26;
        long j31 = j29 & 67108863;
        long j32 = (j5 & 67108863) + j30;
        long j33 = j31 + 5;
        long j34 = j33 & 67108863;
        long j35 = j32 + (j33 >> 26);
        long j36 = j24 + (j35 >> 26);
        long j37 = j26 + (j36 >> 26);
        long j38 = j37 & 67108863;
        long j39 = (j28 + (j37 >> 26)) - 67108864;
        long j40 = j39 >> 63;
        long j41 = j31 & j40;
        long j42 = j32 & j40;
        long j43 = j24 & j40;
        long j44 = j26 & j40;
        long j45 = j28 & j40;
        long j46 = ~j40;
        long j47 = j42 | (j35 & 67108863 & j46);
        long j48 = j43 | (j36 & 67108863 & j46);
        long j49 = j44 | (j38 & j46);
        long j50 = (j41 | (j34 & j46) | (j47 << 26)) & KeyboardMap.kValueMask;
        long j51 = ((j47 >> 6) | (j48 << 20)) & KeyboardMap.kValueMask;
        long j52 = ((j48 >> 12) | (j49 << 14)) & KeyboardMap.kValueMask;
        long j53 = ((j49 >> 18) | ((j45 | (j39 & j46)) << 8)) & KeyboardMap.kValueMask;
        long jM11682O11 = m11682O(16, bArr) + j50;
        long j54 = jM11682O11 & KeyboardMap.kValueMask;
        long jM11682O12 = m11682O(20, bArr) + j51 + (jM11682O11 >> 32);
        long j55 = jM11682O12 & KeyboardMap.kValueMask;
        long jM11682O13 = m11682O(24, bArr) + j52 + (jM11682O12 >> 32);
        long j56 = jM11682O13 & KeyboardMap.kValueMask;
        long jM11682O14 = (m11682O(28, bArr) + j53 + (jM11682O13 >> 32)) & KeyboardMap.kValueMask;
        byte[] bArr4 = new byte[16];
        m11685R(bArr4, j54, 0);
        m11685R(bArr4, j55, 4);
        m11685R(bArr4, j56, 8);
        m11685R(bArr4, jM11682O14, 12);
        return bArr4;
    }

    /* JADX INFO: renamed from: T */
    public static final InputStream m11687T(lb4 lb4Var) {
        x66 x66VarMo4064a = ((g76) lb4Var.f9770b).mo4064a((Uri) lb4Var.f9773e);
        ArrayList arrayList = new ArrayList();
        arrayList.add(x66VarMo4064a);
        ArrayList arrayList2 = (ArrayList) lb4Var.f9772d;
        if (!arrayList2.isEmpty()) {
            int i = g66.f5662b;
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                xh2.m11303i();
                return null;
            }
            g66 g66Var = !arrayList3.isEmpty() ? new g66(x66VarMo4064a, arrayList3) : null;
            if (g66Var != null) {
                arrayList.add(g66Var);
            }
        }
        Iterator it2 = ((ir1) lb4Var.f9771c).iterator();
        if (!it2.hasNext()) {
            Collections.reverse(arrayList);
            return (InputStream) arrayList.get(0);
        }
        if (it2.next() != null) {
            xh2.m11303i();
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public static final String m11688a(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            return cls.getName();
        }
        qw3 qw3VarM10159R = tw3.m10159R(xm4.f19063a, type);
        StringBuilder sb = new StringBuilder();
        sb.append(((Class) tw3.m10160S(qw3VarM10159R)).getName());
        Iterator it = qw3VarM10159R.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                throw new ArithmeticException("Count overflow has happened.");
            }
        }
        sb.append(v74.m10602P0(i, "[]"));
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public static nk0 m11689c(qa0 qa0Var, fa0 fa0Var, ba1 ba1Var, int i) {
        if ((i & 1) != 0) {
            fa0Var = jr0.f8629a;
        }
        nk0 nk0Var = new nk0(vx5.m10770i(qa0Var, fa0Var), true, true);
        nk0Var.m10544Q(sa0.f15290a, nk0Var, ba1Var);
        return nk0Var;
    }

    /* JADX INFO: renamed from: e */
    public static int m11690e(Context context, String str) {
        if (str == null) {
            C0522cg.m1954n("permission must be non-null");
            return 0;
        }
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return new xx2(context).f19267b.areNotificationsEnabled() ? 0 : -1;
    }

    /* JADX INFO: renamed from: f */
    public static int m11691f(int i, int i2) {
        long j = ((long) i) + ((long) i2);
        int i3 = (int) j;
        if (j == ((long) i3)) {
            return i3;
        }
        throw new ArithmeticException("overflow: checkedAdd(" + i + ", " + i2 + ")");
    }

    /* JADX INFO: renamed from: g */
    public static final Type m11692g(s42 s42Var, boolean z) {
        e42 e42VarMo7534b = s42Var.mo7534b();
        if (e42VarMo7534b instanceof km4) {
            km4 km4Var = (km4) e42VarMo7534b;
            GenericDeclaration genericDeclaration = (GenericDeclaration) km4Var.f9348b.getValue();
            if (genericDeclaration == null) {
                throw new UnsupportedOperationException("javaType is not supported for this type: " + s42Var);
            }
            TypeVariable<?>[] typeParameters = genericDeclaration.getTypeParameters();
            typeParameters.getClass();
            TypeVariable<?> typeVariable = null;
            boolean z2 = false;
            for (TypeVariable<?> typeVariable2 : typeParameters) {
                if (nz1.m7903b(typeVariable2.getName(), km4Var.f9349c)) {
                    if (z2) {
                        C0522cg.m1952l("Array contains more than one matching element.");
                        return null;
                    }
                    z2 = true;
                    typeVariable = typeVariable2;
                }
            }
            if (!z2) {
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }
            typeVariable.getClass();
            return typeVariable;
        }
        if (!(e42VarMo7534b instanceof d42)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + s42Var);
        }
        d42 d42Var = (d42) e42VarMo7534b;
        Class clsM7203B = z ? lh0.m7203B(d42Var) : lh0.m7202A(d42Var);
        List listMo7536d = s42Var.mo7536d();
        if (listMo7536d.isEmpty()) {
            return clsM7203B;
        }
        if (!clsM7203B.isArray()) {
            return m11695j(clsM7203B, listMo7536d);
        }
        if (clsM7203B.getComponentType().isPrimitive()) {
            return clsM7203B;
        }
        v42 v42Var = (v42) h10.m4379U0(listMo7536d);
        if (v42Var == null) {
            a73.m208s(s42Var, "kotlin.Array must have exactly one type argument: ");
            return null;
        }
        x42 x42Var = v42Var.f17456a;
        s42 s42Var2 = v42Var.f17457b;
        int i = x42Var == null ? -1 : wm4.f18468a[x42Var.ordinal()];
        if (i == -1 || i == 1) {
            return clsM7203B;
        }
        if (i != 2 && i != 3) {
            C0522cg.m1945e();
            return null;
        }
        s42Var2.getClass();
        Type typeM11692g = m11692g(s42Var2, false);
        return typeM11692g instanceof Class ? clsM7203B : new nb1(typeM11692g);
    }

    /* JADX INFO: renamed from: h */
    public static p40 m11693h(String str, String str2) {
        C2473ll c2473ll = new C2473ll(str, str2);
        o40 o40VarM8734b = p40.m8734b(C2473ll.class);
        o40VarM8734b.f11588e = 1;
        o40VarM8734b.f11589f = new n40(c2473ll, 0);
        return o40VarM8734b.m7958b();
    }

    /* JADX INFO: renamed from: i */
    public static w95 m11694i(int i) {
        if (i != 0) {
            return i != 1 ? new pr3() : new xe0();
        }
        return new pr3();
    }

    /* JADX INFO: renamed from: j */
    public static final f93 m11695j(Class cls, List list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(j10.m6215t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m11700o((v42) it.next()));
            }
            return new f93(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(j10.m6215t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(m11700o((v42) it2.next()));
            }
            return new f93(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        f93 f93VarM11695j = m11695j(declaringClass, list.subList(length, list.size()));
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(j10.m6215t0(listSubList, 10));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(m11700o((v42) it3.next()));
        }
        return new f93(cls, f93VarM11695j, arrayList3);
    }

    /* JADX INFO: renamed from: k */
    public static int m11696k(int i, int i2) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i2 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i3 = i / i2;
        int i4 = i - (i2 * i3);
        if (i4 == 0) {
            return i3;
        }
        int i5 = ((i ^ i2) >> 31) | 1;
        switch (ay1.f1199a[roundingMode.ordinal()]) {
            case 1:
                i15.m4778i(i4 == 0);
                return i3;
            case 2:
                return i3;
            case 3:
                if (i5 >= 0) {
                    return i3;
                }
                break;
            case 4:
                break;
            case 5:
                if (i5 <= 0) {
                    return i3;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i4);
                int iAbs2 = iAbs - (Math.abs(i2) - iAbs);
                if (iAbs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i3;
                }
                if (iAbs2 <= 0) {
                    return i3;
                }
                break;
            default:
                a73.m199j();
                return 0;
        }
        return i3 + i5;
    }

    /* JADX INFO: renamed from: l */
    public static String m11697l(C1454fu c1454fu) {
        StringBuilder sb = new StringBuilder(c1454fu.size());
        for (int i = 0; i < c1454fu.size(); i++) {
            byte bMo1646a = c1454fu.mo1646a(i);
            if (bMo1646a == 34) {
                sb.append("\\\"");
            } else if (bMo1646a == 39) {
                sb.append("\\'");
            } else if (bMo1646a != 92) {
                switch (bMo1646a) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bMo1646a < 32 || bMo1646a > 126) {
                            sb.append('\\');
                            sb.append((char) (((bMo1646a >>> 6) & 3) + 48));
                            sb.append((char) (((bMo1646a >>> 3) & 7) + 48));
                            sb.append((char) ((bMo1646a & 7) + 48));
                        } else {
                            sb.append((char) bMo1646a);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: m */
    public static final void m11698m(long j, byte[] bArr, int i, int i2, int i3) {
        int i4 = 7 - i2;
        int i5 = 8 - i3;
        if (i5 > i4) {
            return;
        }
        while (true) {
            int i6 = rg1.f14740a[(int) ((j >> (i4 << 3)) & 255)];
            int i7 = i + 1;
            bArr[i] = (byte) (i6 >> 8);
            i += 2;
            bArr[i7] = (byte) i6;
            if (i4 == i5) {
                return;
            } else {
                i4--;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static p40 m11699n(String str, gu0 gu0Var) {
        o40 o40VarM8734b = p40.m8734b(C2473ll.class);
        o40VarM8734b.f11588e = 1;
        o40VarM8734b.m7957a(xl0.m11348c(Context.class));
        o40VarM8734b.f11589f = new C2511m7(20, str, gu0Var);
        return o40VarM8734b.m7958b();
    }

    /* JADX INFO: renamed from: o */
    public static final Type m11700o(v42 v42Var) {
        x42 x42Var = v42Var.f17456a;
        if (x42Var == null) {
            zu4.Companion.getClass();
            return zu4.f20756c;
        }
        s42 s42Var = v42Var.f17457b;
        s42Var.getClass();
        int iOrdinal = x42Var.ordinal();
        if (iOrdinal == 0) {
            return m11692g(s42Var, true);
        }
        if (iOrdinal == 1) {
            return new zu4(null, m11692g(s42Var, true));
        }
        if (iOrdinal == 2) {
            return new zu4(m11692g(s42Var, true), null);
        }
        C0522cg.m1945e();
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static final int m11701p(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                if (i4 < 0) {
                    i4 += i3;
                }
                int i5 = i % i3;
                if (i5 < 0) {
                    i5 += i3;
                }
                int i6 = (i4 - i5) % i3;
                if (i6 < 0) {
                    i6 += i3;
                }
                return i2 - i6;
            }
        } else {
            if (i3 >= 0) {
                C0522cg.m1952l("Step is zero.");
                return 0;
            }
            if (i > i2) {
                int i7 = -i3;
                int i8 = i % i7;
                if (i8 < 0) {
                    i8 += i7;
                }
                int i9 = i2 % i7;
                if (i9 < 0) {
                    i9 += i7;
                }
                int i10 = (i8 - i9) % i7;
                if (i10 < 0) {
                    i10 += i7;
                }
                return i10 + i2;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: q */
    public static final int m11702q(String str) {
        int iM7983d1;
        char c = File.separatorChar;
        int iM7983d2 = o74.m7983d1(str, c, 0, 4);
        if (iM7983d2 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c || (iM7983d1 = o74.m7983d1(str, c, 2, 4)) < 0) {
                return 1;
            }
            int iM7983d3 = o74.m7983d1(str, c, iM7983d1 + 1, 4);
            return iM7983d3 >= 0 ? iM7983d3 + 1 : str.length();
        }
        if (iM7983d2 > 0 && str.charAt(iM7983d2 - 1) == ':') {
            return iM7983d2 + 1;
        }
        if (iM7983d2 == -1 && o74.m7978Y0(str, ':')) {
            return str.length();
        }
        return 0;
    }

    /* JADX INFO: renamed from: r */
    public static final n54 m11703r(qa0 qa0Var, fa0 fa0Var, sa0 sa0Var, ba1 ba1Var) {
        fa0 fa0VarM10770i = vx5.m10770i(qa0Var, fa0Var);
        sa0Var.getClass();
        n54 h62Var = sa0Var == sa0.f15291b ? new h62(fa0VarM10770i, ba1Var) : new n54(fa0VarM10770i, true, true);
        h62Var.m10544Q(sa0Var, h62Var, ba1Var);
        return h62Var;
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ n54 m11704s(qa0 qa0Var, fa0 fa0Var, ba1 ba1Var, int i) {
        if ((i & 1) != 0) {
            fa0Var = jr0.f8629a;
        }
        return m11703r(qa0Var, fa0Var, (i & 2) != 0 ? sa0.f15290a : sa0.f15293d, ba1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: t */
    public static List m11705t(Class cls, Iterable iterable, ClassLoader classLoader, xp0 xp0Var) {
        ?? Load;
        try {
            Class.forName("android.app.Application", false, classLoader);
            Load = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Class cls2 = (Class) it.next();
                Object objNewInstance = null;
                try {
                    objNewInstance = cls2.asSubclass(cls).getConstructor(null).newInstance(null);
                } catch (ClassCastException unused) {
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(String.format("Provider %s could not be instantiated %s", cls2.getName(), th), th);
                }
                if (objNewInstance != null) {
                    Load.add(objNewInstance);
                }
            }
        } catch (Exception unused2) {
            ServiceLoader serviceLoaderLoad = ServiceLoader.load(cls, classLoader);
            Load = !serviceLoaderLoad.iterator().hasNext() ? ServiceLoader.load(cls) : serviceLoaderLoad;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : Load) {
            switch (xp0Var.f19109a) {
                case 20:
                    ((p92) obj).getClass();
                    break;
                default:
                    ((lr2) obj).getClass();
                    break;
            }
            arrayList.add(obj);
        }
        Collections.sort(arrayList, Collections.reverseOrder(new xx3(xp0Var)));
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: u */
    public static int m11706u(int i) {
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        if (i <= 0) {
            C0522cg.m1952l(vc4.m10662o(i, "x (", ") must be > 0"));
            return 0;
        }
        switch (ay1.f1199a[roundingMode.ordinal()]) {
            case 1:
                i15.m4778i((i > 0) & (((i + (-1)) & i) == 0));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i);
                return (31 - iNumberOfLeadingZeros) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros) - i))) >>> 31);
            default:
                a73.m199j();
                return 0;
        }
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    /* JADX INFO: renamed from: v */
    public static int m11707v(int i) {
        int i2 = i % 65536;
        return i2 >= 0 ? i2 : i2 + 65536;
    }

    /* JADX INFO: renamed from: w */
    public static final ThreadPoolExecutor m11708w(q52 q52Var) {
        q52Var.getClass();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(q52Var.m9040b(), q52Var.m9041c(), 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(q52Var.m9043e()), new t52(q52Var));
        threadPoolExecutor.allowCoreThreadTimeOut(false);
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: x */
    public static void m11709x(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: y */
    public static Task m11710y(Task task, Task task2) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        bd0 bd0Var = new bd0(taskCompletionSource, new AtomicBoolean(false), cancellationTokenSource, 0);
        ExecutorC2605od executorC2605od = f19841a;
        task.continueWithTask(executorC2605od, bd0Var);
        task2.continueWithTask(executorC2605od, bd0Var);
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: z */
    public static byte[] m11711z(File file) throws IOException {
        file.getClass();
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i = (int) length;
            byte[] bArrCopyOf = new byte[i];
            int i2 = i;
            int i3 = 0;
            while (i2 > 0) {
                int i4 = fileInputStream.read(bArrCopyOf, i3, i2);
                if (i4 < 0) {
                    break;
                }
                i2 -= i4;
                i3 += i4;
            }
            if (i2 > 0) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i3);
            } else {
                int i5 = fileInputStream.read();
                if (i5 != -1) {
                    av0 av0Var = new av0(8193);
                    av0Var.write(i5);
                    w95.m10949j(fileInputStream, av0Var, 8192);
                    int size = av0Var.size() + i;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrM1259b = av0Var.m1259b();
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                    AbstractC2606oe.m8090j(bArrM1259b, i, 0, bArrCopyOf, av0Var.size());
                }
            }
            fileInputStream.close();
            return bArrCopyOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3062yw.m11776e(fileInputStream, th);
                throw th2;
            }
        }
    }
}
