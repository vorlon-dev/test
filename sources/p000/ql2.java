package p000;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ql2 extends jd1 {

    /* JADX INFO: renamed from: A */
    public final MethodCall f14233A;

    /* JADX INFO: renamed from: z */
    public final pl2 f14234z;

    public ql2(MethodCall methodCall, MethodChannel.Result result) {
        super(6);
        this.f14233A = methodCall;
        this.f14234z = new pl2(result);
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: G */
    public final Object mo6455G(String str) {
        return this.f14233A.argument(str);
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: I */
    public final String mo6456I() {
        return this.f14233A.method;
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: K */
    public final p63 mo6458K() {
        return this.f14234z;
    }

    @Override // p000.jd1
    /* JADX INFO: renamed from: O */
    public final boolean mo6460O() {
        return this.f14233A.hasArgument("transactionId");
    }
}
