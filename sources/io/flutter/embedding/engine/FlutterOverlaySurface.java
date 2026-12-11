package io.flutter.embedding.engine;

import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class FlutterOverlaySurface {

    /* JADX INFO: renamed from: id */
    private final int f7334id;
    private final Surface surface;

    public FlutterOverlaySurface(int i, Surface surface) {
        this.f7334id = i;
        this.surface = surface;
    }

    public int getId() {
        return this.f7334id;
    }

    public Surface getSurface() {
        return this.surface;
    }
}
