package p000;

import com.google.firebase.C0618a;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class d01 implements InterfaceC3008xm {

    /* JADX INFO: renamed from: a */
    public static final AtomicReference f3346a = new AtomicReference();

    @Override // p000.InterfaceC3008xm
    /* JADX INFO: renamed from: a */
    public final void mo2838a(boolean z) {
        synchronized (C0618a.f2639k) {
            try {
                for (C0618a c0618a : new ArrayList(C0618a.f2640l.values())) {
                    if (c0618a.f2645e.get()) {
                        c0618a.m2206l(z);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
