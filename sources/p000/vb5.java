package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vb5 extends y62 {

    /* JADX INFO: renamed from: a */
    public final List f17580a;

    public vb5(d72 d72Var, ArrayList arrayList) {
        super(d72Var);
        this.mLifecycleFragment.mo2916a("PhoneAuthActivityStopCallback", this);
        this.f17580a = arrayList;
    }

    @Override // p000.y62
    public final void onStop() {
        synchronized (this.f17580a) {
            this.f17580a.clear();
        }
    }
}
