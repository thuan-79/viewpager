package com.example.viewpager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ItemViewHolder> {

    private List<Item> list;
    private int layoutType;

    public ItemAdapter(List<Item> list, int layoutType) {
        this.list = list;
        this.layoutType = layoutType;
    }

    public static class ItemViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView txt;
        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.itemImg);
            txt = itemView.findViewById(R.id.itemTxt);
        }
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_recycler, parent, false);
        return new ItemViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        Item item = list.get(position);
        holder.txt.setText(item.getTitle());
        if(layoutType == 0){ // Linear
            TextView desc = holder.itemView.findViewById(R.id.itemDescription);
            desc.setText(item.getDescription());
        }
        holder.img.setImageResource(item.getImageRes());
        holder.itemView.setBackgroundColor(item.getBgColor());

        if(layoutType == 2){
            ViewGroup.LayoutParams params = holder.img.getLayoutParams();
            params.height = item.getHeight();
            holder.img.setLayoutParams(params);
        }
    }


    @Override
    public int getItemCount() {
        return list.size();
    }
}
