package ru.egeapp2020.egeapp2020.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;

import java.util.List;

import ru.egeapp2020.egeapp2020.R;
import ru.egeapp2020.egeapp2020.Utility;
import ru.egeapp2020.egeapp2020.activity.StatisticsActivity;
import ru.egeapp2020.egeapp2020.activity.TaskActivity;
import ru.egeapp2020.egeapp2020.activity.fragment.PageFragment;
import ru.egeapp2020.egeapp2020.model.Item;
import ru.egeapp2020.egeapp2020.model.StatisticsHeaderItem;
import ru.egeapp2020.egeapp2020.model.StatisticsItem;

public class StatisticsListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;
    private List<Item> items;
    private Context context;
    Bitmap bm;
    private final StatisticsListAdapter.OnItemClick mOnItemClick;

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

    public StatisticsListAdapter(List<Item> items, Context context, StatisticsListAdapter.OnItemClick mOnItemClick) {
        this.items = items;
        this.context = context;
        this.mOnItemClick = mOnItemClick;
    }


    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (viewType == TYPE_HEADER) {
            View layoutView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_statistics_header, parent, false);
            return new StatisticsHeaderViewHolder(layoutView);
        } else if (viewType == TYPE_ITEM) {
            View layoutView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_statistics, parent, false);
            return new StatisticsViewHolder(layoutView);
        }
        throw new RuntimeException("No match for " + viewType + ".");
    }



    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Item mObject = items.get(position);
        if(holder instanceof StatisticsHeaderViewHolder){
            StatisticsHeaderItem item = (StatisticsHeaderItem) mObject;
            ((StatisticsHeaderViewHolder) holder).tvTitle.setText(item.getTitle());
            ((StatisticsHeaderViewHolder) holder).tvTimer.setText(item.getTime());
            ((StatisticsHeaderViewHolder) holder).tvCorrect.setText(item.getCorrectAnswer());
        }else if(holder instanceof StatisticsViewHolder){
            StatisticsItem item = (StatisticsItem) mObject;
            ((StatisticsViewHolder) holder).tvTitle.setText(context.getResources().getString(R.string.title_task).toUpperCase() + " " + String.valueOf(item.getNumber()+1));
            if(item.getStatus() == 0){
                ((StatisticsViewHolder) holder).rlAnswer.setBackgroundColor(context.getResources().getColor(R.color.bg_correct));
                ((StatisticsViewHolder) holder).ivAnswer.setImageDrawable(context.getResources().getDrawable(R.drawable.icon_correct_answer));
                ((StatisticsViewHolder) holder).tvStatus.setText(context.getResources().getString(R.string.title_correct));
                ((StatisticsViewHolder) holder).llYourAnswer.setVisibility(View.VISIBLE);
            } else if (item.getStatus() == 1) {
                ((StatisticsViewHolder) holder).rlAnswer.setBackgroundColor(context.getResources().getColor(R.color.bg_incorrect));
                ((StatisticsViewHolder) holder).ivAnswer.setImageDrawable(context.getResources().getDrawable(R.drawable.icon_incorrect_answer));
                ((StatisticsViewHolder) holder).tvStatus.setText(context.getResources().getString(R.string.title_incorrect));
                ((StatisticsViewHolder) holder).llYourAnswer.setVisibility(View.VISIBLE);
            } else {
                ((StatisticsViewHolder) holder).rlAnswer.setBackgroundColor(context.getResources().getColor(R.color.bg_neutral));
                ((StatisticsViewHolder) holder).ivAnswer.setImageDrawable(context.getResources().getDrawable(R.drawable.icon_neutral_answer));
                ((StatisticsViewHolder) holder).tvStatus.setVisibility(View.GONE);
                ((StatisticsViewHolder) holder).llYourAnswer.setVisibility(View.GONE);
            }

            String yourAnswer = context.getResources().getString(R.string.title_no_answer);
            if (item.getYourAnswer() != null){
                yourAnswer = String.valueOf(item.getYourAnswer());
            }



            ((StatisticsViewHolder) holder).tvYourAnswer.setText(context.getResources().getString(R.string.title_your_answer) + " " + yourAnswer.replace(",", "."));

            String correctAnswer = "";
            ((StatisticsViewHolder) holder).tvCorrectAnswer.setText(context.getResources().getString(R.string.title_correct_answer) + " " + correctAnswer);

            if(item.getAnswer0()!=null && !item.getAnswer0().isEmpty()){
                ((StatisticsViewHolder) holder).ivCorrectAnswer.setVisibility(View.VISIBLE);
                String png = item.getAnswer0().replace("data:image/png;base64,", "");
                byte[] decodedString = Base64.decode(png, Base64.NO_WRAP);
                if(decodedString!=null && decodedString.length !=0) {

//                    final BitmapFactory.Options options = new BitmapFactory.Options();
//
//                    options.inPreferredConfig = Bitmap.Config.RGB_565;
//                    options.inJustDecodeBounds = false;
//                    Bitmap bm = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
//                    bm = Utility.scaleDown(bm, 2500, true);
//                    Log.d("log", String.format("Required size = %s, bitmap size = %sx%s, byteCount = %s",
//                            0, bm.getWidth(), bm.getHeight(), bm.getByteCount()));
//
//                    ((StatisticsActivity) context).bitmaps.add(bm);
//                    ((StatisticsActivity) context).imageViews.add( ((StatisticsViewHolder) holder).ivCorrectAnswer);
//                    ((StatisticsViewHolder) holder).ivCorrectAnswer.setImageBitmap(bm);

                    Glide.with(context)
                            .asBitmap()
                            .load(decodedString)
                            .apply(new RequestOptions().override(2500))
                            .into(   ((StatisticsViewHolder) holder).ivCorrectAnswer);



                }
                ((StatisticsViewHolder) holder).tvVideoAnswer.setText("Решение");
                png = "";
                decodedString = null;
            } else {
                ((StatisticsViewHolder) holder).ivCorrectAnswer.setVisibility(View.GONE);

                if (item.getCorrectAnswer().length == 1) {
                    correctAnswer = item.getCorrectAnswer()[0];
                } else {
                    for (String s : item.getCorrectAnswer()) {
                        correctAnswer = TextUtils.join("; ", item.getCorrectAnswer());
                    }
                }
                ((StatisticsViewHolder) holder).tvVideoAnswer.setText("Видеорешение");
                ((StatisticsViewHolder) holder).tvCorrectAnswer.setVisibility(View.VISIBLE);
                ((StatisticsViewHolder) holder).tvCorrectAnswer.setText(context.getResources().getString(R.string.title_correct_answer) + " " + correctAnswer.replace(",", ".")
                        .replace(";", ", "));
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



    public static class StatisticsHeaderViewHolder extends RecyclerView.ViewHolder {

        public TextView tvTitle, tvTimer, tvCorrect;

        public StatisticsHeaderViewHolder(View itemView) {
            super(itemView);
            tvTitle = (TextView) itemView.findViewById(R.id.tvTitle);
            tvTimer = (TextView) itemView.findViewById(R.id.tvTimer);
            tvCorrect = (TextView) itemView.findViewById(R.id.tvCorrect);
        }
    }

    public static class StatisticsViewHolder extends RecyclerView.ViewHolder {

        public RelativeLayout rlAnswer;
        public LinearLayout llYourAnswer;
//        public CardView cardView;
        public TextView tvTitle, tvStatus, tvYourAnswer, tvCorrectAnswer, tvVideoAnswer;
        public ImageView ivAnswer, ivChevronRight, ivCorrectAnswer;


        public StatisticsViewHolder(View itemView) {
            super(itemView);
            rlAnswer = (RelativeLayout) itemView.findViewById(R.id.rlAnswer);
            llYourAnswer = (LinearLayout) itemView.findViewById(R.id.llYourAnswer);
            tvTitle = (TextView) itemView.findViewById(R.id.tvTitle);
            tvStatus = (TextView) itemView.findViewById(R.id.tvStatus);
            tvYourAnswer = (TextView) itemView.findViewById(R.id.tvYourAnswer);
            tvCorrectAnswer = (TextView) itemView.findViewById(R.id.tvCorrectAnswer);
            tvVideoAnswer = (TextView) itemView.findViewById(R.id.tvVideoAnswer);
            ivAnswer = (ImageView) itemView.findViewById(R.id.ivAnswer);
            ivChevronRight = (ImageView) itemView.findViewById(R.id.ivChevronRight);
            ivCorrectAnswer = (ImageView) itemView.findViewById(R.id.ivCorrectAnswer);
        }
    }

}