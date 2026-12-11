package androidx.media3.common;

import android.view.ViewGroup;
import java.util.List;
import p000.fr1;
import p000.ir1;
import p000.um3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public interface AdViewProvider {
    default List<AdOverlayInfo> getAdOverlayInfos() {
        fr1 fr1Var = ir1.f7484b;
        return um3.f17079e;
    }

    ViewGroup getAdViewGroup();
}
