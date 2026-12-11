package p000;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class x41 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f18705a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ HashMap f18706b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ s41 f18707c;

    public x41(s41 s41Var, String str, HashMap map) {
        this.f18707c = s41Var;
        this.f18705a = str;
        this.f18706b = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18707c.f15185b.invokeMethod(this.f18705a, this.f18706b);
    }
}
