package p000;

import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.mp4.Track;
import com.google.firebase.firestore.core.UserData;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r81 implements x91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14650a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14651b;

    public /* synthetic */ r81(Object obj, int i) {
        this.f14650a = i;
        this.f14651b = obj;
    }

    @Override // p000.x91
    public final Object apply(Object obj) {
        int i = this.f14650a;
        Object obj2 = this.f14651b;
        switch (i) {
            case 0:
                return ((FragmentedMp4Extractor) obj2).modifyTrack((Track) obj);
            default:
                return ((UserData.ParseContext) obj2).createError((String) obj);
        }
    }
}
