package p000;

import android.os.AsyncTask;
import androidx.core.app.JobIntentService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class i12 extends AsyncTask {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ JobIntentService f6908a;

    public i12(JobIntentService jobIntentService) {
        this.f6908a = jobIntentService;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        while (true) {
            JobIntentService jobIntentService = this.f6908a;
            m12 m12VarDequeueWork = jobIntentService.dequeueWork();
            if (m12VarDequeueWork == null) {
                return null;
            }
            jobIntentService.onHandleWork(m12VarDequeueWork.getIntent());
            m12VarDequeueWork.mo7035a();
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled(Object obj) {
        this.f6908a.processorFinished();
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        this.f6908a.processorFinished();
    }
}
