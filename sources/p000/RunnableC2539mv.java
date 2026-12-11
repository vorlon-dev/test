package p000;

import android.os.Trace;

/* JADX INFO: renamed from: mv */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2539mv implements Runnable {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ RunnableC2539mv f10815b = new RunnableC2539mv(3);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ RunnableC2539mv f10816c = new RunnableC2539mv(4);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ RunnableC2539mv f10817d = new RunnableC2539mv(5);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10818a;

    public RunnableC2539mv(r55 r55Var, int i) {
        this.f10818a = 0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10818a) {
            case 0:
                return;
            case 1:
                try {
                    int i = uj4.f17046a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (qq0.f14319k != null) {
                        qq0.m9316a().m9318c();
                        break;
                    }
                    return;
                } finally {
                    int i2 = uj4.f17046a;
                    Trace.endSection();
                }
            case 2:
            case 3:
            case 4:
                return;
            default:
                throw new IllegalStateException("Span was closed by an invalid call to SpanEndSignal.run()");
        }
    }

    public /* synthetic */ RunnableC2539mv(int i) {
        this.f10818a = i;
    }

    /* JADX INFO: renamed from: a */
    private final void m7574a() {
    }

    /* JADX INFO: renamed from: b */
    private final void m7575b() {
    }

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ void m7576c() {
    }

    /* JADX INFO: renamed from: d */
    private final /* synthetic */ void m7577d() {
    }
}
