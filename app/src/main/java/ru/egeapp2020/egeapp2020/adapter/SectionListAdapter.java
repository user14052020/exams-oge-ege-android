package ru.egeapp2020.egeapp2020.adapter;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

import ru.egeapp2020.egeapp2020.R;
import ru.egeapp2020.egeapp2020.model.SectionHeaderItem;
import ru.egeapp2020.egeapp2020.model.Item;
import ru.egeapp2020.egeapp2020.model.SectionItem;

public class SectionListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;
    private List<Item> items;
    private Context context;

    private final SectionListAdapter.OnItemClick mOnItemClick;

    public interface OnItemClick {
        void onItemClick(@NonNull Item item);
    }



    private final View.OnClickListener mInternalListener = new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            Item item = (Item) view.getTag();
            mOnItemClick.onItemClick(item);
        }
    };

    public SectionListAdapter(List<Item> items, Context context, SectionListAdapter.OnItemClick mOnItemClick) {
        this.items = items;
        this.context = context;
        this.mOnItemClick = mOnItemClick;
    }

    public void changeDataSet(@NonNull List<Item> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
        notifyItemChanged(1);
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (viewType == TYPE_HEADER) {
            View layoutView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_section_header, parent, false);
            return new SectionHeaderViewHolder(layoutView);
        } else if (viewType == TYPE_ITEM) {
            View layoutView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_section, parent, false);
            return new SectionViewHolder(layoutView);
        }
        throw new RuntimeException("No match for " + viewType + ".");
    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Item mObject = items.get(position);
        if(holder instanceof SectionHeaderViewHolder){
            SectionHeaderItem item = (SectionHeaderItem) mObject;
            ((SectionHeaderViewHolder) holder).tvTitle.setText(item.getTitle());
        }else if(holder instanceof SectionViewHolder){
            SectionItem item = (SectionItem) mObject;
            ((SectionViewHolder) holder).tvTitle.setText(item.getTitle());
            if (item.isShowCounter()){
                ((SectionViewHolder) holder).tvCounter.setVisibility(View.VISIBLE);
            } else {
                ((SectionViewHolder) holder).tvCounter.setVisibility(View.GONE);
            }

            if ((item.getType() == 0 || item.getType() == 1) && item.getGroup() == 0) {
                ((SectionViewHolder) holder).ivFlag.setVisibility(View.GONE);
                String text = "<font color=#49ABBD>"+String.valueOf(item.getCounter())+"</font> <font color=#8E8E93> / 19</font>";
                ((SectionViewHolder) holder).tvCounter.setText(Html.fromHtml(text));
            } else if ((item.getType() == 0 || item.getType() == 1) && item.getGroup() == 1) {
                ((SectionViewHolder) holder).ivFlag.setVisibility(View.GONE);
                String text = "<font color=#49ABBD>"+String.valueOf(item.getCounter())+"</font> <font color=#8E8E93> / 20</font>";
                ((SectionViewHolder) holder).tvCounter.setText(Html.fromHtml(text));
            } else if (item.getType() == 2){
                ((SectionViewHolder) holder).ivFlag.setVisibility(View.VISIBLE);
                ((SectionViewHolder) holder).ivFlag.setImageDrawable(context.getResources().getDrawable(R.drawable.icon_star));
                ((SectionViewHolder) holder).tvCounter.setText(String.valueOf(item.getCounter()));
            } else  if (item.getType() == 3){
                ((SectionViewHolder) holder).ivFlag.setVisibility(View.VISIBLE);
                ((SectionViewHolder) holder).ivFlag.setImageDrawable(context.getResources().getDrawable(R.drawable.icon_warning));
                ((SectionViewHolder) holder).tvCounter.setText(String.valueOf(item.getCounter()));
            } else if (item.getType() == 4) {
                ((SectionViewHolder) holder).ivFlag.setVisibility(View.GONE);
            } else if (item.getType() == 5) {
                ((SectionViewHolder) holder).ivFlag.setVisibility(View.GONE);
            }


        }
        holder.itemView.setTag(mObject);
        holder.itemView.setOnClickListener(mInternalListener);
    }

    private Item getItem(int position) {
        return items.get(position);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    @Override
    public int getItemViewType(int position) {
        if (getItem(position).isHeader())
            return TYPE_HEADER;
        return TYPE_ITEM;
    }

    public static class SectionHeaderViewHolder extends RecyclerView.ViewHolder {

        public TextView tvTitle;

        public SectionHeaderViewHolder(View itemView) {
            super(itemView);
            tvTitle = (TextView) itemView.findViewById(R.id.tvTitle);
        }
    }

    public static class SectionViewHolder extends RecyclerView.ViewHolder {

//        public CardView cardView;
        public TextView tvTitle, tvCounter;
        public ImageView ivFlag, ivChevron;

        public SectionViewHolder(View itemView) {
            super(itemView);
//            cardView = (CardView) itemView.findViewById(R.id.cardView);
            tvTitle = (TextView) itemView.findViewById(R.id.tvTitle);
            tvCounter = (TextView) itemView.findViewById(R.id.tvCounter);
            ivFlag = (ImageView) itemView.findViewById(R.id.ivFlag);
            ivChevron = (ImageView) itemView.findViewById(R.id.ivChevron);
        }
    }

}