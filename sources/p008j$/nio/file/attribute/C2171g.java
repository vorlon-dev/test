package p008j$.nio.file.attribute;

import java.io.IOException;
import java.nio.file.attribute.DosFileAttributeView;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;

/* JADX INFO: renamed from: j$.nio.file.attribute.g */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2171g implements InterfaceC2168d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DosFileAttributeView f7743a;

    public /* synthetic */ C2171g(DosFileAttributeView dosFileAttributeView) {
        this.f7743a = dosFileAttributeView;
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2168d
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void mo5829a(FileTime fileTime, FileTime fileTime2, FileTime fileTime3) throws IOException {
        this.f7743a.setTimes(AbstractC2148g.m5832c(fileTime), AbstractC2148g.m5832c(fileTime2), AbstractC2148g.m5832c(fileTime3));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        DosFileAttributeView dosFileAttributeView = this.f7743a;
        if (obj instanceof C2171g) {
            obj = ((C2171g) obj).f7743a;
        }
        return dosFileAttributeView.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7743a.hashCode();
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2178n
    public final /* synthetic */ String name() {
        return this.f7743a.name();
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2168d
    public final /* synthetic */ BasicFileAttributes readAttributes() {
        return C2169e.m5917a(this.f7743a.readAttributes());
    }
}
