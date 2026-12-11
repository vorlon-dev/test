package p008j$.nio.file.spi;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.DirectoryStream;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;
import p008j$.desugar.sun.nio.p009fs.C2149h;
import p008j$.nio.channels.C2159a;
import p008j$.nio.file.AbstractC2203h;
import p008j$.nio.file.C2195d;
import p008j$.nio.file.C2207k;
import p008j$.nio.file.CopyOption;
import p008j$.nio.file.EnumC2161a;
import p008j$.nio.file.EnumC2223x;
import p008j$.nio.file.Files;
import p008j$.nio.file.LinkOption;
import p008j$.nio.file.OpenOption;
import p008j$.nio.file.Path;
import p008j$.nio.file.attribute.BasicFileAttributes;
import p008j$.nio.file.attribute.FileAttribute;
import p008j$.nio.file.attribute.InterfaceC2178n;

/* JADX INFO: renamed from: j$.nio.file.spi.c */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2218c {

    /* JADX INFO: renamed from: a */
    public static final Set f7789a = AbstractC2148g.m5843n(new Object[]{EnumC2223x.CREATE, EnumC2223x.TRUNCATE_EXISTING, EnumC2223x.WRITE});

    public AbstractC2218c() {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new RuntimePermission("fileSystemProvider"));
        }
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo5866A(Path path, String str, Object obj, LinkOption... linkOptionArr);

    /* JADX INFO: renamed from: a */
    public abstract void mo5867a(Path path, EnumC2161a... enumC2161aArr);

    /* JADX INFO: renamed from: b */
    public abstract void mo5868b(Path path, Path path2, CopyOption... copyOptionArr);

    /* JADX INFO: renamed from: c */
    public abstract void mo5869c(Path path, FileAttribute... fileAttributeArr);

    /* JADX INFO: renamed from: d */
    public abstract void mo5870d(Path path, Path path2);

    /* JADX INFO: renamed from: e */
    public abstract void mo5871e(Path path, Path path2, FileAttribute... fileAttributeArr);

    /* JADX INFO: renamed from: f */
    public abstract void mo5872f(Path path);

    /* JADX INFO: renamed from: g */
    public abstract boolean mo5873g(Path path);

    /* JADX INFO: renamed from: h */
    public abstract InterfaceC2178n mo5874h(Path path, Class cls, LinkOption... linkOptionArr);

    /* JADX INFO: renamed from: i */
    public abstract C2195d mo5875i(Path path);

    /* JADX INFO: renamed from: j */
    public abstract AbstractC2203h mo5876j(URI uri);

    /* JADX INFO: renamed from: k */
    public abstract Path mo5877k(URI uri);

    /* JADX INFO: renamed from: l */
    public abstract String mo5878l();

    /* JADX INFO: renamed from: m */
    public abstract boolean mo5879m(Path path);

    /* JADX INFO: renamed from: n */
    public abstract boolean mo5880n(Path path, Path path2);

    /* JADX INFO: renamed from: o */
    public abstract void mo5881o(Path path, Path path2, CopyOption... copyOptionArr);

    /* JADX INFO: renamed from: p */
    public abstract C2159a mo5882p(Path path, Set set, ExecutorService executorService, FileAttribute... fileAttributeArr);

    /* JADX INFO: renamed from: q */
    public abstract SeekableByteChannel mo5883q(Path path, Set set, FileAttribute... fileAttributeArr);

    /* JADX INFO: renamed from: r */
    public abstract DirectoryStream mo5884r(Path path, C2149h c2149h);

    /* JADX INFO: renamed from: s */
    public abstract FileChannel mo5885s(Path path, Set set, FileAttribute... fileAttributeArr);

    /* JADX INFO: renamed from: t */
    public AbstractC2203h mo5940t(Path path, Map map) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: u */
    public abstract AbstractC2203h mo5886u(URI uri, Map map);

    /* JADX INFO: renamed from: v */
    public InputStream mo5941v(Path path, OpenOption... openOptionArr) {
        if (openOptionArr.length > 0) {
            for (OpenOption openOption : openOptionArr) {
                if (openOption == EnumC2223x.APPEND || openOption == EnumC2223x.WRITE) {
                    C2207k.m5931e("'", openOption, "' not allowed");
                    return null;
                }
            }
        }
        return Channels.newInputStream(Files.newByteChannel(path, openOptionArr));
    }

    /* JADX INFO: renamed from: w */
    public OutputStream mo5942w(Path path, OpenOption... openOptionArr) {
        Set set;
        if (openOptionArr.length == 0) {
            set = f7789a;
        } else {
            HashSet hashSet = new HashSet();
            for (OpenOption openOption : openOptionArr) {
                if (openOption == EnumC2223x.READ) {
                    C2207k.m5927a("READ not allowed");
                    return null;
                }
                hashSet.add(openOption);
            }
            hashSet.add(EnumC2223x.WRITE);
            set = hashSet;
        }
        return Channels.newOutputStream(mo5883q(path, set, new FileAttribute[0]));
    }

    /* JADX INFO: renamed from: x */
    public abstract BasicFileAttributes mo5887x(Path path, Class cls, LinkOption... linkOptionArr);

    /* JADX INFO: renamed from: y */
    public abstract Map mo5888y(Path path, String str, LinkOption... linkOptionArr);

    /* JADX INFO: renamed from: z */
    public abstract Path mo5889z(Path path);
}
