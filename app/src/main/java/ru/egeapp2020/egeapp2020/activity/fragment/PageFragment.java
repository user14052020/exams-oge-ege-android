package ru.egeapp2020.egeapp2020.activity.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;


import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.gms.tasks.Task;

import java.io.ByteArrayOutputStream;
import java.util.Random;

import ru.egeapp2020.egeapp2020.R;
import ru.egeapp2020.egeapp2020.Utility;
import ru.egeapp2020.egeapp2020.activity.StatisticsActivity;
import ru.egeapp2020.egeapp2020.activity.SubscribeActivity;
import ru.egeapp2020.egeapp2020.activity.TaskActivity;
import ru.egeapp2020.egeapp2020.model.SectionItem;
import ru.egeapp2020.egeapp2020.model.StatisticsItem;

public class PageFragment extends Fragment {

    static final String ARGUMENT_PAGE_NUMBER = "arg_page_number";
    Bitmap bm;
    int pageNumber;
    public int heightImage;

    private StatisticsItem item;
    private FragmentActivity context;
    private FragmentManager fm;
    private boolean favorite;
    private SectionItem sectionItem;

    public ImageView ivZoom, ivFavorite, ivTask;
    Button btnClearAnswer, btnAnswer, btnVideo1, btnVideo2, btnVideo3, btnCheck1, btnCheck2;

    public SectionItem getSectionItem() {
        return sectionItem;
    }

    public void setSectionItem(SectionItem sectionItem) {
        this.sectionItem = sectionItem;
    }

    EditText etAnswer, etA, etB, etC, etD;
    LinearLayout llSomeAnswers, llAnswer, llgroupAnswerVideo, llgroupAnswerCheck, llgroupVideoCheck;
    TextView tvA, tvB, tvC, tvD;
    ScrollView scrollView;

    @Override
    public void onDestroyView() {
//        Log.d("log", String.valueOf(pageNumber));
//        if (bm != null && !bm.isRecycled()) {
//            ((TaskActivity) context).bitmaps.remove(bm);
//            ((TaskActivity) context).imageViews.remove(ivTask);
//            bm.recycle();
//            bm = null;
//            ivTask.setImageBitmap(null);
//        }
//        System.gc();
        super.onDestroyView();

    }

    static public PageFragment newInstance(int page, StatisticsItem item, SectionItem sectionItem) {
        PageFragment pageFragment = new PageFragment();
        Bundle arguments = new Bundle();
        arguments.putInt(ARGUMENT_PAGE_NUMBER, page);
        pageFragment.setItem(item);
        pageFragment.setSectionItem(sectionItem);
        pageFragment.setArguments(arguments);

        Log.v("ITEM", ""+item.getTask()+", "+ item.getGroup()+", "+sectionItem.getType());

        return pageFragment;
    }

    @Override
    public void onAttach(Context context) {

        this.context = (FragmentActivity) context;
        this.fm = this.context.getSupportFragmentManager();
        super.onAttach(context);
    }

    @Override
    public void onAttach(Activity activity) {

        this.context = (FragmentActivity) activity;
        this.fm = this.context.getSupportFragmentManager();
        super.onAttach(activity);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRetainInstance(true);
        pageNumber = getArguments().getInt(ARGUMENT_PAGE_NUMBER);
        Random rnd = new Random();
//        backColor = Color.WHITE;
    }


    public StatisticsItem getItem() {
        return item;
    }

    public void setItem(StatisticsItem item) {
        this.item = item;
    }

    @Override
    public void onResume() {
        etAnswer.clearFocus();
        etA.clearFocus();
        etB.clearFocus();
        etC.clearFocus();
        etD.clearFocus();
        super.onResume();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment, null);

//        view.setTag(item);

//        System.out.println("onCreateView "+ String.valueOf(item.getNumber()));
//        ivZoom = (ImageView) view.findViewById(R.id.ivZoom);
//        ivFavorite = (ImageView) view.findViewById(R.id.ivFavorite);
        ivTask = (ImageView) view.findViewById(R.id.ivTask);
        etAnswer = (EditText) view.findViewById(R.id.etAnswer);
        btnClearAnswer = (Button) view.findViewById(R.id.btnClearAnswer);
        btnAnswer = (Button) view.findViewById(R.id.btnAnswer1);
        btnVideo1 = (Button) view.findViewById(R.id.btnVideo1);
        btnVideo2 = (Button) view.findViewById(R.id.btnVideo2);
        btnVideo3 = (Button) view.findViewById(R.id.btnVideo3);
        btnCheck1 = (Button) view.findViewById(R.id.btnCheck1);
        btnCheck2 = (Button) view.findViewById(R.id.btnCheck2);
        llSomeAnswers = (LinearLayout) view.findViewById(R.id.llSomeAnswers);
        llAnswer = (LinearLayout) view.findViewById(R.id.llAnswer);
        llgroupAnswerVideo = (LinearLayout) view.findViewById(R.id.llgroupAnswerVideo);
        llgroupAnswerCheck = (LinearLayout) view.findViewById(R.id.llgroupAnswerCheck);
        llgroupVideoCheck = (LinearLayout) view.findViewById(R.id.llgroupVideoCheck);
//        llImage = (LinearLayout) view.findViewById(R.id.llImage);
        scrollView = (ScrollView) view.findViewById(R.id.scrollView);
        tvA = (TextView) view.findViewById(R.id.tvA);
        tvB = (TextView) view.findViewById(R.id.tvB);
        tvC = (TextView) view.findViewById(R.id.tvC);
        tvD = (TextView) view.findViewById(R.id.tvD);
        etA = (EditText) view.findViewById(R.id.etA);
        etB = (EditText) view.findViewById(R.id.etB);
        etC = (EditText) view.findViewById(R.id.etC);
        etD = (EditText) view.findViewById(R.id.etD);

//        ScrollView sv = (ScrollView) pager.findViewById(R.id.scrollView);
        scrollView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                // Ready, move up
                scrollView.fullScroll(View.FOCUS_UP);
            }
        });

        String png = item.getImg().replace("data:image/png;base64,", "");
        byte[] decodedString = Base64.decode(png, Base64.DEFAULT);

        if (sectionItem.getGroup() == 0) {
            //ПРОФИЛЬ
            if (sectionItem.getType() == 0) {
                if (item.getIndex() == 18) {
                    btnAnswer.setVisibility(View.VISIBLE);
                    llgroupVideoCheck.setVisibility(View.VISIBLE);
                } else if (item.getTask() >= 12) {
                    llgroupAnswerVideo.setVisibility(View.VISIBLE);
                } else {
                    llAnswer.setVisibility(View.VISIBLE);
                    btnVideo1.setVisibility(View.VISIBLE);
                }
            } else if (sectionItem.getType() == 1
                    || sectionItem.getType() == 2
                    || sectionItem.getType() == 3) {
//                if (item.getIndex() < 12) {
                llgroupAnswerVideo.setVisibility(View.VISIBLE);
//                btnAnswer.setVisibility(View.VISIBLE);
//                btnVideo1.setVisibility(View.VISIBLE);
//                }
//                else {
//                    llgroupAnswerVideo.setVisibility(View.VISIBLE);
//                }
            }
        } else if (sectionItem.getGroup() == 1) {
            if (sectionItem.getType() == 0) {
                llAnswer.setVisibility(View.VISIBLE);
                if (item.getIndex() == 19) {
                    btnAnswer.setVisibility(View.GONE);
                    llgroupVideoCheck.setVisibility(View.VISIBLE);
                } else {
                    btnVideo1.setVisibility(View.VISIBLE);
                }
            } else if (sectionItem.getType() == 1
                    || sectionItem.getType() == 2
                    || sectionItem.getType() == 3) {
//                if (item.getIndex() < 12) {
                llgroupAnswerVideo.setVisibility(View.VISIBLE);
//                btnAnswer.setVisibility(View.VISIBLE);
//                btnVideo1.setVisibility(View.VISIBLE);
//                }
//                else {
//                    llgroupAnswerVideo.setVisibility(View.VISIBLE);
//                }
            }
        }

        if (item.getTask() == 8 && item.getGroup() != 0 && sectionItem.getType() < 2) {
            llSomeAnswers.setVisibility(View.VISIBLE);
            llAnswer.setVisibility(View.GONE);
            setRusAnswers();
        }
        if (item.getTask() == 13 && item.getGroup() != 0 && sectionItem.getType() < 2) {
            llSomeAnswers.setVisibility(View.VISIBLE);
            llAnswer.setVisibility(View.GONE);
            if (item.getNumber() > 3) {
                setRusAnswers();
            }
        }

        if (item.getTask() == 16 && item.getGroup() != 0 && sectionItem.getType() < 2) {
            llSomeAnswers.setVisibility(View.VISIBLE);
            llAnswer.setVisibility(View.GONE);
            if (item.getNumber() == 1 || item.getNumber() == 2 || item.getNumber() == 4
                    || item.getNumber() == 13 || item.getNumber() == 14) {
            } else {
                setRusAnswers();
            }
        }

        if (item.getAnswer1() != null && !item.getAnswer1().isEmpty()) {
            btnVideo1.setText("Решение");
            btnVideo2.setText("Решение");
            btnVideo3.setText("Решение");
        }


        if (decodedString != null && decodedString.length != 0) {

            //TODO здесь поменял

                        Glide.with(this)
                    .asDrawable()
                    .load(decodedString)
                                //.apply(new RequestOptions().override(500))
                    .into(ivTask);

//            final BitmapFactory.Options options = new BitmapFactory.Options();
//
//            options.inPreferredConfig = Bitmap.Config.RGB_565;
//            options.inJustDecodeBounds = false;
//            bm = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
//            bm = Utility.scaleDown(bm, 2800, true);
//
//            Log.d("log", String.format("Required size = %s, bitmap size = %sx%s, byteCount = %s",
//                    0, bm.getWidth(), bm.getHeight(), bm.getByteCount()));
//            ivTask.setImageBitmap(bm);
//            ((TaskActivity) context).bitmaps.add(bm);
//            ((TaskActivity) context).imageViews.add(ivTask);

            view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    } else {
                        view.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                    }

//                    StatisticsItem tag = (StatisticsItem) view.getTag();
                    if (ivTask.getHeight() > scrollView.getHeight()) {
                        item.setZoomed(true);
                        ((TaskActivity) context).showZoom(true, item.getIndex());

                    } else {
                        item.setZoomed(false);
                        ((TaskActivity) context).showZoom(false, item.getIndex());
                    }
                    Log.d("xml", "zoomed " + item.isZoomed() + " / " + (item.getIndex()));
                }
            });
        }

        png = "";
        decodedString = null;

        btnClearAnswer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etAnswer.setText("");
            }
        });

        etAnswer.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                // TODO Auto-generated method stub
                if (keyCode == KeyEvent.KEYCODE_ENTER) { //Whenever you got user click enter. Get text in edittext and check it equal test1. If it's true do your code in listenerevent of button3
                    ((TaskActivity) context).hideKeyboard();
                    return true;
                }
                return false;
            }
        });

        etAnswer.addTextChangedListener(new TextWatcher() {

            @Override
            public void afterTextChanged(Editable s) {
                String str = s.toString();
//                StatisticsItem tag = (StatisticsItem) view.getTag();
                if (str.equals("-")) {
                    item.setYourAnswer(str);
//                    tag.setYourAnswer(str);
                    return;
                }
                if (str.length() != 0) {

                    try {
                        String check = str.replace(',', '.');
                        double answer = Double.parseDouble(check);
                        item.setYourAnswer(str);
//                        tag.setYourAnswer(str);
                    } catch (Exception e) {
                        e.printStackTrace();
                        etAnswer.setText(item.getYourAnswer());
                        etAnswer.setSelection(etAnswer.getText().length());
//                        Toast.makeText(context, "Укажите корректный ответ", Toast.LENGTH_LONG).show();
                    }
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {

            }
        });

        etA.addTextChangedListener(new TextWatcher() {

            @Override
            public void afterTextChanged(Editable s) {
                String str = s.toString();

                if (str.length() == 1) {
                    try {
                        double answer = Double.parseDouble(str);
                        if (answer < 1d || answer > 4d) {
                            etA.setText("");
                        } else if (etB.getText().toString().equals(str) || etC.getText().toString().equals(str) || etD.getText().toString().equals(str)) {
                            etA.setText("");
                        } else {
                            writeABCD(view);
                            etB.requestFocus();
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(context, "Укажите корректный ответ", Toast.LENGTH_LONG).show();
                    }

                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {

            }
        });

        etB.addTextChangedListener(new TextWatcher() {

            @Override
            public void afterTextChanged(Editable s) {
                String str = s.toString();
                if (str.length() == 1) {
                    try {
                        double answer = Double.parseDouble(str);
                        if (answer < 1d || answer > 4d) {
                            etB.setText("");
                        } else if (etA.getText().toString().equals(str) || etC.getText().toString().equals(str) || etD.getText().toString().equals(str)) {
                            etB.setText("");
                        } else {
                            writeABCD(view);
                            etC.requestFocus();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(context, "Укажите корректный ответ", Toast.LENGTH_LONG).show();
                    }

                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {

            }
        });
        etC.addTextChangedListener(new TextWatcher() {

            @Override
            public void afterTextChanged(Editable s) {
                String str = s.toString();
                if (str.length() == 1) {
                    try {
                        double answer = Double.parseDouble(str);
                        if (answer < 1d || answer > 4d) {
                            etC.setText("");
                        } else if (etB.getText().toString().equals(str) || etA.getText().toString().equals(str) || etD.getText().toString().equals(str)) {
                            etC.setText("");
                        } else {
                            writeABCD(view);
                            etD.requestFocus();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(context, "Укажите корректный ответ", Toast.LENGTH_LONG).show();
                    }

                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {

            }
        });

        etD.addTextChangedListener(new TextWatcher() {

            @Override
            public void afterTextChanged(Editable s) {
                String str = s.toString();
                if (str.length() == 1) {
                    try {
                        double answer = Double.parseDouble(str);
                        if (answer < 1d || answer > 4d) {
                            etD.setText("");
                        } else if (etB.getText().toString().equals(str) || etC.getText().toString().equals(str) || etA.getText().toString().equals(str)) {
                            etD.setText("");
                        } else {
                            writeABCD(view);
//                            etD.clearFocus();

                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(context, "Укажите корректный ответ", Toast.LENGTH_LONG).show();
                    }
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {

            }
        });
//
//        btnCheck1.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                StatisticsItem tag = (StatisticsItem) view.getTag();
//                String str = etAnswer.getText().toString();
//                if (!str.isEmpty()){
//                    try {
//                        double answer = Double.parseDouble(str);
//                        tag.setYourAnswer(str);
//                        ((TaskActivity) context).nextPage();
//                    } catch (Exception e){
//                        e.printStackTrace();
//                        Toast.makeText(context, "Укажите корректный ответ", Toast.LENGTH_LONG).show();
//                    }
//                }
//
//            }
//        });

        //finish test
        btnCheck1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ((TaskActivity) context).checkTask();

            }
        });


        return view;
    }

    public void writeABCD(View view) {
//        StatisticsItem tag = (StatisticsItem) view.getTag();
        item.setYourAnswer(((EditText) view.findViewById(R.id.etA)).getText().toString()
                + ((EditText) view.findViewById(R.id.etB)).getText().toString()
                + ((EditText) view.findViewById(R.id.etC)).getText().toString()
                + ((EditText) view.findViewById(R.id.etD)).getText().toString());

    }

    public void setRusAnswers() {

        tvA.setText("А");
        tvB.setText("Б");
        tvC.setText("В");
        tvD.setText("Г");
    }


//    public static Bitmap scaleDown(Bitmap realImage, float maxImageSize,
//                                   boolean filter) {
//        if (realImage != null) {
//            float ratio = Math.min(
//                    (float) maxImageSize / realImage.getWidth(),
//                    (float) maxImageSize / realImage.getHeight());
//            int width = Math.round((float) ratio * realImage.getWidth());
//            int height = Math.round((float) ratio * realImage.getHeight());
//
//            realImage = Bitmap.createScaledBitmap(realImage, width,
//                    height, filter);
//        } else {
//            System.out.println("empty!");
//        }
//        return realImage;
//    }


}