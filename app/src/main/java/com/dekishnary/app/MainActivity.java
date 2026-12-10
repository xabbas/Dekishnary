package com.dekishnary.app;

import android.app.Activity;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.List;

public class MainActivity extends Activity {
    private static final int BG=Color.rgb(248,248,252), SURFACE=Color.WHITE, INK=Color.rgb(29,31,44), MUTED=Color.rgb(105,108,132), PURPLE=Color.rgb(84,86,218), SOFT=Color.rgb(237,237,255);
    private DictionaryDbHelper db; private LinearLayout content; private EditText search; private int section=0; private Entry detail;

    @Override public void onCreate(Bundle state){super.onCreate(state);getWindow().setStatusBarColor(BG);getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);db=new DictionaryDbHelper(this);setContentView(home());}
    @Override public void onBackPressed(){if(detail!=null){detail=null;setContentView(home());}else{super.onBackPressed();}}

    private View home(){
        LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setBackgroundColor(BG);
        LinearLayout header=new LinearLayout(this);header.setOrientation(LinearLayout.VERTICAL);header.setPadding(dp(22),dp(30),dp(22),dp(8));
        LinearLayout identity=new LinearLayout(this);identity.setGravity(Gravity.CENTER_VERTICAL);
        TextView mark=text("L",19,Color.WHITE,true);mark.setGravity(Gravity.CENTER);mark.setBackground(round(PURPLE,15));identity.addView(mark,lp(dp(40),dp(40),0,0,0,0));
        LinearLayout names=new LinearLayout(this);names.setOrientation(LinearLayout.VERTICAL);names.setPadding(dp(11),0,0,0);names.addView(text("Lafz",20,INK,true));names.addView(text("English  ·  اردو",11,MUTED,false));identity.addView(names);header.addView(identity);
        TextView intro=text("Find the right word.",25,INK,true);header.addView(intro,lp(-1,-2,0,22,0,2));header.addView(text("Learn something useful every day",13,MUTED,false),lp(-1,-2,0,0,0,14));
        search=new EditText(this);search.setSingleLine();search.setHint("Search words, meanings, or Urdu");search.setTextSize(15);search.setTextColor(INK);search.setHintTextColor(Color.rgb(150,151,170));search.setPadding(dp(16),0,dp(14),0);search.setBackground(round(SURFACE,15));header.addView(search,lp(-1,dp(54),0,0,0,4));root.addView(header);
        content=new LinearLayout(this);content.setOrientation(LinearLayout.VERTICAL);root.addView(content,new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout nav=new LinearLayout(this);nav.setPadding(dp(12),dp(6),dp(12),dp(10));nav.setBackgroundColor(SURFACE);nav.addView(navButton("Explore",0),new LinearLayout.LayoutParams(0,dp(48),1));nav.addView(navButton("Saved",1),new LinearLayout.LayoutParams(0,dp(48),1));nav.addView(navButton("Recent",2),new LinearLayout.LayoutParams(0,dp(48),1));root.addView(nav);
        search.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int a,int b,int c){}public void onTextChanged(CharSequence s,int a,int b,int c){renderList();}public void afterTextChanged(Editable e){}});renderList();return root;
    }

    private TextView navButton(String label,int target){TextView v=text(label,13,target==section?PURPLE:MUTED,true);v.setGravity(Gravity.CENTER);v.setOnClickListener(x->{section=target;search.setText("");renderList();});return v;}

    private void renderList(){if(content==null)return;content.removeAllViews();List<Entry> rows=db.find(search==null?"":search.getText().toString(),section);LinearLayout heading=new LinearLayout(this);heading.setGravity(Gravity.CENTER_VERTICAL);heading.setPadding(dp(22),dp(10),dp(22),dp(8));heading.addView(text(section==0?"Explore":section==1?"Saved words":"Recent words",20,INK,true),new LinearLayout.LayoutParams(0,dp(38),1));heading.addView(text(rows.size()+" entr"+(rows.size()==1?"y":"ies"),12,MUTED,false));content.addView(heading);ScrollView scroll=new ScrollView(this);LinearLayout list=new LinearLayout(this);list.setOrientation(LinearLayout.VERTICAL);list.setPadding(dp(22),0,dp(22),dp(20));if(rows.isEmpty()){TextView empty=text(section==1?"Nothing saved yet":"No matching words",16,INK,true);empty.setGravity(Gravity.CENTER);list.addView(empty,lp(-1,dp(150),0,20,0,0));}for(Entry e:rows)list.addView(card(e));scroll.addView(list);content.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));}

    private View card(Entry e){LinearLayout card=new LinearLayout(this);card.setOrientation(LinearLayout.VERTICAL);card.setPadding(dp(17),dp(14),dp(12),dp(14));card.setBackground(round(SURFACE,16));card.setClickable(true);card.setFocusable(true);card.setContentDescription("Open "+e.word+" details");LinearLayout top=new LinearLayout(this);top.setGravity(Gravity.CENTER_VERTICAL);top.addView(text(e.word,19,INK,true),new LinearLayout.LayoutParams(0,-2,1));ImageButton star=icon(e.favorite?R.drawable.ic_star_filled:R.drawable.ic_star_outline,e.favorite?"Remove from Saved":"Save Word",e.favorite?PURPLE:Color.rgb(145,147,175),e.favorite?SOFT:Color.rgb(247,247,251));star.setOnClickListener(v->{db.favorite(e.id,!e.favorite);renderList();});top.addView(star,lp(dp(48),dp(48),0,0,0,0));card.addView(top);card.addView(text("/"+e.pronunciation+"/  ·  "+e.partOfSpeech,11,MUTED,false),lp(-1,-2,0,2,0,8));LinearLayout row=new LinearLayout(this);row.setGravity(Gravity.CENTER_VERTICAL);row.addView(text(e.meaning,14,Color.rgb(66,68,91),false),new LinearLayout.LayoutParams(0,-2,1));TextView urdu=text(e.urdu,17,PURPLE,true);urdu.setTextDirection(View.TEXT_DIRECTION_ANY_RTL);row.addView(urdu);card.addView(row);card.addView(text("“ "+e.example+" ”",12,MUTED,false),lp(-1,-2,0,8,0,0));card.setOnClickListener(v->openDetail(e));card.setLayoutParams(lp(-1,-2,0,0,0,9));return card;}

    private void openDetail(Entry e){detail=e;db.viewed(e.id);setContentView(detailScreen());}
    private View detailScreen(){
        LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setBackgroundColor(BG);
        LinearLayout bar=new LinearLayout(this);bar.setGravity(Gravity.CENTER_VERTICAL);bar.setPadding(dp(20),dp(30),dp(20),dp(8));ImageButton back=icon(R.drawable.ic_arrow_back,"Back",INK,BG);back.setOnClickListener(v->{detail=null;setContentView(home());});bar.addView(back,lp(dp(48),dp(48),0,0,8,0));bar.addView(text("Word Details",16,INK,true));root.addView(bar);
        ScrollView scroll=new ScrollView(this);LinearLayout body=new LinearLayout(this);body.setOrientation(LinearLayout.VERTICAL);body.setPadding(dp(22),dp(18),dp(22),dp(30));
        TextView word=text(detail.word,34,INK,true);body.addView(word);body.addView(text("/"+detail.pronunciation+"/  ·  "+detail.partOfSpeech,12,MUTED,false),lp(-1,-2,0,5,0,25));
        LinearLayout translation=new LinearLayout(this);translation.setOrientation(LinearLayout.VERTICAL);translation.setPadding(dp(18),dp(16),dp(18),dp(16));translation.setBackground(round(SOFT,18));translation.addView(text("URDU TRANSLATION",10,MUTED,true));TextView urdu=text(detail.urdu,28,PURPLE,true);urdu.setTextDirection(View.TEXT_DIRECTION_ANY_RTL);translation.addView(urdu,lp(-1,-2,0,6,0,0));body.addView(translation,lp(-1,-2,0,0,0,18));body.addView(text("Definition",11,MUTED,true));body.addView(text(detail.meaning,20,INK,false),lp(-1,-2,0,6,0,24));body.addView(text("Example sentence",11,MUTED,true));TextView example=text("“ "+detail.example+" ”",16,Color.rgb(66,68,91),false);example.setPadding(dp(16),dp(15),dp(16),dp(15));example.setBackground(round(SURFACE,16));body.addView(example,lp(-1,-2,0,7,0,24));
        TextView save=text(detail.favorite?"Saved":"Save Word",15,PURPLE,true);save.setGravity(Gravity.CENTER);save.setBackground(round(detail.favorite?SOFT:SURFACE,15));save.setContentDescription(detail.favorite?"Remove from Saved":"Save Word");save.setOnClickListener(v->{db.favorite(detail.id,!detail.favorite);detail.favorite=!detail.favorite;setContentView(detailScreen());});body.addView(save,lp(-1,dp(54),0,0,0,0));scroll.addView(body);root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));return root;
    }

    private TextView text(String s,int size,int color,boolean bold){TextView v=new TextView(this);v.setText(s);v.setTextSize(size);v.setTextColor(color);if(bold)v.setTypeface(Typeface.DEFAULT,Typeface.BOLD);return v;}
    private ImageButton icon(int drawable,String description,int tint,int background){ImageButton b=new ImageButton(this);b.setImageResource(drawable);b.setColorFilter(tint);b.setBackground(round(background,24));b.setContentDescription(description);b.setFocusable(true);b.setPadding(dp(12),dp(12),dp(12),dp(12));return b;}
    private GradientDrawable round(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(radius));return d;}
    private LinearLayout.LayoutParams lp(int w,int h,int l,int t,int r,int b){LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(w,h);p.setMargins(dp(l),dp(t),dp(r),dp(b));return p;}
    private int dp(int n){return(int)(n*getResources().getDisplayMetrics().density+.5f);}
    public static class Entry{long id;String word,pronunciation,meaning,urdu,example,partOfSpeech;boolean favorite;static Entry from(Cursor c){Entry e=new Entry();e.id=c.getLong(c.getColumnIndexOrThrow("id"));e.word=c.getString(c.getColumnIndexOrThrow("word"));e.pronunciation=c.getString(c.getColumnIndexOrThrow("pronunciation"));e.meaning=c.getString(c.getColumnIndexOrThrow("meaning"));e.urdu=c.getString(c.getColumnIndexOrThrow("urdu"));e.example=c.getString(c.getColumnIndexOrThrow("example"));e.partOfSpeech=c.getString(c.getColumnIndexOrThrow("part_of_speech"));e.favorite=c.getInt(c.getColumnIndexOrThrow("is_favorite"))==1;return e;}}
}
