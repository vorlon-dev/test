package io.flutter.embedding.android;

import android.view.View;

/* JADX INFO: renamed from: io.flutter.embedding.android.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1599a implements FlutterMeasureSpec.MeasureCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7332a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f7333b;

    public /* synthetic */ C1599a(View view, int i) {
        this.f7332a = i;
        this.f7333b = view;
    }

    @Override // io.flutter.embedding.android.FlutterMeasureSpec.MeasureCallback
    public final void onMeasure(int i, int i2) {
        int i3 = this.f7332a;
        View view = this.f7333b;
        switch (i3) {
            case 0:
                ((FlutterImageView) view).setMeasuredDimension(i, i2);
                break;
            case 1:
                ((FlutterSurfaceView) view).setMeasuredDimension(i, i2);
                break;
            default:
                ((FlutterTextureView) view).setMeasuredDimension(i, i2);
                break;
        }
    }
}
