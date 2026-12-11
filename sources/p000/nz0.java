package p000;

import android.graphics.Bitmap;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nz0 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f11475a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bitmap.CompressFormat f11476b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f11477c;

    public /* synthetic */ nz0(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i) {
        this.f11475a = bitmap;
        this.f11476b = compressFormat;
        this.f11477c = i;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        OutputStream outputStream = (OutputStream) obj;
        outputStream.getClass();
        return Boolean.valueOf(this.f11475a.compress(this.f11476b, this.f11477c, outputStream));
    }
}
