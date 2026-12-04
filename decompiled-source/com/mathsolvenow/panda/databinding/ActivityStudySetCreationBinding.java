package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.flexbox.FlexboxLayout;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeImageView;
import com.hjq.shape.view.ShapeTextView;
import com.hjq.shape.view.ShapeView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.RoundCornerImageView;
import com.yalantis.ucrop.view.UCropView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ActivityStudySetCreationBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final AppCompatImageView addPhotos;

    @NonNull
    public final ShapeTextView allowCamera;

    @NonNull
    public final AppCompatTextView anotherFile;

    @NonNull
    public final View bottomSystemBar;

    @NonNull
    public final FrameLayout cameraActions;

    @NonNull
    public final AppCompatImageView cameraClose;

    @NonNull
    public final ConstraintLayout cameraGrid;

    @NonNull
    public final FrameLayout cameraHeader;

    @NonNull
    public final LinearLayout cameraLayer;

    @NonNull
    public final LinearLayout cameraPermission;

    @NonNull
    public final ShapeTextView checkAgain;

    @NonNull
    public final FrameLayout contentRoot;

    @NonNull
    public final AppCompatTextView createError;

    @NonNull
    public final UCropView cropView;

    @NonNull
    public final AppCompatImageView deletePhoto;

    @NonNull
    public final View dim;

    @NonNull
    public final LinearLayout editActions;

    @NonNull
    public final ShapeTextView editCancel;

    @NonNull
    public final ShapeTextView editDone;

    @NonNull
    public final FrameLayout editInfo;

    @NonNull
    public final AppCompatTextView editPosition;

    @NonNull
    public final ShapeLinearLayout editSheet;

    @NonNull
    public final Guideline gridBottom;

    @NonNull
    public final Guideline gridLeft;

    @NonNull
    public final Guideline gridRight;

    @NonNull
    public final Guideline gridTop;

    @NonNull
    public final AppCompatImageView importIcon;

    @NonNull
    public final AppCompatTextView importName;

    @NonNull
    public final AppCompatTextView importTitle;

    @NonNull
    public final FrameLayout layoutRoot;

    @NonNull
    public final AppCompatEditText name;

    @NonNull
    public final RecyclerView pages;

    @NonNull
    public final AppCompatImageView pdfClose;

    @NonNull
    public final ShapeTextView pdfContinue;

    @NonNull
    public final AppCompatImageView pdfLargeImage;

    @NonNull
    public final LinearLayout pdfLayer;

    @NonNull
    public final AppCompatTextView pdfLimit;

    @NonNull
    public final FrameLayout pdfPreview;

    @NonNull
    public final AppCompatImageView pdfPreviewClose;

    @NonNull
    public final ShapeTextView photoCount;

    @NonNull
    public final LinearLayout photoEditor;

    @NonNull
    public final ShapeTextView photoNext;

    @NonNull
    public final LinearLayout photoStack;

    @NonNull
    public final RecyclerView photos;

    @NonNull
    public final PreviewView previewView;

    @NonNull
    public final AppCompatTextView progressText;

    @NonNull
    public final FlexboxLayout purposes;

    @NonNull
    public final AppCompatTextView selectAll;

    @NonNull
    public final AppCompatTextView selectedCount;

    @NonNull
    public final AppCompatImageView shutter;

    @NonNull
    public final RoundCornerImageView stackImage;

    @NonNull
    public final ShapeTextView startGenerating;

    @NonNull
    public final ShapeImageView tutorAlbum;

    @NonNull
    public final ShapeTextView tutorConfirm;

    @NonNull
    public final LinearLayout tutorCropActions;

    @NonNull
    public final AppCompatImageView tutorCropClose;

    @NonNull
    public final LinearLayout tutorCropHeader;

    @NonNull
    public final ShapeImageView tutorFlash;

    @NonNull
    public final ShapeImageView tutorRetake;

    @NonNull
    public final ShapeImageView tutorRotate;

    @NonNull
    public final FrameLayout tutorShutter;

    @NonNull
    public final ShapeLinearLayout unknownSheet;

    @NonNull
    public final ShapeTextView uploadCancel;

    @NonNull
    public final AppCompatTextView uploadError;

    @NonNull
    public final AppCompatTextView uploadHint;

    @NonNull
    public final ShapeView uploadProgress;

    @NonNull
    public final ShapeTextView uploadRetry;

    @NonNull
    public final ShapeLinearLayout uploadSheet;

    @NonNull
    public final ShapeFrameLayout uploadTrack;

    @NonNull
    public final AppCompatTextView viewSets;

    public ActivityStudySetCreationBinding(@NonNull FrameLayout frameLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull ShapeTextView shapeTextView, @NonNull AppCompatTextView appCompatTextView, @NonNull View view, @NonNull FrameLayout frameLayout2, @NonNull AppCompatImageView appCompatImageView2, @NonNull ConstraintLayout constraintLayout, @NonNull FrameLayout frameLayout3, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ShapeTextView shapeTextView2, @NonNull FrameLayout frameLayout4, @NonNull AppCompatTextView appCompatTextView2, @NonNull UCropView uCropView, @NonNull AppCompatImageView appCompatImageView3, @NonNull View view2, @NonNull LinearLayout linearLayout3, @NonNull ShapeTextView shapeTextView3, @NonNull ShapeTextView shapeTextView4, @NonNull FrameLayout frameLayout5, @NonNull AppCompatTextView appCompatTextView3, @NonNull ShapeLinearLayout shapeLinearLayout, @NonNull Guideline guideline, @NonNull Guideline guideline2, @NonNull Guideline guideline3, @NonNull Guideline guideline4, @NonNull AppCompatImageView appCompatImageView4, @NonNull AppCompatTextView appCompatTextView4, @NonNull AppCompatTextView appCompatTextView5, @NonNull FrameLayout frameLayout6, @NonNull AppCompatEditText appCompatEditText, @NonNull RecyclerView recyclerView, @NonNull AppCompatImageView appCompatImageView5, @NonNull ShapeTextView shapeTextView5, @NonNull AppCompatImageView appCompatImageView6, @NonNull LinearLayout linearLayout4, @NonNull AppCompatTextView appCompatTextView6, @NonNull FrameLayout frameLayout7, @NonNull AppCompatImageView appCompatImageView7, @NonNull ShapeTextView shapeTextView6, @NonNull LinearLayout linearLayout5, @NonNull ShapeTextView shapeTextView7, @NonNull LinearLayout linearLayout6, @NonNull RecyclerView recyclerView2, @NonNull PreviewView previewView, @NonNull AppCompatTextView appCompatTextView7, @NonNull FlexboxLayout flexboxLayout, @NonNull AppCompatTextView appCompatTextView8, @NonNull AppCompatTextView appCompatTextView9, @NonNull AppCompatImageView appCompatImageView8, @NonNull RoundCornerImageView roundCornerImageView, @NonNull ShapeTextView shapeTextView8, @NonNull ShapeImageView shapeImageView, @NonNull ShapeTextView shapeTextView9, @NonNull LinearLayout linearLayout7, @NonNull AppCompatImageView appCompatImageView9, @NonNull LinearLayout linearLayout8, @NonNull ShapeImageView shapeImageView2, @NonNull ShapeImageView shapeImageView3, @NonNull ShapeImageView shapeImageView4, @NonNull FrameLayout frameLayout8, @NonNull ShapeLinearLayout shapeLinearLayout2, @NonNull ShapeTextView shapeTextView10, @NonNull AppCompatTextView appCompatTextView10, @NonNull AppCompatTextView appCompatTextView11, @NonNull ShapeView shapeView, @NonNull ShapeTextView shapeTextView11, @NonNull ShapeLinearLayout shapeLinearLayout3, @NonNull ShapeFrameLayout shapeFrameLayout, @NonNull AppCompatTextView appCompatTextView12) {
        this.a = frameLayout;
        this.addPhotos = appCompatImageView;
        this.allowCamera = shapeTextView;
        this.anotherFile = appCompatTextView;
        this.bottomSystemBar = view;
        this.cameraActions = frameLayout2;
        this.cameraClose = appCompatImageView2;
        this.cameraGrid = constraintLayout;
        this.cameraHeader = frameLayout3;
        this.cameraLayer = linearLayout;
        this.cameraPermission = linearLayout2;
        this.checkAgain = shapeTextView2;
        this.contentRoot = frameLayout4;
        this.createError = appCompatTextView2;
        this.cropView = uCropView;
        this.deletePhoto = appCompatImageView3;
        this.dim = view2;
        this.editActions = linearLayout3;
        this.editCancel = shapeTextView3;
        this.editDone = shapeTextView4;
        this.editInfo = frameLayout5;
        this.editPosition = appCompatTextView3;
        this.editSheet = shapeLinearLayout;
        this.gridBottom = guideline;
        this.gridLeft = guideline2;
        this.gridRight = guideline3;
        this.gridTop = guideline4;
        this.importIcon = appCompatImageView4;
        this.importName = appCompatTextView4;
        this.importTitle = appCompatTextView5;
        this.layoutRoot = frameLayout6;
        this.name = appCompatEditText;
        this.pages = recyclerView;
        this.pdfClose = appCompatImageView5;
        this.pdfContinue = shapeTextView5;
        this.pdfLargeImage = appCompatImageView6;
        this.pdfLayer = linearLayout4;
        this.pdfLimit = appCompatTextView6;
        this.pdfPreview = frameLayout7;
        this.pdfPreviewClose = appCompatImageView7;
        this.photoCount = shapeTextView6;
        this.photoEditor = linearLayout5;
        this.photoNext = shapeTextView7;
        this.photoStack = linearLayout6;
        this.photos = recyclerView2;
        this.previewView = previewView;
        this.progressText = appCompatTextView7;
        this.purposes = flexboxLayout;
        this.selectAll = appCompatTextView8;
        this.selectedCount = appCompatTextView9;
        this.shutter = appCompatImageView8;
        this.stackImage = roundCornerImageView;
        this.startGenerating = shapeTextView8;
        this.tutorAlbum = shapeImageView;
        this.tutorConfirm = shapeTextView9;
        this.tutorCropActions = linearLayout7;
        this.tutorCropClose = appCompatImageView9;
        this.tutorCropHeader = linearLayout8;
        this.tutorFlash = shapeImageView2;
        this.tutorRetake = shapeImageView3;
        this.tutorRotate = shapeImageView4;
        this.tutorShutter = frameLayout8;
        this.unknownSheet = shapeLinearLayout2;
        this.uploadCancel = shapeTextView10;
        this.uploadError = appCompatTextView10;
        this.uploadHint = appCompatTextView11;
        this.uploadProgress = shapeView;
        this.uploadRetry = shapeTextView11;
        this.uploadSheet = shapeLinearLayout3;
        this.uploadTrack = shapeFrameLayout;
        this.viewSets = appCompatTextView12;
    }

    @NonNull
    public static ActivityStudySetCreationBinding bind(@NonNull View view) {
        int i = R.id.addPhotos;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.addPhotos);
        if (appCompatImageViewFindChildViewById != null) {
            i = R.id.allowCamera;
            ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.allowCamera);
            if (shapeTextViewFindChildViewById != null) {
                i = R.id.anotherFile;
                AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.anotherFile);
                if (appCompatTextViewFindChildViewById != null) {
                    i = R.id.bottomSystemBar;
                    View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.bottomSystemBar);
                    if (viewFindChildViewById != null) {
                        i = R.id.cameraActions;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.cameraActions);
                        if (frameLayout != null) {
                            i = R.id.cameraClose;
                            AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.cameraClose);
                            if (appCompatImageViewFindChildViewById2 != null) {
                                i = R.id.cameraGrid;
                                ConstraintLayout constraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.cameraGrid);
                                if (constraintLayoutFindChildViewById != null) {
                                    i = R.id.cameraHeader;
                                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.cameraHeader);
                                    if (frameLayout2 != null) {
                                        i = R.id.cameraLayer;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.cameraLayer);
                                        if (linearLayout != null) {
                                            i = R.id.cameraPermission;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.cameraPermission);
                                            if (linearLayout2 != null) {
                                                i = R.id.checkAgain;
                                                ShapeTextView shapeTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.checkAgain);
                                                if (shapeTextViewFindChildViewById2 != null) {
                                                    i = R.id.contentRoot;
                                                    FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.contentRoot);
                                                    if (frameLayout3 != null) {
                                                        i = R.id.createError;
                                                        AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.createError);
                                                        if (appCompatTextViewFindChildViewById2 != null) {
                                                            i = R.id.cropView;
                                                            UCropView uCropViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.cropView);
                                                            if (uCropViewFindChildViewById != null) {
                                                                i = R.id.deletePhoto;
                                                                AppCompatImageView appCompatImageViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.deletePhoto);
                                                                if (appCompatImageViewFindChildViewById3 != null) {
                                                                    i = R.id.dim;
                                                                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.dim);
                                                                    if (viewFindChildViewById2 != null) {
                                                                        i = R.id.editActions;
                                                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.editActions);
                                                                        if (linearLayout3 != null) {
                                                                            i = R.id.editCancel;
                                                                            ShapeTextView shapeTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.editCancel);
                                                                            if (shapeTextViewFindChildViewById3 != null) {
                                                                                i = R.id.editDone;
                                                                                ShapeTextView shapeTextViewFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.editDone);
                                                                                if (shapeTextViewFindChildViewById4 != null) {
                                                                                    i = R.id.editInfo;
                                                                                    FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.editInfo);
                                                                                    if (frameLayout4 != null) {
                                                                                        i = R.id.editPosition;
                                                                                        AppCompatTextView appCompatTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.editPosition);
                                                                                        if (appCompatTextViewFindChildViewById3 != null) {
                                                                                            i = R.id.editSheet;
                                                                                            ShapeLinearLayout shapeLinearLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.editSheet);
                                                                                            if (shapeLinearLayoutFindChildViewById != null) {
                                                                                                i = R.id.gridBottom;
                                                                                                Guideline guidelineFindChildViewById = ViewBindings.findChildViewById(view, R.id.gridBottom);
                                                                                                if (guidelineFindChildViewById != null) {
                                                                                                    i = R.id.gridLeft;
                                                                                                    Guideline guidelineFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.gridLeft);
                                                                                                    if (guidelineFindChildViewById2 != null) {
                                                                                                        i = R.id.gridRight;
                                                                                                        Guideline guidelineFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.gridRight);
                                                                                                        if (guidelineFindChildViewById3 != null) {
                                                                                                            i = R.id.gridTop;
                                                                                                            Guideline guidelineFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.gridTop);
                                                                                                            if (guidelineFindChildViewById4 != null) {
                                                                                                                i = R.id.importIcon;
                                                                                                                AppCompatImageView appCompatImageViewFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.importIcon);
                                                                                                                if (appCompatImageViewFindChildViewById4 != null) {
                                                                                                                    i = R.id.importName;
                                                                                                                    AppCompatTextView appCompatTextViewFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.importName);
                                                                                                                    if (appCompatTextViewFindChildViewById4 != null) {
                                                                                                                        i = R.id.importTitle;
                                                                                                                        AppCompatTextView appCompatTextViewFindChildViewById5 = ViewBindings.findChildViewById(view, R.id.importTitle);
                                                                                                                        if (appCompatTextViewFindChildViewById5 != null) {
                                                                                                                            FrameLayout frameLayout5 = (FrameLayout) view;
                                                                                                                            i = R.id.name;
                                                                                                                            AppCompatEditText appCompatEditTextFindChildViewById = ViewBindings.findChildViewById(view, R.id.name);
                                                                                                                            if (appCompatEditTextFindChildViewById != null) {
                                                                                                                                i = R.id.pages;
                                                                                                                                RecyclerView recyclerViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.pages);
                                                                                                                                if (recyclerViewFindChildViewById != null) {
                                                                                                                                    i = R.id.pdfClose;
                                                                                                                                    AppCompatImageView appCompatImageViewFindChildViewById5 = ViewBindings.findChildViewById(view, R.id.pdfClose);
                                                                                                                                    if (appCompatImageViewFindChildViewById5 != null) {
                                                                                                                                        i = R.id.pdfContinue;
                                                                                                                                        ShapeTextView shapeTextViewFindChildViewById5 = ViewBindings.findChildViewById(view, R.id.pdfContinue);
                                                                                                                                        if (shapeTextViewFindChildViewById5 != null) {
                                                                                                                                            i = R.id.pdfLargeImage;
                                                                                                                                            AppCompatImageView appCompatImageViewFindChildViewById6 = ViewBindings.findChildViewById(view, R.id.pdfLargeImage);
                                                                                                                                            if (appCompatImageViewFindChildViewById6 != null) {
                                                                                                                                                i = R.id.pdfLayer;
                                                                                                                                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.pdfLayer);
                                                                                                                                                if (linearLayout4 != null) {
                                                                                                                                                    i = R.id.pdfLimit;
                                                                                                                                                    AppCompatTextView appCompatTextViewFindChildViewById6 = ViewBindings.findChildViewById(view, R.id.pdfLimit);
                                                                                                                                                    if (appCompatTextViewFindChildViewById6 != null) {
                                                                                                                                                        i = R.id.pdfPreview;
                                                                                                                                                        FrameLayout frameLayout6 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.pdfPreview);
                                                                                                                                                        if (frameLayout6 != null) {
                                                                                                                                                            i = R.id.pdfPreviewClose;
                                                                                                                                                            AppCompatImageView appCompatImageViewFindChildViewById7 = ViewBindings.findChildViewById(view, R.id.pdfPreviewClose);
                                                                                                                                                            if (appCompatImageViewFindChildViewById7 != null) {
                                                                                                                                                                i = R.id.photoCount;
                                                                                                                                                                ShapeTextView shapeTextViewFindChildViewById6 = ViewBindings.findChildViewById(view, R.id.photoCount);
                                                                                                                                                                if (shapeTextViewFindChildViewById6 != null) {
                                                                                                                                                                    i = R.id.photoEditor;
                                                                                                                                                                    LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.photoEditor);
                                                                                                                                                                    if (linearLayout5 != null) {
                                                                                                                                                                        i = R.id.photoNext;
                                                                                                                                                                        ShapeTextView shapeTextViewFindChildViewById7 = ViewBindings.findChildViewById(view, R.id.photoNext);
                                                                                                                                                                        if (shapeTextViewFindChildViewById7 != null) {
                                                                                                                                                                            i = R.id.photoStack;
                                                                                                                                                                            LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.photoStack);
                                                                                                                                                                            if (linearLayout6 != null) {
                                                                                                                                                                                i = R.id.photos;
                                                                                                                                                                                RecyclerView recyclerViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.photos);
                                                                                                                                                                                if (recyclerViewFindChildViewById2 != null) {
                                                                                                                                                                                    i = R.id.previewView;
                                                                                                                                                                                    PreviewView previewViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.previewView);
                                                                                                                                                                                    if (previewViewFindChildViewById != null) {
                                                                                                                                                                                        i = R.id.progressText;
                                                                                                                                                                                        AppCompatTextView appCompatTextViewFindChildViewById7 = ViewBindings.findChildViewById(view, R.id.progressText);
                                                                                                                                                                                        if (appCompatTextViewFindChildViewById7 != null) {
                                                                                                                                                                                            i = R.id.purposes;
                                                                                                                                                                                            FlexboxLayout flexboxLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.purposes);
                                                                                                                                                                                            if (flexboxLayoutFindChildViewById != null) {
                                                                                                                                                                                                i = R.id.selectAll;
                                                                                                                                                                                                AppCompatTextView appCompatTextViewFindChildViewById8 = ViewBindings.findChildViewById(view, R.id.selectAll);
                                                                                                                                                                                                if (appCompatTextViewFindChildViewById8 != null) {
                                                                                                                                                                                                    i = R.id.selectedCount;
                                                                                                                                                                                                    AppCompatTextView appCompatTextViewFindChildViewById9 = ViewBindings.findChildViewById(view, R.id.selectedCount);
                                                                                                                                                                                                    if (appCompatTextViewFindChildViewById9 != null) {
                                                                                                                                                                                                        i = R.id.shutter;
                                                                                                                                                                                                        AppCompatImageView appCompatImageViewFindChildViewById8 = ViewBindings.findChildViewById(view, R.id.shutter);
                                                                                                                                                                                                        if (appCompatImageViewFindChildViewById8 != null) {
                                                                                                                                                                                                            i = R.id.stackImage;
                                                                                                                                                                                                            RoundCornerImageView roundCornerImageView = (RoundCornerImageView) ViewBindings.findChildViewById(view, R.id.stackImage);
                                                                                                                                                                                                            if (roundCornerImageView != null) {
                                                                                                                                                                                                                i = R.id.startGenerating;
                                                                                                                                                                                                                ShapeTextView shapeTextViewFindChildViewById8 = ViewBindings.findChildViewById(view, R.id.startGenerating);
                                                                                                                                                                                                                if (shapeTextViewFindChildViewById8 != null) {
                                                                                                                                                                                                                    i = R.id.tutorAlbum;
                                                                                                                                                                                                                    ShapeImageView shapeImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tutorAlbum);
                                                                                                                                                                                                                    if (shapeImageViewFindChildViewById != null) {
                                                                                                                                                                                                                        i = R.id.tutorConfirm;
                                                                                                                                                                                                                        ShapeTextView shapeTextViewFindChildViewById9 = ViewBindings.findChildViewById(view, R.id.tutorConfirm);
                                                                                                                                                                                                                        if (shapeTextViewFindChildViewById9 != null) {
                                                                                                                                                                                                                            i = R.id.tutorCropActions;
                                                                                                                                                                                                                            LinearLayout linearLayout7 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.tutorCropActions);
                                                                                                                                                                                                                            if (linearLayout7 != null) {
                                                                                                                                                                                                                                i = R.id.tutorCropClose;
                                                                                                                                                                                                                                AppCompatImageView appCompatImageViewFindChildViewById9 = ViewBindings.findChildViewById(view, R.id.tutorCropClose);
                                                                                                                                                                                                                                if (appCompatImageViewFindChildViewById9 != null) {
                                                                                                                                                                                                                                    i = R.id.tutorCropHeader;
                                                                                                                                                                                                                                    LinearLayout linearLayout8 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.tutorCropHeader);
                                                                                                                                                                                                                                    if (linearLayout8 != null) {
                                                                                                                                                                                                                                        i = R.id.tutorFlash;
                                                                                                                                                                                                                                        ShapeImageView shapeImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tutorFlash);
                                                                                                                                                                                                                                        if (shapeImageViewFindChildViewById2 != null) {
                                                                                                                                                                                                                                            i = R.id.tutorRetake;
                                                                                                                                                                                                                                            ShapeImageView shapeImageViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.tutorRetake);
                                                                                                                                                                                                                                            if (shapeImageViewFindChildViewById3 != null) {
                                                                                                                                                                                                                                                i = R.id.tutorRotate;
                                                                                                                                                                                                                                                ShapeImageView shapeImageViewFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.tutorRotate);
                                                                                                                                                                                                                                                if (shapeImageViewFindChildViewById4 != null) {
                                                                                                                                                                                                                                                    i = R.id.tutorShutter;
                                                                                                                                                                                                                                                    FrameLayout frameLayout7 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.tutorShutter);
                                                                                                                                                                                                                                                    if (frameLayout7 != null) {
                                                                                                                                                                                                                                                        i = R.id.unknownSheet;
                                                                                                                                                                                                                                                        ShapeLinearLayout shapeLinearLayoutFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.unknownSheet);
                                                                                                                                                                                                                                                        if (shapeLinearLayoutFindChildViewById2 != null) {
                                                                                                                                                                                                                                                            i = R.id.uploadCancel;
                                                                                                                                                                                                                                                            ShapeTextView shapeTextViewFindChildViewById10 = ViewBindings.findChildViewById(view, R.id.uploadCancel);
                                                                                                                                                                                                                                                            if (shapeTextViewFindChildViewById10 != null) {
                                                                                                                                                                                                                                                                i = R.id.uploadError;
                                                                                                                                                                                                                                                                AppCompatTextView appCompatTextViewFindChildViewById10 = ViewBindings.findChildViewById(view, R.id.uploadError);
                                                                                                                                                                                                                                                                if (appCompatTextViewFindChildViewById10 != null) {
                                                                                                                                                                                                                                                                    i = R.id.uploadHint;
                                                                                                                                                                                                                                                                    AppCompatTextView appCompatTextViewFindChildViewById11 = ViewBindings.findChildViewById(view, R.id.uploadHint);
                                                                                                                                                                                                                                                                    if (appCompatTextViewFindChildViewById11 != null) {
                                                                                                                                                                                                                                                                        i = R.id.uploadProgress;
                                                                                                                                                                                                                                                                        ShapeView shapeViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.uploadProgress);
                                                                                                                                                                                                                                                                        if (shapeViewFindChildViewById != null) {
                                                                                                                                                                                                                                                                            i = R.id.uploadRetry;
                                                                                                                                                                                                                                                                            ShapeTextView shapeTextViewFindChildViewById11 = ViewBindings.findChildViewById(view, R.id.uploadRetry);
                                                                                                                                                                                                                                                                            if (shapeTextViewFindChildViewById11 != null) {
                                                                                                                                                                                                                                                                                i = R.id.uploadSheet;
                                                                                                                                                                                                                                                                                ShapeLinearLayout shapeLinearLayoutFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.uploadSheet);
                                                                                                                                                                                                                                                                                if (shapeLinearLayoutFindChildViewById3 != null) {
                                                                                                                                                                                                                                                                                    i = R.id.uploadTrack;
                                                                                                                                                                                                                                                                                    ShapeFrameLayout shapeFrameLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.uploadTrack);
                                                                                                                                                                                                                                                                                    if (shapeFrameLayoutFindChildViewById != null) {
                                                                                                                                                                                                                                                                                        i = R.id.viewSets;
                                                                                                                                                                                                                                                                                        AppCompatTextView appCompatTextViewFindChildViewById12 = ViewBindings.findChildViewById(view, R.id.viewSets);
                                                                                                                                                                                                                                                                                        if (appCompatTextViewFindChildViewById12 != null) {
                                                                                                                                                                                                                                                                                            return new ActivityStudySetCreationBinding(frameLayout5, appCompatImageViewFindChildViewById, shapeTextViewFindChildViewById, appCompatTextViewFindChildViewById, viewFindChildViewById, frameLayout, appCompatImageViewFindChildViewById2, constraintLayoutFindChildViewById, frameLayout2, linearLayout, linearLayout2, shapeTextViewFindChildViewById2, frameLayout3, appCompatTextViewFindChildViewById2, uCropViewFindChildViewById, appCompatImageViewFindChildViewById3, viewFindChildViewById2, linearLayout3, shapeTextViewFindChildViewById3, shapeTextViewFindChildViewById4, frameLayout4, appCompatTextViewFindChildViewById3, shapeLinearLayoutFindChildViewById, guidelineFindChildViewById, guidelineFindChildViewById2, guidelineFindChildViewById3, guidelineFindChildViewById4, appCompatImageViewFindChildViewById4, appCompatTextViewFindChildViewById4, appCompatTextViewFindChildViewById5, frameLayout5, appCompatEditTextFindChildViewById, recyclerViewFindChildViewById, appCompatImageViewFindChildViewById5, shapeTextViewFindChildViewById5, appCompatImageViewFindChildViewById6, linearLayout4, appCompatTextViewFindChildViewById6, frameLayout6, appCompatImageViewFindChildViewById7, shapeTextViewFindChildViewById6, linearLayout5, shapeTextViewFindChildViewById7, linearLayout6, recyclerViewFindChildViewById2, previewViewFindChildViewById, appCompatTextViewFindChildViewById7, flexboxLayoutFindChildViewById, appCompatTextViewFindChildViewById8, appCompatTextViewFindChildViewById9, appCompatImageViewFindChildViewById8, roundCornerImageView, shapeTextViewFindChildViewById8, shapeImageViewFindChildViewById, shapeTextViewFindChildViewById9, linearLayout7, appCompatImageViewFindChildViewById9, linearLayout8, shapeImageViewFindChildViewById2, shapeImageViewFindChildViewById3, shapeImageViewFindChildViewById4, frameLayout7, shapeLinearLayoutFindChildViewById2, shapeTextViewFindChildViewById10, appCompatTextViewFindChildViewById10, appCompatTextViewFindChildViewById11, shapeViewFindChildViewById, shapeTextViewFindChildViewById11, shapeLinearLayoutFindChildViewById3, shapeFrameLayoutFindChildViewById, appCompatTextViewFindChildViewById12);
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityStudySetCreationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityStudySetCreationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_study_set_creation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public FrameLayout getRoot() {
        return this.a;
    }
}
