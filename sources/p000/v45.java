package p000;

import android.app.ActivityManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.util.concurrent.ListenableFuture;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v45 implements gn3, ib5, cc5, OnFailureListener, InterfaceC2870ue, zg6 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17464a;

    /* JADX INFO: renamed from: b */
    public final Object f17465b;

    public v45(int i, byte b) {
        this.f17464a = i;
        switch (i) {
            case 11:
                this.f17465b = new AtomicBoolean(false);
                break;
            case 14:
                this.f17465b = new ConcurrentHashMap();
                break;
            default:
                jg1 jg1Var = jg1.f8428v;
                byte[] bArr = oh5.f11836a;
                this.f17465b = jg1Var;
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public static v45 m10573a(int i) {
        return new v45(e75.m3328a(g56.m4056a(i)), 2);
    }

    @Override // p000.gn3
    public void accept(Object obj, Object obj2) {
        int i = this.f17464a;
        Object obj3 = this.f17465b;
        switch (i) {
            case 0:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                n45 n45Var = (n45) ((x45) obj).m11717m();
                tc4 tc4Var = (tc4) obj3;
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(n45Var.f9617c);
                int i2 = v35.f17451a;
                if (tc4Var == null) {
                    parcelObtain.writeInt(0);
                } else {
                    parcelObtain.writeInt(1);
                    tc4Var.writeToParcel(parcelObtain, 0);
                }
                try {
                    n45Var.f9616b.transact(1, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            case 1:
                d55 d55Var = new d55(1, (TaskCompletionSource) obj2);
                c55 c55Var = (c55) ((h55) obj).m11717m();
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken(c55Var.f9617c);
                int i3 = k55.f8962a;
                parcelObtain2.writeStrongBinder(d55Var);
                k55.m6689c(parcelObtain2, (C2622op) obj3);
                c55Var.m7050u(parcelObtain2, 1);
                return;
            default:
                sp5 sp5Var = new sp5(0, (TaskCompletionSource) obj2);
                p66 p66Var = (p66) ((r36) obj).m11717m();
                Parcel parcelObtain3 = Parcel.obtain();
                parcelObtain3.writeInterfaceToken(p66Var.f13193b);
                int i4 = ql5.f14239a;
                parcelObtain3.writeStrongBinder(sp5Var);
                parcelObtain3.writeInt(1);
                ((zh3) obj3).writeToParcel(parcelObtain3, 0);
                Parcel parcelObtain4 = Parcel.obtain();
                try {
                    p66Var.f13192a.transact(1, parcelObtain3, parcelObtain4, 0);
                    parcelObtain4.readException();
                    return;
                } finally {
                    parcelObtain3.recycle();
                    parcelObtain4.recycle();
                }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m10574b() {
        f26 f26Var = (f26) this.f17465b;
        f26Var.mo1242N();
        gu5 gu5Var = (gu5) f26Var.f19021a;
        bt5 bt5Var = gu5Var.f6169e;
        gu5.m4321k(bt5Var);
        gu5Var.f6175z.getClass();
        if (bt5Var.m1645X(System.currentTimeMillis())) {
            bt5 bt5Var2 = gu5Var.f6169e;
            gu5.m4321k(bt5Var2);
            bt5Var2.f1730A.m10124b(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3244C.m12035a("Detected application was in foreground");
                m10578g(System.currentTimeMillis(), gu5Var.f6168d.m3630Z(null, tq5.f16403e1) ? SystemClock.elapsedRealtime() : 0L);
            }
        }
    }

    @Override // p000.cc5
    /* JADX INFO: renamed from: c */
    public void mo1920c(za3 za3Var) {
        za3Var.onVerificationCompleted((wa3) this.f17465b);
    }

    @Override // p000.InterfaceC2870ue
    public ListenableFuture call() {
        int i = this.f17464a;
        Object obj = this.f17465b;
        switch (i) {
            case 12:
                ql4 ql4Var = new ql4((Callable) obj);
                vm0.f17763a.execute(ql4Var);
                return ql4Var;
            default:
                return (AbstractC2856u0) obj;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m10575d(int i, String str, List list, boolean z, boolean z2) {
        zr5 zr5Var;
        pt5 pt5Var = (pt5) this.f17465b;
        int i2 = i - 1;
        if (i2 == 0) {
            cs5 cs5Var = ((gu5) pt5Var.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            zr5Var = cs5Var.f3243B;
        } else if (i2 != 1) {
            if (i2 == 3) {
                cs5 cs5Var2 = ((gu5) pt5Var.f19021a).f6170f;
                gu5.m4323m(cs5Var2);
                zr5Var = cs5Var2.f3244C;
            } else if (i2 != 4) {
                cs5 cs5Var3 = ((gu5) pt5Var.f19021a).f6170f;
                gu5.m4323m(cs5Var3);
                zr5Var = cs5Var3.f3242A;
            } else if (z) {
                cs5 cs5Var4 = ((gu5) pt5Var.f19021a).f6170f;
                gu5.m4323m(cs5Var4);
                zr5Var = cs5Var4.f3252y;
            } else if (z2) {
                cs5 cs5Var5 = ((gu5) pt5Var.f19021a).f6170f;
                gu5.m4323m(cs5Var5);
                zr5Var = cs5Var5.f3251x;
            } else {
                cs5 cs5Var6 = ((gu5) pt5Var.f19021a).f6170f;
                gu5.m4323m(cs5Var6);
                zr5Var = cs5Var6.f3253z;
            }
        } else if (z) {
            cs5 cs5Var7 = ((gu5) pt5Var.f19021a).f6170f;
            gu5.m4323m(cs5Var7);
            zr5Var = cs5Var7.f3249v;
        } else if (z2) {
            cs5 cs5Var8 = ((gu5) pt5Var.f19021a).f6170f;
            gu5.m4323m(cs5Var8);
            zr5Var = cs5Var8.f3248f;
        } else {
            cs5 cs5Var9 = ((gu5) pt5Var.f19021a).f6170f;
            gu5.m4323m(cs5Var9);
            zr5Var = cs5Var9.f3250w;
        }
        int size = list.size();
        if (size == 1) {
            zr5Var.m12036b(list.get(0), str);
            return;
        }
        if (size == 2) {
            zr5Var.m12037c(list.get(0), list.get(1), str);
        } else if (size != 3) {
            zr5Var.m12035a(str);
        } else {
            zr5Var.m12038d(str, list.get(0), list.get(1), list.get(2));
        }
    }

    /* JADX INFO: renamed from: e */
    public void m10576e(long j, long j2) {
        f26 f26Var = (f26) this.f17465b;
        f26Var.mo1242N();
        f26Var.m3518S();
        gu5 gu5Var = (gu5) f26Var.f19021a;
        bt5 bt5Var = gu5Var.f6169e;
        gu5.m4321k(bt5Var);
        if (bt5Var.m1645X(j)) {
            gu5.m4321k(bt5Var);
            bt5Var.f1730A.m10124b(true);
            gu5Var.m4333r().m6578T();
        }
        gu5.m4321k(bt5Var);
        bt5Var.f1734E.m11091b(j);
        if (bt5Var.f1730A.m10123a()) {
            m10578g(j, j2);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m10577f(Bundle bundle, String str) {
        String string;
        gu5 gu5Var = (gu5) this.f17465b;
        au5 au5Var = gu5Var.f6171v;
        bt5 bt5Var = gu5Var.f6169e;
        gu5.m4323m(au5Var);
        au5Var.mo1242N();
        if (gu5Var.m4325f()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        gu5.m4321k(bt5Var);
        bt5Var.f1741L.m10238j(string);
        ws5 ws5Var = bt5Var.f1742M;
        gu5Var.f6175z.getClass();
        ws5Var.m11091b(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: g */
    public void m10578g(long j, long j2) {
        f26 f26Var = (f26) this.f17465b;
        f26Var.mo1242N();
        gu5 gu5Var = (gu5) f26Var.f19021a;
        if (gu5Var.m4325f()) {
            bt5 bt5Var = gu5Var.f6169e;
            gu5.m4321k(bt5Var);
            bt5Var.f1734E.m11091b(j);
            gu5Var.f6175z.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3244C.m12036b(Long.valueOf(jElapsedRealtime), "Session started, time");
            long j3 = j / 1000;
            Long lValueOf = Long.valueOf(j3);
            zx5 zx5Var = gu5Var.f6146B;
            gu5.m4322l(zx5Var);
            zx5Var.m12102Z(j, lValueOf, TtmlNode.TEXT_EMPHASIS_AUTO, "_sid");
            gu5.m4321k(bt5Var);
            bt5Var.f1735F.m11091b(j3);
            bt5Var.f1730A.m10124b(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j3);
            gu5.m4322l(zx5Var);
            zx5Var.m12099W(j, j2, bundle, TtmlNode.TEXT_EMPHASIS_AUTO, "_s");
            String strM10237i = bt5Var.f1740K.m10237i();
            if (TextUtils.isEmpty(strM10237i)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", strM10237i);
            gu5.m4322l(zx5Var);
            zx5Var.m12099W(j, j2, bundle2, TtmlNode.TEXT_EMPHASIS_AUTO, "_ssr");
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean m10579h() {
        if (!m10580i()) {
            return false;
        }
        gu5 gu5Var = (gu5) this.f17465b;
        gu5Var.f6175z.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        bt5 bt5Var = gu5Var.f6169e;
        gu5.m4321k(bt5Var);
        return jCurrentTimeMillis - bt5Var.f1742M.m11090a() > gu5Var.f6168d.m3627W(null, tq5.f16414i0);
    }

    /* JADX INFO: renamed from: i */
    public boolean m10580i() {
        bt5 bt5Var = ((gu5) this.f17465b).f6169e;
        gu5.m4321k(bt5Var);
        return bt5Var.f1742M.m11090a() > 0;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f17465b;
        Log.e(CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Failed to get reCAPTCHA token with error [" + exc.getMessage() + "]- calling backend without app verification");
        if ((exc instanceof n01) && ((n01) exc).f10904a.endsWith("UNAUTHORIZED_DOMAIN")) {
            taskCompletionSource.setException(exc);
        } else {
            taskCompletionSource.setResult(new mx5(null, null, null));
        }
    }

    @Override // p000.zg6
    public Object zza(String str) throws GeneralSecurityException {
        String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 3; i++) {
            Provider provider = Security.getProvider(strArr[i]);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        Iterator it = arrayList.iterator();
        Exception exc = null;
        while (it.hasNext()) {
            try {
                return ((bh6) this.f17465b).mo1496d(str, (Provider) it.next());
            } catch (Exception e) {
                if (exc == null) {
                    exc = e;
                }
            }
        }
        throw new GeneralSecurityException("No good Provider found.", exc);
    }

    @Override // p000.ib5
    public boolean zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((ib5[]) this.f17465b)[i].zzb(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.ib5
    public wb5 zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            ib5 ib5Var = ((ib5[]) this.f17465b)[i];
            if (ib5Var.zzb(cls)) {
                return ib5Var.zzc(cls);
            }
        }
        a34.m138k("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    public /* synthetic */ v45(Object obj, int i) {
        this.f17464a = i;
        this.f17465b = obj;
    }

    public v45(int i) {
        this.f17464a = 5;
        this.f17465b = new ArrayList();
    }

    public /* synthetic */ v45(int i, Object obj, Object obj2) {
        this.f17464a = i;
        this.f17465b = obj2;
    }
}
