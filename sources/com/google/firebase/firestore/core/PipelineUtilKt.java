package com.google.firebase.firestore.core;

import com.google.firebase.firestore.RealtimePipeline;
import com.google.firebase.firestore.model.ResourcePath;
import com.google.firebase.firestore.pipeline.CollectionGroupSource;
import com.google.firebase.firestore.pipeline.CollectionSource;
import com.google.firebase.firestore.pipeline.DatabaseSource;
import com.google.firebase.firestore.pipeline.DocumentsSource;
import com.google.firebase.firestore.pipeline.InternalOptions;
import com.google.firebase.firestore.pipeline.LimitStage;
import com.google.firebase.firestore.pipeline.Ordering;
import com.google.firebase.firestore.pipeline.SortStage;
import com.google.firebase.firestore.pipeline.Stage;
import com.google.firebase.firestore.util.Assert;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p000.AbstractC2606oe;
import p000.h10;
import p000.j10;
import p000.mr0;
import p000.nh2;
import p000.tq3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class PipelineUtilKt {
    public static final RealtimePipeline asCollectionPipelineAtPath(RealtimePipeline realtimePipeline, ResourcePath resourcePath) {
        realtimePipeline.getClass();
        resourcePath.getClass();
        List<Stage<?>> stages$com_google_firebase_firebase_firestore = realtimePipeline.getStages$com_google_firebase_firebase_firestore();
        ArrayList arrayList = new ArrayList(j10.m6215t0(stages$com_google_firebase_firebase_firestore, 10));
        for (Object collectionSource : stages$com_google_firebase_firebase_firestore) {
            if (collectionSource instanceof CollectionGroupSource) {
                collectionSource = new CollectionSource(resourcePath, realtimePipeline.getSerializer$com_google_firebase_firebase_firestore(), InternalOptions.EMPTY);
            }
            arrayList.add(collectionSource);
        }
        return new RealtimePipeline(realtimePipeline.getFirestore$com_google_firebase_firebase_firestore(), realtimePipeline.getSerializer$com_google_firebase_firebase_firestore(), realtimePipeline.getUserDataReader$com_google_firebase_firebase_firestore(), arrayList, null, 16, null);
    }

    public static final Integer getLastEffectiveLimit(RealtimePipeline realtimePipeline) {
        Stage stage;
        realtimePipeline.getClass();
        List<Stage<?>> rewrittenStages$com_google_firebase_firebase_firestore = realtimePipeline.getRewrittenStages$com_google_firebase_firebase_firestore();
        rewrittenStages$com_google_firebase_firebase_firestore.getClass();
        Iterator it = new nh2(rewrittenStages$com_google_firebase_firebase_firestore).iterator();
        do {
            ListIterator listIterator = ((tq3) it).f16335a;
            if (!listIterator.hasPrevious()) {
                return null;
            }
            stage = (Stage) listIterator.previous();
        } while (!(stage instanceof LimitStage));
        return Integer.valueOf(((LimitStage) stage).getLimit());
    }

    private static final List<Ordering> getLastEffectiveSortOrderings(RealtimePipeline realtimePipeline) {
        Stage stage;
        List<Stage<?>> rewrittenStages$com_google_firebase_firebase_firestore = realtimePipeline.getRewrittenStages$com_google_firebase_firebase_firestore();
        rewrittenStages$com_google_firebase_firebase_firestore.getClass();
        Iterator it = new nh2(rewrittenStages$com_google_firebase_firebase_firestore).iterator();
        do {
            ListIterator listIterator = ((tq3) it).f16335a;
            if (!listIterator.hasPrevious()) {
                Assert.fail("RealtimePipeline must contain at least one Sort stage (ensured by RewriteStages).", new Object[0]);
                return mr0.f10746a;
            }
            stage = (Stage) listIterator.previous();
        } while (!(stage instanceof SortStage));
        return AbstractC2606oe.m8077c0(((SortStage) stage).getOrders());
    }

    public static final String getPipelineCollection(RealtimePipeline realtimePipeline) {
        realtimePipeline.getClass();
        if (getPipelineSourceType(realtimePipeline) != PipelineSourceType.COLLECTION) {
            return null;
        }
        Assert.hardAssert(!realtimePipeline.getStages$com_google_firebase_firebase_firestore().isEmpty(), "Pipeline source is Collection but stages are empty.", new Object[0]);
        Stage stage = (Stage) h10.m4361C0(realtimePipeline.getStages$com_google_firebase_firebase_firestore());
        if (stage instanceof CollectionSource) {
            return ((CollectionSource) stage).getPath$com_google_firebase_firebase_firestore().canonicalString();
        }
        return null;
    }

    public static final String getPipelineCollectionGroup(RealtimePipeline realtimePipeline) {
        realtimePipeline.getClass();
        if (getPipelineSourceType(realtimePipeline) != PipelineSourceType.COLLECTION_GROUP) {
            return null;
        }
        Assert.hardAssert(!realtimePipeline.getStages$com_google_firebase_firebase_firestore().isEmpty(), "Pipeline source is CollectionGroup but stages are empty.", new Object[0]);
        Stage stage = (Stage) h10.m4361C0(realtimePipeline.getStages$com_google_firebase_firebase_firestore());
        if (stage instanceof CollectionGroupSource) {
            return ((CollectionGroupSource) stage).getCollectionId();
        }
        return null;
    }

    public static final String[] getPipelineDocuments(RealtimePipeline realtimePipeline) {
        realtimePipeline.getClass();
        if (getPipelineSourceType(realtimePipeline) != PipelineSourceType.DOCUMENTS) {
            return null;
        }
        Assert.hardAssert(!realtimePipeline.getStages$com_google_firebase_firebase_firestore().isEmpty(), "Pipeline source is Documents but stages are empty.", new Object[0]);
        Stage stage = (Stage) h10.m4361C0(realtimePipeline.getStages$com_google_firebase_firebase_firestore());
        if (!(stage instanceof DocumentsSource)) {
            return null;
        }
        ResourcePath[] documents = ((DocumentsSource) stage).getDocuments();
        ArrayList arrayList = new ArrayList(documents.length);
        for (ResourcePath resourcePath : documents) {
            arrayList.add(resourcePath.canonicalString());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final PipelineFlavor getPipelineFlavor(RealtimePipeline realtimePipeline) {
        realtimePipeline.getClass();
        return PipelineFlavor.EXACT;
    }

    public static final PipelineSourceType getPipelineSourceType(RealtimePipeline realtimePipeline) {
        realtimePipeline.getClass();
        Assert.hardAssert(!realtimePipeline.getStages$com_google_firebase_firebase_firestore().isEmpty(), "Pipeline must have at least one stage to determine its source.", new Object[0]);
        Stage stage = (Stage) h10.m4361C0(realtimePipeline.getStages$com_google_firebase_firebase_firestore());
        if (stage instanceof CollectionSource) {
            return PipelineSourceType.COLLECTION;
        }
        if (stage instanceof CollectionGroupSource) {
            return PipelineSourceType.COLLECTION_GROUP;
        }
        if (stage instanceof DatabaseSource) {
            return PipelineSourceType.DATABASE;
        }
        return stage instanceof DocumentsSource ? PipelineSourceType.DOCUMENTS : PipelineSourceType.UNKNOWN;
    }
}
