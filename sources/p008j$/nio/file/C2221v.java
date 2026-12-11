package p008j$.nio.file;

import java.nio.file.Path;
import java.nio.file.PathMatcher;

/* JADX INFO: renamed from: j$.nio.file.v */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2221v implements PathMatcher {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2222w f7792a;

    public /* synthetic */ C2221v(InterfaceC2222w interfaceC2222w) {
        this.f7792a = interfaceC2222w;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC2222w interfaceC2222w = this.f7792a;
        if (obj instanceof C2221v) {
            obj = ((C2221v) obj).f7792a;
        }
        return interfaceC2222w.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7792a.hashCode();
    }

    @Override // java.nio.file.PathMatcher
    public final /* synthetic */ boolean matches(Path path) {
        return this.f7792a.mo5852a(C2211o.m5938s(path));
    }
}
