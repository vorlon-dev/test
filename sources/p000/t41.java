package p000;

import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class t41 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MethodChannel.Result f15847a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15848b;

    public t41(s41 s41Var, MethodChannel.Result result, Object obj) {
        this.f15847a = result;
        this.f15848b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15847a.success(this.f15848b);
    }
}
