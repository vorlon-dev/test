package p008j$.nio.file.attribute;

import java.io.IOException;
import java.nio.file.attribute.BasicFileAttributeView;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;

/* JADX INFO: renamed from: j$.nio.file.attribute.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2165b implements InterfaceC2168d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BasicFileAttributeView f7738a;

    public /* synthetic */ C2165b(BasicFileAttributeView basicFileAttributeView) {
        this.f7738a = basicFileAttributeView;
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2168d
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void mo5829a(FileTime fileTime, FileTime fileTime2, FileTime fileTime3) throws IOException {
        this.f7738a.setTimes(AbstractC2148g.m5832c(fileTime), AbstractC2148g.m5832c(fileTime2), AbstractC2148g.m5832c(fileTime3));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        BasicFileAttributeView basicFileAttributeView = this.f7738a;
        if (obj instanceof C2165b) {
            obj = ((C2165b) obj).f7738a;
        }
        return basicFileAttributeView.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7738a.hashCode();
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2178n
    public final /* synthetic */ String name() {
        return this.f7738a.name();
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2168d
    public final /* synthetic */ BasicFileAttributes readAttributes() {
        return C2169e.m5917a(this.f7738a.readAttributes());
    }
}
