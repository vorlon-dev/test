package p000;

import androidx.media3.common.util.HandlerWrapper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ru0 implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15014a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ HandlerWrapper f15015b;

    public /* synthetic */ ru0(HandlerWrapper handlerWrapper, int i) {
        this.f15014a = i;
        this.f15015b = handlerWrapper;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.f15014a;
        this.f15015b.post(runnable);
    }
}
