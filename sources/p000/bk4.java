package p000;

import android.os.Bundle;
import androidx.media3.common.Tracks;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bk4 implements x91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1605a;

    @Override // p000.x91
    public final Object apply(Object obj) {
        switch (this.f1605a) {
            case 0:
                return ((Tracks.Group) obj).toBundle();
            default:
                return Tracks.Group.fromBundle((Bundle) obj);
        }
    }
}
