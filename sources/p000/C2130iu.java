package p000;

import io.ktor.util.collections.ConcurrentMap;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;

/* JADX INFO: renamed from: iu */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2130iu implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7528a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ l91 f7529b;

    public /* synthetic */ C2130iu(l91 l91Var, int i) {
        this.f7528a = i;
        this.f7529b = l91Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f7528a;
        l91 l91Var = this.f7529b;
        switch (i) {
            case 0:
                return ByteWriteChannelOperationsKt.invokeOnCompletion$lambda$0(l91Var, (Throwable) obj);
            default:
                return ConcurrentMap.computeIfAbsent$lambda$0(l91Var, obj);
        }
    }
}
