package p008j$.desugar.sun.nio.p009fs;

import java.nio.file.DirectoryStream;
import java.util.Collections;
import java.util.Set;
import java.util.regex.Pattern;
import p008j$.nio.file.InterfaceC2222w;
import p008j$.nio.file.Path;
import p008j$.nio.file.attribute.FileAttribute;

/* JADX INFO: renamed from: j$.desugar.sun.nio.fs.h */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2149h implements InterfaceC2222w, DirectoryStream.Filter, FileAttribute {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7699a;

    /* JADX INFO: renamed from: b */
    public final Object f7700b;

    public /* synthetic */ C2149h(Object obj, int i) {
        this.f7699a = i;
        this.f7700b = obj;
    }

    @Override // p008j$.nio.file.InterfaceC2222w
    /* JADX INFO: renamed from: a */
    public boolean mo5852a(Path path) {
        return ((Pattern) this.f7700b).matcher(path.toString()).matches();
    }

    @Override // java.nio.file.DirectoryStream.Filter
    public boolean accept(Object obj) {
        return ((DirectoryStream.Filter) this.f7700b).accept(AbstractC2148g.m5833d(obj));
    }

    @Override // p008j$.nio.file.attribute.FileAttribute
    public String name() {
        switch (this.f7699a) {
        }
        return "posix:permissions";
    }

    @Override // p008j$.nio.file.attribute.FileAttribute
    public Object value() {
        int i = this.f7699a;
        Object obj = this.f7700b;
        switch (i) {
            case 2:
                return Collections.unmodifiableSet(AbstractC2148g.m5839j((Set) ((java.nio.file.attribute.FileAttribute) obj).value()));
            default:
                return Collections.unmodifiableSet((Set) obj);
        }
    }
}
