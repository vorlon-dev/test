package androidx.window.layout.adapter.sidecar;

import android.os.IBinder;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.WeakHashMap;
import p000.i24;
import p000.n24;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class DistinctElementSidecarCallback implements SidecarInterface.SidecarCallback {

    /* JADX INFO: renamed from: b */
    public SidecarDeviceState f981b;

    /* JADX INFO: renamed from: d */
    public final n24 f983d;

    /* JADX INFO: renamed from: e */
    public final SidecarInterface.SidecarCallback f984e;

    /* JADX INFO: renamed from: a */
    public final Object f980a = new Object();

    /* JADX INFO: renamed from: c */
    public final WeakHashMap f982c = new WeakHashMap();

    public DistinctElementSidecarCallback(n24 n24Var, SidecarInterface.SidecarCallback sidecarCallback) {
        this.f983d = n24Var;
        this.f984e = sidecarCallback;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        if (p000.i24.m4800b(r2) == p000.i24.m4800b(r4)) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDeviceStateChanged(androidx.window.sidecar.SidecarDeviceState r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L3
            return
        L3:
            java.lang.Object r0 = r3.f980a
            monitor-enter(r0)
            n24 r1 = r3.f983d     // Catch: java.lang.Throwable -> L28
            androidx.window.sidecar.SidecarDeviceState r2 = r3.f981b     // Catch: java.lang.Throwable -> L28
            r1.getClass()     // Catch: java.lang.Throwable -> L28
            boolean r1 = p000.nz1.m7903b(r2, r4)     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto L14
            goto L26
        L14:
            if (r2 != 0) goto L17
            goto L2a
        L17:
            i24 r1 = p000.n24.Companion     // Catch: java.lang.Throwable -> L28
            r1.getClass()     // Catch: java.lang.Throwable -> L28
            int r1 = p000.i24.m4800b(r2)     // Catch: java.lang.Throwable -> L28
            int r2 = p000.i24.m4800b(r4)     // Catch: java.lang.Throwable -> L28
            if (r1 != r2) goto L2a
        L26:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            return
        L28:
            r3 = move-exception
            goto L33
        L2a:
            r3.f981b = r4     // Catch: java.lang.Throwable -> L28
            androidx.window.sidecar.SidecarInterface$SidecarCallback r3 = r3.f984e     // Catch: java.lang.Throwable -> L28
            r3.onDeviceStateChanged(r4)     // Catch: java.lang.Throwable -> L28
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            return
        L33:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L28
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.window.layout.adapter.sidecar.DistinctElementSidecarCallback.onDeviceStateChanged(androidx.window.sidecar.SidecarDeviceState):void");
    }

    public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
        boolean zM7621b;
        synchronized (this.f980a) {
            try {
                SidecarWindowLayoutInfo sidecarWindowLayoutInfo2 = (SidecarWindowLayoutInfo) this.f982c.get(iBinder);
                this.f983d.getClass();
                if (nz1.m7903b(sidecarWindowLayoutInfo2, sidecarWindowLayoutInfo)) {
                    zM7621b = true;
                } else if (sidecarWindowLayoutInfo2 == null || sidecarWindowLayoutInfo == null) {
                    zM7621b = false;
                } else {
                    n24.Companion.getClass();
                    zM7621b = n24.m7621b(i24.m4801c(sidecarWindowLayoutInfo2), i24.m4801c(sidecarWindowLayoutInfo));
                }
                if (zM7621b) {
                    return;
                }
                this.f982c.put(iBinder, sidecarWindowLayoutInfo);
                this.f984e.onWindowLayoutChanged(iBinder, sidecarWindowLayoutInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
