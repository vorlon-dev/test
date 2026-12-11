package p008j$.nio.file;

import java.io.File;
import java.net.URI;
import java.nio.file.Path;
import java.nio.file.WatchEvent;
import java.nio.file.WatchService;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;

/* JADX INFO: renamed from: j$.nio.file.o */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2211o implements Path {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Path f7779a;

    public /* synthetic */ C2211o(Path path) {
        this.f7779a = path;
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ Path m5938s(Path path) {
        if (path == null) {
            return null;
        }
        return path instanceof C2212p ? ((C2212p) path).f7780a : new C2211o(path);
    }

    @Override // p008j$.nio.file.Path
    /* JADX INFO: renamed from: B */
    public final /* synthetic */ Path mo5890B(Path path) {
        return m5938s(this.f7779a.resolveSibling(C2212p.m5939s(path)));
    }

    @Override // p008j$.nio.file.Path
    /* JADX INFO: renamed from: T */
    public final /* synthetic */ C2202g0 mo5911T(C2204h0 c2204h0, InterfaceC2198e0[] interfaceC2198e0Arr) {
        return C2202g0.m5925a(this.f7779a.register(c2204h0 == null ? null : c2204h0.f7773a, AbstractC2148g.m5849t(interfaceC2198e0Arr)));
    }

    @Override // p008j$.nio.file.Path, java.lang.Comparable
    public final /* synthetic */ int compareTo(Path path) {
        return this.f7779a.compareTo(AbstractC2148g.m5833d(path));
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ boolean endsWith(String str) {
        return this.f7779a.endsWith(str);
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ boolean equals(Object obj) {
        Path path = this.f7779a;
        if (obj instanceof C2211o) {
            obj = ((C2211o) obj).f7779a;
        }
        return path.equals(obj);
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ void forEach(Consumer<? super Path> consumer) {
        this.f7779a.forEach(consumer);
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ Path getFileName() {
        return m5938s(this.f7779a.getFileName());
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ AbstractC2203h getFileSystem() {
        return C2199f.m5923k(this.f7779a.getFileSystem());
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ Path getName(int i) {
        return m5938s(this.f7779a.getName(i));
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ int getNameCount() {
        return this.f7779a.getNameCount();
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ Path getParent() {
        return m5938s(this.f7779a.getParent());
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ Path getRoot() {
        return m5938s(this.f7779a.getRoot());
    }

    public final /* synthetic */ int hashCode() {
        return this.f7779a.hashCode();
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ boolean isAbsolute() {
        return this.f7779a.isAbsolute();
    }

    @Override // p008j$.nio.file.Path, java.lang.Iterable
    public final Iterator iterator() {
        return new C2219t(this.f7779a.iterator());
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ Path normalize() {
        return m5938s(this.f7779a.normalize());
    }

    @Override // p008j$.nio.file.Path
    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C2202g0 mo5895q(C2204h0 c2204h0, InterfaceC2198e0[] interfaceC2198e0Arr, C2200f0[] c2200f0Arr) {
        Path path = this.f7779a;
        WatchEvent.Modifier[] modifierArr = null;
        WatchService watchService = c2204h0 == null ? null : c2204h0.f7773a;
        WatchEvent.Kind<?>[] kindArrM5849t = AbstractC2148g.m5849t(interfaceC2198e0Arr);
        if (c2200f0Arr != null) {
            int length = c2200f0Arr.length;
            WatchEvent.Modifier[] modifierArr2 = new WatchEvent.Modifier[length];
            for (int i = 0; i < length; i++) {
                C2200f0 c2200f0 = c2200f0Arr[i];
                modifierArr2[i] = c2200f0 == null ? null : c2200f0.f7770a;
            }
            modifierArr = modifierArr2;
        }
        return C2202g0.m5925a(path.register(watchService, kindArrM5849t, modifierArr));
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ Path relativize(Path path) {
        return m5938s(this.f7779a.relativize(C2212p.m5939s(path)));
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ Path resolve(Path path) {
        return m5938s(this.f7779a.resolve(C2212p.m5939s(path)));
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ Path resolveSibling(String str) {
        return m5938s(this.f7779a.resolveSibling(str));
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Spliterator<Path> spliterator() {
        return this.f7779a.spliterator();
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ boolean startsWith(String str) {
        return this.f7779a.startsWith(str);
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ Path subpath(int i, int i2) {
        return m5938s(this.f7779a.subpath(i, i2));
    }

    @Override // p008j$.nio.file.Path
    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Path mo5897t(LinkOption[] linkOptionArr) {
        return m5938s(this.f7779a.toRealPath(AbstractC2148g.m5848s(linkOptionArr)));
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ Path toAbsolutePath() {
        return m5938s(this.f7779a.toAbsolutePath());
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ File toFile() {
        return this.f7779a.toFile();
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ String toString() {
        return this.f7779a.toString();
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ URI toUri() {
        return this.f7779a.toUri();
    }

    @Override // p008j$.nio.file.Path
    /* JADX INFO: renamed from: v */
    public final /* synthetic */ int compareTo(Path path) {
        return this.f7779a.compareTo(C2212p.m5939s(path));
    }

    @Override // p008j$.nio.file.Path
    /* JADX INFO: renamed from: x */
    public final /* synthetic */ boolean mo5899x(Path path) {
        return this.f7779a.startsWith(C2212p.m5939s(path));
    }

    @Override // p008j$.nio.file.Path
    /* JADX INFO: renamed from: z */
    public final /* synthetic */ boolean mo5900z(Path path) {
        return this.f7779a.endsWith(C2212p.m5939s(path));
    }

    @Override // p008j$.nio.file.Path
    public final /* synthetic */ Path resolve(String str) {
        return m5938s(this.f7779a.resolve(str));
    }
}
