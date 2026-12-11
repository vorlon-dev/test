package com.google.firebase.firestore.local;

import com.google.firebase.firestore.model.DocumentKey;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p000.as1;
import p000.bs1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ReferenceSet {
    private bs1 referencesByKey;
    private bs1 referencesByTarget;

    public ReferenceSet() {
        List list = Collections.EMPTY_LIST;
        this.referencesByKey = new bs1(DocumentReference.BY_KEY, list);
        this.referencesByTarget = new bs1(DocumentReference.BY_TARGET, list);
    }

    private void removeReference(DocumentReference documentReference) {
        this.referencesByKey = this.referencesByKey.m1626c(documentReference);
        this.referencesByTarget = this.referencesByTarget.m1626c(documentReference);
    }

    public void addReference(DocumentKey documentKey, int i) {
        DocumentReference documentReference = new DocumentReference(documentKey, i);
        this.referencesByKey = this.referencesByKey.m1624a(documentReference);
        this.referencesByTarget = this.referencesByTarget.m1624a(documentReference);
    }

    public void addReferences(bs1 bs1Var, int i) {
        Iterator it = bs1Var.iterator();
        while (true) {
            as1 as1Var = (as1) it;
            if (!((Iterator) as1Var.f1074b).hasNext()) {
                return;
            } else {
                addReference((DocumentKey) as1Var.next(), i);
            }
        }
    }

    public boolean containsKey(DocumentKey documentKey) {
        as1 as1VarM1625b = this.referencesByKey.m1625b(new DocumentReference(documentKey, 0));
        if (((Iterator) as1VarM1625b.f1074b).hasNext()) {
            return ((DocumentReference) as1VarM1625b.next()).getKey().equals(documentKey);
        }
        return false;
    }

    public boolean isEmpty() {
        return this.referencesByKey.f1709a.isEmpty();
    }

    public bs1 referencesForId(int i) {
        as1 as1VarM1625b = this.referencesByTarget.m1625b(new DocumentReference(DocumentKey.empty(), i));
        bs1 bs1VarEmptyKeySet = DocumentKey.emptyKeySet();
        while (((Iterator) as1VarM1625b.f1074b).hasNext()) {
            DocumentReference documentReference = (DocumentReference) as1VarM1625b.next();
            if (documentReference.getId() != i) {
                break;
            }
            bs1VarEmptyKeySet = bs1VarEmptyKeySet.m1624a(documentReference.getKey());
        }
        return bs1VarEmptyKeySet;
    }

    public void removeAllReferences() {
        Iterator it = this.referencesByKey.iterator();
        while (true) {
            as1 as1Var = (as1) it;
            if (!((Iterator) as1Var.f1074b).hasNext()) {
                return;
            } else {
                removeReference((DocumentReference) as1Var.next());
            }
        }
    }

    public void removeReferences(bs1 bs1Var, int i) {
        Iterator it = bs1Var.iterator();
        while (true) {
            as1 as1Var = (as1) it;
            if (!((Iterator) as1Var.f1074b).hasNext()) {
                return;
            } else {
                removeReference((DocumentKey) as1Var.next(), i);
            }
        }
    }

    public bs1 removeReferencesForId(int i) {
        as1 as1VarM1625b = this.referencesByTarget.m1625b(new DocumentReference(DocumentKey.empty(), i));
        bs1 bs1VarEmptyKeySet = DocumentKey.emptyKeySet();
        while (((Iterator) as1VarM1625b.f1074b).hasNext()) {
            DocumentReference documentReference = (DocumentReference) as1VarM1625b.next();
            if (documentReference.getId() != i) {
                break;
            }
            bs1VarEmptyKeySet = bs1VarEmptyKeySet.m1624a(documentReference.getKey());
            removeReference(documentReference);
        }
        return bs1VarEmptyKeySet;
    }

    public void removeReference(DocumentKey documentKey, int i) {
        removeReference(new DocumentReference(documentKey, i));
    }
}
