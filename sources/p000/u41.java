package p000;

import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class u41 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MethodChannel.Result f16754a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f16755b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f16756c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f16757d;

    public u41(s41 s41Var, MethodChannel.Result result, String str, String str2, Object obj) {
        this.f16754a = result;
        this.f16755b = str;
        this.f16756c = str2;
        this.f16757d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16754a.error(this.f16755b, this.f16756c, this.f16757d);
    }
}
