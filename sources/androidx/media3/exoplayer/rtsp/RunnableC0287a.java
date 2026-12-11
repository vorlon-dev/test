package androidx.media3.exoplayer.rtsp;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: renamed from: androidx.media3.exoplayer.rtsp.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0287a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f829a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f830b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Serializable f831c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f832d;

    public /* synthetic */ RunnableC0287a(Object obj, Serializable serializable, Object obj2, int i) {
        this.f829a = i;
        this.f830b = obj;
        this.f831c = serializable;
        this.f832d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f829a;
        Object obj = this.f832d;
        Object obj2 = this.f831c;
        Object obj3 = this.f830b;
        switch (i) {
            case 0:
                ((RtpDataLoadable) obj3).lambda$load$0((String) obj2, (RtpDataChannel) obj);
                break;
            default:
                ((RtspMessageChannel.Sender) obj3).lambda$send$0((byte[]) obj2, (List) obj);
                break;
        }
    }
}
