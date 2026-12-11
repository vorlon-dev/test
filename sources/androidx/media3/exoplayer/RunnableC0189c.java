package androidx.media3.exoplayer;

import android.content.Context;

/* JADX INFO: renamed from: androidx.media3.exoplayer.c */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0189c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f714a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f715b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f716c;

    public /* synthetic */ RunnableC0189c(int i, Object obj, Object obj2) {
        this.f714a = i;
        this.f716c = obj;
        this.f715b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f714a;
        Object obj = this.f715b;
        Object obj2 = this.f716c;
        switch (i) {
            case 0:
                ((DefaultSuitableOutputChecker.ImplApi23) obj2).lambda$enable$1((Context) obj);
                break;
            case 1:
                ((DefaultSuitableOutputChecker.ImplApi35) obj2).lambda$enable$1((Context) obj);
                break;
            case 2:
                ((ExoPlayerImpl) obj2).lambda$new$1((ExoPlayerImplInternal.PlaybackInfoUpdate) obj);
                break;
            default:
                ((ExoPlayerImplInternal) obj2).lambda$sendMessageToTargetThread$3((PlayerMessage) obj);
                break;
        }
    }
}
