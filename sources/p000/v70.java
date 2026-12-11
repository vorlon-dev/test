package p000;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class v70 implements w70, y70 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17504a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f17505b;

    public v70(ClipData clipData, int i) {
        this.f17505b = u70.m10323b(clipData, i);
    }

    @Override // p000.w70
    /* JADX INFO: renamed from: a */
    public void mo10591a(Uri uri) {
        ((ContentInfo.Builder) this.f17505b).setLinkUri(uri);
    }

    @Override // p000.y70
    /* JADX INFO: renamed from: b */
    public ContentInfo mo10592b() {
        return (ContentInfo) this.f17505b;
    }

    @Override // p000.w70
    public z70 build() {
        return new z70(new v70(((ContentInfo.Builder) this.f17505b).build()));
    }

    @Override // p000.y70
    /* JADX INFO: renamed from: c */
    public ClipData mo10593c() {
        return ((ContentInfo) this.f17505b).getClip();
    }

    @Override // p000.y70
    public int getFlags() {
        return ((ContentInfo) this.f17505b).getFlags();
    }

    @Override // p000.y70
    public int getSource() {
        return ((ContentInfo) this.f17505b).getSource();
    }

    @Override // p000.w70
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.f17505b).setExtras(bundle);
    }

    @Override // p000.w70
    public void setFlags(int i) {
        ((ContentInfo.Builder) this.f17505b).setFlags(i);
    }

    public String toString() {
        switch (this.f17504a) {
            case 1:
                return "ContentInfoCompat{" + ((ContentInfo) this.f17505b) + "}";
            default:
                return super.toString();
        }
    }

    public v70(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.f17505b = contentInfo;
    }
}
