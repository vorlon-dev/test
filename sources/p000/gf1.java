package p000;

import com.google.firebase.firestore.remote.GrpcCallProvider;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gf1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5839a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GrpcCallProvider f5840b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ of2 f5841c;

    public /* synthetic */ gf1(GrpcCallProvider grpcCallProvider, of2 of2Var, int i) {
        this.f5839a = i;
        this.f5840b = grpcCallProvider;
        this.f5841c = of2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5839a;
        of2 of2Var = this.f5841c;
        GrpcCallProvider grpcCallProvider = this.f5840b;
        switch (i) {
            case 0:
                grpcCallProvider.lambda$onConnectivityStateChange$1(of2Var);
                break;
            case 1:
                grpcCallProvider.lambda$onConnectivityStateChange$3(of2Var);
                break;
            case 2:
                grpcCallProvider.lambda$onConnectivityStateChange$2(of2Var);
                break;
            case 3:
                grpcCallProvider.lambda$resetChannel$4(of2Var);
                break;
            default:
                grpcCallProvider.lambda$initChannelTask$5(of2Var);
                break;
        }
    }
}
