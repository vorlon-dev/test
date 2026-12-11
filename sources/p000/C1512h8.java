package p000;

import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: h8 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1512h8 implements InterfaceC1541hq, InterfaceC2356j8, kk0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1560i8 f6414a;

    public /* synthetic */ C1512h8(C1560i8 c1560i8) {
        this.f6414a = c1560i8;
    }

    @Override // p000.InterfaceC1541hq
    /* JADX INFO: renamed from: a */
    public void mo4443a(sb0 sb0Var) {
        C1560i8 c1560i8 = this.f6414a;
        synchronized (c1560i8) {
            try {
                if (((InterfaceC1541hq) c1560i8.f7037c) instanceof ym0) {
                    ((ArrayList) c1560i8.f7035a).add(sb0Var);
                }
                ((InterfaceC1541hq) c1560i8.f7037c).mo4443a(sb0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.kk0
    /* JADX INFO: renamed from: b */
    public void mo209b(uh3 uh3Var) {
        C1560i8 c1560i8 = this.f6414a;
        sn5 sn5Var = sn5.f15607d;
        sn5Var.m9889j("AnalyticsConnector now available.");
        InterfaceC1430f8 interfaceC1430f8 = (InterfaceC1430f8) uh3Var.get();
        r55 r55Var = new r55(interfaceC1430f8, 9);
        kx4 kx4Var = new kx4();
        C1470g8 c1470g8 = (C1470g8) interfaceC1430f8;
        jg1 jg1VarM4071b = c1470g8.m4071b(kx4Var, "clx");
        if (jg1VarM4071b == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register AnalyticsConnectorListener with Crashlytics origin.", null);
            }
            jg1VarM4071b = c1470g8.m4071b(kx4Var, "crash");
            if (jg1VarM4071b != null) {
                Log.w("FirebaseCrashlytics", "A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.", null);
            }
        }
        if (jg1VarM4071b == null) {
            sn5Var.m9891r("Could not register Firebase Analytics listener; a listener is already registered.", null);
            return;
        }
        sn5Var.m9889j("Registered Firebase Analytics listener.");
        r55 r55Var2 = new r55(7, false);
        lx4 lx4Var = new lx4(r55Var);
        synchronized (c1560i8) {
            try {
                Iterator it = ((ArrayList) c1560i8.f7035a).iterator();
                while (it.hasNext()) {
                    r55Var2.mo4443a((sb0) it.next());
                }
                kx4Var.f9528b = r55Var2;
                kx4Var.f9527a = lx4Var;
                c1560i8.f7037c = r55Var2;
                c1560i8.f7036b = lx4Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC2356j8
    /* JADX INFO: renamed from: m */
    public void mo4444m(Bundle bundle) {
        ((InterfaceC2356j8) this.f6414a.f7036b).mo4444m(bundle);
    }
}
