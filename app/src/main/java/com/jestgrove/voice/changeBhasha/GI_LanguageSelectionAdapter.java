package com.jestgrove.voice.changeBhasha;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.jestgrove.voice.R;

import java.util.List;

public class GI_LanguageSelectionAdapter extends RecyclerView.Adapter<GI_LanguageSelectionAdapter.ImageViewHolder> {

    List<GI_Language> languageList;
    Context context;
    String lanCode;
    String lanName;

    public GI_LanguageSelectionAdapter(Context context, List<GI_Language> list, String str) {
        this.context = context;
        this.languageList = list;
        this.lanCode = str;
    }

    @NonNull
    @Override
    public ImageViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ImageViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_language_select, viewGroup, false));
    }

    @Override
    public void onBindViewHolder(ImageViewHolder imageViewHolder, int i) {
        GI_Language language = this.languageList.get(i);
        imageViewHolder.imgLanguage.setImageResource(language.getLanguageResourceId());
        imageViewHolder.txtLanguageName.setText(language.getLanguageName());

        imageViewHolder.radioSelected.setChecked(language.isSelected());
        if (this.lanCode.equals("ar")) {
            ((LinearLayout.LayoutParams) imageViewHolder.radioSelected.getLayoutParams()).rightMargin = 0;
            ((LinearLayout.LayoutParams) imageViewHolder.radioSelected.getLayoutParams()).leftMargin = (int) this.context.getResources().getDimension(R.dimen._minus12sdp);
            imageViewHolder.radioSelected.requestLayout();
        }
    }

    @Override
    public int getItemCount() {
        List<GI_Language> list = this.languageList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public GI_Language getSelectedItem() {
        List<GI_Language> list = this.languageList;
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (GI_Language language : this.languageList) {
            if (language.isSelected()) {
                return language;
            }
        }
        return null;
    }

    public class ImageViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private final ImageView imgLanguage;
        private final RadioButton radioSelected;
        private final TextView txtLanguageName;

        public ImageViewHolder(View view) {
            super(view);
            this.imgLanguage = view.findViewById(R.id.imgLanguage);
            this.txtLanguageName = view.findViewById(R.id.txtLanguageName);
            this.radioSelected = view.findViewById(R.id.radioSelected);
            view.setOnClickListener(this);
        }

        @SuppressLint("NotifyDataSetChanged")
        @Override
        public void onClick(View view) {
            for (GI_Language language : GI_LanguageSelectionAdapter.this.languageList) {
                language.setSelected(false);
            }
            GI_LanguageSelectionAdapter.this.languageList.get(getAdapterPosition()).setSelected(true);

            lanName = GI_LanguageSelectionAdapter.this.languageList.get(getAdapterPosition()).getLanguageName();
            GI_LanguageSelectionAdapter.this.notifyDataSetChanged();
        }
    }
}
