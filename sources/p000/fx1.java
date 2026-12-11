package p000;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fx1 implements gx1 {

    /* JADX INFO: renamed from: a */
    public final InputContentInfo f5439a;

    public fx1(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f5439a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // p000.gx1
    /* JADX INFO: renamed from: b */
    public final Object mo3972b() {
        return this.f5439a;
    }

    @Override // p000.gx1
    /* JADX INFO: renamed from: d */
    public final Uri mo3973d() {
        return this.f5439a.getContentUri();
    }

    @Override // p000.gx1
    /* JADX INFO: renamed from: e */
    public final void mo3974e() {
        this.f5439a.requestPermission();
    }

    @Override // p000.gx1
    /* JADX INFO: renamed from: f */
    public final Uri mo3975f() {
        return this.f5439a.getLinkUri();
    }

    @Override // p000.gx1
    public final ClipDescription getDescription() {
        return this.f5439a.getDescription();
    }

    public fx1(Object obj) {
        this.f5439a = (InputContentInfo) obj;
    }
}
