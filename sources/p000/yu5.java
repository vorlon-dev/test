package p000;

import android.os.Bundle;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yu5 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20026a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ t56 f20027b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Bundle f20028c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ iv5 f20029d;

    public /* synthetic */ yu5(iv5 iv5Var, t56 t56Var, Bundle bundle, int i) {
        this.f20026a = i;
        this.f20027b = t56Var;
        this.f20028c = bundle;
        this.f20029d = iv5Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        int i = this.f20026a;
        Bundle bundle = this.f20028c;
        t56 t56Var = this.f20027b;
        iv5 iv5Var = this.f20029d;
        switch (i) {
            case 0:
                iv5Var.f7556a.m2076W();
                break;
            default:
                iv5Var.f7556a.m2076W();
                break;
        }
        return iv5Var.f7556a.m2089e0(bundle, t56Var);
    }
}
