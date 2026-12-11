package p008j$.nio.file;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.security.PrivilegedAction;
import p008j$.adapter.AbstractC2141b;
import p008j$.nio.file.spi.AbstractC2218c;

/* JADX INFO: renamed from: j$.nio.file.i */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2205i implements PrivilegedAction {
    @Override // java.security.PrivilegedAction
    public final Object run() {
        AbstractC2218c abstractC2218c = AbstractC2141b.f7677a;
        String property = System.getProperty("java.nio.file.spi.DefaultFileSystemProvider");
        if (property != null) {
            for (String str : property.split(",")) {
                try {
                    abstractC2218c = (AbstractC2218c) Class.forName(str, true, ClassLoader.getSystemClassLoader()).getDeclaredConstructor(AbstractC2218c.class).newInstance(abstractC2218c);
                    if (!abstractC2218c.mo5878l().equals(Constants.FILE)) {
                        throw new Error("Default provider must use scheme 'file'");
                    }
                } catch (Exception e) {
                    throw new Error(e);
                }
            }
        }
        return abstractC2218c;
    }
}
