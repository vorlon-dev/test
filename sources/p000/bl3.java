package p000;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bl3 implements FilenameFilter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f1621a;

    public bl3(String str) {
        this.f1621a = str;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith(this.f1621a);
    }
}
