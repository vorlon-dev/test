package p000;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.C0618a;
import com.google.firebase.auth.internal.C0620b;
import io.ktor.http.auth.AuthScheme;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.Mac;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class kx4 implements InterfaceC2822t5, ar0, k54, vj3, ew0, OnCompleteListener, i76, ic5, OnFailureListener, gn3, oz5, InterfaceC2870ue {

    /* JADX INFO: renamed from: c */
    public static final jc4 f9525c = new jc4(20);

    /* JADX INFO: renamed from: d */
    public static kx4 f9526d;

    /* JADX INFO: renamed from: a */
    public Object f9527a;

    /* JADX INFO: renamed from: b */
    public Object f9528b;

    public kx4() {
        Level level = Level.FINE;
        Logger logger = Logger.getLogger(k23.class.getName());
        jd1.m6448t(level, "level");
        this.f9528b = level;
        jd1.m6448t(logger, "logger");
        this.f9527a = logger;
    }

    /* JADX INFO: renamed from: C */
    public static i95 m6975C(C0618a c0618a, le5 le5Var) {
        lh0.m7228k(c0618a);
        lh0.m7228k(le5Var);
        ArrayList arrayList = new ArrayList();
        jg6 jg6Var = new jg6();
        lh0.m7225h("firebase");
        String str = le5Var.f9852a;
        lh0.m7225h(str);
        jg6Var.f8444a = str;
        jg6Var.f8445b = "firebase";
        jg6Var.f8449f = le5Var.f9853b;
        jg6Var.f8446c = le5Var.f9855d;
        Uri uri = !TextUtils.isEmpty(le5Var.f9856e) ? Uri.parse(le5Var.f9856e) : null;
        if (uri != null) {
            jg6Var.f8447d = uri.toString();
            jg6Var.f8448e = uri;
        }
        jg6Var.f8451w = le5Var.f9854c;
        jg6Var.f8452x = null;
        jg6Var.f8450v = le5Var.f9858g;
        arrayList.add(jg6Var);
        List list = le5Var.f9857f.f8380a;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                af5 af5Var = (af5) list.get(i);
                jg6 jg6Var2 = new jg6();
                lh0.m7228k(af5Var);
                jg6Var2.f8444a = af5Var.f267a;
                String str2 = af5Var.f270d;
                lh0.m7225h(str2);
                jg6Var2.f8445b = str2;
                jg6Var2.f8446c = af5Var.f268b;
                String str3 = af5Var.f269c;
                Uri uri2 = !TextUtils.isEmpty(str3) ? Uri.parse(str3) : null;
                if (uri2 != null) {
                    jg6Var2.f8447d = uri2.toString();
                    jg6Var2.f8448e = uri2;
                }
                jg6Var2.f8449f = af5Var.f273g;
                jg6Var2.f8450v = af5Var.f272f;
                jg6Var2.f8451w = false;
                jg6Var2.f8452x = af5Var.f271e;
                arrayList.add(jg6Var2);
            }
        }
        i95 i95Var = new i95(c0618a, arrayList);
        i95Var.f7086x = new hb5(le5Var.f9860i, le5Var.f9859h);
        i95Var.f7087y = le5Var.f9861j;
        i95Var.f7088z = le5Var.f9862k;
        i95Var.mo4878m(AbstractC2606oe.m8089i0(le5Var.f9863l));
        List arrayList2 = le5Var.f9864m;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        i95Var.f7077B = arrayList2;
        return i95Var;
    }

    /* JADX INFO: renamed from: F */
    public static r55 m6976F(Context context, String str) {
        ay4 ay4Var = new ay4();
        String strConcat = "com.google.firebase.auth.api.crypto.".concat(str);
        if (context == null) {
            C0522cg.m1952l("need an Android context");
            return null;
        }
        ay4Var.f1204a = context;
        ay4Var.f1205b = "StorageCryptoKeyset";
        ay4Var.f1206c = strConcat;
        ay4Var.f1210g = bo5.f1655b;
        String strConcat2 = "android-keystore://firebear_main_key_id_for_storage_crypto.".concat(str);
        if (strConcat2.startsWith("android-keystore://")) {
            ay4Var.f1207d = strConcat2;
            return ay4Var.m1293b();
        }
        C0522cg.m1952l("key URI must start with android-keystore://");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public static kx4 m6977i(Context context) {
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
                try {
                    return new kx4(channel, fileLockLock, false);
                } catch (IOException e) {
                    e = e;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                } catch (Error e2) {
                    e = e2;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                } catch (OverlappingFileLockException e3) {
                    e = e3;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                }
            } catch (IOException | Error | OverlappingFileLockException e4) {
                e = e4;
                fileLockLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e5) {
            e = e5;
            channel = null;
            fileLockLock = null;
        }
    }

    /* JADX INFO: renamed from: w */
    public static String m6978w(C2714qs c2714qs) {
        long j = c2714qs.f14365b;
        if (j <= 64) {
            return c2714qs.m9333Y().mo3214e();
        }
        return c2714qs.m9334Z((int) Math.min(j, 64L)).mo3214e() + "...";
    }

    /* JADX INFO: renamed from: y */
    public static kx4 m6979y(Context context, String str) {
        r55 r55VarM6976F;
        kx4 kx4Var = f9526d;
        if (kx4Var == null || !((String) kx4Var.f9527a).equals(str)) {
            boolean z = false;
            try {
                yn5.m11723a();
                r55VarM6976F = m6976F(context, str);
            } catch (IOException | GeneralSecurityException e) {
                vc4.m10669v("Exception encountered during crypto setup:\n", e.getMessage(), "FirebearStorageCryptoHelper");
                if (e instanceof GeneralSecurityException) {
                    context.getSharedPreferences("com.google.firebase.auth.api.crypto.".concat(str), 0).edit().remove("StorageCryptoKeyset").apply();
                    try {
                        r55VarM6976F = m6976F(context, str);
                    } catch (IOException | GeneralSecurityException e2) {
                        vc4.m10669v("Exception encountered during second attempt to crypto setup:\n", e2.getMessage(), "FirebearStorageCryptoHelper");
                        r55VarM6976F = null;
                    }
                } else {
                    r55VarM6976F = null;
                }
            }
            f9526d = new kx4(str, r55VarM6976F, z);
        }
        return f9526d;
    }

    /* JADX INFO: renamed from: z */
    public static kx4 m6980z(String str) {
        try {
            kx4 kx4Var = new kx4();
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optString("iss");
            jSONObject.optString("aud");
            jSONObject.optString("sub");
            kx4Var.f9527a = Long.valueOf(jSONObject.optLong("iat"));
            kx4Var.f9528b = Long.valueOf(jSONObject.optLong("exp"));
            jSONObject.optBoolean("is_anonymous");
            return kx4Var;
        } catch (JSONException e) {
            if (Log.isLoggable("JwtToken", 3)) {
                Log.d("JwtToken", "Failed to read JwtToken from JSONObject. ".concat(String.valueOf(e)));
            }
            throw new UnsupportedEncodingException("Failed to read JwtToken from JSONObject. ".concat(String.valueOf(e)));
        }
    }

    /* JADX INFO: renamed from: A */
    public Task m6981A(C0618a c0618a, m21 m21Var, AbstractC2744rg abstractC2744rg, String str, im5 im5Var) {
        lh0.m7228k(c0618a);
        lh0.m7228k(abstractC2744rg);
        lh0.m7228k(m21Var);
        lh0.m7228k(im5Var);
        ArrayList arrayList = ((i95) m21Var).f7083f;
        if (arrayList != null && arrayList.contains(abstractC2744rg.mo1401i())) {
            return Tasks.forException(za5.m11906a(new Status(17015, null, null, null)));
        }
        if (abstractC2744rg instanceof lq0) {
            lq0 lq0Var = (lq0) abstractC2744rg;
            if (TextUtils.isEmpty(lq0Var.f10133c)) {
                q95 q95Var = new q95(lq0Var, str);
                q95Var.f18863c = c0618a;
                q95Var.f18864d = m21Var;
                q95Var.f18865e = im5Var;
                q95Var.m11242g(im5Var);
                return m6982B(q95Var);
            }
            k95 k95Var = new k95(lq0Var);
            k95Var.f18863c = c0618a;
            k95Var.f18864d = m21Var;
            k95Var.f18865e = im5Var;
            k95Var.m11242g(im5Var);
            return m6982B(k95Var);
        }
        if (!(abstractC2744rg instanceof wa3)) {
            u95 u95Var = new u95(abstractC2744rg);
            u95Var.f18863c = c0618a;
            u95Var.f18864d = m21Var;
            u95Var.f18865e = im5Var;
            u95Var.m11242g(im5Var);
            return m6982B(u95Var);
        }
        nc5.m7719a();
        s95 s95Var = new s95((wa3) abstractC2744rg, 0);
        s95Var.f18863c = c0618a;
        s95Var.f18864d = m21Var;
        s95Var.f18865e = im5Var;
        s95Var.m11242g(im5Var);
        return m6982B(s95Var);
    }

    /* JADX INFO: renamed from: B */
    public Task m6982B(xb5 xb5Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Executor executor = (Executor) this.f9528b;
        uk0 uk0Var = new uk0(11);
        uk0Var.f17054c = this;
        uk0Var.f17053b = xb5Var;
        uk0Var.f17055d = taskCompletionSource;
        executor.execute(uk0Var);
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: D */
    public void m6983D(Enum r2, Object obj) {
        ((HashMap) this.f9527a).put(r2, obj);
        ((HashMap) this.f9528b).put(obj, r2);
    }

    /* JADX INFO: renamed from: E */
    public void m6984E(ArrayList arrayList) {
        OutputStream outputStream = (OutputStream) q65.m9086n(arrayList);
        if (outputStream instanceof y66) {
            this.f9528b = (y66) outputStream;
            this.f9527a = (OutputStream) arrayList.get(0);
        }
    }

    @Override // p000.oz5
    /* JADX INFO: renamed from: a */
    public byte[] mo6985a(byte[] bArr, bm0 bm0Var) {
        byte[] bArrMo6736a = ((m06) this.f9528b).mo6736a(((e75) bm0Var.f1636b).m3329b(), bArr);
        byte[] bArrM10754D = vx5.m10754D(bArr, ((e75) bm0Var.f1637c).m3329b());
        byte[] bArrM10754D2 = vx5.m10754D(yz5.f20175m, yz5.f20164b);
        qo5 qo5Var = (qo5) this.f9527a;
        int macLength = Mac.getInstance(qo5Var.f14300b).getMacLength();
        byte[] bArr2 = yz5.f20177o;
        Charset charset = m56.f10359a;
        return qo5Var.m9310a(macLength, qo5Var.m9311b(vx5.m10754D(bArr2, bArrM10754D2, "eae_prk".getBytes(charset), bArrMo6736a), null), vx5.m10754D(yz5.m11821b(2, macLength), bArr2, bArrM10754D2, "shared_secret".getBytes(charset), bArrM10754D));
    }

    @Override // p000.gn3
    public void accept(Object obj, Object obj2) {
        int i = tw5.f16537l;
        kw5 kw5Var = new kw5((TaskCompletionSource) obj2);
        fx5 fx5Var = (fx5) ((gx5) obj).m11717m();
        String[] strArr = (String[]) this.f9528b;
        String str = (String) this.f9527a;
        Parcel parcelM7045S = fx5Var.m7045S();
        zk5.m12013c(parcelM7045S, kw5Var);
        parcelM7045S.writeString(str);
        parcelM7045S.writeInt(0);
        parcelM7045S.writeStringArray(strArr);
        parcelM7045S.writeByteArray(null);
        fx5Var.m7046T(parcelM7045S, 1);
    }

    @Override // p000.i76
    /* JADX INFO: renamed from: b */
    public byte[] mo4837b(int i, byte[] bArr) {
        return bArr.length <= 64 ? ((n76) this.f9527a).mo4837b(i, bArr) : ((o76) this.f9528b).mo4837b(i, bArr);
    }

    @Override // p000.InterfaceC2822t5
    /* JADX INFO: renamed from: c */
    public boolean mo6986c(AbstractC2861u5 abstractC2861u5, MenuItem menuItem) {
        return ((InterfaceC2822t5) this.f9527a).mo6986c(abstractC2861u5, menuItem);
    }

    @Override // p000.InterfaceC2870ue
    public ListenableFuture call() {
        d86 d86Var = (d86) this.f9528b;
        String strValueOf = String.valueOf(d86Var.f3515a);
        p06 p06Var = d86Var.f3522h;
        String strConcat = "Initialize ".concat(strValueOf);
        p06Var.getClass();
        xb6 xb6VarM8716a = p06.m8716a(strConcat);
        try {
            synchronized (d86Var.f3521g) {
                try {
                    if (((List) this.f9527a) == null) {
                        this.f9527a = d86Var.f3523i;
                        d86Var.f3523i = Collections.EMPTY_LIST;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList = new ArrayList(((List) this.f9527a).size());
            l96 l96Var = new l96((d86) this.f9528b);
            Iterator it = ((List) this.f9527a).iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(((InterfaceC2915ve) it.next()).apply(l96Var));
                } catch (Exception e) {
                    arrayList.add(va1.m10625c(e));
                }
            }
            ir1 ir1VarM5734k = ir1.m5734k(arrayList);
            ta1 ta1Var = new ta1(this, 4);
            q10 q10Var = new q10(ir1VarM5734k, true);
            q10Var.f13802C = new p10(q10Var, ta1Var);
            q10Var.m9023s();
            xb6VarM8716a.m11244b(q10Var);
            xb6VarM8716a.close();
            return q10Var;
        } catch (Throwable th2) {
            try {
                xb6VarM8716a.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // p000.vj3
    /* JADX INFO: renamed from: d */
    public void mo6987d(uj3 uj3Var, int i) throws IOException {
        int[] iArr = (int[]) this.f9528b;
        try {
            uj3Var.read((byte[]) this.f9527a, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            uj3Var.close();
        }
    }

    @Override // p000.InterfaceC2822t5
    /* JADX INFO: renamed from: e */
    public void mo6988e(AbstractC2861u5 abstractC2861u5) {
        ((InterfaceC2822t5) this.f9527a).mo6988e(abstractC2861u5);
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) this.f9528b;
        if (layoutInflaterFactory2C3039ya.f19508L != null) {
            layoutInflaterFactory2C3039ya.f19497A.getDecorView().removeCallbacks(layoutInflaterFactory2C3039ya.f19509M);
        }
        if (layoutInflaterFactory2C3039ya.f19507K != null) {
            ws4 ws4Var = layoutInflaterFactory2C3039ya.f19510N;
            if (ws4Var != null) {
                ws4Var.m11086b();
            }
            ws4 ws4VarM2768a = cs4.m2768a(layoutInflaterFactory2C3039ya.f19507K);
            ws4VarM2768a.m11085a(0.0f);
            layoutInflaterFactory2C3039ya.f19510N = ws4VarM2768a;
            ws4VarM2768a.m11088d(new C2648pa(this, 2));
        }
        layoutInflaterFactory2C3039ya.f19499C.onSupportActionModeFinished(layoutInflaterFactory2C3039ya.f19506J);
        layoutInflaterFactory2C3039ya.f19506J = null;
        ViewGroup viewGroup = layoutInflaterFactory2C3039ya.f19512P;
        WeakHashMap weakHashMap = cs4.f3237a;
        viewGroup.requestApplyInsets();
        layoutInflaterFactory2C3039ya.m11558J();
    }

    @Override // p000.InterfaceC2822t5
    /* JADX INFO: renamed from: f */
    public boolean mo6989f(AbstractC2861u5 abstractC2861u5, Menu menu) {
        return ((InterfaceC2822t5) this.f9527a).mo6989f(abstractC2861u5, menu);
    }

    @Override // p000.InterfaceC2822t5
    /* JADX INFO: renamed from: g */
    public boolean mo6990g(AbstractC2861u5 abstractC2861u5, Menu menu) {
        ViewGroup viewGroup = ((LayoutInflaterFactory2C3039ya) this.f9528b).f19512P;
        WeakHashMap weakHashMap = cs4.f3237a;
        viewGroup.requestApplyInsets();
        return ((InterfaceC2822t5) this.f9527a).mo6990g(abstractC2861u5, menu);
    }

    @Override // p000.th3
    public Object get() {
        return new ry3((ue4) ((sh3) this.f9527a).get(), (kq4) ((sh3) this.f9528b).get());
    }

    @Override // p000.ar0
    public Object getResult() {
        return (oo4) this.f9527a;
    }

    @Override // p000.ar0
    /* JADX INFO: renamed from: h */
    public boolean mo1209h(CharSequence charSequence, int i, int i2, um4 um4Var) {
        if ((um4Var.f17085c & 4) > 0) {
            return true;
        }
        if (((oo4) this.f9527a) == null) {
            this.f9527a = new oo4(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((jc4) this.f9528b).getClass();
        ((oo4) this.f9527a).setSpan(new vm4(um4Var), i, i2, 33);
        return true;
    }

    /* JADX INFO: renamed from: j */
    public String m6991j(String str) {
        String str2 = (String) this.f9528b;
        Resources resources = (Resources) this.f9527a;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    @Override // p000.k54
    /* JADX INFO: renamed from: k */
    public StackTraceElement[] mo6390k(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        k54[] k54VarArr = (k54[]) this.f9527a;
        StackTraceElement[] stackTraceElementArrMo6390k = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            k54 k54Var = k54VarArr[i];
            if (stackTraceElementArrMo6390k.length <= 1024) {
                break;
            }
            stackTraceElementArrMo6390k = k54Var.mo6390k(stackTraceElementArr);
        }
        return stackTraceElementArrMo6390k.length > 1024 ? ((jc4) this.f9528b).mo6390k(stackTraceElementArrMo6390k) : stackTraceElementArrMo6390k;
    }

    /* JADX INFO: renamed from: l */
    public boolean m6992l() {
        return ((Logger) this.f9527a).isLoggable((Level) this.f9528b);
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public void mo224m(pb5 pb5Var) {
        va5 va5Var = (va5) this.f9527a;
        rg5 rg5Var = (rg5) pb5Var;
        if (TextUtils.isEmpty(rg5Var.f14746a) || TextUtils.isEmpty(rg5Var.f14747b)) {
            va5Var.mo7394a(g36.m4036w("INTERNAL_SUCCESS_SIGN_OUT"));
            return;
        }
        ((m75) ((by3) this.f9528b).f1866d).m7412w(new ue5(rg5Var.f14747b, rg5Var.f14746a, Long.valueOf(yk3.m11654q(rg5Var.f14746a)), AuthScheme.Bearer), null, null, Boolean.FALSE, null, va5Var, this);
    }

    /* JADX INFO: renamed from: n */
    public void m6993n(int i, int i2, C2714qs c2714qs, int i3, boolean z) {
        if (m6992l()) {
            ((Logger) this.f9527a).log((Level) this.f9528b, n32.m7647w(i) + " DATA: streamId=" + i2 + " endStream=" + z + " length=" + i3 + " bytes=" + m6978w(c2714qs));
        }
    }

    /* JADX INFO: renamed from: o */
    public void m6994o(int i, int i2, ms0 ms0Var, C1545hu c1545hu) {
        if (m6992l()) {
            Logger logger = (Logger) this.f9527a;
            Level level = (Level) this.f9528b;
            StringBuilder sb = new StringBuilder();
            sb.append(n32.m7647w(i));
            sb.append(" GO_AWAY: lastStreamId=");
            sb.append(i2);
            sb.append(" errorCode=");
            sb.append(ms0Var);
            sb.append(" length=");
            sb.append(c1545hu.mo3213d());
            sb.append(" bytes=");
            C2714qs c2714qs = new C2714qs();
            c2714qs.m9336b0(c1545hu);
            sb.append(m6978w(c2714qs));
            logger.log(level, sb.toString());
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        p15 p15Var = (p15) this.f9527a;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f9528b;
        synchronized (p15Var.f13076f) {
            p15Var.f13075e.remove(taskCompletionSource);
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        ((TaskCompletionSource) this.f9527a).setException(exc);
        C0620b.m2246c((Context) this.f9528b);
    }

    /* JADX INFO: renamed from: p */
    public void m6995p(int i, long j) {
        if (m6992l()) {
            ((Logger) this.f9527a).log((Level) this.f9528b, n32.m7647w(i) + " PING: ack=false bytes=" + j);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m6996q(int i, int i2, ms0 ms0Var) {
        if (m6992l()) {
            ((Logger) this.f9527a).log((Level) this.f9528b, n32.m7647w(i) + " RST_STREAM: streamId=" + i2 + " errorCode=" + ms0Var);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m6997r(int i, C2581nx c2581nx) {
        if (m6992l()) {
            Logger logger = (Logger) this.f9527a;
            Level level = (Level) this.f9528b;
            StringBuilder sb = new StringBuilder();
            sb.append(n32.m7647w(i));
            sb.append(" SETTINGS: ack=false settings=");
            EnumMap enumMap = new EnumMap(m23.class);
            for (m23 m23Var : m23.values()) {
                if (c2581nx.m7883g(m23Var.f10319a)) {
                    enumMap.put(m23Var, Integer.valueOf(c2581nx.f11434c[m23Var.f10319a]));
                }
            }
            sb.append(enumMap.toString());
            logger.log(level, sb.toString());
        }
    }

    /* JADX INFO: renamed from: s */
    public void m6998s(int i, int i2, long j) {
        if (m6992l()) {
            ((Logger) this.f9527a).log((Level) this.f9528b, n32.m7647w(i) + " WINDOW_UPDATE: streamId=" + i2 + " windowSizeIncrement=" + j);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m6999t(int i, Bundle bundle) {
        Locale locale = Locale.US;
        String str = "Analytics listener received message. ID: " + i + ", Extras: " + bundle;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
        String string = bundle.getString("name");
        if (string != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            InterfaceC2404k8 interfaceC2404k8 = "clx".equals(bundle2.getString("_o")) ? (lx4) this.f9527a : (r55) this.f9528b;
            if (interfaceC2404k8 == null) {
                return;
            }
            interfaceC2404k8.onEvent(string, bundle2);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m7000u() {
        try {
            ((FileLock) this.f9528b).release();
            ((FileChannel) this.f9527a).close();
        } catch (IOException e) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m7001v(int i, int i2, int i3, int i4) {
        C3017xv c3017xv = (C3017xv) this.f9528b;
        c3017xv.f19207d.set(i, i2, i3, i4);
        Rect rect = c3017xv.f19206c;
        super/*android.view.View*/.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
    }

    /* JADX INFO: renamed from: x */
    public bm0 m7002x() {
        return new bm0(Collections.unmodifiableMap((HashMap) this.f9527a), Collections.unmodifiableMap((HashMap) this.f9528b), 27, false);
    }

    @Override // p000.oz5
    public byte[] zza() throws GeneralSecurityException {
        byte[] bArr;
        switch (((qo5) this.f9527a).f14300b) {
            case "HmacSha256":
                bArr = yz5.f20168f;
                break;
            case "HmacSha384":
                bArr = yz5.f20169g;
                break;
            case "HmacSha512":
                bArr = yz5.f20170h;
                break;
            default:
                nl5.m7797e("Could not determine HPKE KDF ID");
                return null;
        }
        if (Arrays.equals(bArr, yz5.f20168f)) {
            return yz5.f20164b;
        }
        nl5.m7797e("Could not determine HPKE KEM ID");
        return null;
    }

    public /* synthetic */ kx4(Object obj, Object obj2) {
        this.f9528b = obj;
        this.f9527a = obj2;
    }

    public /* synthetic */ kx4(Object obj, Object obj2, boolean z) {
        this.f9527a = obj;
        this.f9528b = obj2;
    }

    public kx4(y46 y46Var, f56 f56Var) {
        Objects.requireNonNull(y46Var);
        this.f9528b = y46Var;
        this.f9527a = f56Var;
    }

    public kx4(kz0 kz0Var) {
        this.f9527a = kz0Var;
        this.f9528b = f9525c;
    }

    public /* synthetic */ kx4(Object obj) {
        this.f9528b = obj;
    }

    public kx4(Animation animation) {
        this.f9527a = animation;
        this.f9528b = null;
    }

    public kx4(Animator animator) {
        this.f9527a = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.f9528b = animatorSet;
        animatorSet.play(animator);
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public void mo12158zza(String str) {
        ((va5) this.f9527a).mo7394a(g36.m4036w(str));
    }
}
