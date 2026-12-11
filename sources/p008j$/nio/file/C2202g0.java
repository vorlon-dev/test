package p008j$.nio.file;

import java.nio.file.WatchKey;

/* JADX INFO: renamed from: j$.nio.file.g0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2202g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WatchKey f7772a;

    public /* synthetic */ C2202g0(WatchKey watchKey) {
        this.f7772a = watchKey;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C2202g0 m5925a(WatchKey watchKey) {
        if (watchKey == null) {
            return null;
        }
        return new C2202g0(watchKey);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        WatchKey watchKey = this.f7772a;
        if (obj instanceof C2202g0) {
            obj = ((C2202g0) obj).f7772a;
        }
        return watchKey.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7772a.hashCode();
    }
}
