package p000;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.preference.PreferenceManager;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.browser.customtabs.CustomTabsService;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.RecaptchaActivity;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Logger;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wx4 implements SuccessContinuation, InterfaceC2870ue, ew0, l00, ic5, OnCompleteListener, gn3, j66 {

    /* JADX INFO: renamed from: d */
    public static final dl4 f18593d = new dl4(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18594a;

    /* JADX INFO: renamed from: b */
    public Object f18595b;

    /* JADX INFO: renamed from: c */
    public Object f18596c;

    public wx4(int i) {
        this.f18594a = i;
        switch (i) {
            case 11:
                this.f18595b = new AtomicInteger();
                this.f18596c = new AtomicInteger();
                break;
            case 17:
                this.f18595b = Collections.synchronizedMap(new WeakHashMap());
                this.f18596c = Collections.synchronizedMap(new WeakHashMap());
                break;
            case 26:
                this.f18595b = new HashMap();
                this.f18596c = new HashMap();
                break;
            default:
                xp0 xp0Var = xp0.f19107f;
                this.f18596c = dc0.m2973N();
                this.f18595b = xp0Var;
                break;
        }
    }

    /* JADX INFO: renamed from: A */
    public void m11110A(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        Map map3 = (Map) this.f18595b;
        synchronized (map3) {
            map = new HashMap(map3);
        }
        Map map4 = (Map) this.f18596c;
        synchronized (map4) {
            map2 = new HashMap(map4);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).m2037d(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new C2865u9(status));
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public yv5 m11111B() throws GeneralSecurityException {
        Integer num = (Integer) this.f18595b;
        if (num == null) {
            nl5.m7797e("Key size is not set");
            return null;
        }
        if (((zm5) this.f18596c) != null) {
            return new yv5(num.intValue(), (zm5) this.f18596c);
        }
        nl5.m7797e("Variant is not set");
        return null;
    }

    /* JADX INFO: renamed from: C */
    public void m11112C(int i) throws InvalidAlgorithmParameterException {
        if (i != 32 && i != 48 && i != 64) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported", Integer.valueOf(i)));
        }
        this.f18595b = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: D */
    public void m11113D(Object obj, Status status) {
        a11 a11VarM11906a;
        xb5 xb5Var = (xb5) this.f18595b;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f18596c;
        lh0.m7229l(taskCompletionSource, "completion source cannot be null");
        if (status == null) {
            taskCompletionSource.setResult(obj);
            return;
        }
        if (xb5Var.f18876p == null) {
            AbstractC2744rg abstractC2744rg = xb5Var.f18874n;
            if (abstractC2744rg == null) {
                taskCompletionSource.setException(za5.m11906a(status));
                return;
            }
            String str = xb5Var.f18875o;
            SparseArray sparseArray = za5.f20401a;
            int i = status.f2424a;
            if (i == 17012 || i == 17007 || i == 17025) {
                Pair pair = (Pair) za5.f20401a.get(i);
                s01 s01Var = new s01(za5.m11907b(i), za5.m11908c(pair != null ? (String) pair.second : "An internal error has occurred.", status));
                s01Var.f15102b = abstractC2744rg;
                s01Var.f15103c = str;
                a11VarM11906a = s01Var;
            } else {
                a11VarM11906a = za5.m11906a(status);
            }
            taskCompletionSource.setException(a11VarM11906a);
            return;
        }
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(xb5Var.f18863c);
        jf4 jf4Var = xb5Var.f18876p;
        m21 m21Var = ("reauthenticateWithCredential".equals(xb5Var.mo1352a()) || "reauthenticateWithCredentialWithData".equals(xb5Var.mo1352a())) ? xb5Var.f18864d : null;
        SparseArray sparseArray2 = za5.f20401a;
        firebaseAuth.getClass();
        jf4Var.getClass();
        Pair pair2 = (Pair) za5.f20401a.get(17078);
        String str2 = (String) pair2.first;
        String str3 = (String) pair2.second;
        List list = (List) jf4Var.f8404c;
        ArrayList<an2> arrayListM8089i0 = AbstractC2606oe.m8089i0(list);
        ArrayList arrayList = new ArrayList();
        for (an2 an2Var : arrayListM8089i0) {
            if (an2Var instanceof bb3) {
                arrayList.add((bb3) an2Var);
            }
        }
        ArrayList<an2> arrayListM8089i1 = AbstractC2606oe.m8089i0(list);
        ArrayList arrayList2 = new ArrayList();
        for (an2 an2Var2 : arrayListM8089i1) {
            if (an2Var2 instanceof sj4) {
                arrayList2.add((sj4) an2Var2);
            }
        }
        ArrayList<an2> arrayListM8089i2 = AbstractC2606oe.m8089i0(list);
        String str4 = (String) jf4Var.f8403b;
        lh0.m7225h(str4);
        pi5 pi5Var = new pi5();
        pi5Var.f13475c = new ArrayList();
        pi5Var.f13476d = new ArrayList();
        for (an2 an2Var3 : arrayListM8089i2) {
            if (an2Var3 instanceof bb3) {
                pi5Var.f13475c.add((bb3) an2Var3);
            } else {
                if (!(an2Var3 instanceof sj4)) {
                    C0522cg.m1952l("MultiFactorInfo must be either PhoneMultiFactorInfo or TotpMultiFactorInfo. The factorId of this MultiFactorInfo: ".concat(an2Var3.mo423j()));
                    return;
                }
                pi5Var.f13476d.add((sj4) an2Var3);
            }
        }
        pi5Var.f13474b = str4;
        bg5 bg5Var = new bg5(arrayList, pi5Var, firebaseAuth.f2655a.getName(), (wl5) jf4Var.f8405d, (i95) m21Var, arrayList2);
        r01 r01Var = new r01(str2, str3);
        r01Var.f14495b = bg5Var;
        taskCompletionSource.setException(r01Var);
    }

    /* JADX INFO: renamed from: E */
    public void m11114E(v46 v46Var) throws GeneralSecurityException {
        HashMap map = (HashMap) this.f18595b;
        if (v46Var == null) {
            C0522cg.m1954n("primitive constructor must be non-null");
            return;
        }
        z46 z46Var = new z46(v46Var.f17466a, v46Var.f17467b);
        if (!map.containsKey(z46Var)) {
            map.put(z46Var, v46Var);
            return;
        }
        v46 v46Var2 = (v46) map.get(z46Var);
        if (!v46Var2.equals(v46Var) || v46Var != v46Var2) {
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(String.valueOf(z46Var)));
        }
    }

    /* JADX INFO: renamed from: F */
    public void m11115F(zd6 zd6Var) throws IOException {
        if (((SharedPreferences.Editor) this.f18595b).putString((String) this.f18596c, im4.m4972B(zd6Var.m9843c())).commit()) {
            return;
        }
        gu0.m4318i("Failed to write to SharedPreferences");
    }

    @Override // p000.l00
    /* JADX INFO: renamed from: a */
    public void mo1547a(fl2 fl2Var) {
        int i;
        int i2;
        if (((jq3) this.f18595b).f8625d > 0) {
            al2 al2Var = uf2.f16954E;
            fl2Var.m3663a(al2Var);
            fl2Var.m3668f(al2Var, String.valueOf(((jq3) this.f18595b).f8625d));
        }
        uf2 uf2Var = (uf2) this.f18596c;
        jq3 jq3Var = (jq3) this.f18595b;
        al2 al2Var2 = uf2.f16954E;
        vp3 vp3VarM10383o = uf2Var.m10383o(jq3Var);
        if (vp3VarM10383o != null) {
            uf2Var.f16963b.execute(vp3VarM10383o);
        }
        if (((uf2) this.f18596c).f16976o.f6085f == ((jq3) this.f18595b)) {
            kq3 kq3Var = ((uf2) this.f18596c).f16974m;
            if (kq3Var != null) {
                AtomicInteger atomicInteger = kq3Var.f9411d;
                do {
                    i = atomicInteger.get();
                    i2 = kq3Var.f9408a;
                    if (i == i2) {
                        break;
                    }
                } while (!atomicInteger.compareAndSet(i, Math.min(kq3Var.f9410c + i, i2)));
            }
            ((uf2) this.f18596c).f16964c.execute(new eo3(this, fl2Var, 4, false));
        }
    }

    @Override // p000.gn3
    public void accept(Object obj, Object obj2) {
        int i;
        by0 by0Var = (by0) this.f18595b;
        mn5 mn5Var = (mn5) obj;
        sp5 sp5Var = new sp5(by0Var, (TaskCompletionSource) obj2);
        Context context = by0Var.f1473a;
        try {
            i = cy4.m2831a(context).m11532b(0, context.getPackageName()).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            i = 0;
        }
        tm3 tm3Var = (tm3) this.f18596c;
        tm3Var.f16283f = i;
        vo5 vo5Var = (vo5) mn5Var.m11717m();
        m40 m40Var = new m40(true, -1, -1, 0);
        Parcelable.Creator<C2950w9> creator = C2950w9.CREATOR;
        C2950w9 c2950w9 = new C2950w9(m40Var, false);
        c2950w9.f18160c = false;
        boolean z = c2950w9.f18160c;
        C2950w9 c2950w10 = new C2950w9(c2950w9.f18158a, true);
        c2950w10.f18160c = z;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        int i2 = am5.f430a;
        parcelObtain.writeStrongBinder(sp5Var);
        parcelObtain.writeInt(1);
        tm3Var.writeToParcel(parcelObtain, 0);
        parcelObtain.writeInt(1);
        c2950w10.writeToParcel(parcelObtain, 0);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            vo5Var.f17791a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m11116b() {
        ((ya4) this.f18595b).f19558b = true;
        ((ScheduledFuture) this.f18596c).cancel(false);
    }

    @Override // p000.l00
    /* JADX INFO: renamed from: c */
    public void mo1549c(kl5 kl5Var) {
        gq3 gq3Var = ((uf2) this.f18596c).f16976o;
        boolean z = false;
        jd1.m6401A(gq3Var.f6085f != null, "Headers should be received prior to messages.");
        if (gq3Var.f6085f == ((jq3) this.f18595b)) {
            ((uf2) this.f18596c).f16964c.execute(new eo3(this, kl5Var, 5, z));
            return;
        }
        Logger logger = kf1.f9158a;
        while (true) {
            InputStream inputStreamM6877w = kl5Var.m6877w();
            if (inputStreamM6877w == null) {
                return;
            } else {
                kf1.m6754b(inputStreamM6877w);
            }
        }
    }

    @Override // p000.InterfaceC2870ue
    public ListenableFuture call() {
        switch (this.f18594a) {
            case 6:
                zt0 zt0Var = (zt0) this.f18595b;
                int i = zt0.f20732e;
                if (zt0Var.compareAndSet(yt0.f19994a, yt0.f19996c)) {
                    return ((InterfaceC2870ue) this.f18596c).call();
                }
                wq1 wq1Var = wq1.f18506w;
                return wq1Var != null ? wq1Var : new wq1();
            default:
                nc6 nc6Var = (nc6) this.f18595b;
                lc6 lc6VarM3593c = fb6.m3593c();
                nc6 nc6VarM3592b = fb6.m3592b(lc6VarM3593c, nc6Var);
                try {
                    ListenableFuture listenableFutureCall = ((InterfaceC2870ue) this.f18596c).call();
                    fb6.m3592b(lc6VarM3593c, nc6VarM3592b);
                    listenableFutureCall.getClass();
                    return listenableFutureCall;
                } catch (Throwable th) {
                    try {
                        za6.m11909a(th);
                        throw th;
                    } catch (Throwable th2) {
                        fb6.m3592b(lc6VarM3593c, nc6VarM3592b);
                        throw th2;
                    }
                }
        }
    }

    @Override // p000.j66
    /* JADX INFO: renamed from: d */
    public Object mo2925d(lb4 lb4Var) throws IOException {
        Uri uri = (Uri) lb4Var.f9773e;
        AtomicLong atomicLong = e76.f4143a;
        int iMyPid = Process.myPid();
        long id = Thread.currentThread().getId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long andIncrement = e76.f4143a.getAndIncrement();
        int length = String.valueOf(iMyPid).length();
        int length2 = String.valueOf(id).length();
        StringBuilder sb = new StringBuilder(length + 15 + length2 + 1 + String.valueOf(jCurrentTimeMillis).length() + 1 + String.valueOf(andIncrement).length());
        sb.append(".mobstore_tmp-");
        sb.append(iMyPid);
        sb.append("-");
        sb.append(id);
        sb.append("-");
        sb.append(jCurrentTimeMillis);
        sb.append("-");
        sb.append(andIncrement);
        Uri uriBuild = uri.buildUpon().path(String.valueOf(uri.getPath()).concat(sb.toString())).build();
        g76 g76Var = (g76) lb4Var.f9770b;
        ArrayList arrayListM7137w = lb4Var.m7137w(g76Var.mo4067d(uriBuild));
        kx4[] kx4VarArr = (kx4[]) this.f18596c;
        if (kx4VarArr != null) {
            kx4VarArr[0].m6984E(arrayListM7137w);
        }
        try {
            OutputStream outputStream = (OutputStream) arrayListM7137w.get(0);
            try {
                ((o85) this.f18595b).m8009b(outputStream);
                kx4[] kx4VarArr2 = (kx4[]) this.f18596c;
                if (kx4VarArr2 != null) {
                    kx4 kx4Var = kx4VarArr2[0];
                    if (((y66) kx4Var.f9528b) == null) {
                        throw new b10("Cannot sync underlying stream");
                    }
                    ((OutputStream) kx4Var.f9527a).flush();
                    ((y66) kx4Var.f9528b).f19454a.getFD().sync();
                }
                outputStream.close();
                g76Var.mo4069f(uriBuild, uri);
                return null;
            } catch (Throwable th) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            try {
                g76Var.mo4068e(uriBuild);
            } catch (FileNotFoundException unused) {
            }
            if (e instanceof IOException) {
                throw ((IOException) e);
            }
            throw new IOException(e);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m11117e(t61 t61Var, boolean z) {
        t61Var.getClass();
        t61 t61Var2 = ((q71) this.f18595b).f13951x;
        if (t61Var2 != null) {
            q71 parentFragmentManager = t61Var2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.f13941n.m11117e(t61Var, true);
        }
        for (g71 g71Var : (CopyOnWriteArrayList) this.f18596c) {
            if (z) {
                g71Var.getClass();
            }
            C2517md c2517md = g71Var.f5672a;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m11118f(t61 t61Var, boolean z) {
        t61Var.getClass();
        q71 q71Var = (q71) this.f18595b;
        y61 y61Var = q71Var.f13949v.f3494b;
        t61 t61Var2 = q71Var.f13951x;
        if (t61Var2 != null) {
            q71 parentFragmentManager = t61Var2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.f13941n.m11118f(t61Var, true);
        }
        for (g71 g71Var : (CopyOnWriteArrayList) this.f18596c) {
            if (z) {
                g71Var.getClass();
            }
            C2517md c2517md = g71Var.f5672a;
        }
    }

    @Override // p000.l00
    /* JADX INFO: renamed from: g */
    public void mo1552g() {
        uf2 uf2Var = (uf2) this.f18596c;
        if (uf2Var.isReady()) {
            uf2Var.f16964c.execute(new iq3(this, 1));
        }
    }

    @Override // p000.th3
    public Object get() {
        switch (this.f18594a) {
            case 13:
                return new tn3((C3086zc) ((sh3) this.f18595b).get(), (fa0) ((kl5) this.f18596c).f9339b);
            default:
                return new qz3((i04) ((sh3) this.f18595b).get(), (i04) ((sh3) this.f18596c).get());
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x021d  */
    @Override // p000.l00
    /* JADX INFO: renamed from: h */
    public void mo1553h(j64 j64Var, k00 k00Var, fl2 fl2Var) {
        boolean z;
        eq3 eq3Var;
        uf2 uf2Var;
        pe6 pe6Var;
        Integer numValueOf = -1;
        synchronized (((uf2) this.f18596c).f16970i) {
            uf2 uf2Var2 = (uf2) this.f18596c;
            uf2Var2.f16976o = uf2Var2.f16976o.m4267d((jq3) this.f18595b);
            ((uf2) this.f18596c).f16975n.f4309b.add(String.valueOf(j64Var.f8230a));
        }
        int i = 0;
        if (((uf2) this.f18596c).f16979r.decrementAndGet() == Integer.MIN_VALUE) {
            ((uf2) this.f18596c).f16964c.execute(new iq3(this, i));
            return;
        }
        jq3 jq3Var = (jq3) this.f18595b;
        if (jq3Var.f8624c) {
            uf2 uf2Var3 = (uf2) this.f18596c;
            vp3 vp3VarM10383o = uf2Var3.m10383o(jq3Var);
            if (vp3VarM10383o != null) {
                uf2Var3.f16963b.execute(vp3VarM10383o);
            }
            if (((uf2) this.f18596c).f16976o.f6085f == ((jq3) this.f18595b)) {
                ((uf2) this.f18596c).m10389u(j64Var, k00Var, fl2Var);
                return;
            }
            return;
        }
        k00 k00Var2 = k00.f8820d;
        if (k00Var == k00Var2 && ((uf2) this.f18596c).f16978q.incrementAndGet() > 1000) {
            uf2 uf2Var4 = (uf2) this.f18596c;
            vp3 vp3VarM10383o2 = uf2Var4.m10383o((jq3) this.f18595b);
            if (vp3VarM10383o2 != null) {
                uf2Var4.f16963b.execute(vp3VarM10383o2);
            }
            if (((uf2) this.f18596c).f16976o.f6085f == ((jq3) this.f18595b)) {
                ((uf2) this.f18596c).m10389u(j64.f8226n.m6334h("Too many transparent retries. Might be a bug in gRPC").m6333g(j64Var.m6330a()), k00Var, fl2Var);
                return;
            }
            return;
        }
        if (((uf2) this.f18596c).f16976o.f6085f == null) {
            int i2 = 1;
            if (k00Var == k00Var2 || (k00Var == k00.f8818b && ((uf2) this.f18596c).f16977p.compareAndSet(false, true))) {
                jq3 jq3VarM10384p = ((uf2) this.f18596c).m10384p(((jq3) this.f18595b).f8625d, true);
                if (jq3VarM10384p == null) {
                    return;
                }
                uf2 uf2Var5 = (uf2) this.f18596c;
                if (uf2Var5.f16969h) {
                    synchronized (uf2Var5.f16970i) {
                        uf2 uf2Var6 = (uf2) this.f18596c;
                        uf2Var6.f16976o = uf2Var6.f16976o.m4266c((jq3) this.f18595b, jq3VarM10384p);
                    }
                }
                ((uf2) this.f18596c).f16963b.execute(new hq3(this, jq3VarM10384p, i2));
                return;
            }
            k00 k00Var3 = k00.f8819c;
            uf2 uf2Var7 = (uf2) this.f18596c;
            if (k00Var != k00Var3) {
                uf2Var7.f16977p.set(true);
                uf2 uf2Var8 = (uf2) this.f18596c;
                if (uf2Var8.f16969h) {
                    String str = (String) fl2Var.m3665c(uf2.f16955F);
                    if (str != null) {
                        try {
                            numValueOf = Integer.valueOf(str);
                        } catch (NumberFormatException unused) {
                        }
                    } else {
                        numValueOf = null;
                    }
                    uf2 uf2Var9 = (uf2) this.f18596c;
                    boolean zContains = uf2Var9.f16968g.f13426c.contains(j64Var.f8230a);
                    boolean z2 = (uf2Var9.f16974m == null || (!zContains && (numValueOf == null || numValueOf.intValue() >= 0))) ? false : !uf2Var9.f16974m.m6903a();
                    if (zContains && !z2 && !j64Var.m6332f() && numValueOf != null && numValueOf.intValue() > 0) {
                        numValueOf = 0;
                    }
                    if (zContains && !z2) {
                        i = 1;
                    }
                    if (i != 0) {
                        uf2.m10382n((uf2) this.f18596c, numValueOf);
                    }
                    synchronized (((uf2) this.f18596c).f16970i) {
                        try {
                            uf2 uf2Var10 = (uf2) this.f18596c;
                            uf2Var10.f16976o = uf2Var10.f16976o.m4265b((jq3) this.f18595b);
                            if (i != 0) {
                                uf2 uf2Var11 = (uf2) this.f18596c;
                                if (!uf2Var11.m10388t(uf2Var11.f16976o)) {
                                    if (!((uf2) this.f18596c).f16976o.f6083d.isEmpty()) {
                                    }
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    lq3 lq3Var = uf2Var8.f16967f;
                    long nanos = 0;
                    if (lq3Var == null) {
                        eq3Var = new eq3(false, 0L);
                    } else {
                        boolean zContains2 = lq3Var.f10142f.contains(j64Var.f8230a);
                        String str2 = (String) fl2Var.m3665c(uf2.f16955F);
                        if (str2 != null) {
                            try {
                                numValueOf = Integer.valueOf(str2);
                            } catch (NumberFormatException unused2) {
                            }
                        } else {
                            numValueOf = null;
                        }
                        boolean z3 = (uf2Var8.f16974m == null || (!zContains2 && (numValueOf == null || numValueOf.intValue() >= 0))) ? false : !uf2Var8.f16974m.m6903a();
                        if (uf2Var8.f16967f.f10137a <= ((jq3) this.f18595b).f8625d + 1 || z3) {
                            z = false;
                        } else if (numValueOf == null) {
                            if (zContains2) {
                                nanos = (long) (uf2.f16957H.nextDouble() * uf2Var8.f16985x);
                                double d = uf2Var8.f16985x;
                                lq3 lq3Var2 = uf2Var8.f16967f;
                                uf2Var8.f16985x = Math.min((long) (d * lq3Var2.f10140d), lq3Var2.f10139c);
                                z = true;
                            } else {
                                z = false;
                            }
                        } else if (numValueOf.intValue() >= 0) {
                            nanos = TimeUnit.MILLISECONDS.toNanos(numValueOf.intValue());
                            uf2Var8.f16985x = uf2Var8.f16967f.f10138b;
                            z = true;
                        } else {
                            z = false;
                        }
                        eq3Var = new eq3(z, nanos);
                    }
                    if (eq3Var.f4534a) {
                        jq3 jq3VarM10384p2 = ((uf2) this.f18596c).m10384p(((jq3) this.f18595b).f8625d + 1, false);
                        if (jq3VarM10384p2 == null) {
                            return;
                        }
                        synchronized (((uf2) this.f18596c).f16970i) {
                            uf2Var = (uf2) this.f18596c;
                            pe6Var = new pe6(uf2Var.f16970i);
                            uf2Var.f16983v = pe6Var;
                        }
                        pe6Var.m8890a(uf2Var.f16965d.schedule(new hq3(this, jq3VarM10384p2, i), eq3Var.f4535b, TimeUnit.NANOSECONDS));
                        return;
                    }
                }
            } else if (uf2Var7.f16969h) {
                uf2Var7.m10387s();
            }
        }
        uf2 uf2Var12 = (uf2) this.f18596c;
        vp3 vp3VarM10383o3 = uf2Var12.m10383o((jq3) this.f18595b);
        if (vp3VarM10383o3 != null) {
            uf2Var12.f16963b.execute(vp3VarM10383o3);
        }
        if (((uf2) this.f18596c).f16976o.f6085f == ((jq3) this.f18595b)) {
            ((uf2) this.f18596c).m10389u(j64Var, k00Var, fl2Var);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m11119i(t61 t61Var, boolean z) {
        t61Var.getClass();
        t61 t61Var2 = ((q71) this.f18595b).f13951x;
        if (t61Var2 != null) {
            q71 parentFragmentManager = t61Var2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.f13941n.m11119i(t61Var, true);
        }
        for (g71 g71Var : (CopyOnWriteArrayList) this.f18596c) {
            if (z) {
                g71Var.getClass();
            }
            C2517md c2517md = g71Var.f5672a;
        }
    }

    /* JADX INFO: renamed from: j */
    public void m11120j(t61 t61Var, boolean z) {
        t61Var.getClass();
        t61 t61Var2 = ((q71) this.f18595b).f13951x;
        if (t61Var2 != null) {
            q71 parentFragmentManager = t61Var2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.f13941n.m11120j(t61Var, true);
        }
        for (g71 g71Var : (CopyOnWriteArrayList) this.f18596c) {
            if (z) {
                g71Var.getClass();
            }
            C2517md c2517md = g71Var.f5672a;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m11121k(t61 t61Var, boolean z) throws Exception {
        t61Var.getClass();
        t61 t61Var2 = ((q71) this.f18595b).f13951x;
        if (t61Var2 != null) {
            q71 parentFragmentManager = t61Var2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.f13941n.m11121k(t61Var, true);
        }
        for (g71 g71Var : (CopyOnWriteArrayList) this.f18596c) {
            if (z) {
                g71Var.getClass();
            }
            C2517md c2517md = g71Var.f5672a;
            if (t61Var instanceof rm0) {
                wx4 wx4Var = c2517md.f10509a.f13941n;
                wx4Var.getClass();
                synchronized (((CopyOnWriteArrayList) wx4Var.f18596c)) {
                    try {
                        int size = ((CopyOnWriteArrayList) wx4Var.f18596c).size();
                        for (int i = 0; i < size; i++) {
                            if (((g71) ((CopyOnWriteArrayList) wx4Var.f18596c).get(i)).f5672a == c2517md) {
                                ((CopyOnWriteArrayList) wx4Var.f18596c).remove(i);
                                break;
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                c2517md.f10510b.m7827a();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m11122l(t61 t61Var, boolean z) {
        t61Var.getClass();
        t61 t61Var2 = ((q71) this.f18595b).f13951x;
        if (t61Var2 != null) {
            q71 parentFragmentManager = t61Var2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.f13941n.m11122l(t61Var, true);
        }
        for (g71 g71Var : (CopyOnWriteArrayList) this.f18596c) {
            if (z) {
                g71Var.getClass();
            }
            C2517md c2517md = g71Var.f5672a;
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public /* synthetic */ void mo224m(pb5 pb5Var) {
        va5 va5Var = (va5) this.f18596c;
        tf5 tf5Var = (tf5) pb5Var;
        vf5 vf5Var = (vf5) this.f18595b;
        if (vf5Var instanceof eg5) {
            va5Var.zzb(tf5Var.mo3087a());
        } else if (vf5Var instanceof ig5) {
            va5Var.mo7404l(tf5Var);
        } else {
            C0522cg.m1952l(n32.m7633i("startMfaEnrollmentRequest must be an instance of either StartPhoneMfaEnrollmentRequest or StartTotpMfaEnrollmentRequest but was ", vf5Var.getClass().getName(), "."));
        }
    }

    /* JADX INFO: renamed from: n */
    public void m11123n(t61 t61Var, boolean z) {
        t61Var.getClass();
        q71 q71Var = (q71) this.f18595b;
        y61 y61Var = q71Var.f13949v.f3494b;
        t61 t61Var2 = q71Var.f13951x;
        if (t61Var2 != null) {
            q71 parentFragmentManager = t61Var2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.f13941n.m11123n(t61Var, true);
        }
        for (g71 g71Var : (CopyOnWriteArrayList) this.f18596c) {
            if (z) {
                g71Var.getClass();
            }
            C2517md c2517md = g71Var.f5672a;
        }
    }

    /* JADX INFO: renamed from: o */
    public void m11124o(t61 t61Var, boolean z) {
        t61Var.getClass();
        t61 t61Var2 = ((q71) this.f18595b).f13951x;
        if (t61Var2 != null) {
            q71 parentFragmentManager = t61Var2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.f13941n.m11124o(t61Var, true);
        }
        for (g71 g71Var : (CopyOnWriteArrayList) this.f18596c) {
            if (z) {
                g71Var.getClass();
            }
            C2517md c2517md = g71Var.f5672a;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        RecaptchaActivity recaptchaActivity = (RecaptchaActivity) this.f18595b;
        String str = (String) this.f18596c;
        km5 km5Var = RecaptchaActivity.f2685c;
        if (recaptchaActivity.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW"), 0) == null) {
            Log.e("RecaptchaActivity", "Device cannot resolve intent for: android.intent.action.VIEW");
            recaptchaActivity.m2241k();
            return;
        }
        List<ResolveInfo> listQueryIntentServices = recaptchaActivity.getPackageManager().queryIntentServices(new Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION), 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            Intent intent = new Intent("android.intent.action.VIEW", (Uri) task.getResult());
            intent.putExtra("com.android.browser.application_id", str);
            intent.addFlags(1073741824);
            intent.addFlags(268435456);
            recaptchaActivity.startActivity(intent);
            return;
        }
        ne0 ne0VarM7472a = new me0().m7472a();
        Intent intent2 = ne0VarM7472a.f11114a;
        intent2.addFlags(1073741824);
        intent2.addFlags(268435456);
        intent2.setData((Uri) task.getResult());
        recaptchaActivity.startActivity(intent2, ne0VarM7472a.f11115b);
    }

    /* JADX INFO: renamed from: p */
    public void m11125p(t61 t61Var, boolean z) {
        t61Var.getClass();
        t61 t61Var2 = ((q71) this.f18595b).f13951x;
        if (t61Var2 != null) {
            q71 parentFragmentManager = t61Var2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.f13941n.m11125p(t61Var, true);
        }
        for (g71 g71Var : (CopyOnWriteArrayList) this.f18596c) {
            if (z) {
                g71Var.getClass();
            }
            C2517md c2517md = g71Var.f5672a;
        }
    }

    /* JADX INFO: renamed from: q */
    public void m11126q(t61 t61Var, Bundle bundle, boolean z) {
        t61Var.getClass();
        t61 t61Var2 = ((q71) this.f18595b).f13951x;
        if (t61Var2 != null) {
            q71 parentFragmentManager = t61Var2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.f13941n.m11126q(t61Var, bundle, true);
        }
        for (g71 g71Var : (CopyOnWriteArrayList) this.f18596c) {
            if (z) {
                g71Var.getClass();
            }
            C2517md c2517md = g71Var.f5672a;
        }
    }

    /* JADX INFO: renamed from: r */
    public void m11127r(t61 t61Var, boolean z) {
        t61Var.getClass();
        t61 t61Var2 = ((q71) this.f18595b).f13951x;
        if (t61Var2 != null) {
            q71 parentFragmentManager = t61Var2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.f13941n.m11127r(t61Var, true);
        }
        for (g71 g71Var : (CopyOnWriteArrayList) this.f18596c) {
            if (z) {
                g71Var.getClass();
            }
            C2517md c2517md = g71Var.f5672a;
        }
    }

    /* JADX INFO: renamed from: s */
    public void m11128s(t61 t61Var, boolean z) {
        t61Var.getClass();
        t61 t61Var2 = ((q71) this.f18595b).f13951x;
        if (t61Var2 != null) {
            q71 parentFragmentManager = t61Var2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.f13941n.m11128s(t61Var, true);
        }
        for (g71 g71Var : (CopyOnWriteArrayList) this.f18596c) {
            if (z) {
                g71Var.getClass();
            }
            C2517md c2517md = g71Var.f5672a;
        }
    }

    /* JADX INFO: renamed from: t */
    public void m11129t(t61 t61Var, View view, boolean z) {
        t61Var.getClass();
        view.getClass();
        t61 t61Var2 = ((q71) this.f18595b).f13951x;
        if (t61Var2 != null) {
            q71 parentFragmentManager = t61Var2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.f13941n.m11129t(t61Var, view, true);
        }
        for (g71 g71Var : (CopyOnWriteArrayList) this.f18596c) {
            if (z) {
                g71Var.getClass();
            }
            C2517md c2517md = g71Var.f5672a;
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        d04 d04Var = (d04) obj;
        kb0 kb0Var = (kb0) this.f18596c;
        mb0 mb0Var = kb0Var.f9073f;
        if (d04Var == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        return Tasks.whenAll((Task<?>[]) new Task[]{mb0.m7437b(mb0Var), mb0Var.f10451m.m3493h(kb0Var.f9072e ? (String) this.f18595b : null, mb0Var.f10443e.f5782a)});
    }

    public String toString() {
        switch (this.f18594a) {
            case 6:
                return ((InterfaceC2870ue) this.f18596c).toString();
            case 28:
                InterfaceC2870ue interfaceC2870ue = (InterfaceC2870ue) this.f18596c;
                StringBuilder sb = new StringBuilder(interfaceC2870ue.toString().length() + 14);
                sb.append("propagating=[");
                sb.append(interfaceC2870ue);
                sb.append("]");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m11130u(t61 t61Var, boolean z) {
        t61Var.getClass();
        t61 t61Var2 = ((q71) this.f18595b).f13951x;
        if (t61Var2 != null) {
            q71 parentFragmentManager = t61Var2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.f13941n.m11130u(t61Var, true);
        }
        for (g71 g71Var : (CopyOnWriteArrayList) this.f18596c) {
            if (z) {
                g71Var.getClass();
            }
            C2517md c2517md = g71Var.f5672a;
        }
    }

    /* JADX INFO: renamed from: v */
    public KeyListener m11131v(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((se3) ((kl5) this.f18596c).f9339b).getClass();
        if (keyListener instanceof zq0) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new zq0(keyListener);
    }

    /* JADX INFO: renamed from: w */
    public ArrayList m11132w(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f18595b;
        fr3 fr3VarM3858o = fr3.m3858o(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            fr3VarM3858o.mo3862N(1);
        } else {
            fr3VarM3858o.mo3859B(1, str);
        }
        workDatabase_Impl.m1615b();
        Cursor cursorM1619k = workDatabase_Impl.m1619k(fr3VarM3858o);
        try {
            ArrayList arrayList = new ArrayList(cursorM1619k.getCount());
            while (cursorM1619k.moveToNext()) {
                arrayList.add(cursorM1619k.isNull(0) ? null : cursorM1619k.getString(0));
            }
            return arrayList;
        } finally {
            cursorM1619k.close();
            fr3VarM3858o.m3866p();
        }
    }

    /* JADX INFO: renamed from: x */
    public void m11133x(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = ((EditText) this.f18595b).getContext().obtainStyledAttributes(attributeSet, hk3.f6666i, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m11135z(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: y */
    public wq0 m11134y(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        kl5 kl5Var = (kl5) this.f18596c;
        if (inputConnection == null) {
            kl5Var.getClass();
            inputConnection2 = null;
        } else {
            se3 se3Var = (se3) kl5Var.f9339b;
            se3Var.getClass();
            if (!(inputConnection instanceof wq0)) {
                inputConnection = new wq0(editorInfo, inputConnection, (EditText) se3Var.f15404b);
            }
            inputConnection2 = inputConnection;
        }
        return (wq0) inputConnection2;
    }

    /* JADX INFO: renamed from: z */
    public void m11135z(boolean z) {
        fr0 fr0Var = (fr0) ((se3) ((kl5) this.f18596c).f9339b).f15405c;
        if (fr0Var.f5340c != z) {
            if (fr0Var.f5339b != null) {
                qq0 qq0VarM9316a = qq0.m9316a();
                er0 er0Var = fr0Var.f5339b;
                qq0VarM9316a.getClass();
                t93.m9972g(er0Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = qq0VarM9316a.f14320a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    qq0VarM9316a.f14321b.remove(er0Var);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            fr0Var.f5340c = z;
            if (z) {
                fr0.m3852a(fr0Var.f5338a, qq0.m9316a().m9317b());
            }
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public void mo12158zza(String str) {
        ((va5) this.f18596c).mo7394a(g36.m4036w(str));
    }

    public /* synthetic */ wx4(int i, boolean z) {
        this.f18594a = i;
    }

    public /* synthetic */ wx4(Object obj, Object obj2, int i, boolean z) {
        this.f18594a = i;
        this.f18596c = obj;
        this.f18595b = obj2;
    }

    public wx4(o85 o85Var) {
        this.f18594a = 27;
        this.f18595b = o85Var;
    }

    public wx4(Context context, String str, String str2) {
        this.f18594a = 24;
        if (str != null) {
            this.f18596c = str;
            Context applicationContext = context.getApplicationContext();
            if (str2 == null) {
                this.f18595b = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
                return;
            } else {
                this.f18595b = applicationContext.getSharedPreferences(str2, 0).edit();
                return;
            }
        }
        C0522cg.m1952l("keysetName cannot be null");
        throw null;
    }

    public wx4(AppMeasurementSdk appMeasurementSdk, kx4 kx4Var) {
        this.f18594a = 21;
        this.f18596c = kx4Var;
        appMeasurementSdk.m2051a(new fn5(this, 0));
        this.f18595b = new HashSet();
    }

    public wx4(m75 m75Var, vf5 vf5Var, va5 va5Var) {
        this.f18594a = 18;
        this.f18595b = vf5Var;
        this.f18596c = va5Var;
    }

    public wx4(q71 q71Var) {
        this.f18594a = 7;
        this.f18595b = q71Var;
        this.f18596c = new CopyOnWriteArrayList();
    }

    public wx4(WorkDatabase_Impl workDatabase_Impl) {
        this.f18594a = 0;
        this.f18595b = workDatabase_Impl;
        this.f18596c = new am0(workDatabase_Impl, 6);
        new kb4(workDatabase_Impl, 16);
    }

    public wx4(x46 x46Var) {
        this.f18594a = 26;
        this.f18595b = new HashMap(x46Var.f18714a);
        this.f18596c = new HashMap(x46Var.f18715b);
    }

    public wx4(j64 j64Var, Object obj) {
        this.f18594a = 8;
        jd1.m6448t(j64Var, "status");
        this.f18595b = j64Var;
        this.f18596c = obj;
    }

    public wx4(EditText editText) {
        this.f18594a = 2;
        this.f18595b = editText;
        this.f18596c = new kl5(editText);
    }

    public /* synthetic */ wx4(int i, Object obj, Object obj2) {
        this.f18594a = i;
        this.f18595b = obj;
        this.f18596c = obj2;
    }

    public wx4(String str) {
        this.f18594a = 3;
        q92 q92VarM9169a = q92.m9169a();
        jd1.m6448t(q92VarM9169a, "registry");
        this.f18595b = q92VarM9169a;
        jd1.m6448t(str, "defaultPolicy");
        this.f18596c = str;
    }

    public wx4(ya4 ya4Var, ScheduledFuture scheduledFuture) {
        this.f18594a = 16;
        this.f18595b = ya4Var;
        jd1.m6448t(scheduledFuture, "future");
        this.f18596c = scheduledFuture;
    }
}
