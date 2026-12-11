package p008j$.nio.file;

import java.io.File;
import java.net.URI;
import java.nio.file.FileSystem;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;

/* JADX INFO: renamed from: j$.nio.file.p */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2212p implements Path {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Path f7780a;

    public /* synthetic */ C2212p(Path path) {
        this.f7780a = path;
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ Path m5939s(Path path) {
        if (path == null) {
            return null;
        }
        return path instanceof C2211o ? ((C2211o) path).f7779a : new C2212p(path);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Path path) {
        return this.f7780a.compareTo(AbstractC2148g.m5833d(path));
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ boolean endsWith(Path path) {
        return this.f7780a.mo5900z(C2211o.m5938s(path));
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ boolean equals(Object obj) {
        Path path = this.f7780a;
        if (obj instanceof C2212p) {
            obj = ((C2212p) obj).f7780a;
        }
        return path.equals(obj);
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ void forEach(Consumer<? super Path> consumer) {
        this.f7780a.forEach(consumer);
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ Path getFileName() {
        return m5939s(this.f7780a.getFileName());
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ FileSystem getFileSystem() {
        return C2201g.m5924a(this.f7780a.getFileSystem());
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ Path getName(int i) {
        return m5939s(this.f7780a.getName(i));
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ int getNameCount() {
        return this.f7780a.getNameCount();
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ Path getParent() {
        return m5939s(this.f7780a.getParent());
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ Path getRoot() {
        return m5939s(this.f7780a.getRoot());
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ int hashCode() {
        return this.f7780a.hashCode();
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ boolean isAbsolute() {
        return this.f7780a.isAbsolute();
    }

    @Override // java.nio.file.Path, java.lang.Iterable
    public final Iterator iterator() {
        return new C2219t(this.f7780a.iterator());
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ Path normalize() {
        return m5939s(this.f7780a.normalize());
    }

    @Override // java.nio.file.Path, java.nio.file.Watchable
    public final /* synthetic */ WatchKey register(WatchService watchService, WatchEvent.Kind[] kindArr, WatchEvent.Modifier[] modifierArr) {
        C2200f0[] c2200f0Arr;
        Path path = this.f7780a;
        C2204h0 c2204h0M5926a = C2204h0.m5926a(watchService);
        InterfaceC2198e0[] interfaceC2198e0ArrM5845p = AbstractC2148g.m5845p(kindArr);
        if (modifierArr == null) {
            c2200f0Arr = null;
        } else {
            int length = modifierArr.length;
            c2200f0Arr = new C2200f0[length];
            for (int i = 0; i < length; i++) {
                WatchEvent.Modifier modifier = modifierArr[i];
                c2200f0Arr[i] = modifier == null ? null : new C2200f0(modifier);
            }
        }
        C2202g0 c2202g0Mo5895q = path.mo5895q(c2204h0M5926a, interfaceC2198e0ArrM5845p, c2200f0Arr);
        if (c2202g0Mo5895q == null) {
            return null;
        }
        return c2202g0Mo5895q.f7772a;
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ Path relativize(Path path) {
        return m5939s(this.f7780a.relativize(C2211o.m5938s(path)));
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ Path resolve(Path path) {
        return m5939s(this.f7780a.resolve(C2211o.m5938s(path)));
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ Path resolveSibling(Path path) {
        return m5939s(this.f7780a.mo5890B(C2211o.m5938s(path)));
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Spliterator<Path> spliterator() {
        return this.f7780a.spliterator();
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ boolean startsWith(Path path) {
        return this.f7780a.mo5899x(C2211o.m5938s(path));
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ Path subpath(int i, int i2) {
        return m5939s(this.f7780a.subpath(i, i2));
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ Path toAbsolutePath() {
        return m5939s(this.f7780a.toAbsolutePath());
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ File toFile() {
        return this.f7780a.toFile();
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ Path toRealPath(LinkOption[] linkOptionArr) {
        return m5939s(this.f7780a.mo5897t(AbstractC2148g.m5844o(linkOptionArr)));
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ String toString() {
        return this.f7780a.toString();
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ URI toUri() {
        return this.f7780a.toUri();
    }

    @Override // java.nio.file.Path
    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public final /* synthetic */ int compareTo2(Path path) {
        return this.f7780a.compareTo(C2211o.m5938s(path));
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ boolean endsWith(String str) {
        return this.f7780a.endsWith(str);
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ boolean startsWith(String str) {
        return this.f7780a.startsWith(str);
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ Path resolve(String str) {
        return m5939s(this.f7780a.resolve(str));
    }

    @Override // java.nio.file.Path
    public final /* synthetic */ Path resolveSibling(String str) {
        return m5939s(this.f7780a.resolveSibling(str));
    }

    @Override // java.nio.file.Path, java.nio.file.Watchable
    public final /* synthetic */ WatchKey register(WatchService watchService, WatchEvent.Kind[] kindArr) {
        C2202g0 c2202g0Mo5911T = this.f7780a.mo5911T(C2204h0.m5926a(watchService), AbstractC2148g.m5845p(kindArr));
        if (c2202g0Mo5911T == null) {
            return null;
        }
        return c2202g0Mo5911T.f7772a;
    }
}
