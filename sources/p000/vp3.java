package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.C0538b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.UUID;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vp3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17806a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17807b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f17808c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f17809d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f17810e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f17811f;

    public /* synthetic */ vp3(iv5 iv5Var, t56 t56Var, Bundle bundle, cr5 cr5Var, String str) {
        this.f17806a = 2;
        this.f17807b = iv5Var;
        this.f17808c = t56Var;
        this.f17809d = bundle;
        this.f17810e = cr5Var;
        this.f17811f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        j46 j46Var;
        j64 j64Var = null;
        switch (this.f17806a) {
            case 0:
                for (jq3 jq3Var : (Collection) this.f17807b) {
                    if (jq3Var != ((jq3) this.f17808c)) {
                        jq3Var.f8622a.mo1517f(uf2.f16956G);
                    }
                }
                Future future = (Future) this.f17809d;
                if (future != null) {
                    future.cancel(false);
                }
                Future future2 = (Future) this.f17810e;
                if (future2 != null) {
                    future2.cancel(false);
                }
                uf2 uf2Var = (uf2) this.f17811f;
                by3 by3Var = ((eg2) uf2Var.f16961D.f138b).f4323F;
                synchronized (by3Var.f1863a) {
                    try {
                        ((HashSet) by3Var.f1864b).remove(uf2Var);
                        if (((HashSet) by3Var.f1864b).isEmpty()) {
                            j64Var = (j64) by3Var.f1865c;
                            by3Var.f1864b = new HashSet();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (j64Var != null) {
                    ((eg2) by3Var.f1866d).f4322E.mo1995b(j64Var);
                    return;
                }
                return;
            case 1:
                try {
                    if (!(((b04) this.f17807b).f17384a instanceof C3068z)) {
                        String string = ((UUID) this.f17808c).toString();
                        tx4 tx4VarM10526h = ((fx4) this.f17811f).f5446c.m10526h(string);
                        if (tx4VarM10526h == null || vc4.m10648a(tx4VarM10526h.f16560b)) {
                            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                        }
                        ((fx4) this.f17811f).f5445b.m7197e(string, (s51) this.f17809d);
                        ((Context) this.f17810e).startService(gb4.m4114a((Context) this.f17810e, AbstractC2606oe.m8047B(tx4VarM10526h), (s51) this.f17809d));
                    }
                    ((b04) this.f17807b).m1304i(null);
                    return;
                } catch (Throwable th2) {
                    ((b04) this.f17807b).m1305j(th2);
                    return;
                }
            case 2:
                iv5 iv5Var = (iv5) this.f17807b;
                t56 t56Var = (t56) this.f17808c;
                Bundle bundle = (Bundle) this.f17809d;
                cr5 cr5Var = (cr5) this.f17810e;
                String str = (String) this.f17811f;
                C0538b c0538b = iv5Var.f7556a;
                c0538b.m2076W();
                try {
                    cr5Var.mo1212p(c0538b.m2089e0(bundle, t56Var));
                    return;
                } catch (RemoteException e) {
                    c0538b.mo2082b().f3248f.m12037c(str, e, "Failed to return trigger URIs for app");
                    return;
                }
            case 3:
                AtomicReference atomicReference2 = (AtomicReference) this.f17807b;
                synchronized (atomicReference2) {
                    try {
                        try {
                            a16 a16Var = (a16) this.f17811f;
                            zq5 zq5Var = a16Var.f29d;
                            if (zq5Var == null) {
                                cs5 cs5Var = ((gu5) a16Var.f19021a).f6170f;
                                gu5.m4323m(cs5Var);
                                cs5Var.f3248f.m12038d("(legacy) Failed to get conditional properties; not connected to service", null, (String) this.f17808c, (String) this.f17809d);
                                atomicReference2.set(Collections.EMPTY_LIST);
                                atomicReference2.notify();
                                return;
                            }
                            if (TextUtils.isEmpty(null)) {
                                atomicReference2.set(zq5Var.mo5770i((String) this.f17808c, (String) this.f17809d, (t56) this.f17810e));
                            } else {
                                atomicReference2.set(zq5Var.mo5767f(null, (String) this.f17808c, (String) this.f17809d));
                            }
                            a16Var.m103b0();
                            atomicReference = (AtomicReference) this.f17807b;
                            atomicReference.notify();
                            return;
                        } catch (RemoteException e2) {
                            cs5 cs5Var2 = ((gu5) ((a16) this.f17811f).f19021a).f6170f;
                            gu5.m4323m(cs5Var2);
                            cs5Var2.f3248f.m12038d("(legacy) Failed to get conditional properties; remote exception", null, (String) this.f17808c, e2);
                            ((AtomicReference) this.f17807b).set(Collections.EMPTY_LIST);
                            atomicReference = (AtomicReference) this.f17807b;
                        }
                    } catch (Throwable th3) {
                        ((AtomicReference) this.f17807b).notify();
                        throw th3;
                    }
                }
                break;
            default:
                tm5 tm5Var = (tm5) this.f17810e;
                String str2 = (String) this.f17808c;
                String str3 = (String) this.f17807b;
                a16 a16Var2 = (a16) this.f17811f;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        zq5 zq5Var2 = a16Var2.f29d;
                        if (zq5Var2 == null) {
                            gu5 gu5Var = (gu5) a16Var2.f19021a;
                            cs5 cs5Var3 = gu5Var.f6170f;
                            gu5.m4323m(cs5Var3);
                            cs5Var3.f3248f.m12037c(str3, str2, "Failed to get conditional properties; not connected to service");
                            j46Var = gu5Var.f6173x;
                        } else {
                            arrayList = j46.m6247J0(zq5Var2.mo5770i(str3, str2, (t56) this.f17809d));
                            a16Var2.m103b0();
                            j46Var = ((gu5) a16Var2.f19021a).f6173x;
                        }
                    } catch (RemoteException e3) {
                        cs5 cs5Var4 = ((gu5) a16Var2.f19021a).f6170f;
                        gu5.m4323m(cs5Var4);
                        cs5Var4.f3248f.m12038d("Failed to get conditional properties; remote exception", str3, str2, e3);
                    }
                    gu5.m4321k(j46Var);
                    j46Var.m6272I0(tm5Var, arrayList);
                    return;
                } catch (Throwable th4) {
                    j46 j46Var2 = ((gu5) a16Var2.f19021a).f6173x;
                    gu5.m4321k(j46Var2);
                    j46Var2.m6272I0(tm5Var, arrayList);
                    throw th4;
                }
        }
    }

    public /* synthetic */ vp3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.f17806a = i;
        this.f17811f = obj;
        this.f17807b = obj2;
        this.f17808c = obj3;
        this.f17809d = obj4;
        this.f17810e = obj5;
    }
}
