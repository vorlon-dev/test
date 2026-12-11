package p008j$.nio.file.attribute;

import java.io.IOException;
import java.nio.file.attribute.PosixFileAttributeView;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;

/* JADX INFO: renamed from: j$.nio.file.attribute.t */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2184t implements InterfaceC2168d, InterfaceC2181q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PosixFileAttributeView f7754a;

    public /* synthetic */ C2184t(PosixFileAttributeView posixFileAttributeView) {
        this.f7754a = posixFileAttributeView;
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2168d
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void mo5829a(FileTime fileTime, FileTime fileTime2, FileTime fileTime3) throws IOException {
        this.f7754a.setTimes(AbstractC2148g.m5832c(fileTime), AbstractC2148g.m5832c(fileTime2), AbstractC2148g.m5832c(fileTime3));
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2181q
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void mo5916b(InterfaceC2190z interfaceC2190z) throws IOException {
        this.f7754a.setOwner(C2189y.m5920a(interfaceC2190z));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PosixFileAttributeView posixFileAttributeView = this.f7754a;
        if (obj instanceof C2184t) {
            obj = ((C2184t) obj).f7754a;
        }
        return posixFileAttributeView.equals(obj);
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2181q
    public final /* synthetic */ InterfaceC2190z getOwner() {
        return C2188x.m5919a(this.f7754a.getOwner());
    }

    public final /* synthetic */ int hashCode() {
        return this.f7754a.hashCode();
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2178n
    public final /* synthetic */ String name() {
        return this.f7754a.name();
    }

    @Override // p008j$.nio.file.attribute.InterfaceC2168d
    public final /* synthetic */ BasicFileAttributes readAttributes() {
        return C2169e.m5917a(this.f7754a.readAttributes());
    }
}
