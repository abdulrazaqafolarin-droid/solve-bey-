package com.mathsolvenow.panda.ui.examprep;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExamPrepPickerResult.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"parseExamPrepPickerResult", "", "Landroid/net/Uri;", "resultCode", "", "intent", "Landroid/content/Intent;", "(ILandroid/content/Intent;)[Landroid/net/Uri;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamPrepPickerResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepPickerResult.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepPickerResultKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,19:1\n1563#2:20\n1634#2,3:21\n1740#2,3:24\n37#3:27\n36#3,3:28\n*S KotlinDebug\n*F\n+ 1 ExamPrepPickerResult.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepPickerResultKt\n*L\n14#1:20\n14#1:21,3\n16#1:24,3\n17#1:27\n17#1:28,3\n*E\n"})
public final class ExamPrepPickerResultKt {
    @Nullable
    public static final Uri[] parseExamPrepPickerResult(int i, @Nullable Intent intent) {
        Collection collectionListOf;
        if (i != -1) {
            return null;
        }
        if (intent == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ClipData clipData = intent.getClipData();
        if (clipData != null) {
            int itemCount = clipData.getItemCount();
            if (1 > itemCount || itemCount >= 31) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            IntRange intRangeUntil = RangesKt.until(0, clipData.getItemCount());
            collectionListOf = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            IntIterator it = intRangeUntil.iterator();
            while (it.hasNext()) {
                Uri uri = clipData.getItemAt(it.nextInt()).getUri();
                if (uri == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                collectionListOf.add(uri);
            }
        } else {
            Uri data = intent.getData();
            if (data == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            collectionListOf = CollectionsKt.listOf(data);
        }
        Collection collection = collectionListOf;
        if (!(collection instanceof Collection) || !collection.isEmpty()) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!Intrinsics.areEqual(((Uri) it2.next()).getScheme(), "content")) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
        }
        return (Uri[]) CollectionsKt.distinct(collection).toArray(new Uri[0]);
    }
}
