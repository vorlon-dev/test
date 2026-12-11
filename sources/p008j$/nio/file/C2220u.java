package p008j$.nio.file;

import java.nio.file.PathMatcher;

/* JADX INFO: renamed from: j$.nio.file.u */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2220u implements InterfaceC2222w {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PathMatcher f7791a;

    public /* synthetic */ C2220u(PathMatcher pathMatcher) {
        this.f7791a = pathMatcher;
    }

    @Override // p008j$.nio.file.InterfaceC2222w
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean mo5852a(Path path) {
        return this.f7791a.matches(C2212p.m5939s(path));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PathMatcher pathMatcher = this.f7791a;
        if (obj instanceof C2220u) {
            obj = ((C2220u) obj).f7791a;
        }
        return pathMatcher.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7791a.hashCode();
    }
}
