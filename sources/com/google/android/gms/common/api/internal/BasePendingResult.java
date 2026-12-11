package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import p000.HandlerC0487bo;
import p000.lh0;
import p000.mw0;
import p000.op3;
import p000.u45;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BasePendingResult<R extends op3> {

    /* JADX INFO: renamed from: l */
    public static final mw0 f2428l = new mw0(1);

    /* JADX INFO: renamed from: b */
    public final WeakReference f2430b;

    /* JADX INFO: renamed from: f */
    public op3 f2434f;

    /* JADX INFO: renamed from: g */
    public Status f2435g;

    /* JADX INFO: renamed from: h */
    public volatile boolean f2436h;

    /* JADX INFO: renamed from: i */
    public boolean f2437i;

    /* JADX INFO: renamed from: j */
    public boolean f2438j;

    /* JADX INFO: renamed from: a */
    public final Object f2429a = new Object();

    /* JADX INFO: renamed from: c */
    public final CountDownLatch f2431c = new CountDownLatch(1);

    /* JADX INFO: renamed from: d */
    public final ArrayList f2432d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final AtomicReference f2433e = new AtomicReference();

    /* JADX INFO: renamed from: k */
    public boolean f2439k = false;

    public BasePendingResult(GoogleApiClient googleApiClient) {
        new HandlerC0487bo(googleApiClient != null ? googleApiClient.mo1815a() : Looper.getMainLooper(), 1);
        this.f2430b = new WeakReference(googleApiClient);
    }

    /* JADX INFO: renamed from: a */
    public final void m2035a(u45 u45Var) {
        synchronized (this.f2429a) {
            try {
                if (m2038e()) {
                    u45Var.m10315a(this.f2435g);
                } else {
                    this.f2432d.add(u45Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2036b() {
        synchronized (this.f2429a) {
            try {
                if (!this.f2437i && !this.f2436h) {
                    this.f2437i = true;
                    m2040g(mo1834c(Status.f2423x));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract op3 mo1834c(Status status);

    /* JADX INFO: renamed from: d */
    public final void m2037d(Status status) {
        synchronized (this.f2429a) {
            try {
                if (!m2038e()) {
                    m2039f(mo1834c(status));
                    this.f2438j = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m2038e() {
        return this.f2431c.getCount() == 0;
    }

    /* JADX INFO: renamed from: f */
    public final void m2039f(op3 op3Var) {
        synchronized (this.f2429a) {
            try {
                if (this.f2438j || this.f2437i) {
                    return;
                }
                m2038e();
                lh0.m7231n(!m2038e(), "Results have already been set");
                lh0.m7231n(!this.f2436h, "Result has already been consumed");
                m2040g(op3Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m2040g(op3 op3Var) {
        this.f2434f = op3Var;
        this.f2435g = op3Var.mo2034d();
        this.f2431c.countDown();
        ArrayList arrayList = this.f2432d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((u45) arrayList.get(i)).m10315a(this.f2435g);
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: h */
    public final void m2041h() {
        boolean z = true;
        if (!this.f2439k && !((Boolean) f2428l.get()).booleanValue()) {
            z = false;
        }
        this.f2439k = z;
    }
}
