package p008j$.nio.file;

import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;

/* JADX INFO: renamed from: j$.nio.file.m */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2209m implements OpenOption {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ OpenOption f7776a;

    public /* synthetic */ C2209m(OpenOption openOption) {
        this.f7776a = openOption;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ OpenOption m5937a(OpenOption openOption) {
        if (openOption == null) {
            return null;
        }
        if (openOption instanceof C2208l) {
            return ((C2208l) openOption).f7775a;
        }
        if (openOption instanceof LinkOption) {
            return LinkOption.NOFOLLOW_LINKS;
        }
        return openOption instanceof EnumC2223x ? AbstractC2148g.m5831b((EnumC2223x) openOption) : new C2209m(openOption);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        OpenOption openOption = this.f7776a;
        if (obj instanceof C2209m) {
            obj = ((C2209m) obj).f7776a;
        }
        return openOption.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7776a.hashCode();
    }
}
