package p000;

import androidx.media3.common.Timeline;
import androidx.media3.exoplayer.MetadataRetrieverInternal;
import androidx.media3.exoplayer.source.TrackGroupArray;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ll2 implements MetadataRetrieverInternal.RetrievalTask.OnPreparedListener, MetadataRetrieverInternal.RetrievalTask.OnFailureListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MetadataRetrieverInternal f10043a;

    public /* synthetic */ ll2(MetadataRetrieverInternal metadataRetrieverInternal) {
        this.f10043a = metadataRetrieverInternal;
    }

    @Override // androidx.media3.exoplayer.MetadataRetrieverInternal.RetrievalTask.OnFailureListener
    public void onFailure(Exception exc) {
        this.f10043a.lambda$startPreparation$2(exc);
    }

    @Override // androidx.media3.exoplayer.MetadataRetrieverInternal.RetrievalTask.OnPreparedListener
    public void onPrepared(TrackGroupArray trackGroupArray, Timeline timeline) {
        this.f10043a.lambda$startPreparation$1(trackGroupArray, timeline);
    }
}
