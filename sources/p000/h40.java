package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class h40 implements Continuation {

    /* JADX INFO: renamed from: b */
    public static final h40 f6338b = new h40(0);

    /* JADX INFO: renamed from: c */
    public static final h40 f6339c = new h40(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6340a;

    public /* synthetic */ h40(int i) {
        this.f6340a = i;
    }

    @Override // kotlin.coroutines.Continuation
    public final fa0 getContext() {
        switch (this.f6340a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return jr0.f8629a;
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        switch (this.f6340a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    public String toString() {
        switch (this.f6340a) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m4417b(Object obj) {
    }
}
