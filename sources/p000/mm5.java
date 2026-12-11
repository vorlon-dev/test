package p000;

import android.os.Bundle;
import android.os.Parcel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mm5 extends wk5 implements tm5 {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f10699a;

    /* JADX INFO: renamed from: b */
    public boolean f10700b;

    public mm5() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        this.f10699a = new AtomicReference();
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0002, code lost:
    
        r3 = r3.get("r");
     */
    /* JADX INFO: renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m7537Q(android.os.Bundle r3, java.lang.Class r4) {
        /*
            if (r3 == 0) goto L2a
            java.lang.String r0 = "r"
            java.lang.Object r3 = r3.get(r0)
            if (r3 == 0) goto L2a
            java.lang.Object r3 = r4.cast(r3)     // Catch: java.lang.ClassCastException -> Lf
            return r3
        Lf:
            r0 = move-exception
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            java.lang.String r1 = "Unexpected object type. Expected, Received: "
            java.lang.String r2 = ", "
            java.lang.String r3 = p000.n32.m7634j(r1, r4, r2, r3)
            java.lang.String r4 = "AM"
            android.util.Log.w(r4, r3, r0)
            throw r0
        L2a:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.mm5.m7537Q(android.os.Bundle, java.lang.Class):java.lang.Object");
    }

    @Override // p000.tm5
    /* JADX INFO: renamed from: J */
    public final void mo7538J(Bundle bundle) {
        AtomicReference atomicReference = this.f10699a;
        synchronized (atomicReference) {
            try {
                try {
                    atomicReference.set(bundle);
                    this.f10700b = true;
                    this.f10699a.notify();
                } catch (Throwable th) {
                    this.f10699a.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p000.wk5
    /* JADX INFO: renamed from: b */
    public final boolean mo3494b(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        Bundle bundle = (Bundle) zk5.m12011a(parcel, Bundle.CREATOR);
        zk5.m12014d(parcel);
        mo7538J(bundle);
        parcel2.writeNoException();
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final String m7539c(long j) {
        return (String) m7537Q(m7540u(j), String.class);
    }

    /* JADX INFO: renamed from: u */
    public final Bundle m7540u(long j) {
        Bundle bundle;
        AtomicReference atomicReference = this.f10699a;
        synchronized (atomicReference) {
            if (!this.f10700b) {
                try {
                    atomicReference.wait(j);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.f10699a.get();
        }
        return bundle;
    }
}
