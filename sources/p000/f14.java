package p000;

import androidx.datastore.core.NativeSharedCounter;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class f14 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ f14 f4734a = new f14();

    /* JADX INFO: renamed from: b */
    public static final NativeSharedCounter f4735b;

    static {
        System.loadLibrary("datastore_shared_counter");
        f4735b = new NativeSharedCounter();
    }
}
