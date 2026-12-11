package androidx.media3.exoplayer;

/* JADX INFO: renamed from: androidx.media3.exoplayer.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0172a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f697a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f698b;

    public /* synthetic */ RunnableC0172a(Object obj, int i) {
        this.f697a = i;
        this.f698b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f697a;
        Object obj = this.f698b;
        switch (i) {
            case 0:
                ((DefaultSuitableOutputChecker.ImplApi23) obj).lambda$disable$2();
                break;
            case 1:
                ((DefaultSuitableOutputChecker.ImplApi35) obj).lambda$disable$2();
                break;
            case 2:
                ((ExoPlayerImpl) obj).lambda$new$3();
                break;
            default:
                ((StreamVolumeManager.VolumeChangeReceiver) obj).lambda$onReceive$0();
                break;
        }
    }
}
