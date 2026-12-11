package p000;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bz5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1907a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f1908b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f1909c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ t56 f1910d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f1911e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ a16 f1912f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Object f1913v;

    public bz5(a16 a16Var, String str, String str2, t56 t56Var, boolean z, tm5 tm5Var) {
        this.f1908b = str;
        this.f1909c = str2;
        this.f1910d = t56Var;
        this.f1911e = z;
        this.f1913v = tm5Var;
        this.f1912f = a16Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        j46 j46Var;
        AtomicReference atomicReference;
        switch (this.f1907a) {
            case 0:
                String str = this.f1909c;
                String str2 = this.f1908b;
                tm5 tm5Var = (tm5) this.f1913v;
                a16 a16Var = this.f1912f;
                Bundle bundle = new Bundle();
                try {
                    try {
                        zq5 zq5Var = a16Var.f29d;
                        gu5 gu5Var = (gu5) a16Var.f19021a;
                        if (zq5Var == null) {
                            cs5 cs5Var = gu5Var.f6170f;
                            gu5.m4323m(cs5Var);
                            cs5Var.f3248f.m12037c(str2, str, "Failed to get user properties; not connected to service");
                            j46Var = gu5Var.f6173x;
                            gu5.m4321k(j46Var);
                            j46Var.m6271H0(tm5Var, bundle);
                            return;
                        }
                        List<f46> listMo5766e = zq5Var.mo5766e(str2, str, this.f1911e, this.f1910d);
                        Bundle bundle2 = new Bundle();
                        if (listMo5766e != null) {
                            for (f46 f46Var : listMo5766e) {
                                String str3 = f46Var.f4819e;
                                String str4 = f46Var.f4816b;
                                if (str3 != null) {
                                    bundle2.putString(str4, str3);
                                } else {
                                    Long l = f46Var.f4818d;
                                    if (l != null) {
                                        bundle2.putLong(str4, l.longValue());
                                    } else {
                                        Double d = f46Var.f4821v;
                                        if (d != null) {
                                            bundle2.putDouble(str4, d.doubleValue());
                                        }
                                    }
                                }
                            }
                        }
                        try {
                            a16Var.m103b0();
                            j46 j46Var2 = gu5Var.f6173x;
                            gu5.m4321k(j46Var2);
                            j46Var2.m6271H0(tm5Var, bundle2);
                            return;
                        } catch (RemoteException e) {
                            e = e;
                            bundle = bundle2;
                            cs5 cs5Var2 = ((gu5) a16Var.f19021a).f6170f;
                            gu5.m4323m(cs5Var2);
                            cs5Var2.f3248f.m12037c(str2, e, "Failed to get user properties; remote exception");
                            j46Var = ((gu5) a16Var.f19021a).f6173x;
                            gu5.m4321k(j46Var);
                            j46Var.m6271H0(tm5Var, bundle);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            bundle = bundle2;
                            j46 j46Var3 = ((gu5) a16Var.f19021a).f6173x;
                            gu5.m4321k(j46Var3);
                            j46Var3.m6271H0(tm5Var, bundle);
                            throw th;
                        }
                    } catch (RemoteException e2) {
                        e = e2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                break;
            default:
                AtomicReference atomicReference2 = (AtomicReference) this.f1913v;
                synchronized (atomicReference2) {
                    try {
                        try {
                            a16 a16Var2 = this.f1912f;
                            zq5 zq5Var2 = a16Var2.f29d;
                            if (zq5Var2 == null) {
                                cs5 cs5Var3 = ((gu5) a16Var2.f19021a).f6170f;
                                gu5.m4323m(cs5Var3);
                                cs5Var3.f3248f.m12038d("(legacy) Failed to get user properties; not connected to service", null, this.f1908b, this.f1909c);
                                atomicReference2.set(Collections.EMPTY_LIST);
                                atomicReference2.notify();
                                return;
                            }
                            if (TextUtils.isEmpty(null)) {
                                atomicReference2.set(zq5Var2.mo5766e(this.f1908b, this.f1909c, this.f1911e, this.f1910d));
                            } else {
                                atomicReference2.set(zq5Var2.mo5764a(null, this.f1908b, this.f1909c, this.f1911e));
                            }
                            a16Var2.m103b0();
                            atomicReference = (AtomicReference) this.f1913v;
                            atomicReference.notify();
                            return;
                        } catch (RemoteException e3) {
                            cs5 cs5Var4 = ((gu5) this.f1912f.f19021a).f6170f;
                            gu5.m4323m(cs5Var4);
                            cs5Var4.f3248f.m12038d("(legacy) Failed to get user properties; remote exception", null, this.f1908b, e3);
                            ((AtomicReference) this.f1913v).set(Collections.EMPTY_LIST);
                            atomicReference = (AtomicReference) this.f1913v;
                        }
                    } catch (Throwable th3) {
                        ((AtomicReference) this.f1913v).notify();
                        throw th3;
                    }
                }
                break;
        }
    }

    public bz5(a16 a16Var, AtomicReference atomicReference, String str, String str2, t56 t56Var, boolean z) {
        this.f1913v = atomicReference;
        this.f1908b = str;
        this.f1909c = str2;
        this.f1910d = t56Var;
        this.f1911e = z;
        this.f1912f = a16Var;
    }
}
