package p000;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kf0 implements j66 {

    /* JADX INFO: renamed from: a */
    public boolean f9157a;

    public /* synthetic */ kf0(boolean z) {
        this.f9157a = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.j66
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ Object mo2925d(lb4 lb4Var) {
        n06 n06VarM7607a;
        InputStream inputStreamM11687T = ym4.m11687T(lb4Var);
        try {
            int i = 4096;
            if (this.f9157a) {
                if (inputStreamM11687T instanceof t66) {
                    long length = ((t66) inputStreamM11687T).zza().length();
                    if (length == 0) {
                        i = 512;
                    } else if (length < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
                        i = (int) length;
                    }
                }
                n06VarM7607a = n06.m7607a(y85.m11534h(inputStreamM11687T, i), true);
            } else {
                n06VarM7607a = n06.m7607a(y85.m11534h(inputStreamM11687T, 4096), false);
            }
            AbstractC3062yw.m11776e(inputStreamM11687T, null);
            return n06VarM7607a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3062yw.m11776e(inputStreamM11687T, th);
                throw th2;
            }
        }
    }
}
