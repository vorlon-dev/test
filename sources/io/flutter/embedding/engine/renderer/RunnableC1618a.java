package io.flutter.embedding.engine.renderer;

/* JADX INFO: renamed from: io.flutter.embedding.engine.renderer.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1618a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7351a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7352b;

    public /* synthetic */ RunnableC1618a(Object obj, int i) {
        this.f7351a = i;
        this.f7352b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f7351a;
        Object obj = this.f7352b;
        switch (i) {
            case 0:
                ((FlutterRenderer.ImageReaderSurfaceProducer) obj).lambda$dequeueImage$0();
                break;
            default:
                ((FlutterRenderer.SurfaceTextureRegistryEntry) obj).lambda$new$0();
                break;
        }
    }
}
