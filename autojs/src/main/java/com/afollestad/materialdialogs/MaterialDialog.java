package com.afollestad.materialdialogs;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AlertDialog;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.Collection;

public class MaterialDialog extends android.app.Dialog {

    protected AlertDialog mAlertDialog;
    protected Builder mBuilder;

    protected MaterialDialog(Builder builder) {
        super(builder.getContext());
        mBuilder = builder;
    }

    @Override
    public void show() {
        if (mAlertDialog != null) {
            mAlertDialog.show();
        }
    }

    @Override
    public void dismiss() {
        if (mAlertDialog != null) {
            mAlertDialog.dismiss();
        } else {
            super.dismiss();
        }
    }

    public View getCustomView() {
        return mBuilder.customView;
    }

    @Override
    public android.view.Window getWindow() {
        return mAlertDialog != null ? mAlertDialog.getWindow() : null;
    }

    public EditText getInputEditText() {
        return null;
    }

    @Override
    public View findViewById(int id) {
        if (mAlertDialog != null) {
            return mAlertDialog.findViewById(id);
        }
        return super.findViewById(id);
    }

    @Override
    public boolean isShowing() {
        if (mAlertDialog != null) return mAlertDialog.isShowing();
        return super.isShowing();
    }

    public void setActionButton(DialogAction which, CharSequence title) {
        if (mAlertDialog != null) {
            int buttonId;
            switch(which) {
                case POSITIVE: buttonId = DialogInterface.BUTTON_POSITIVE; break;
                case NEGATIVE: buttonId = DialogInterface.BUTTON_NEGATIVE; break;
                case NEUTRAL: buttonId = DialogInterface.BUTTON_NEUTRAL; break;
                default: return;
            }
            if (mAlertDialog.getButton(buttonId) != null) {
                mAlertDialog.getButton(buttonId).setText(title);
            }
        }
    }
    
    public void setActionButton(DialogAction which, int titleRes) {
        setActionButton(which, mBuilder.context.getString(titleRes));
    }
    
    public Builder getBuilder() {
        return mBuilder;
    }

    // --- Polyfill proxy methods for JsDialog ---
    public void setTypeface(TextView target, android.graphics.Typeface t) {}
    public Object getTag() { return null; }
    public boolean onItemSelected(MaterialDialog dialog, View view, int position, CharSequence text, boolean longPress) { return false; }
    public androidx.recyclerview.widget.RecyclerView getRecyclerView() { return null; }
    public boolean isPromptCheckBoxChecked() { return false; }
    public void setPromptCheckBoxChecked(boolean checked) {}
    public void onClick(View v) {}
    public com.afollestad.materialdialogs.internal.MDButton getActionButton(@NonNull DialogAction which) { return null; }
    public View getView() { return mAlertDialog != null ? mAlertDialog.getWindow().getDecorView() : null; }
    public TextView getTitleView() { return null; }
    public android.widget.ImageView getIconView() { return null; }
    public TextView getContentView() { return null; }
    public boolean hasActionButtons() { return true; }
    public int numberOfActionButtons() { return 1; }
    public void setTitle(@NonNull CharSequence newTitle) { if(mAlertDialog!=null) mAlertDialog.setTitle(newTitle); }
    public void setTitle(int newTitleRes) { if(mAlertDialog!=null) mAlertDialog.setTitle(newTitleRes); }
    public void setTitle(int newTitleRes, @Nullable Object... formatArgs) { if(mAlertDialog!=null) mAlertDialog.setTitle(mBuilder.getContext().getString(newTitleRes, formatArgs)); }
    public void setIcon(int resId) { if(mAlertDialog!=null) mAlertDialog.setIcon(resId); }
    public void setIcon(android.graphics.drawable.Drawable d) { if(mAlertDialog!=null) mAlertDialog.setIcon(d); }
    public void setIconAttribute(int attrId) {}
    public void setContent(CharSequence newContent) { if(mAlertDialog!=null) mAlertDialog.setMessage(newContent); }
    public void setContent(int newContentRes) { if(mAlertDialog!=null) mAlertDialog.setMessage(mBuilder.getContext().getString(newContentRes)); }
    public void setContent(int newContentRes, @Nullable Object... formatArgs) { if(mAlertDialog!=null) mAlertDialog.setMessage(mBuilder.getContext().getString(newContentRes, formatArgs)); }
    public void setMessage(CharSequence message) { if(mAlertDialog!=null) mAlertDialog.setMessage(message); }
    public java.util.ArrayList<CharSequence> getItems() { return null; }
    public void setItems(CharSequence... items) {}
    public void notifyItemInserted(int index) {}
    public void notifyItemChanged(int index) {}
    public void notifyItemsChanged() {}
    public int getCurrentProgress() { return 0; }
    public android.widget.ProgressBar getProgressBar() { return null; }
    public void incrementProgress(int by) {}
    public void setProgress(int progress) {}
    public void setMaxProgress(int max) {}
    public boolean isIndeterminateProgress() { return false; }
    public int getMaxProgress() { return 0; }
    public void setProgressPercentFormat(java.text.NumberFormat format) {}
    public void setProgressNumberFormat(String format) {}
    public boolean isCancelled() { return false; }
    public int getSelectedIndex() { return -1; }
    public Integer[] getSelectedIndices() { return null; }
    public void setSelectedIndex(int index) {}
    public void setSelectedIndices(@NonNull Integer[] indices) {}
    public void clearSelectedIndices() {}
    public void clearSelectedIndices(boolean sendCallback) {}
    public void selectAllIndices() {}
    public void selectAllIndices(boolean sendCallback) {}
    public void onShow(DialogInterface dialog) {}
    public void setOnShowListener(DialogInterface.OnShowListener listener) {}
    public void setContentView(int layoutResID) {}
    public void setContentView(@NonNull View view) {}
    public void setContentView(@NonNull View view, android.view.ViewGroup.LayoutParams params) {}
    public android.app.ActionBar getActionBar() { return null; }
    public void create() { if(mAlertDialog!=null) mAlertDialog.create(); }
    public void hide() { if(mAlertDialog!=null) mAlertDialog.hide(); }
    public android.os.Bundle onSaveInstanceState() { return mAlertDialog!=null?mAlertDialog.onSaveInstanceState():new android.os.Bundle(); }
    public void onRestoreInstanceState(@NonNull android.os.Bundle savedInstanceState) { if(mAlertDialog!=null) mAlertDialog.onRestoreInstanceState(savedInstanceState); }
    public View getCurrentFocus() { return mAlertDialog!=null?mAlertDialog.getCurrentFocus():null; }
    public void addContentView(@NonNull View view, @Nullable android.view.ViewGroup.LayoutParams params) {}
    public boolean onKeyDown(int keyCode, @NonNull android.view.KeyEvent event) { return mAlertDialog!=null&&mAlertDialog.onKeyDown(keyCode,event); }
    public boolean onKeyLongPress(int keyCode, @NonNull android.view.KeyEvent event) { return mAlertDialog!=null&&mAlertDialog.onKeyLongPress(keyCode,event); }
    public boolean onKeyUp(int keyCode, @NonNull android.view.KeyEvent event) { return mAlertDialog!=null&&mAlertDialog.onKeyUp(keyCode,event); }
    public boolean onKeyMultiple(int keyCode, int repeatCount, @NonNull android.view.KeyEvent event) { return mAlertDialog!=null&&mAlertDialog.onKeyMultiple(keyCode,repeatCount,event); }
    public void onBackPressed() { if(mAlertDialog!=null) mAlertDialog.onBackPressed(); }
    public boolean onKeyShortcut(int keyCode, @NonNull android.view.KeyEvent event) { return mAlertDialog!=null&&mAlertDialog.onKeyShortcut(keyCode,event); }
    public boolean onTouchEvent(@NonNull android.view.MotionEvent event) { return mAlertDialog!=null&&mAlertDialog.onTouchEvent(event); }
    public boolean onTrackballEvent(@NonNull android.view.MotionEvent event) { return mAlertDialog!=null&&mAlertDialog.onTrackballEvent(event); }
    public boolean onGenericMotionEvent(@NonNull android.view.MotionEvent event) { return mAlertDialog!=null&&mAlertDialog.onGenericMotionEvent(event); }
    public void onWindowAttributesChanged(android.view.WindowManager.LayoutParams params) { if(mAlertDialog!=null) mAlertDialog.onWindowAttributesChanged(params); }
    public void onContentChanged() { if(mAlertDialog!=null) mAlertDialog.onContentChanged(); }
    public void onWindowFocusChanged(boolean hasFocus) { if(mAlertDialog!=null) mAlertDialog.onWindowFocusChanged(hasFocus); }
    public void onAttachedToWindow() { if(mAlertDialog!=null) mAlertDialog.onAttachedToWindow(); }
    public void onDetachedFromWindow() { if(mAlertDialog!=null) mAlertDialog.onDetachedFromWindow(); }
    public boolean dispatchKeyEvent(@NonNull android.view.KeyEvent event) { return mAlertDialog!=null&&mAlertDialog.dispatchKeyEvent(event); }
    public boolean dispatchKeyShortcutEvent(@NonNull android.view.KeyEvent event) { return mAlertDialog!=null&&mAlertDialog.dispatchKeyShortcutEvent(event); }
    public boolean dispatchTouchEvent(@NonNull android.view.MotionEvent ev) { return mAlertDialog!=null&&mAlertDialog.dispatchTouchEvent(ev); }
    public boolean dispatchTrackballEvent(@NonNull android.view.MotionEvent ev) { return mAlertDialog!=null&&mAlertDialog.dispatchTrackballEvent(ev); }
    public boolean dispatchGenericMotionEvent(@NonNull android.view.MotionEvent ev) { return mAlertDialog!=null&&mAlertDialog.dispatchGenericMotionEvent(ev); }
    public boolean dispatchPopulateAccessibilityEvent(@NonNull android.view.accessibility.AccessibilityEvent event) { return mAlertDialog!=null&&mAlertDialog.dispatchPopulateAccessibilityEvent(event); }
    public View onCreatePanelView(int featureId) { return null; }
    public boolean onCreatePanelMenu(int featureId, @NonNull android.view.Menu menu) { return false; }
    public boolean onPreparePanel(int featureId, View view, android.view.Menu menu) { return false; }
    public boolean onMenuOpened(int featureId, android.view.Menu menu) { return false; }
    public boolean onMenuItemSelected(int featureId, android.view.MenuItem item) { return false; }
    public void onPanelClosed(int featureId, android.view.Menu menu) {}
    public boolean onCreateOptionsMenu(@NonNull android.view.Menu menu) { return false; }
    public boolean onPrepareOptionsMenu(@NonNull android.view.Menu menu) { return false; }
    public boolean onOptionsItemSelected(@NonNull android.view.MenuItem item) { return false; }
    public void onOptionsMenuClosed(@NonNull android.view.Menu menu) {}
    public void openOptionsMenu() {}
    public void closeOptionsMenu() {}
    public void invalidateOptionsMenu() {}
    public void onCreateContextMenu(android.view.ContextMenu menu, View v, android.view.ContextMenu.ContextMenuInfo menuInfo) {}
    public void registerForContextMenu(@NonNull View view) {}
    public void unregisterForContextMenu(@NonNull View view) {}
    public void openContextMenu(@NonNull View view) {}
    public boolean onContextItemSelected(@NonNull android.view.MenuItem item) { return false; }
    public void onContextMenuClosed(@NonNull android.view.Menu menu) {}
    public boolean onSearchRequested(@NonNull android.view.SearchEvent searchEvent) { return false; }
    public boolean onSearchRequested() { return false; }
    public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback) { return null; }
    public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback, int type) { return null; }
    public void onActionModeStarted(android.view.ActionMode mode) {}
    public void onActionModeFinished(android.view.ActionMode mode) {}
    public void takeKeyEvents(boolean get) {}
    public android.view.LayoutInflater getLayoutInflater() { return mBuilder.getContext()!=null?android.view.LayoutInflater.from(mBuilder.getContext()):null; }
    public void setCancelable(boolean flag) { if(mAlertDialog!=null) mAlertDialog.setCancelable(flag); }
    public void setCanceledOnTouchOutside(boolean cancel) { if(mAlertDialog!=null) mAlertDialog.setCanceledOnTouchOutside(cancel); }
    public void cancel() { if(mAlertDialog!=null) mAlertDialog.cancel(); }
    public void setOnCancelListener(@Nullable DialogInterface.OnCancelListener listener) { if(mAlertDialog!=null) mAlertDialog.setOnCancelListener(listener); }
    public void setCancelMessage(@Nullable android.os.Message msg) { if(mAlertDialog!=null) mAlertDialog.setCancelMessage(msg); }
    public void setOnDismissListener(@Nullable DialogInterface.OnDismissListener listener) { if(mAlertDialog!=null) mAlertDialog.setOnDismissListener(listener); }
    public void setDismissMessage(@Nullable android.os.Message msg) { if(mAlertDialog!=null) mAlertDialog.setDismissMessage(msg); }
    public void setOnKeyListener(@Nullable DialogInterface.OnKeyListener onKeyListener) { if(mAlertDialog!=null) mAlertDialog.setOnKeyListener(onKeyListener); }
    public void onProvideKeyboardShortcuts(java.util.List<android.view.KeyboardShortcutGroup> data, @Nullable android.view.Menu menu, int deviceId) {}

    public interface SingleButtonCallback {
        void onClick(@NonNull MaterialDialog dialog, @NonNull DialogAction which);
    }
    public interface InputCallback {
        void onInput(@NonNull MaterialDialog dialog, CharSequence input);
    }
    public interface ListCallback {
        void onSelection(MaterialDialog dialog, View itemView, int position, CharSequence text);
    }
    public interface ListCallbackSingleChoice {
        boolean onSelection(MaterialDialog dialog, View itemView, int which, CharSequence text);
    }
    public interface ListCallbackMultiChoice {
        boolean onSelection(MaterialDialog dialog, Integer[] which, CharSequence[] text);
    }

    public static class Builder {
        protected final Context context;
        protected CharSequence title;
        protected CharSequence content;
        protected CharSequence positiveText;
        protected CharSequence negativeText;
        protected CharSequence neutralText;
        protected SingleButtonCallback onPositive;
        protected SingleButtonCallback onNegative;
        protected SingleButtonCallback onNeutral;
        protected SingleButtonCallback onAny;
        protected DialogInterface.OnDismissListener dismissListener;
        protected DialogInterface.OnCancelListener cancelListener;
        protected DialogInterface.OnShowListener showListener;
        protected View customView;
        protected boolean cancelable = true;
        protected boolean autoDismiss = true;

        protected Collection<CharSequence> items;
        protected CharSequence[] itemsArray;
        protected ListCallback itemsCallback;
        protected ListCallbackMultiChoice itemsCallbackMultiChoice;
        protected ListCallbackSingleChoice itemsCallbackSingleChoice;
        protected Integer[] selectedIndices;
        protected int selectedIndex = -1;
        
        protected InputCallback inputCallback;
        protected CharSequence inputHint;
        protected CharSequence inputPrefill;
        protected boolean inputAllowEmpty;

        public Builder(@NonNull Context context) {
            this.context = context;
        }

        public Context getContext() { return context; }

        public Builder title(@StringRes int titleRes) { this.title = context.getString(titleRes); return this; }
        public Builder title(CharSequence title) { this.title = title; return this; }
        public Builder content(@StringRes int contentRes) { this.content = context.getString(contentRes); return this; }
        public Builder content(CharSequence content) { this.content = content; return this; }
        public Builder positiveText(@StringRes int postiveRes) { this.positiveText = context.getString(postiveRes); return this; }
        public Builder positiveText(CharSequence message) { this.positiveText = message; return this; }
        public Builder negativeText(@StringRes int negativeRes) { this.negativeText = context.getString(negativeRes); return this; }
        public Builder negativeText(CharSequence message) { this.negativeText = message; return this; }
        public Builder neutralText(@StringRes int neutralRes) { this.neutralText = context.getString(neutralRes); return this; }
        public Builder neutralText(CharSequence message) { this.neutralText = message; return this; }
        public Builder onPositive(SingleButtonCallback callback) { this.onPositive = callback; return this; }
        public Builder onNegative(SingleButtonCallback callback) { this.onNegative = callback; return this; }
        public Builder onNeutral(SingleButtonCallback callback) { this.onNeutral = callback; return this; }
        public Builder onAny(SingleButtonCallback callback) { this.onAny = callback; return this; }
        
        public Builder autoDismiss(boolean dismiss) { this.autoDismiss = dismiss; return this; }
        public Builder cancelable(boolean cancelable) { this.cancelable = cancelable; return this; }
        public Builder canceledOnTouchOutside(boolean canceledOnTouchOutside) { this.cancelable = canceledOnTouchOutside; return this; }

        public Builder dismissListener(DialogInterface.OnDismissListener listener) { this.dismissListener = listener; return this; }
        public Builder cancelListener(DialogInterface.OnCancelListener listener) { this.cancelListener = listener; return this; }
        public Builder showListener(DialogInterface.OnShowListener listener) { this.showListener = listener; return this; }

        public Builder customView(View view, boolean wrapInScrollView) { this.customView = view; return this; }
        public Builder customView(int layoutRes, boolean wrapInScrollView) { 
            this.customView = LayoutInflater.from(context).inflate(layoutRes, null); 
            return this; 
        }

        public Builder items(Collection items) { this.items = items; return this; }
        public Builder items(CharSequence... items) { this.itemsArray = items; return this; }
        public Builder items(@StringRes int itemsRes) { this.itemsArray = context.getResources().getStringArray(itemsRes); return this; }
        public Builder itemsCallback(ListCallback callback) { this.itemsCallback = callback; return this; }
        public Builder itemsCallbackMultiChoice(Integer[] selectedIndices, ListCallbackMultiChoice callback) { 
            this.selectedIndices = selectedIndices;
            this.itemsCallbackMultiChoice = callback; 
            return this; 
        }
        public Builder itemsCallbackSingleChoice(int selectedIndex, ListCallbackSingleChoice callback) { 
            this.selectedIndex = selectedIndex;
            this.itemsCallbackSingleChoice = callback; 
            return this; 
        }

        public Builder input(CharSequence hint, CharSequence prefill, boolean allowEmptyInput, InputCallback callback) { 
            this.inputHint = hint;
            this.inputPrefill = prefill;
            this.inputAllowEmpty = allowEmptyInput;
            this.inputCallback = callback;
            return this; 
        }
        public Builder input(CharSequence hint, CharSequence prefill, InputCallback callback) {
            return input(hint, prefill, true, callback);
        }
        public Builder input(@StringRes int hint, @StringRes int prefill, boolean allowEmptyInput, InputCallback callback) {
            return input(hint == 0 ? null : context.getString(hint), prefill == 0 ? null : context.getString(prefill), allowEmptyInput, callback);
        }
        public Builder inputType(int type) { return this; }
        
        public Builder positiveColor(int color) { return this; }
        public Builder negativeColor(int color) { return this; }
        public Builder neutralColor(int color) { return this; }
        public Builder titleColor(int color) { return this; }
        public Builder contentColor(int color) { return this; }
        public Builder backgroundColor(int color) { return this; }
        public Builder widgetColor(int color) { return this; }
        public Builder theme(Theme theme) { return this; }
        public Builder checkBoxPrompt(CharSequence prompt, boolean initiallyChecked, android.widget.CompoundButton.OnCheckedChangeListener listener) { return this; }
        public Builder alwaysCallMultiChoiceCallback() { return this; }
        public Builder alwaysCallSingleChoiceCallback() { return this; }
        public Builder progress(boolean indeterminate, int max) { return this; }
        public Builder progressIndeterminateStyle(boolean horizontal) { return this; }

        public MaterialDialog build() {
            final MaterialDialog md = new MaterialDialog(this);
            MaterialAlertDialogBuilder builder = new MaterialAlertDialogBuilder(context);
            if (title != null) builder.setTitle(title);
            if (content != null) builder.setMessage(content);
            if (customView != null) builder.setView(customView);
            
            if (positiveText != null || onPositive != null) {
                builder.setPositiveButton(positiveText != null ? positiveText : "OK", (dialog, which) -> {
                    if (onPositive != null) onPositive.onClick(md, DialogAction.POSITIVE);
                    if (onAny != null) onAny.onClick(md, DialogAction.POSITIVE);
                });
            }
            if (negativeText != null || onNegative != null) {
                builder.setNegativeButton(negativeText != null ? negativeText : "Cancel", (dialog, which) -> {
                    if (onNegative != null) onNegative.onClick(md, DialogAction.NEGATIVE);
                    if (onAny != null) onAny.onClick(md, DialogAction.NEGATIVE);
                });
            }
            if (neutralText != null || onNeutral != null) {
                builder.setNeutralButton(neutralText != null ? neutralText : "Wait", (dialog, which) -> {
                    if (onNeutral != null) onNeutral.onClick(md, DialogAction.NEUTRAL);
                    if (onAny != null) onAny.onClick(md, DialogAction.NEUTRAL);
                });
            }
            if (dismissListener != null) builder.setOnDismissListener(dismissListener);
            if (cancelListener != null) builder.setOnCancelListener(cancelListener);
            builder.setCancelable(cancelable);

            CharSequence[] finalItems = itemsArray != null ? itemsArray : (items != null ? items.toArray(new CharSequence[0]) : null);

            if (finalItems != null) {
                if (itemsCallbackSingleChoice != null) {
                    builder.setSingleChoiceItems(finalItems, selectedIndex, (dialog, which) -> {
                        itemsCallbackSingleChoice.onSelection(md, null, which, finalItems[which]);
                        if (autoDismiss) dialog.dismiss();
                    });
                } else if (itemsCallbackMultiChoice != null) {
                    boolean[] checkedItems = new boolean[finalItems.length];
                    if (selectedIndices != null) {
                        for (int i : selectedIndices) {
                            if (i >= 0 && i < checkedItems.length) checkedItems[i] = true;
                        }
                    }
                    builder.setMultiChoiceItems(finalItems, checkedItems, (dialog, which, isChecked) -> {
                        // Keep track of check interactions and maybe notify
                    });
                    // For multichoice, we often notify on positive button later
                } else if (itemsCallback != null) {
                    builder.setItems(finalItems, (dialog, which) -> {
                        itemsCallback.onSelection(md, null, which, finalItems[which]);
                    });
                }
            }

            md.mAlertDialog = builder.create();
            if (showListener != null) md.mAlertDialog.setOnShowListener(showListener);
            return md;
        }

        public MaterialDialog show() {
            MaterialDialog dialog = build();
            dialog.show();
            return dialog;
        }
    }
}
