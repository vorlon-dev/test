package p000;

import java.io.File;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jb0 implements Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8314a;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f8314a) {
            case 0:
                return ((Integer) obj).intValue() != 0;
            default:
                return ((File) obj).exists();
        }
    }
}
