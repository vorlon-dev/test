package p008j$.nio.file.spi;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.channels.AsynchronousFileChannel;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.AccessMode;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.FileStore;
import java.nio.file.FileSystem;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileAttributeView;
import java.nio.file.spi.FileSystemProvider;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;
import p008j$.desugar.sun.nio.p009fs.C2149h;
import p008j$.nio.channels.AbstractC2160b;
import p008j$.nio.channels.C2159a;
import p008j$.nio.file.AbstractC2197e;
import p008j$.nio.file.C2191b;
import p008j$.nio.file.C2195d;
import p008j$.nio.file.C2201g;
import p008j$.nio.file.C2208l;
import p008j$.nio.file.C2211o;
import p008j$.nio.file.C2212p;
import p008j$.nio.file.C2214r;
import p008j$.nio.file.EnumC2161a;
import p008j$.nio.file.attribute.C2163a;
import p008j$.nio.file.attribute.C2165b;
import p008j$.nio.file.attribute.C2167c;
import p008j$.nio.file.attribute.C2170f;
import p008j$.nio.file.attribute.C2171g;
import p008j$.nio.file.attribute.C2176l;
import p008j$.nio.file.attribute.C2177m;
import p008j$.nio.file.attribute.C2179o;
import p008j$.nio.file.attribute.C2180p;
import p008j$.nio.file.attribute.C2184t;
import p008j$.nio.file.attribute.C2187w;
import p008j$.nio.file.attribute.InterfaceC2168d;
import p008j$.nio.file.attribute.InterfaceC2178n;
import p008j$.nio.file.attribute.InterfaceC2181q;

/* JADX INFO: renamed from: j$.nio.file.spi.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2217b extends FileSystemProvider {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f7787b = 0;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC2218c f7788a;

    public /* synthetic */ C2217b(AbstractC2218c abstractC2218c) {
        this.f7788a = abstractC2218c;
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ void checkAccess(Path path, AccessMode[] accessModeArr) {
        EnumC2161a enumC2161a;
        AbstractC2218c abstractC2218c = this.f7788a;
        p008j$.nio.file.Path pathM5938s = C2211o.m5938s(path);
        EnumC2161a[] enumC2161aArr = null;
        if (accessModeArr != null) {
            int length = accessModeArr.length;
            EnumC2161a[] enumC2161aArr2 = new EnumC2161a[length];
            for (int i = 0; i < length; i++) {
                AccessMode accessMode = accessModeArr[i];
                if (accessMode == null) {
                    enumC2161a = null;
                } else if (accessMode == AccessMode.READ) {
                    enumC2161a = EnumC2161a.READ;
                } else {
                    enumC2161a = accessMode == AccessMode.WRITE ? EnumC2161a.WRITE : EnumC2161a.EXECUTE;
                }
                enumC2161aArr2[i] = enumC2161a;
            }
            enumC2161aArr = enumC2161aArr2;
        }
        abstractC2218c.mo5867a(pathM5938s, enumC2161aArr);
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ void copy(Path path, Path path2, CopyOption[] copyOptionArr) {
        p008j$.nio.file.CopyOption[] copyOptionArr2;
        AbstractC2218c abstractC2218c = this.f7788a;
        p008j$.nio.file.Path pathM5938s = C2211o.m5938s(path);
        p008j$.nio.file.Path pathM5938s2 = C2211o.m5938s(path2);
        if (copyOptionArr == null) {
            copyOptionArr2 = null;
        } else {
            int length = copyOptionArr.length;
            p008j$.nio.file.CopyOption[] copyOptionArr3 = new p008j$.nio.file.CopyOption[length];
            for (int i = 0; i < length; i++) {
                copyOptionArr3[i] = C2191b.m5921a(copyOptionArr[i]);
            }
            copyOptionArr2 = copyOptionArr3;
        }
        abstractC2218c.mo5868b(pathM5938s, pathM5938s2, copyOptionArr2);
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ void createDirectory(Path path, FileAttribute[] fileAttributeArr) {
        this.f7788a.mo5869c(C2211o.m5938s(path), AbstractC2148g.m5846q(fileAttributeArr));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ void createLink(Path path, Path path2) {
        this.f7788a.mo5870d(C2211o.m5938s(path), C2211o.m5938s(path2));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ void createSymbolicLink(Path path, Path path2, FileAttribute[] fileAttributeArr) {
        this.f7788a.mo5871e(C2211o.m5938s(path), C2211o.m5938s(path2), AbstractC2148g.m5846q(fileAttributeArr));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ void delete(Path path) {
        this.f7788a.mo5872f(C2211o.m5938s(path));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ boolean deleteIfExists(Path path) {
        return this.f7788a.mo5873g(C2211o.m5938s(path));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        AbstractC2218c abstractC2218c = this.f7788a;
        if (obj instanceof C2217b) {
            obj = ((C2217b) obj).f7788a;
        }
        return abstractC2218c.equals(obj);
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ FileAttributeView getFileAttributeView(Path path, Class cls, LinkOption[] linkOptionArr) {
        InterfaceC2178n interfaceC2178nMo5874h = this.f7788a.mo5874h(C2211o.m5938s(path), AbstractC2148g.m5834e(cls), AbstractC2148g.m5844o(linkOptionArr));
        if (interfaceC2178nMo5874h == null) {
            return null;
        }
        if (interfaceC2178nMo5874h instanceof C2176l) {
            return ((C2176l) interfaceC2178nMo5874h).f7748a;
        }
        if (interfaceC2178nMo5874h instanceof InterfaceC2168d) {
            InterfaceC2168d interfaceC2168d = (InterfaceC2168d) interfaceC2178nMo5874h;
            if (interfaceC2168d instanceof C2165b) {
                return ((C2165b) interfaceC2168d).f7738a;
            }
            if (interfaceC2168d instanceof C2171g) {
                return ((C2171g) interfaceC2168d).f7743a;
            }
            return interfaceC2168d instanceof C2184t ? ((C2184t) interfaceC2168d).f7754a : new C2167c(interfaceC2168d);
        }
        if (!(interfaceC2178nMo5874h instanceof InterfaceC2181q)) {
            return interfaceC2178nMo5874h instanceof C2187w ? ((C2187w) interfaceC2178nMo5874h).f7757a : new C2177m(interfaceC2178nMo5874h);
        }
        InterfaceC2181q interfaceC2181q = (InterfaceC2181q) interfaceC2178nMo5874h;
        if (interfaceC2181q instanceof C2179o) {
            return ((C2179o) interfaceC2181q).f7750a;
        }
        if (interfaceC2181q instanceof C2163a) {
            return ((C2163a) interfaceC2181q).f7736a;
        }
        return interfaceC2181q instanceof C2184t ? ((C2184t) interfaceC2181q).f7754a : new C2180p(interfaceC2181q);
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ FileStore getFileStore(Path path) {
        C2195d c2195dMo5875i = this.f7788a.mo5875i(C2211o.m5938s(path));
        int i = AbstractC2197e.f7768a;
        if (c2195dMo5875i == null) {
            return null;
        }
        return c2195dMo5875i.f7766a;
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ FileSystem getFileSystem(URI uri) {
        return C2201g.m5924a(this.f7788a.mo5876j(uri));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ Path getPath(URI uri) {
        return C2212p.m5939s(this.f7788a.mo5877k(uri));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ String getScheme() {
        return this.f7788a.mo5878l();
    }

    public final /* synthetic */ int hashCode() {
        return this.f7788a.hashCode();
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ boolean isHidden(Path path) {
        return this.f7788a.mo5879m(C2211o.m5938s(path));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ boolean isSameFile(Path path, Path path2) {
        return this.f7788a.mo5880n(C2211o.m5938s(path), C2211o.m5938s(path2));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ void move(Path path, Path path2, CopyOption[] copyOptionArr) {
        p008j$.nio.file.CopyOption[] copyOptionArr2;
        AbstractC2218c abstractC2218c = this.f7788a;
        p008j$.nio.file.Path pathM5938s = C2211o.m5938s(path);
        p008j$.nio.file.Path pathM5938s2 = C2211o.m5938s(path2);
        if (copyOptionArr == null) {
            copyOptionArr2 = null;
        } else {
            int length = copyOptionArr.length;
            p008j$.nio.file.CopyOption[] copyOptionArr3 = new p008j$.nio.file.CopyOption[length];
            for (int i = 0; i < length; i++) {
                copyOptionArr3[i] = C2191b.m5921a(copyOptionArr[i]);
            }
            copyOptionArr2 = copyOptionArr3;
        }
        abstractC2218c.mo5881o(pathM5938s, pathM5938s2, copyOptionArr2);
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ AsynchronousFileChannel newAsynchronousFileChannel(Path path, Set set, ExecutorService executorService, FileAttribute[] fileAttributeArr) {
        C2159a c2159aMo5882p = this.f7788a.mo5882p(C2211o.m5938s(path), AbstractC2148g.m5838i(set), executorService, AbstractC2148g.m5846q(fileAttributeArr));
        int i = AbstractC2160b.f7728a;
        if (c2159aMo5882p == null) {
            return null;
        }
        return c2159aMo5882p.f7727a;
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ SeekableByteChannel newByteChannel(Path path, Set set, FileAttribute[] fileAttributeArr) {
        return this.f7788a.mo5883q(C2211o.m5938s(path), AbstractC2148g.m5838i(set), AbstractC2148g.m5846q(fileAttributeArr));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final DirectoryStream newDirectoryStream(Path path, DirectoryStream.Filter filter) {
        return new C2214r(this.f7788a.mo5884r(C2211o.m5938s(path), new C2149h(filter, 1)));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ FileChannel newFileChannel(Path path, Set set, FileAttribute[] fileAttributeArr) {
        return this.f7788a.mo5885s(C2211o.m5938s(path), AbstractC2148g.m5838i(set), AbstractC2148g.m5846q(fileAttributeArr));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ FileSystem newFileSystem(Path path, Map map) {
        return C2201g.m5924a(this.f7788a.mo5940t(C2211o.m5938s(path), map));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ InputStream newInputStream(Path path, OpenOption[] openOptionArr) {
        p008j$.nio.file.OpenOption[] openOptionArr2;
        AbstractC2218c abstractC2218c = this.f7788a;
        p008j$.nio.file.Path pathM5938s = C2211o.m5938s(path);
        if (openOptionArr == null) {
            openOptionArr2 = null;
        } else {
            int length = openOptionArr.length;
            p008j$.nio.file.OpenOption[] openOptionArr3 = new p008j$.nio.file.OpenOption[length];
            for (int i = 0; i < length; i++) {
                openOptionArr3[i] = C2208l.m5936a(openOptionArr[i]);
            }
            openOptionArr2 = openOptionArr3;
        }
        return abstractC2218c.mo5941v(pathM5938s, openOptionArr2);
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ OutputStream newOutputStream(Path path, OpenOption[] openOptionArr) {
        p008j$.nio.file.OpenOption[] openOptionArr2;
        AbstractC2218c abstractC2218c = this.f7788a;
        p008j$.nio.file.Path pathM5938s = C2211o.m5938s(path);
        if (openOptionArr == null) {
            openOptionArr2 = null;
        } else {
            int length = openOptionArr.length;
            p008j$.nio.file.OpenOption[] openOptionArr3 = new p008j$.nio.file.OpenOption[length];
            for (int i = 0; i < length; i++) {
                openOptionArr3[i] = C2208l.m5936a(openOptionArr[i]);
            }
            openOptionArr2 = openOptionArr3;
        }
        return abstractC2218c.mo5942w(pathM5938s, openOptionArr2);
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ BasicFileAttributes readAttributes(Path path, Class cls, LinkOption[] linkOptionArr) {
        return C2170f.m5918a(this.f7788a.mo5887x(C2211o.m5938s(path), AbstractC2148g.m5835f(cls), AbstractC2148g.m5844o(linkOptionArr)));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ Path readSymbolicLink(Path path) {
        return C2212p.m5939s(this.f7788a.mo5889z(C2211o.m5938s(path)));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ void setAttribute(Path path, String str, Object obj, LinkOption[] linkOptionArr) {
        this.f7788a.mo5866A(C2211o.m5938s(path), str, AbstractC2148g.m5837h(obj), AbstractC2148g.m5844o(linkOptionArr));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ FileSystem newFileSystem(URI uri, Map map) {
        return C2201g.m5924a(this.f7788a.mo5886u(uri, map));
    }

    @Override // java.nio.file.spi.FileSystemProvider
    public final /* synthetic */ Map readAttributes(Path path, String str, LinkOption[] linkOptionArr) {
        return AbstractC2148g.m5836g(this.f7788a.mo5888y(C2211o.m5938s(path), str, AbstractC2148g.m5844o(linkOptionArr)));
    }
}
