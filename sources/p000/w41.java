package p000;

import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class w41 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Runnable f18056a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MethodChannel.Result f18057b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ s41 f18058c;

    public w41(s41 s41Var, Runnable runnable, MethodChannel.Result result) {
        this.f18058c = s41Var;
        this.f18056a = runnable;
        this.f18057b = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f18056a.run();
        } catch (Exception e) {
            String str = "Encountered an error while handling a Flutter method call: " + e.toString();
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, str, e);
            this.f18058c.m9742e(this.f18057b, e.getMessage());
        }
    }
}
