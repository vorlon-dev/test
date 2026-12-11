package com.google.firebase.firestore.auth;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.util.Executors;
import com.google.firebase.firestore.util.Listener;
import com.google.firebase.firestore.util.Logger;
import p000.C2608og;
import p000.b01;
import p000.hc1;
import p000.hq1;
import p000.jz1;
import p000.l01;
import p000.m01;
import p000.mk0;
import p000.my1;
import p000.uh3;
import p000.v63;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAuthCredentialsProvider extends CredentialsProvider<User> {
    private static final String LOG_TAG = "FirebaseAuthCredentialsProvider";
    private Listener<User> changeListener;
    private boolean forceRefresh;
    private final hq1 idTokenListener = new l01(this);
    private my1 internalAuthProvider;
    private int tokenCounter;

    public FirebaseAuthCredentialsProvider(mk0 mk0Var) {
        ((v63) mk0Var).m10588a(new C2608og(this, 17));
    }

    private synchronized User getUser() {
        String uid;
        try {
            my1 my1Var = this.internalAuthProvider;
            uid = my1Var == null ? null : my1Var.getUid();
        } catch (Throwable th) {
            throw th;
        }
        return uid != null ? new User(uid) : User.UNAUTHENTICATED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task lambda$getToken$2(int i, Task task) throws Exception {
        synchronized (this) {
            try {
                if (i != this.tokenCounter) {
                    Logger.debug(LOG_TAG, "getToken aborted due to token change", new Object[0]);
                    return getToken();
                }
                if (task.isSuccessful()) {
                    return Tasks.forResult(((hc1) task.getResult()).f6497a);
                }
                return Tasks.forException(task.getException());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(jz1 jz1Var) {
        onIdTokenChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(uh3 uh3Var) {
        synchronized (this) {
            this.internalAuthProvider = (my1) uh3Var.get();
            onIdTokenChanged();
            this.internalAuthProvider.mo2215a(this.idTokenListener);
        }
    }

    private synchronized void onIdTokenChanged() {
        this.tokenCounter++;
        Listener<User> listener = this.changeListener;
        if (listener != null) {
            listener.onValue(getUser());
        }
    }

    @Override // com.google.firebase.firestore.auth.CredentialsProvider
    public synchronized Task<String> getToken() {
        my1 my1Var = this.internalAuthProvider;
        if (my1Var == null) {
            return Tasks.forException(new b01("auth is not available"));
        }
        Task taskMo2217c = my1Var.mo2217c(this.forceRefresh);
        this.forceRefresh = false;
        return taskMo2217c.continueWithTask(Executors.DIRECT_EXECUTOR, new m01(this, this.tokenCounter, 0));
    }

    @Override // com.google.firebase.firestore.auth.CredentialsProvider
    public synchronized void invalidateToken() {
        this.forceRefresh = true;
    }

    @Override // com.google.firebase.firestore.auth.CredentialsProvider
    public synchronized void removeChangeListener() {
        this.changeListener = null;
        my1 my1Var = this.internalAuthProvider;
        if (my1Var != null) {
            my1Var.mo2216b(this.idTokenListener);
        }
    }

    @Override // com.google.firebase.firestore.auth.CredentialsProvider
    public synchronized void setChangeListener(Listener<User> listener) {
        this.changeListener = listener;
        listener.onValue(getUser());
    }
}
