package p008j$.nio.file;

import java.io.File;
import java.net.URI;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public interface Path extends Comparable<Path>, Iterable<Path> {
    /* JADX INFO: renamed from: B */
    default Path mo5890B(Path path) {
        path.getClass();
        Path parent = getParent();
        return parent == null ? path : parent.resolve(path);
    }

    /* JADX INFO: renamed from: T */
    default C2202g0 mo5911T(C2204h0 c2204h0, InterfaceC2198e0... interfaceC2198e0Arr) {
        return mo5895q(c2204h0, interfaceC2198e0Arr, new C2200f0[0]);
    }

    default boolean endsWith(String str) {
        return mo5900z(getFileSystem().mo5854b(str, new String[0]));
    }

    boolean equals(Object obj);

    Path getFileName();

    AbstractC2203h getFileSystem();

    Path getName(int i);

    int getNameCount();

    Path getParent();

    Path getRoot();

    boolean isAbsolute();

    default Iterator iterator() {
        return new C2210n(this);
    }

    Path normalize();

    /* JADX INFO: renamed from: q */
    C2202g0 mo5895q(C2204h0 c2204h0, InterfaceC2198e0[] interfaceC2198e0Arr, C2200f0... c2200f0Arr);

    Path relativize(Path path);

    Path resolve(Path path);

    default Path resolve(String str) {
        return resolve(getFileSystem().mo5854b(str, new String[0]));
    }

    default Path resolveSibling(String str) {
        return mo5890B(getFileSystem().mo5854b(str, new String[0]));
    }

    default boolean startsWith(String str) {
        return mo5899x(getFileSystem().mo5854b(str, new String[0]));
    }

    Path subpath(int i, int i2);

    /* JADX INFO: renamed from: t */
    Path mo5897t(LinkOption... linkOptionArr);

    Path toAbsolutePath();

    default File toFile() {
        if (getFileSystem() == AbstractC2206j.f7774a) {
            return new File(toString());
        }
        throw new UnsupportedOperationException("Path not associated with default file system.");
    }

    String toString();

    URI toUri();

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    int compareTo(Path path);

    /* JADX INFO: renamed from: x */
    boolean mo5899x(Path path);

    /* JADX INFO: renamed from: z */
    boolean mo5900z(Path path);
}
