package p000;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ct5 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final String f3261a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ l95 f3262b;

    public ct5(l95 l95Var, String str) {
        Objects.requireNonNull(l95Var);
        this.f3262b = l95Var;
        this.f3261a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        l95 l95Var = this.f3262b;
        if (iBinder == null) {
            cs5 cs5Var = ((gu5) l95Var.f9750b).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12035a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            int i = el5.f4463a;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            hl5 cl5Var = iInterfaceQueryLocalInterface instanceof hl5 ? (hl5) iInterfaceQueryLocalInterface : new cl5(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService", 4);
            gu5 gu5Var = (gu5) l95Var.f9750b;
            cs5 cs5Var2 = gu5Var.f6170f;
            gu5.m4323m(cs5Var2);
            cs5Var2.f3244C.m12035a("Install Referrer Service connected");
            au5 au5Var = gu5Var.f6171v;
            gu5.m4323m(au5Var);
            au5Var.m1249X(new eo3(this, cl5Var, this));
        } catch (RuntimeException e) {
            cs5 cs5Var3 = ((gu5) l95Var.f9750b).f6170f;
            gu5.m4323m(cs5Var3);
            cs5Var3.f3251x.m12036b(e, "Exception occurred while calling Install Referrer API");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        cs5 cs5Var = ((gu5) this.f3262b.f9750b).f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3244C.m12035a("Install Referrer Service disconnected");
    }
}
