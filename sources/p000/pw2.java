package p000;

import com.google.common.util.concurrent.ListenableFuture;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pw2 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ListenableFuture f13731a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw2(ListenableFuture listenableFuture) {
        super(1);
        this.f13731a = listenableFuture;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        this.f13731a.cancel(false);
        return Unit.INSTANCE;
    }
}
