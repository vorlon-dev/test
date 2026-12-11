package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.core.DocumentViewChange;
import com.google.firebase.firestore.model.DocumentKey;
import com.google.firebase.firestore.util.Assert;
import com.google.protobuf.ByteString;
import java.util.HashMap;
import java.util.Map;
import p000.bs1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class TargetState {
    private int outstandingResponses = 0;
    private final Map<DocumentKey, DocumentViewChange.Type> documentChanges = new HashMap();
    private boolean hasChanges = true;
    private ByteString resumeToken = ByteString.EMPTY;
    private boolean current = false;

    /* JADX INFO: renamed from: com.google.firebase.firestore.remote.TargetState$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static /* synthetic */ class C08131 {

        /* JADX INFO: renamed from: $SwitchMap$com$google$firebase$firestore$core$DocumentViewChange$Type */
        static final /* synthetic */ int[] f2864x33862af7;

        static {
            int[] iArr = new int[DocumentViewChange.Type.values().length];
            f2864x33862af7 = iArr;
            try {
                iArr[DocumentViewChange.Type.ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2864x33862af7[DocumentViewChange.Type.MODIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2864x33862af7[DocumentViewChange.Type.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void addDocumentChange(DocumentKey documentKey, DocumentViewChange.Type type) {
        this.hasChanges = true;
        this.documentChanges.put(documentKey, type);
    }

    public void clearChanges() {
        this.hasChanges = false;
        this.documentChanges.clear();
    }

    public boolean hasChanges() {
        return this.hasChanges;
    }

    public boolean isCurrent() {
        return this.current;
    }

    public boolean isPending() {
        return this.outstandingResponses != 0;
    }

    public void markCurrent() {
        this.hasChanges = true;
        this.current = true;
    }

    public void recordPendingTargetRequest() {
        this.outstandingResponses++;
    }

    public void recordTargetResponse() {
        this.outstandingResponses--;
    }

    public void removeDocumentChange(DocumentKey documentKey) {
        this.hasChanges = true;
        this.documentChanges.remove(documentKey);
    }

    public TargetChange toTargetChange() {
        bs1 bs1VarEmptyKeySet = DocumentKey.emptyKeySet();
        bs1 bs1VarEmptyKeySet2 = DocumentKey.emptyKeySet();
        bs1 bs1VarEmptyKeySet3 = DocumentKey.emptyKeySet();
        bs1 bs1VarM1624a = bs1VarEmptyKeySet;
        bs1 bs1VarM1624a2 = bs1VarEmptyKeySet2;
        bs1 bs1VarM1624a3 = bs1VarEmptyKeySet3;
        for (Map.Entry<DocumentKey, DocumentViewChange.Type> entry : this.documentChanges.entrySet()) {
            DocumentKey key = entry.getKey();
            DocumentViewChange.Type value = entry.getValue();
            int i = C08131.f2864x33862af7[value.ordinal()];
            if (i == 1) {
                bs1VarM1624a = bs1VarM1624a.m1624a(key);
            } else if (i == 2) {
                bs1VarM1624a2 = bs1VarM1624a2.m1624a(key);
            } else {
                if (i != 3) {
                    throw Assert.fail("Encountered invalid change type: %s", value);
                }
                bs1VarM1624a3 = bs1VarM1624a3.m1624a(key);
            }
        }
        return new TargetChange(this.resumeToken, this.current, bs1VarM1624a, bs1VarM1624a2, bs1VarM1624a3);
    }

    public void updateResumeToken(ByteString byteString) {
        if (byteString.isEmpty()) {
            return;
        }
        this.hasChanges = true;
        this.resumeToken = byteString;
    }
}
