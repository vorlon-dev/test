package p000;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LifecycleService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vx3 {

    /* JADX INFO: renamed from: a */
    public final i72 f17936a;

    /* JADX INFO: renamed from: b */
    public final Handler f17937b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public cz1 f17938c;

    public vx3(LifecycleService lifecycleService) {
        this.f17936a = new i72(lifecycleService);
    }

    /* JADX INFO: renamed from: a */
    public final void m10750a(u62 u62Var) {
        cz1 cz1Var = this.f17938c;
        if (cz1Var != null) {
            cz1Var.run();
        }
        cz1 cz1Var2 = new cz1(this.f17936a, u62Var);
        this.f17938c = cz1Var2;
        this.f17937b.postAtFrontOfQueue(cz1Var2);
    }
}
