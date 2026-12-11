package androidx.media3.exoplayer;

/* JADX INFO: renamed from: androidx.media3.exoplayer.t */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0341t implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f887a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f888b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f889c;

    public /* synthetic */ RunnableC0341t(Object obj, int i, int i2) {
        this.f887a = i2;
        this.f889c = obj;
        this.f888b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f887a;
        int i2 = this.f888b;
        Object obj = this.f889c;
        switch (i) {
            case 0:
                ((ExoPlayerImplInternal) obj).lambda$setScrubbingModeEnabledInternal$2(i2);
                break;
            default:
                ((StreamVolumeManager) obj).lambda$new$0(i2);
                break;
        }
    }
}
