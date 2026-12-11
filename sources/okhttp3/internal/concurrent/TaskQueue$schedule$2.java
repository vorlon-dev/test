package okhttp3.internal.concurrent;

import p000.l91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TaskQueue$schedule$2 extends Task {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ l91 f12274e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskQueue$schedule$2(String str, l91 l91Var) {
        super(str, true);
        this.f12274e = l91Var;
    }

    @Override // okhttp3.internal.concurrent.Task
    /* JADX INFO: renamed from: a */
    public final long mo8306a() {
        return ((Number) this.f12274e.invoke()).longValue();
    }
}
