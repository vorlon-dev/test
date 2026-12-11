package p000;

import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.datasource.DataSource;
import androidx.media3.exoplayer.dash.manifest.Representation;
import androidx.media3.exoplayer.dash.offline.DashDownloader;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class df0 implements x94 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3629a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f3630b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f3631c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f3632d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f3633e;

    public /* synthetic */ df0(SimpleBasePlayer simpleBasePlayer, SimpleBasePlayer.State state, List list, int i) {
        this.f3631c = simpleBasePlayer;
        this.f3632d = state;
        this.f3633e = list;
        this.f3630b = i;
    }

    @Override // p000.x94
    public final Object get() {
        int i = this.f3629a;
        int i2 = this.f3630b;
        Object obj = this.f3633e;
        Object obj2 = this.f3632d;
        Object obj3 = this.f3631c;
        switch (i) {
            case 0:
                return ((DashDownloader) obj3).lambda$getSegmentIndex$0((DataSource) obj2, i2, (Representation) obj);
            default:
                return ((SimpleBasePlayer) obj3).lambda$addMediaItems$3((SimpleBasePlayer.State) obj2, (List) obj, i2);
        }
    }

    public /* synthetic */ df0(DashDownloader dashDownloader, DataSource dataSource, int i, Representation representation) {
        this.f3631c = dashDownloader;
        this.f3632d = dataSource;
        this.f3630b = i;
        this.f3633e = representation;
    }
}
